package com.consol.org.service;

import com.consol.org.data.define.BjftAccountDirection;
import com.consol.org.data.define.BjftAccountType;
import com.consol.org.data.document.*;
import com.consol.org.data.document.sub.MakeReservationRequestDTO;
import com.consol.org.data.document.sub.SampleAccountWrapperDTO;
import com.consol.org.data.document.sub.TransactionBalance;
import com.consol.org.data.document.sub.TransactionFilters;
import com.consol.org.data.dto.InjectAmountRequest;
import com.consol.org.data.repository.*;
import com.consol.org.utility.BjftUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

@Service @Slf4j
public class ManageService implements Imanage{
    private final AccountingJournalRepository accountingJournalRepository;
    private final SubscriptionHistoryRepository subscriptionHistoryRepository;
    private final MakeReservationRepository makeReservationRepository;
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final WalletAccountRepository walletAccountRepository;
    public ManageService(SubscriptionHistoryRepository subscriptionHistoryRepository, WalletAccountRepository walletAccountRepository, AccountingJournalRepository accountingJournalRepository, MakeReservationRepository makeReservationRepository, TransactionRepository transactionRepository, UserRepository userRepository){
        this.walletAccountRepository = walletAccountRepository;
        this.userRepository = userRepository;
        this.accountingJournalRepository = accountingJournalRepository;
        this.makeReservationRepository = makeReservationRepository;
        this.transactionRepository = transactionRepository;
        this.subscriptionHistoryRepository = subscriptionHistoryRepository;
    }

    @PostConstruct
    private void init(){
        log.info("------------------------START--------------------------\n\n");
        InjectAmountRequest request = new InjectAmountRequest();
        //request.setTransactionNoBefore("139735788513719360"); //prod
        request.setTransactionNoBefore("139385176961376458"); //test
        request.setModelTrxWidthdrawal("138890124045173461");
        request.setPrincipalAjustment(false);
        request.setAmount(new BigDecimal(500000));
        this.injectAmount(request);
        log.info("------------------------END--------------------------\n\n");
    }

    @Override
    public void regularize(String transactionNoFrom) {
        List<Transaction> transactionList = this.getTransactions(transactionNoFrom);
        int nbreTrx = 0;
        for (Transaction tr : transactionList){
            log.info("\n\n-----------------------------------------------------------------\n");
            log.info("**Transaction: {} {}",nbreTrx++,tr);
            List<AccountingJournal> accountingJournalList = this.deleteFromAccounting(tr.getTransactionNo());
            MakeReservation makeReservation = this.deleteFromReservation(tr.getTransactionNo());
            log.info("**Makereservation: {}",makeReservation);
            this.deleteFromTransaction(tr.getTransactionNo());
            this.deleteSomeInfoFromUser(makeReservation);
            this.updateBanlanceFromWalletAccount(accountingJournalList);
            this.updateSubscriptionHistory(makeReservation);
            log.info("\n-----------------------------------------------------------------\n");
        }
    }

