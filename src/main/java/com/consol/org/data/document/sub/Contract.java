package com.consol.org.data.document.sub;


import com.consol.org.data.define.BjftState;
import com.consol.org.data.define.ContractType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@Document(collection = "clt_promocode_contract")
public class Contract extends DocumentAuditing {

    @Id
    private String id;

    /**
     * L'ambassadeur de marque (principal) du contrat
     */
    private UserForContractDTO ambassador;

    /**
     * Code de l'ambassadeur pour le contrat en cours
     */
    private String ambassadorCode;

    /**
     * Type du contrat
     */
    private ContractType type;

    /**
     * L'état du contract : savoir s'il est ON (actif) ou OFF (inactif)
     */
    private BjftState state;//ON | OFF

    /**
     * Si <= 0 alors pas de contrôle sur les limites du nombre d'utilisateur
     * si > 0 alors vérifier si le nombre d'utilisateur ayant déjà adhéré à
     * la campagne ou au contrat est atteint ou pas avant l'activation (in `pr_used` collection)
     *
     * B2CL (OUVERT+LIMIT) : on peut l'avoir autant de fois mais limite le nombre d'adhérent
     */
    private int limitedUsers;

    /**
     * Date de fin du contrat
     */
    private LocalDateTime endDate;

    /**
     * L'ensemble des politiques de gestion auxquelles est soumis le contrat
     */
    private ManagementPolicies managementPolicies;

    @Transient
    private BigDecimal volumeOfUser;

    /**
     * Récupère le label à afficher dans les messages
     * @return Label
     */
    public String label() {
        return String.join(", ", this.ambassadorCode, this.type.name(), this.state.name());
    }

}
