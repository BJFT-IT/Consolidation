package com.consol.org.data.document.sub;

import com.consol.org.data.document.User;
import lombok.Data;

import java.util.Set;

@Data
public class PrincipalUser {

    private String externalId;
    private String username;
    private String name;
    private String accessToken;
    private String email;
    private String familyName;
    private String gender;
    private String nickName;
    private String phoneNumber;
    private String profile;
    private String sessionState;
    private String issuedFor;
    private String issuer;
    private String type;
    private String address;
    private Long authTime;
    private boolean emailVerified;
    //private boolean phoneNumberVerified
    private Long updatedAt;
    private Long exp;
    private Long iat;
    private Long nbf;

    private String requestUri;
    private String requestUrl;
    private String remoteUserAddr;
    private String remoteUserCountry;
    private String remoteUserLanguage;
    private String version;

    private Set<String> roles;

    //Internal user
    private User user;

    /**
     * L'auteur réel qui initie la transaction
     */
    private User author;

    /**
     * Rôles de l'auteur réel qui initie la transaction
     */
    private Set<String> authorRoles;

}