    @Override
    public void injectAmount(InjectAmountRequest request) {
        log.info("\n\n\n");
        try {
            Transaction fromTrxToUse = this.transactionRepository.findByTransactionNo(request.getTransactionNoBefore());
            String id = request.isPrincipalAjustment() ? request.getModelTrxAjustment() : request.getModelTrxWidthdrawal();
            Transaction trxModel = this.transactionRepository.findByTransactionNo(id);

            Transaction nextTrx = this.transactionRepository.getNextTransaction(fromTrxToUse.getUser().getPhone(),fromTrxToUse.getCreatedAt());

            log.info("\nRequest {}", request);
            log.info("\nTrx Id Model {}", id);

            long second = BjftUtils.secondToAdd(fromTrxToUse.getCreatedAt(), nextTrx.getCreatedAt());
            LocalDateTime trxDateToUse = (fromTrxToUse.getCreatedAt()).plusSeconds(second);
            String newTrxNumber = BjftUtils.id();

            log.info("\nNew Trx Number {}", newTrxNumber);
            log.info("\nNext Trx Date {}", nextTrx.getCreatedAt());
            log.info("\nSecond To Add {}", second);
            log.info("\nOLD DATE: {}", fromTrxToUse.getCreatedAt());
            log.info("\nNEW DATE: {}", trxDateToUse);

            BigDecimal amountDefaultCurrency = fromTrxToUse.getRateAdjustment().getRateFromSourceToDefaultCurrency().multiply(request.getAmount());
            SampleAccountWrapperDTO accountWrapperDTO = this.getsourceAccountWrappert(fromTrxToUse.getUser().getPhone());

            log.info("\nTrx Id Model-type {}", trxModel.getOperation().getCode());
            log.info("\namountDefaultCurrency: {}", amountDefaultCurrency);
            log.info("\naccountWrapperDTO: {}", accountWrapperDTO);

            WalletAccount walletAccountPrincipal = walletAccountRepository.findByAccountNumber(accountWrapperDTO.getPrincipalAccount());
            log.info("\nwalletAccountPrincipal before: {}", walletAccountPrincipal);
            walletAccountPrincipal.setBalance(walletAccountPrincipal.getBalance().add(request.getAmount()));
            walletAccountPrincipal.setAvailableBalance(walletAccountPrincipal.getAvailableBalance().add(request.getAmount()));
            log.info("\nwalletAccountPrincipal after: {}", walletAccountPrincipal);

            MakeReservation makeReservation = makeReservationRepository.findByTransactionNo(id);
            makeReservation.setCreatedAt(trxDateToUse);
            makeReservation.setUpdatedAt(trxDateToUse);
            makeReservation.setAmount(request.getAmount());
            makeReservation.setId(null);
            makeReservation.setTransactionNo(newTrxNumber);
            makeReservation.setTarget(fromTrxToUse.getUser().getPhone());
            makeReservation.getMakeReservationRequest().getRateAdjustment().setAmountInDestinationCurrency(request.getAmount());
            makeReservation.getMakeReservationRequest().getRateAdjustment().setAmountInSourceCurrency(request.getAmount());
            makeReservation.getMakeReservationRequest().getRateAdjustment().setAmountInDefaultCurrency(amountDefaultCurrency);
            MakeReservationRequestDTO makeReservationRequestDTO = makeReservation.getMakeReservationRequest();
            makeReservationRequestDTO.setTarget(fromTrxToUse.getUser().getPhone());
            makeReservationRequestDTO.setTransactionNo(newTrxNumber);
            makeReservationRequestDTO.setSourceAccountWrapper(accountWrapperDTO);
            makeReservation.setMakeReservationRequest(makeReservationRequestDTO);
            log.info("\nmakeReservation: {}", makeReservation);

            Transaction transaction = trxModel;
            transaction.setUser(fromTrxToUse.getUser());
            transaction.setUsername(fromTrxToUse.getUsername());
            transaction.setTransactionNo(newTrxNumber);
            transaction.setId(null);
            transaction.setDestination(fromTrxToUse.getUser().getPhone());
            transaction.setBeneficiaryName(fromTrxToUse.getBeneficiaryName());
            transaction.setBeneficiaryNameProvided(fromTrxToUse.getBeneficiaryNameProvided());
            transaction.setSourceAmount(request.getAmount());
            transaction.setDestinationAmount(request.getAmount());
            transaction.setAmountInDefaultCurrency(amountDefaultCurrency);
            transaction.getRateAdjustment().setAmountInDefaultCurrency(amountDefaultCurrency);
            transaction.getRateAdjustment().setAmountInSourceCurrency(request.getAmount());
            transaction.getRateAdjustment().setAmountInDestinationCurrency(request.getAmount());
            transaction.getRateAdjustment().setDateToComputeMonthsRemains(trxDateToUse.toString());
            transaction.setCreatedAt(trxDateToUse);
            transaction.setUpdatedAt(trxDateToUse);
            transaction.setData(new HashMap<>());
            log.info("\ntransaction: {}", transaction);

            TransactionBalance transactionBalance = new TransactionBalance();

            List<AccountingJournal> accountingJournalList = accountingJournalRepository.findByTransactionNo(id);
            log.info("\nAccountingJournal-nbre: {}", accountingJournalList.size());
            List<AccountingJournal> otherListData = new ArrayList<>();
            for (AccountingJournal ac : accountingJournalList) {
                if (ac.getXuser() != null) {
                    if (ac.getAccountingScheme().getAccountType().equals(BjftAccountType.PRINCIPAL))
                        ac.setWalletAccount(walletAccountRepository.findByAccountNumber(accountWrapperDTO.getPrincipalAccount()));
                    else if (ac.getAccountingScheme().getAccountType().equals(BjftAccountType.COMMISSION))
                        ac.setWalletAccount(walletAccountRepository.findByAccountNumber(accountWrapperDTO.getCommissionAccount()));
                    else if (ac.getAccountingScheme().getAccountType().equals(BjftAccountType.CASH))
                        ac.setWalletAccount(walletAccountRepository.findByAccountNumber(accountWrapperDTO.getCashAccount()));
                }
                AccountingJournal acNext = accountingJournalRepository.findFromNextTrx(ac.getWalletAccount(), trxDateToUse);
                log.info("\nAC-ACT: {} - {}", ac.getCreatedAt(), ac);
                log.info("\nAC-NEXT: {} - {}", acNext.getCreatedAt(), acNext);
                ac.setCreatedAt(trxDateToUse);
                ac.setId(null);
                ac.setUpdatedAt(trxDateToUse);
                ac.setAmount(request.getAmount());
                ac.setTransactionNo(newTrxNumber);
                ac.getAccountingScheme().setEval(request.getAmount());
                ac.setBalanceBefore(acNext.getBalanceBefore());
                ac.setBalance(ac.getBalanceBefore());
                if (ac.getDirection().equals(BjftAccountDirection.DEBIT))
                    ac.setBalanceAfter(ac.getBalanceBefore().subtract(request.getAmount()));
                else
                    ac.setBalanceAfter(ac.getBalanceBefore().add(request.getAmount()));
                if (ac.getXuser() != null) {
                    ac.setXuser(fromTrxToUse.getUser().getId());
                    log.info("\nAccountingJournal-before: {}", ac);
                    otherListData.addAll(this.regularizeBalance(ac));
                    log.info("\nAccountingJournal-after: {}", ac);
                    if(ac.getWalletAccount().getType().equals(BjftAccountType.PRINCIPAL)){
                        transactionBalance.setPrincipalBalanceBefore(ac.getBalanceBefore());
                        transactionBalance.setPrincipalBalanceAfter(ac.getBalanceAfter());
                    }
                }
            }
            log.info("\nOtherListData-nbre: {}", otherListData.size());
            accountingJournalList.addAll(otherListData);
            transaction.setSourceBalance(transactionBalance);
            log.info("\nAccountingJournal-Final-nbre: {}", accountingJournalList.size());

            walletAccountRepository.save(walletAccountPrincipal);
            makeReservationRepository.save(makeReservation);
            transactionRepository.save(transaction);
            accountingJournalRepository.saveAll(accountingJournalList);
        }catch (Exception ex){
            log.error("Exception: ",ex);
        }
        log.info("\n\n\n");
    }

