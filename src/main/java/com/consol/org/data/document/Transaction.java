package com.consol.org.data.document;

import com.checkout.risk.Device;
import com.consol.org.data.define.*;
import com.consol.org.data.document.sub.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true, exclude = {"data"})
@Document(collection = "clt_transaction")
public class Transaction extends DocumentAuditing implements Comparable<Transaction> {

    @Id
    private String id;//--> auto-generate

    private UserForTrxDTO sender;
    private UserForTrxDTO user;
    private String username;
    private String sms;

    @Indexed(name = "provider_ref_index")
    private String providerRef;//Reference from provider

    @Indexed(unique = true, name = "transaction_transId_index")
    private String transactionNo;//Reference from our own system

    private String provider;//ID or Code?
    private Device device;

    @Indexed(name = "transaction_code_index")
    private String code;//For remittance

    private BjftCanal canal;//(WHATSAPP, TELEGRAM, MOBILE, WEB)

    /**
     * A transaction can be linked to another.
     * For instance, discharge money is linked to a send money `transaction.id`
     */
    @Indexed(name = "reference_index")
    private String reference;

    private String payByRef;

    private String agency;//----------->Id or Code ?<--------------
    private String group;
    private String destination;//***phone for wallet and account number for a bank
    private String bankName;
    private String beneficiaryNameProvided;
    private String beneficiaryPhoneProvided;
    private String beneficiaryName;//Mobile money name
    private OperationForTrxDTO operation;//----------->Id or Code ?<--------------
    private String service;
    private Biller biller;
    private String formula;//FOR CANAL+
    private String customerEndSubscription;//FOR CANAL+
    private ContractDuration contractDuration;//FOR CANAL+
    private String securityQuestion;//From wallet to Interac
    private String securityAnswer;//From wallet to Interac

    private String sourceAccountCountry;
    private String destinationAccountCountry;

    private String sourceCountry;
    private String destinationCountry;
    private ClientCityDTO destinationCity;

    private IDCardType idCardType;
    private String idCardNo;

    private BigDecimal sourceAmount;
    private String sourceCurrency;
    private BigDecimal destinationAmount;
    private String destinationCurrency;
    private BigDecimal amountInDefaultCurrency;//Euro can be configurable ?
    private BjftStatus status;
    private TransactionState transactionState;
    private String message;
    private String sourceIpAddress;//???then agency field exists?
    private String reason;

    private FeesCommissionsDTO feesCommissions;
    private RateAdjustmentDTO rateAdjustment;

    private BigDecimal providerFees;
    private BigDecimal providerCommission;

    private String receipt;//Image of an invoice from an external system (attached to the transaction)
    private String signature;//Image of the end customer's signature (attached to the transaction) for the tablet app

    private TransactionBalance sourceBalance;
    private TransactionBalance destinationBalance;

    private List<PurchaseOrderLine> purchaseOrderLines;

    private PhoneSimCard playedSim;
    private String partnerId;

    private LocalPaymentMethod localPaymentMethod;
    private String version;
    private CurrencyGroup currencyGroup;
    private String method;
    private String callbackUrl;

    //private List<CryptoSalesUsed> cryptoSalesUsedList = new ArrayList<>()

    private ZoneForSalesDTO zoneSource;
    private ZoneForSalesDTO zoneDestination;

    /**
     * Lorsqu'on fait un paiement qui génère deux trx (ex. payer par CHECKOUT) : une recharge et une transaction
     */
    private String topupTrxNo;

    /**
     * Le numéro de transaction de la prochaine transaction à exécuter lorsqu'on est
     * en présence d'une opération qui génère deux (02) transaction
     */
    private String nextTrxNoToExecute;

    /**
     * La commission de l'ambassadeur sur le volume généré/gagné après la transaction en succès
     */
    private Map<String, BigDecimal> ambassadorCommissionOnVolumeEarnedMap;

    /**
     * Provider routing parameters
     */
    private Map<String, String> routingParams = new HashMap<>();

    /**
     * Save input request and response from provider
     */
    private Map<String, Object> data = new HashMap<>();

    public void put(String key, Object o) {
        this.data.put(key, o);
    }

    public BigDecimal getFees() {
        if(this.feesCommissions == null) return null;
        return this.feesCommissions.getFees();
    }

    public BigDecimal getCommissions() {
        if(this.feesCommissions == null) return null;
        return this.feesCommissions.getCommissions();
    }

    @Override
    public int compareTo(Transaction o) {
        return this.updatedAt.compareTo(o.getUpdatedAt());
    }

    /**
     *
     * Fonction utilisée pour initialiser le currencyGroup de la requête ou alors du fichier de configuration
     * Aussi, elle permet d'initialiser l'Url du callback des partenaires d'affaire qu'@fric Remit utilisera
     * pour les notifier une fois le statut final connu.
     *
     * @param baseRequestDTO La requête
     * @param currencyGroup Le currencyGroup du fichier de configuration
     */
    public void setCurrencyGroup(BaseRequestDTO baseRequestDTO, CurrencyGroup currencyGroup) {
        this.currencyGroup = (baseRequestDTO.getCurrencyGroup() == null) ? currencyGroup : baseRequestDTO.getCurrencyGroup();
        this.callbackUrl = baseRequestDTO.getCallbackUrl();
    }

    public BjftState getState() {
        return this.transactionState != null ? this.transactionState.getState() : null;
    }

    public String getSourceAccountCountry() {
        return this.sourceAccountCountry != null ? this.sourceAccountCountry : this.sourceCountry;
    }

    public String getDestinationAccountCountry() {
        return this.destinationAccountCountry != null ? this.destinationAccountCountry : this.destinationCountry;
    }

    public void putAmbassadorComOnVolumeEarned(Contract contract, BigDecimal commissionEarned) {
        if(this.ambassadorCommissionOnVolumeEarnedMap == null) this.ambassadorCommissionOnVolumeEarnedMap = new HashMap<>();
        this.ambassadorCommissionOnVolumeEarnedMap.put(contract.getId(), commissionEarned);
    }

}