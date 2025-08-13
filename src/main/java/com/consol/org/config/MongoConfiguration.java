package com.consol.org.config;

import com.mongodb.*;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.connection.ClusterConnectionMode;
import com.mongodb.connection.ClusterType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@SuppressWarnings("NullableProblems")
@Configuration
public class MongoConfiguration extends AbstractMongoClientConfiguration {

    @Value("${mongodb.connection}")
    private String connection;

    @Value("${mongodb.hosts}")
    private List<String> hosts;

    @Value("${mongodb.database}")
    private String databaseName;

    @Value("${mongodb.username}")
    private String username;

    @Value("${mongodb.password}")
    private String password;

    @Value("${mongodb.connexionString}")
    private boolean connexionString;

    @Value("${mongodb.ssl}")
    private boolean ssl;

    @Bean
    public MongoClient mongoClient() {
        if (connexionString) {
            ConnectionString connectionString = new ConnectionString(connection);
            MongoClientSettings mongoClientSettings = MongoClientSettings.builder()
                    .applyConnectionString(connectionString)
                    .build();
            return MongoClients.create(mongoClientSettings);
        } else {
            MongoCredential credential = MongoCredential.createCredential(username, databaseName, password.toCharArray());
            return MongoClients.create(
                    MongoClientSettings
                            .builder()
                            .readConcern(ReadConcern.LOCAL)
                            .writeConcern(WriteConcern.W1)
                            .readPreference(ReadPreference.primary())
                            .applyToClusterSettings(
                                    builder -> builder.hosts(
                                            this.hosts.stream()
                                                    .map(host -> {
                                                        String[] parts = host.split(":");
                                                        String ip = parts[0];
                                                        int port = Integer.parseInt(parts[1]);
                                                        return new ServerAddress(ip, port);
                                                    })
                                                    .collect(Collectors.toList())
                                    ).mode(ClusterConnectionMode.MULTIPLE).requiredClusterType(ClusterType.SHARDED)
                            ).applyToSocketSettings(
                                    builder -> builder
                                            .connectTimeout(30, TimeUnit.SECONDS)
                                            .readTimeout(1, TimeUnit.MINUTES)
                            ).applyToConnectionPoolSettings(builder -> builder
                                    .maxConnectionIdleTime(6, TimeUnit.MINUTES)
                                    .maxSize(200))
                            .credential(credential)
                            .applyToSslSettings(builder -> builder.enabled(this.ssl))
                            .build()
            );
        }
    }

    @Override
    protected String getDatabaseName() {
        return databaseName;
    }

}

