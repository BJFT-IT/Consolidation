package com.consol.org.data.define;


import com.consol.org.data.document.sub.Endpoint;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BjftEndpoints {

    public static String cashinPath = "/commands/cashin";
    public static String cashoutPath = "/commands/cashout";
    public static String sendMoneyPath = "/commands/sendMoney";
    public static String receiveMoneyPath = "/commands/receiveMoney";
    public static String bankDepositPath = "/commands/bankDeposit";
    public static String transferStatusPath = "/commands/transfer/status";
    public static String searchMandatePath = "/query/searchMandate";
    public static String userDetailsPath = "/query/userDetails";
    public static String checkStatusPath = "/query/checkStatus";
    public static String airtimePath = "/commands/airtime";
    public static String cancelAirtimePath = "/commands/cancelAirtime";
    public static String payBillPath = "/commands/payBill";
    public static String cancelPayBillPath = "/commands/cancelPayBill";
    public static String billDetailsPath = "/query/billDetails";
    public static String topupPath = "/commands/topup";
    public static String subscribingPath = "/commands/subscribing";
    public static String cancelSubscribingPath = "/commands/cancelSubscribing";
    public static String p2pPath = "/commands/p2p";
    public static String sensSmsPath = "/commands/sendSms";
    public static String eTransferPath = "/commands/eTransfer";
    public static String eTransferInfoPath = "/query/eTransferInfo";
    public static String payReferrerPath = "/commands/payReferrer";
    public static String adjustBalancePath = "/commands/adjustBalance";
    public static String partnerAdjustBalancePath = "/commands/partner/adjustBalance";
    public static String transferCommissionsPath = "/commands/transferCommissions";
    public static String askFundsPath = "/commands/askFunds";
    public static String approveAskingFundsPath = "/commands/approveAskingFunds";
    public static String mcSubscribingPath = "/commands/mcSubscribing";
    public static String mcAccountDetailsPath = "/query/mcAccountDetails";
    public static String mcReactivationPath = "/query/mcReactivation";
    public static String orderCardPath = "/commands/orderCard";
    public static String rechargeCardPath = "/commands/rechargeCard";
    public static String cancelCashinPath = "/commands/cancelCashin";
    public static String cancelBankDepositPath = "/commands/cancelBankDeposit";
    public static String cancelSendMoneyPath = "/commands/cancelSendMoney";
    public static String rechargeByCashPath = "/commands/rechargeByCash";
    public static String supplyAgencyPath = "/commands/supplyAgency";
    public static String cancelTopupPath = "/commands/cancelTopup";
    public static String payTaxPath = "/commands/payTax";
    public static String getBalancePath = "/query/getBalance";
    public static String rechargeByMerchantPaymentPath = "/commands/rechargeByMerchantPayment";
    public static String initCashoutPath = "/commands/initCashout";
    public static String validateCashoutPath = "/commands/validateCashout";
    public static String searchWithdrawalsPath = "/query/withdrawals";
    public static String initTopupPath = "/commands/initTopup";
    public static String transferFleetPath = "/commands/transferFleet";
    public static String cancelTransferFleetPath = "/commands/cancelTransferFleet";
    public static String payCommissionPath = "/commands/payCommission";

    private final List<Endpoint> endpointList = new ArrayList<>();

    private BjftEndpoints() {
        this.setup(
                new Endpoint(null, cashinPath, "Endpoint to make a cashin into a wallet account"),
                new Endpoint(null, cashoutPath, "Endpoint to make a cashout from a wallet account"),
                new Endpoint(null, sendMoneyPath, "Endpoint to send a money to a beneficiary"),
                new Endpoint(null, receiveMoneyPath, "Endpoint to receive a money sent by a client"),
                new Endpoint(null, bankDepositPath, "Endpoint to make a bank deposit into bank account"),
                new Endpoint(null, transferStatusPath, "Endpoint to check the transfer's status towards a bank account"),
                new Endpoint(null, searchMandatePath, "Endpoint to look for a mandate sent by a client"),
                new Endpoint(null, userDetailsPath, "Endpoint to get details of a mobile money account"),
                new Endpoint(null, checkStatusPath, "Endpoint to get the status of a mobile money operation"),
                new Endpoint(null, airtimePath, "Endpoint to buy airtime"),
                new Endpoint(null, cancelAirtimePath, "Endpoint to cancel a airtime purchase"),
                new Endpoint(null, payBillPath, "Endpoint to pay a bill"),
                new Endpoint(null, cancelPayBillPath, "Endpoint to cancel the payment of a bill"),
                new Endpoint(null, billDetailsPath, "Endpoint to get information about a bill"),
                new Endpoint(null, topupPath, "Endpoint to top-up an account"),
                new Endpoint(null, subscribingPath, "Endpoint to subscribe to a package"),
                new Endpoint(null, cancelSubscribingPath, "Endpoint to cancel a subscription"),
                new Endpoint(null, p2pPath, "Endpoint to transfer money from an account to account"),
                new Endpoint(null, sensSmsPath, "Endpoint to send a sms to someone"),
                new Endpoint(null, eTransferPath, "Endpoint to deposit money into a bank account using interac"),
                new Endpoint(null, eTransferInfoPath, "Endpoint to get information on the process to recharge a client account"),
                new Endpoint(null, payReferrerPath, "Endpoint to pay the commission of a person who referenced another"),
                new Endpoint(null, adjustBalancePath, "Endpoint to adjust a principal or commission balance of a client"),
                new Endpoint(null, partnerAdjustBalancePath, "Endpoint to adjust a principal or commission balance of a agent belong to a partner network"),
                new Endpoint(null, transferCommissionsPath, "Endpoint to transfer the client's commissions to principal balance"),
                new Endpoint(null, askFundsPath, "Endpoint to ask funds to another client"),
                new Endpoint(null, approveAskingFundsPath, "Endpoint to approve asking funds come from another client"),
                new Endpoint(null, mcSubscribingPath, "Endpoint to re-subscribe to canal+ bouquet"),
                new Endpoint(null, mcAccountDetailsPath, "Endpoint to get canal+ account details"),
                new Endpoint(null, mcReactivationPath, "Endpoint to reactivate a canal+ bouquet"),
                new Endpoint(null, orderCardPath, "Endpoint to order an UBA card"),
                new Endpoint(null, rechargeCardPath, "Endpoint to recharge an UBA card"),
                new Endpoint(null, cancelCashinPath, "Endpoint to cancel a cashin transaction"),
                new Endpoint(null, cancelBankDepositPath, "Endpoint to cancel bank deposit"),
                new Endpoint(null, cancelSendMoneyPath, "Endpoint to cancel a send a money"),
                new Endpoint(null, rechargeByCashPath, "Endpoint to refill a client's account when he paid in cash"),
                new Endpoint(null, supplyAgencyPath, "Endpoint to supply an agency"),
                new Endpoint(null, cancelTopupPath, "Endpoint to cancel an topup"),
                new Endpoint(null, payTaxPath, "Endpoint to pay tax"),
                new Endpoint(null, getBalancePath, "Endpoint to get real balance and commission at the level of provider"),
                new Endpoint(null, rechargeByMerchantPaymentPath, "Endpoint to refill an agent's account from his mobile money account"),
                new Endpoint(null, initCashoutPath, "Endpoint to init a cashout from a mobile money account"),
                new Endpoint(null, validateCashoutPath, "Endpoint to validate a cashout from a mobile money account"),
                new Endpoint(null, searchWithdrawalsPath, "Endpoint to search the withdrawals in pending"),
                new Endpoint(null, initTopupPath, "Endpoint to init topup of a client account @fric Remit"),
                new Endpoint(null, transferFleetPath, "Endpoint to make a fleet transfer into a merchant account"),
                new Endpoint(null, cancelTransferFleetPath, "Endpoint to cancel a fleet transaction"),
                new Endpoint(null, payCommissionPath, "Endpoint to pay customer and ambassador commissions induced by promo codes")
        );
    }

    private void setup(Endpoint... endpoints) {
        this.endpointList.addAll(Arrays.asList(endpoints));
    }

    public static List<Endpoint> get() {
        BjftEndpoints bjftEndpoints = new BjftEndpoints();
        return bjftEndpoints.endpointList;
    }

}
