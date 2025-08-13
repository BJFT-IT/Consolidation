package com.consol.org.data.document.sub;


import com.consol.org.data.define.BjftPeriodicity;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.TreeMap;

@Data
public class CommissioningGroupPolicyForContractDTO implements ManagementPolicy<CommissionGroupEvolution> {

    /**
     * La politique de gestion basée sur les groupes de commissionnement
     */
    private CommissioningGroupPolicyDTO commissioningGroup;

    /**
     * Périodicité des versements, à l'ambassadeur, de ses commissions sur le volume
     * des utilisateurs/clients qui sont venus par lui
     */
    private BjftPeriodicity periodicity;

    /**
     * Date du dernier versement, à l'ambassadeur, de ses commissions sur le volume
     * des utilisateurs/clients qui sont venus par lui
     */
    @JsonFormat(pattern = "dd MMM yyyy HH:mm:ss")
    private LocalDateTime lastPaymentDate = LocalDateTime.now();

    /**
     * La somme total des commissions (fixes par devise) [sur les envois des clients qu'il a amené]
     * déjà encaissé par l'ambassadeur
     */
    private TreeMap<String, BigDecimal> totalAmbassadorCommissionEarnedMap = new TreeMap<>();

    /**
     * La somme totale des commissions (par devise) sur le volume (des clients qu'il a amené)
     * déjà encaissé par l'ambassadeur
     */
    private TreeMap<String, BigDecimal> totalAmbassadorCommissionOnVolumeEarnedMap = new TreeMap<>();

    @Override
    public CommissionGroupEvolution getEvolutionManagementPolicy() {
        return new CommissionGroupEvolution(
                BigDecimal.ZERO, false, false, BigDecimal.ZERO
        );
    }

    /**
     *
     * Fonction permettant de marquer (sauvegarder) la commission fixe que l'ambassadeur a déjà gagné
     * suite au quota d'envoi du client
     *
     * @param xSourceCurrency La devise du compte principale du client
     * @param commissioningGroupPolicy La politique de gestion basé sur les groupes de commissionnement
     */
    public void addAmbassadorCommissionsEarned(String xSourceCurrency, CommissioningGroupPolicyDTO commissioningGroupPolicy) {
        this.totalAmbassadorCommissionEarnedMap.merge(
                xSourceCurrency, commissioningGroupPolicy.getAmbassadorCommissionToEarn(), BigDecimal::add
        );
    }

    /**
     *
     * @param xSourceCurrency Devise source dans la devise principale du compte du client
     * @param commissionsEarned la commission gagnée
     */
    public void addAmbassadorCommissionsOnVolumeEarned(String xSourceCurrency, BigDecimal commissionsEarned) {
        this.totalAmbassadorCommissionOnVolumeEarnedMap.merge(xSourceCurrency, commissionsEarned, BigDecimal::add);
    }

}
