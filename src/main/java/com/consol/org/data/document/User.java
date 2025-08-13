package com.consol.org.data.document;

import com.checkout.risk.Device;
import com.consol.org.data.define.BjftState;
import com.consol.org.data.document.sub.*;
import com.consol.org.exception.RequiredDataNotSentException;
import com.consol.org.utility.BjftUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@EqualsAndHashCode(callSuper = true)
@Data
@Getter
@Document(collection = "clt_user")
public class User extends DocumentAuditing {

    @Id
    private String id;
    private String name;

    @Indexed(unique = true, name = "user_username_index")
    private String username;

    private String firstName;
    private String lastName;
    private String phone;
    private String currency;
    private String email;
    private String profession;
    private String lang;//-------------------------user's language to add in the form

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;
    private String placeOfBirth;
    private String driverLicenceNo;
    private String driverLicenceState;

    private String referencedByPhone;
    private String referencedByName;
    private String referencedLink;
    private String photo;

    private String useOfAccount;
    private ParamDTO hearAboutUs;
    private boolean accountUsedForThirdParty;
    private String preferredDestinationCurrency;

    @Indexed(unique = true, name = "user_externalId_index")
    private String externalId;//User ID in the external authentication system: for example, KeyCloak

    private TreeMap<String, FluxData> fluxInMap = new TreeMap<>();
    private TreeMap<String, FluxData> fluxOutMap = new TreeMap<>();

    private TreeMap<String, FluxData> subscriptionConsumptionMap = new TreeMap<>();//New

    private Location location;
    //private List<Location> oldLocations = new ArrayList<>()

    private String agency;

    @DBRef
    private Group group;

    @DBRef
    private CountriesGroup countriesGroup;

    private BjftState state;
    private String reasonForNonActivation;

    private List<Device> devices = new ArrayList<>();
    private List<Beneficiary> beneficiaries = new ArrayList<>();

    private List<RoleDTO> roles = new ArrayList<>();//mirror of what's in keycloak (token)

    private boolean totp;//Informs if the user must have the double authentication or not
    private boolean admin;//Informs if the user can access the administration portal
    private boolean firstConnexion;//Informs if this is the user's first connection
    private boolean acceptedTermsAndConditions;//Informs if the user has accepted terms and conditions
    private boolean firstTopup;//Informs if this is the user has already done its first topup
    private boolean beneficiaryUpdated;
    private boolean canExecuteBulkPayment;
    private boolean acceptedTextMsgReception;

    private String securityAnswer;//used for Interac to a top-up client account | can be modified by the user from profile

    private Set<String> bankNames = new HashSet<>();//Les noms des clients dans leurs banques, lesquelles sont utilisé pour les recharges par interac/zelle

    //Trulioo identity verification
    private VerifierResult<TruliooIdvResponseDTO, TruliooDocVResponseDTO> truliooVerifierResult;

    //Plaid identity verification
    private VerifierResult<PlaidIdvResponseDTO, PlaidDocVResponseDTO> plaidVerifierResult;

    //Shufti Pro identity verification
    //???

    private boolean weTrustYou;
    private boolean identityVerified;
    private boolean documentVerified;
    private boolean hasNotYetReceivedFreeAbo;//Il n'a pas encore reçu un abonnement gratuit ?

    /**
     * Informe si l'utilisateur/client est ou pas un ambassadeur/influenceur
     */
    private boolean ambassador;

    /**
     * Code de l'ambassadeur qui a permis qu'il crée son compte dans @fric Remit
     */
    private String ambassadorCode;

    private String activationCode;//use to activate an account after his registration and reset secret code

    /**
     * Compte principal de l'utilisateur/client
     */
    private AccountWrapper accountWrapper;

    /**
     * Sous-comptes (balances) de l'utilisateur/client
     */
    private List<AccountWrapper> accountWrappers = new ArrayList<>();//list of subaccounts

    private LocalDateTime endValidationDate;//Date avant laquelle le compte peut transacter

    private LocalDateTime latestAcceptanceOfTermsAndConditions;
    private LocalDateTime latestIdentityVerification;
    private LocalDateTime latestDocumentVerification;
    private LocalDateTime latestAcceptanceOfTextMsgReception;

