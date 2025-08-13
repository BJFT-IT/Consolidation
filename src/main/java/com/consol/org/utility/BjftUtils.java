package com.consol.org.utility;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.core.util.UuidUtil;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@SuppressWarnings({"unused"})
@Slf4j
public abstract class BjftUtils {

    private static final ObjectMapper mapper = new ObjectMapper().findAndRegisterModules()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private BjftUtils() {}

    public static  <T> T jsonDecode(String json, Class<T> tClass) {
        try {
            return mapper.readValue(json, tClass);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return null;
    }

    public static long secondToAdd(LocalDateTime fromDate, LocalDateTime toDate){
        long second = Duration.between(fromDate, toDate).getSeconds();
        if(second > 10)
            return second-4;
        else if(second > 5)
            return second-2;
        else if(second > 1)
            return second-1;
        else return second;
    }

    public static String toUuidTimestamp(LocalDateTime dateTime) {
        // Base UUID : 15 octobre 1582 à minuit UTC
        LocalDateTime UUID_EPOCH = LocalDateTime.of(1582, 10, 15, 0, 0, 0);

        // Convertir les deux dates en Instant (UTC)
        ZonedDateTime zdt1 = dateTime.atZone(ZoneId.of("UTC"));
        ZonedDateTime zdt2 = UUID_EPOCH.atZone(ZoneId.of("UTC"));

        // Calcul de la différence en 100 nanosecondes
        long differenceIn100Nanos = (zdt1.toInstant().toEpochMilli() - zdt2.toInstant().toEpochMilli()) * 10_000;

        return ""+differenceIn100Nanos;
    }

    public static synchronized String id() {
        return String.valueOf(UuidUtil.getTimeBasedUuid().timestamp());
    }

    public static String  jsonEncode(Object o) {
        try {
            return mapper.writeValueAsString(o);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return null;
    }

    public static synchronized String myId() {
        return UuidUtil.getTimeBasedUuid().toString();
    }

    //TO-DO:
    public static String trans(String key) {
        return key;
    }

    public static String trans(String key, Object... args) {
        return key;
    }

    public static String clearExceptionMessage(String exceptionMessage) {
        if(exceptionMessage == null || exceptionMessage.contains("WriteConflict")
                || exceptionMessage.contains("::") || exceptionMessage.contains("Query failed")) {
            return trans("exception.service-not-available");
        }
        else {
            return exceptionMessage;
        }
    }
}
