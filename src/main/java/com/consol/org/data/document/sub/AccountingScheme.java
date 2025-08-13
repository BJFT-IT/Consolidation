package com.consol.org.data.document.sub;

import com.consol.org.data.define.*;
import com.consol.org.exception.BadAccountingSchemeException;
import com.consol.org.exception.OperationNotServeException;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

import javax.script.ScriptEngine;
import javax.script.ScriptException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Getter
@ToString
@Slf4j
@NoArgsConstructor
public class AccountingScheme {

    private BjftAccountTarget accountTarget;
    private BjftAccountType accountType;
    private BjftAccountDirection direction;
    private String operationScheme;
    private List<String> listOfSymbols;

    private @Setter BigDecimal eval;
    private @Setter String currency;

    private AccountingScheme(Builder builder) {
        builder.validate();
        this.accountTarget = builder.accountTarget;
        this.accountType = builder.accountType;
        this.direction = builder.direction;
        this.operationScheme = builder.operationScheme;
        this.listOfSymbols = builder.listOfSymbols;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        @Getter
        public BjftAccountTarget accountTarget;
        private BjftAccountType accountType;
        private BjftAccountDirection direction;
        private String operationScheme;
        public final List<String> listOfSymbols = new ArrayList<>();

        public Builder() {
            this.operationScheme = "";
        }

        public Builder accountTarget(BjftAccountTarget accountTarget) {
            this.accountTarget = accountTarget;
            return this;
        }

        public Builder accountType(BjftAccountType accountType) {
            this.accountType = accountType;
            return this;
        }

        public Builder direction(BjftAccountDirection direction) {
            this.direction = direction;
            return this;
        }

        public Builder operationScheme(String operationScheme) {
            this.operationScheme = operationScheme;
            return this;
        }

        public Builder listOfSymbols(String... listOfSymbols) {
            this.listOfSymbols.addAll(Arrays.asList(listOfSymbols));
            return this;
        }

        public Builder operationScheme(BjftSchemeSymbol schemeSymbol) {
            this.operationScheme += schemeSymbol;
            return this;
        }

        public Builder operationScheme(BjftOperatorSymbol operatorSymbol) {
            switch (operatorSymbol) {
                case PLUS:
                    this.operationScheme += "+";
                    break;
                case MINUS:
                    this.operationScheme += "-";
                    break;
                case TIMES:
                    this.operationScheme += "*";
                    break;
                case DIVIDED:
                    this.operationScheme += "/";
                    break;
                default:
                    break;
            }
            return this;
        }

        public AccountingScheme build() {
            return new AccountingScheme(this);
        }

        protected void validate() throws BadAccountingSchemeException {
            //Not yet implemented
        }

    }

    public void evalWith(Map<BjftSchemeSymbol, BigDecimal> paramMap, String currency, ScriptEngine scriptEngine) {
        try {
            this.currency = currency;
            String script = this.operationScheme;
            for (Map.Entry<BjftSchemeSymbol, BigDecimal> entry : paramMap.entrySet()) {
                script = script.replace(entry.getKey().name(), entry.getValue().toString());
            }
            this.eval = new BigDecimal(scriptEngine.eval(script).toString());
        } catch (ScriptException e) {
            log.error(e.getMessage(), e);
            throw new OperationNotServeException("ServiceAccounting[bookBalance]: Problem with configuration of accounting entries.");
        }
    }

    public void evalUsing(BigDecimal rateToTargetCurrency, String targetCurrency) {
        this.eval = rateToTargetCurrency.multiply(this.eval);
        this.currency = targetCurrency;
    }

}