    private LocalDateTime dateOfContact;//Date on which the support (Christelle Facheu) contacted the customer to discuss the verification of his identity.
    private String summaryOfTheContact;

    private LocalDateTime latestConnection;//Date de la dernière connexion

    //Attributes for partners' agents
    private SimCard simCard;

    private String xApiKey;//champ utilisé pour les partenaires tel que `Quick Transfer`, afin de se rassurer que c'est bien lui qui fait la requête

    //Plaid
    private List<PlaidAccount> plaidAccounts = new ArrayList<>();

    //Checkout
    private List<CheckoutCard> checkoutCards = new ArrayList<>();

    private String registerIp;
    private String loginIp;

    private boolean adminFirstConnexion;

    /**
     * The list of a user's previous phone numbers.
     */
    private Set<String> oldPhones;

    private int nbCredentialsError = 0;

    public void putFluxIn(BigDecimal amount, String transactionNo) {
        this.fluxInMap.put(LocalDateTime.now().toString(), new FluxData(amount, transactionNo));
    }

    private void putFluxIn(FluxData fluxData) {
        this.fluxInMap.put(LocalDateTime.now().toString(), fluxData);
    }

    public void updateFluxIn(String transactionNo) {
        FluxData fluxData = this.removeFlux(this.fluxInMap, transactionNo);
        if(fluxData != null) this.putFluxIn(fluxData);
    }

    public void putFluxOut(BigDecimal amount, String transactionNo) {
        this.fluxOutMap.put(LocalDateTime.now().toString(), new FluxData(amount, transactionNo));
    }

    private void putFluxOut(FluxData fluxData) {
        this.fluxOutMap.put(LocalDateTime.now().toString(), fluxData);
    }

    public void updateFluxOut(String transactionNo) {
        FluxData fluxData = this.removeFlux(this.fluxOutMap, transactionNo);
        if(fluxData != null) this.putFluxOut(fluxData);
    }

    public void removeFluxIn(String transactionNo) {
        this.removeFlux(this.fluxInMap, transactionNo);
    }

    public void removeFluxOut(String transactionNo) {
        this.removeFlux(this.fluxOutMap, transactionNo);
    }

    private FluxData removeFlux(TreeMap<String, FluxData> fluxMap, String transactionNo) {
        Set<Map.Entry<String, FluxData>> entries = fluxMap.entrySet();
        String keyToRemove = null;

        for (Map.Entry<String, FluxData> entry : entries) {
            if(transactionNo.equals(entry.getValue().getTransactionNo())) {
                keyToRemove = entry.getKey();
                break;
            }
        }

        return (keyToRemove != null) ? fluxMap.remove(keyToRemove) : null;
    }

    public void putSubscriptionFlux(BigDecimal amount, String transactionNo) {
        this.subscriptionConsumptionMap.put(LocalDateTime.now().toString(), new FluxData(amount, transactionNo));
    }

    public void putSubscriptionFlux(LocalDateTime date, BigDecimal amount, String transactionNo) {
        this.subscriptionConsumptionMap.put(date.toString(), new FluxData(amount, transactionNo));
    }

    public void removeSubscriptionFluxOut(String transactionNo) {
        this.removeFlux(this.subscriptionConsumptionMap, transactionNo);
    }

    private BigDecimal getFluxConsumed(TreeMap<String, FluxData> fluxMap, String transactionNo) {
        Set<Map.Entry<String, FluxData>> entries = fluxMap.entrySet();
        BigDecimal desiredConsumption = null;

        for (Map.Entry<String, FluxData> entry : entries) {
            if(transactionNo.equals(entry.getValue().getTransactionNo())) {
                desiredConsumption = entry.getValue().getValue();
                break;
            }
        }

        return desiredConsumption;
    }

    public BigDecimal getFluxInConsumed(String transactionNo) {
        return this.getFluxConsumed(this.fluxInMap, transactionNo);
    }

    public BigDecimal getFluxOutConsumed(String transactionNo) {
        return this.getFluxConsumed(this.fluxOutMap, transactionNo);
    }

