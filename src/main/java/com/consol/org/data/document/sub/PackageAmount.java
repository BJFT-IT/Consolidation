package com.consol.org.data.document.sub;


import com.consol.org.data.define.BjftMonth;
import com.consol.org.exception.BadIntervalException;
import com.consol.org.exception.BadPackageAmountConfigurationException;
import com.consol.org.exception.IntervalConflictException;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Slf4j
public class PackageAmount implements Comparable<PackageAmount> {

    private BjftMonth from;
    private BjftMonth to;
    private BigDecimal amount;
    private BigDecimal commissions;

    private void check() throws BadIntervalException {
        if (this.from == null || this.to == null
                || this.amount == null || this.amount.compareTo(BigDecimal.ZERO) < 0
                || (this.commissions != null && this.commissions.compareTo(BigDecimal.ZERO) < 0)
                || this.from.compareTo(this.to) > 0)
            throw new BadIntervalException("The period relative to the amount is bad, {from} must be smaller or equal to {to} with a positive non-null amount. " + this);
    }

    @Override
    public int compareTo(PackageAmount packageAmount) throws IntervalConflictException {
        if ((this.from.compareTo(packageAmount.getFrom()) <= 0 && this.to.compareTo(packageAmount.getFrom()) >= 0)
                || (this.from.compareTo(packageAmount.getTo()) <= 0 && this.to.compareTo(packageAmount.getTo()) >= 0)) {
            throw new IntervalConflictException("Conflict between " + this + " and " + packageAmount);
        }

        if (this.from.compareTo(packageAmount.getTo()) > 0) {
            return 1;
        } else if (this.to.compareTo(packageAmount.getFrom()) < 0) {
            return -1;
        } else {
            return 0;
        }
    }

    /**
     * This method is used to validate the configuration of package amounts by period
     *
     * @param packageAmounts The list of configurations
     * @throws BadIntervalException                   Exception thrown if period intervals are incorrect
     * @throws IntervalConflictException              Exception thrown if there is interval conflict
     * @throws BadPackageAmountConfigurationException Exception thrown if the configuration in are set does not cover the twelve (12) months
     */
    public static void valid(List<PackageAmount> packageAmounts)
            throws BadIntervalException, IntervalConflictException, BadPackageAmountConfigurationException {
        packageAmounts.forEach(PackageAmount::check);

        Collections.sort(packageAmounts);

        Set<BjftMonth> bjftMonths = new HashSet<>();

        packageAmounts.forEach(packageAmount -> {
            bjftMonths.add(packageAmount.from);
            bjftMonths.add(packageAmount.to);
        });

        bjftMonths.forEach(bjftMonth -> log.info("{}", bjftMonth));

        if (bjftMonths.contains(BjftMonth.JANUARY) && bjftMonths.contains(BjftMonth.DECEMBER)) {
            log.info("Configuration PackageAmount Done Successfully !");
            return;
        }

        throw new BadPackageAmountConfigurationException("The configuration does not take into account the twelve (12) months.");
    }

}
