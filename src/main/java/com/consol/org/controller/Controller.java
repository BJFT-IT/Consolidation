package com.consol.org.controller;

import com.consol.org.data.document.Transaction;
import com.consol.org.data.dto.InjectAmountRequest;
import com.consol.org.service.Imanage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/consolidation/api")
public class Controller {
    private final Imanage imanage;
    public Controller(Imanage imanage){
        this.imanage = imanage;
    }

    @GetMapping("/transaction/{transactionNo}") //139437839750972325
    public List<Transaction> getTransaction(@PathVariable String transactionNo){
        return this.imanage.getTransactions(transactionNo);
    }

    @PostMapping("/transaction/{transactionNo}")
    public void regularize(@PathVariable String transactionNo){
        this.imanage.regularize(transactionNo);
    }

    @PostMapping("/transaction-inject")
    public void injectAmount(@RequestBody InjectAmountRequest request){
        this.imanage.injectAmount(request);
    }
}
