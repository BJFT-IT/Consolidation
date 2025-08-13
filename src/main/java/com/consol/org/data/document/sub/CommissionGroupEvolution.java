package com.consol.org.data.document.sub;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.Optional;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
public class CommissionGroupEvolution {

    /**
     * Le volume d'envoi d'argent que l'utilisateur/client a déjà réalisé
     * Ce montant est dans la devise principale du client
     */
    private BigDecimal volumeOfUser;

    /**
     * Est-ce que la commission (fixe) de l'utilisateur/client a déjà été envoyée ?
     */
    private boolean userCommissionSent;

    /**
     * Est-ce que la commission (fixe) de l'ambassadeur a déjà été envoyée ?
     */
    private boolean ambassadorCommissionSent;

    /**
     * La somme des commissions sur le volume des envoi d'argent que l'utilisateur/client a déjà réalisé
     */
    private BigDecimal ambassadorCommissionsOnVolume;

    /**
     *
     * Fonction permettant d'incrémenter le volume qu'un client a déjà envoyé
     * depuis le début du contrat ou de la campagne de référencement
     *
     * @param xOperationAmount Le montant que le client a envoyé
     */
    public void incrementVolumeOfUser(BigDecimal xOperationAmount) {
        if(this.volumeOfUser == null) this.volumeOfUser = BigDecimal.ZERO;
        this.volumeOfUser = this.volumeOfUser.add(xOperationAmount);
    }

    /**
     *
     * Fonction permettant de calculer la commission (sur le volume d'envoi du client) à gagné par l'ambassadeur
     *
     * @param xOperationAmount Le montant que le client a envoyé dans la devise de son compte principal
     * @param commissioningGroupPolicy La politique de gestion basée sur les groupes de commissionnement
     * @param numberOfClientsAlreadyOnboarded Le nombre de client déjà onboardé par (ou grace) l'ambassadeur
     * @return La commission gagnée/générée
     */
    @SuppressWarnings("BigDecimalMethodWithoutRoundingCalled")
    public BigDecimal incrementCommissionOfAmbassadorOnVolume(BigDecimal xOperationAmount, CommissioningGroupPolicyDTO commissioningGroupPolicy,
                                                        BigDecimal numberOfClientsAlreadyOnboarded) {
        if(this.ambassadorCommissionsOnVolume == null) this.ambassadorCommissionsOnVolume = BigDecimal.ZERO;

        Optional<CGroupInterval> optionalInterval =  commissioningGroupPolicy.getIntervals().stream().filter(
                p -> p.getInf().compareTo(numberOfClientsAlreadyOnboarded) <= 0
                        && numberOfClientsAlreadyOnboarded.compareTo(p.getSup()) <= 0).findFirst();
        if (! optionalInterval.isPresent()) {
            log.error("\n\nLa politique de gestion\n{}\nn'est pas bien configuré pour le nombre de client courant: {}\n\n",
                    commissioningGroupPolicy, numberOfClientsAlreadyOnboarded);
            return BigDecimal.ZERO;
        }

        CGroupInterval interval = optionalInterval.get();

        log.info("\n\nCommissionGroupEvolution.incrementCommissionOfAmbassadorOnVolume: {}\n", interval);

        BigDecimal commissionEarned = xOperationAmount.multiply(interval.getRateOnVolume()).divide(BigDecimal.valueOf(100));

        log.info("\n\nCommission on volume earned by ambassador: {}\n", commissionEarned);

        this.ambassadorCommissionsOnVolume = this.ambassadorCommissionsOnVolume.add(commissionEarned);

        return commissionEarned;
    }

    /**
     *
     * Retourne les commissions sur le volume du client (déjà réalisé)
     * puis reset la valeur à ZERO
     *
     * @return ambassadorCommissionsOnVolume
     */
    public BigDecimal purgeCommissionsOnVolume() {
        BigDecimal commissions = this.ambassadorCommissionsOnVolume;
        this.ambassadorCommissionsOnVolume = BigDecimal.ZERO;
        return commissions;
    }

    public void decrementVolumeOfUser(BigDecimal commissionEarned) {
        if(this.volumeOfUser == null) this.volumeOfUser = BigDecimal.ZERO;
        this.volumeOfUser = this.volumeOfUser.subtract(commissionEarned);
    }

    public void decrementCommissionOfAmbassadorOnVolume(BigDecimal commissionEarned) {
        if(this.ambassadorCommissionsOnVolume == null) this.ambassadorCommissionsOnVolume = BigDecimal.ZERO;
        this.ambassadorCommissionsOnVolume = this.ambassadorCommissionsOnVolume.subtract(commissionEarned);
    }

}