    private List<AccountingJournal> regularizeBalance(AccountingJournal ac){
        List<AccountingJournal> accountingJournalList = accountingJournalRepository.findAllFromParticularDate(ac.getWalletAccount(),ac.getCreatedAt());
        log.info("SIZE-DATA {} - {} - {}", accountingJournalList.size(), ac.getCreatedAt(), ac.getWalletAccount().getId());
        log.info("AC {}", ac);
        BigDecimal newBalanceAfter = ac.getBalanceAfter();
        for (AccountingJournal temp:accountingJournalList){
            temp.setBalanceBefore(newBalanceAfter);
            temp.setBalance(newBalanceAfter);
            if(temp.getDirection().equals(BjftAccountDirection.DEBIT))
                temp.setBalanceAfter(newBalanceAfter.subtract(temp.getAmount()));
            else
                temp.setBalanceAfter(newBalanceAfter.add(temp.getAmount()));
            if(temp.getXuser() != null) log.info("TEMP {} - {}", temp.getCreatedAt(), temp);
            newBalanceAfter = temp.getBalanceAfter();
        }
        return accountingJournalList;
    }

    private SampleAccountWrapperDTO getsourceAccountWrappert(String phone) {
        User user = userRepository.findByEmailOrPhone("12345@123",phone);
        SampleAccountWrapperDTO accountWrapper = new SampleAccountWrapperDTO();
        accountWrapper.setCashAccount(user.getAccountWrapper().getCashAccount().getAccountNumber());
        accountWrapper.setPrincipalAccount(user.getAccountWrapper().getPrincipalAccount().getAccountNumber());
        accountWrapper.setCommissionAccount(user.getAccountWrapper().getCommissionAccount().getAccountNumber());
        return accountWrapper;

    }

