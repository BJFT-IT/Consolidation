package com.consol.org.data.define;

import lombok.Getter;

@Getter
public enum ContractType {

    /**
     * (FERME) : on ne l'a qu'une seule fois pour toue la vie
     */
    B2A,

    /**
     * (OUVERT) : on peut l'avoir autant de fois tant qu'un contrat est actif
     */
    B2C,

    /**
     * (OUVERT) : on peut l'avoir autant de fois tant qu'un seul contrat
     * (ici >>campagne de référencement<<) à est actif
     */
    B2CCR,

}
