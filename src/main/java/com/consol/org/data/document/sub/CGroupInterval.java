package com.consol.org.data.document.sub;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CGroupInterval {

    /**
     * les inf et sup délimitent le nombre d'utilisateur/client
     * enrôlé au travers de la campagne/contrat
     */
    private BigDecimal inf;
    private BigDecimal sup;

    /**
     * Le taux que bénéficiera l'ambassadeur sur le volume d'envoi des utilisateurs
     * qu'il a incité à créer leur compte
     */
    private BigDecimal rateOnVolume;

}