    @Override
    public List<AccountingJournal> deleteFromAccounting(String transactionNo) {
        try {
            List<AccountingJournal> accountingJournalList = this.accountingJournalRepository.findByTransactionNo(transactionNo);
            this.accountingJournalRepository.deleteByTransactionNo(transactionNo);
            log.info("--deleteFromAccounting: {} - {} - {}",transactionNo, accountingJournalList.size(), accountingJournalList);
            return accountingJournalList;
        }catch (Exception ex){
            log.error("Exception -- deleteFromAccounting", ex);
            return new ArrayList<>();
        }
    }

    @Override
    public MakeReservation deleteFromReservation(String transactionNo) {
        try {
            MakeReservation makeReservation = this.makeReservationRepository.findByTransactionNo(transactionNo);
            this.makeReservationRepository.deleteByTransactionNo(transactionNo);
            log.info("--deleteFromReservation : {} - {}", transactionNo, makeReservation);
            return makeReservation;
        }catch (Exception ex){
            log.error("Exception deleteFromReservation",ex);
            return new MakeReservation();
        }
    }

    @Override
    public boolean deleteFromTransaction(String transactionNo) {
        this.transactionRepository.deleteByTransactionNo(transactionNo);
        return true;
    }

    @Override
    public boolean deleteSomeInfoFromUser(MakeReservation makeReservation) {
        try {
            User user = this.userRepository.findByEmailOrPhone("no_email_to_check", makeReservation.getUser());
            user.setFluxInMap(new TreeMap<>());
            user.setFluxOutMap(new TreeMap<>());
            user.setSubscriptionConsumptionMap(new TreeMap<>());
            log.info("--deleteSomeInfoFromUser: {}, {}", makeReservation, user);
            this.userRepository.save(user);
            return true;
        }catch (Exception ex){
            log.error("Exception deleteSomeInfoFromUser",ex);
            return false;
        }
    }

    @Override
    public boolean updateBanlanceFromWalletAccount(List<AccountingJournal> accountingJournalList) {
        int nbreInfo = 0;
        log.info("\n*-*-*-*-*-*-*-*-*-*-*-*-*-*\n");
        for (AccountingJournal acj : accountingJournalList){
            log.info("**AccountingJournal: {} - {}",nbreInfo++,acj);
            WalletAccount walletAccount = this.walletAccountRepository.findByAccountNumber(acj.getWalletAccount().getAccountNumber());
            log.info("**walletAccount before: {}",walletAccount);
            walletAccount.setBalance(acj.getBalanceBefore());
            walletAccount.setAvailableBalance(acj.getBalanceBefore());
            walletAccount.setUpdatedAt(acj.getUpdatedAt());
            log.info("**walletAccount after: {}",walletAccount);
            this.walletAccountRepository.save(walletAccount);
        }
        log.info("\n*-*-*-*-*-*-*-*-*-*-*-*-*-*\n");
        return false;
    }

    @Override
    public boolean updateSubscriptionHistory(MakeReservation makeReservation) {
        User user = this.userRepository.findByEmailOrPhone("no_email_to_check",makeReservation.getUser());
        SubscriptionHistory subscriptionHistory = this.subscriptionHistoryRepository.getLatestActiveSubscription(user);
        //continu
        return false;
    }

    @Override
    public List<Transaction> getTransactions(String transactionNo) {
        try {
            Transaction transaction = this.transactionRepository.findByTransactionNo(transactionNo);
            log.info("----Transaction: {} - {}", transactionNo, transaction);
            TransactionFilters transactionFilters = new TransactionFilters();
            transactionFilters.setFrom(transaction.getCreatedAt());
            transactionFilters.setUserId(transaction.getUser().getId());
            transactionFilters.setUserPhone(transaction.getUser().getPhone());
            log.info("----Filter: {} - {}", transactionNo, transactionFilters);
            return this.transactionRepository.findAllPers(transactionFilters);
        }catch (Exception ex){
            log.error("exception -- getTransactions", ex);
            return new ArrayList<>();
        }
    }
}
