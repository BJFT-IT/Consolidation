package com.consol.org.data.document.sub;

import com.checkout.risk.Device;
import com.consol.org.data.define.BjftCanal;
import com.consol.org.data.define.CurrencyGroup;
import com.consol.org.data.define.LocalPaymentMethod;
import com.fasterxml.jackson.annotation.JsonAlias;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "The object used in all operations")
public class BaseRequestDTO {

    @Schema(description = "Indicates which customer account will be used to complete the transaction", example = "CAN", required = true)
    protected String sourceCountryCode;

    @Schema(description = "Indicates which customer account will be used to complete the transaction", example = "CAD", required = true)
    protected String sourceCurrencyCode;

    @Schema(description = "The code for the operation you want to perform", example = "OPERATION_CODE", required = true)
    protected String operationCode;

    @Schema(description = "The code of the country where the operation is expected", example = "CMR", required = true)
    protected String destinationCountryCode;

    @Schema(description = "The code of the currency where the operation is expected", example = "XAF", required = true)
    @JsonAlias({"currency"})
    protected String destinationCurrencyCode;

    @Schema(description = "The mpin of the initiator of the operation", example = "12345")
    protected String mpin;

    @Schema(description = "The device on which the operation is issued", required = true)
    protected Device device;

    @Schema(description = "The channel through which the operation is issued", example = "WEB", required = true)
    protected BjftCanal canal;

    @Schema(description = "Does the initiator of the operation want to register its recipient as a beneficiary (or contact)", example = "true")
    protected boolean beneficiary;//if we have to register the receiver as beneficiary

    @Schema(description = "The identifier of the partner who makes the operation (if several people use for example the same account to transact", example = "MOYO-0293")
    protected String partnerId;

    protected String initiator;//The one who is acting (present when it is not the customer himself who initiates the transaction)

    @Schema(description = "The salt, usually the timestamp of your system", example = "1259332200", required = true)
    protected Long salt;

    @Schema(description = "The signature of the data sent for the operation", example = "0f52ea3b44c5e2880f76b8e2b4f4d3d554eb3912", required = true)
    protected String signature;

    @Schema(description = "Encrypting the data sent for the operation", example = "dd7e0a4a3f272de0567fd285d13c4445aae8df8d8f197ce2a6446e4996b691e000a1216b0b19352349fe50efef0dc12e7a6d8d05f2b0ea19481f9d889f9a9624", required = true)
    protected String hash;

    @Schema(hidden = true)
    protected boolean special;

    //For the local @fric remit app
    protected OmwpMerchantPaymentResponse omwpMerchantPaymentResponse;//The answer of the orange money payment

    protected String localClientName;//The name of the local client
    protected String localClientPhone;//The phone number of the local customer

    protected String localOmAccount;//The mobile money account to be debited
    protected String localPaymentCode;//The payment code (OTP) for the validation of the transaction

    protected LocalPaymentMethod localPaymentMethod;//The payment method chosen by the local customer

    protected String version;//The current version of the mobile/web
    protected CurrencyGroup currencyGroup;
    protected String callbackUrl;//The URL used by @fric Remit to notify business partners like FlashTransfer of the final status of a transaction

    //Plaid
    protected String bjftAccountId;//L'identifiant (dans notre système) d'un compte bancaire lié via Plaid
    protected String plaidAccountId;//L'identifiant (dans le système de plaid) d'un compte bancaire lié via Plaid

    //Checkout
    protected String bjftCardId;//L'identifiant (dans notre système) d'une carte (de débit) liée via Checkout

    protected String nextTrxNoToExecute;//Le numéro de transaction de la prochaine transaction à exécuter lorsqu'on n'est en présence d'une opération qui génère deux (02) transaction

    public UserForTrxDTO sender(Country country) {
        if(this.localClientName == null || this.localClientPhone == null) return null;

        UserForTrxDTO localClient = new UserForTrxDTO();
        localClient.setName(this.localClientName);
        localClient.setPhone(this.localClientPhone);
        Location location = new Location();
        location.setCountry(country.getIso3code());
        localClient.setLocation(location);
        localClient.setLang("fr");

        return localClient;
    }

    public void resetLocal() {
        this.localClientName = null;
        this.localClientPhone = null;
        this.localOmAccount = null;
        this.localPaymentCode = null;
        this.localPaymentMethod = null;
    }

}