    public BigDecimal getFluxSubscriptionConsumed(String transactionNo, BigDecimal defaultConsumption) {
        BigDecimal desiredConsumption = this.getFluxConsumed(this.subscriptionConsumptionMap, transactionNo);
        return desiredConsumption != null ? desiredConsumption : defaultConsumption;
    }

    public String getAuthor() {
        return this.name +  " [" + this.phone + "]";
    }

    public PlaidAccount getPlaidAccessToken(String BJFT_ACCOUNT_ID) {
        PlaidAccount plaidAccount = this.plaidAccounts
                .stream()
                .filter(pa -> pa.getId().equals(BJFT_ACCOUNT_ID))
                .findFirst().orElse(null);

        if(plaidAccount == null)
            throw new RequiredDataNotSentException(BjftUtils.trans("exception.plaid-access-token-not-found"));
        else if(!plaidAccount.getState().equals(BjftState.APPROVED))
            throw new RequiredDataNotSentException(BjftUtils.trans("exception.plaid-access-token-not-approved"));

        return plaidAccount;
    }

    public String getExperienceTransactionId() {
        if(this.truliooVerifierResult != null && this.truliooVerifierResult.getDocV() != null) {
            return this.truliooVerifierResult.getDocV().getExperienceTransactionId();
        }
        else if(this.plaidVerifierResult != null && this.plaidVerifierResult.getDocV() != null) {
            return this.plaidVerifierResult.getDocV().getId();
        }
        else {
            return null;
        }
    }

    public CheckoutCard getCheckoutCardToken(String BJFT_CARD_ID) {
        CheckoutCard checkoutCard = this.checkoutCards
                .stream()
                .filter(cc -> cc.getId().equals(BJFT_CARD_ID))
                .findFirst().orElse(null);

        if(checkoutCard == null)
            throw new RequiredDataNotSentException(BjftUtils.trans("exception.checkout-token-not-found"));
        else if(!checkoutCard.getState().equals(BjftState.APPROVED))
            throw new RequiredDataNotSentException(BjftUtils.trans("exception.checkout-token-not-approved"));

        return checkoutCard;
    }

    public boolean isVerified() {
        return this.identityVerified || this.documentVerified;
    }

    public void activeWeTrustYou() {
        if(this.isVerified() && "US".equalsIgnoreCase(this.location.getCountry())) {
            this.weTrustYou = true;
        }
    }

    public void trim() {
        this.name = this.name != null ? this.name.trim() : null;
        this.firstName = this.firstName != null ? this.firstName.trim() : null;
        this.lastName = this.lastName != null ? this.lastName.trim() : null;
        this.phone = this.phone != null ? this.phone.trim() : null;
        this.email = this.email != null ? this.email.trim() : null;
        this.currency = this.currency != null ? this.currency.trim() : null;
        this.profession = this.profession != null ? this.profession.trim() : null;
        this.lang = this.lang != null ? this.lang.trim() : null;
        this.useOfAccount = this.useOfAccount != null ? this.useOfAccount.trim() : null;
        this.preferredDestinationCurrency = this.preferredDestinationCurrency != null ? this.preferredDestinationCurrency.trim() : null;
        this.placeOfBirth = this.placeOfBirth != null ? this.placeOfBirth.trim() : null;
        this.driverLicenceNo = this.driverLicenceNo != null ? this.driverLicenceNo.trim() : null;
        this.driverLicenceState = this.driverLicenceState != null ? this.driverLicenceState.trim() : null;
        this.location.trim();
        this.agency = this.agency != null ? this.agency.trim() : null;
        this.securityAnswer = this.securityAnswer != null ? this.securityAnswer.trim() : null;
    }

    public boolean hasReferer() {
        return this.referencedByPhone != null && !this.referencedByPhone.trim().isEmpty();
    }

    public boolean isAmerican() {
        return this.location.getCountry().equalsIgnoreCase("US")
                || this.location.getCountry().equalsIgnoreCase("USA");
    }

    public void resetReferer() {
        this.referencedByName = null;
        this.referencedByPhone = null;
    }

    public void incrementCredentialError() {
        this.nbCredentialsError = this.nbCredentialsError + 1;
    }

}

