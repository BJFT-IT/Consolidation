package com.consol.org.data.document.sub;


import com.consol.org.data.define.CurrencyGroup;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
/*
 * Objet utilisé pour l'API des taux de change
 * S: Source Country Code (Iso 3)
 * D: Destination Country Code (Iso 3)
 * D: Default Country of the Default Currency (Iso 3)
 */
public class SDDCountryDTO {

    private String sourceCountry;
    private String destinationCountry;
    private String defaultCountry;
    private CurrencyGroup currencyGroup;//Currency group from client/partner request

    private String mainCurrency;
    private String mainCountry;

    public SDDCountryDTO(String sourceCountry, String destinationCountry, String defaultCountry, CurrencyGroup currencyGroup) {
        this.sourceCountry = sourceCountry;
        this.destinationCountry = destinationCountry;
        this.defaultCountry = defaultCountry;
        this.currencyGroup = currencyGroup;
    }

    public SDDCountryDTO src(String sourceCountry) {
        this.sourceCountry = sourceCountry;
        return this;
    }

    public SDDCountryDTO dest(String destinationCountry) {
        this.destinationCountry = destinationCountry;
        return this;
    }

    public SDDCountryDTO def(String defaultCountry) {
        this.defaultCountry = defaultCountry;
        return this;
    }

    public boolean isSame() {
        if(this.sourceCountry == null || this.destinationCountry == null || this.defaultCountry == null) return false;
        return this.sourceCountry.equals(this.destinationCountry) && this.destinationCountry.equals(this.defaultCountry);
    }

    public boolean mainOk() {
        return this.mainCurrency != null && this.mainCountry != null;
    }

}
