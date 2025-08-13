package com.consol.org.data.document.sub;

import com.consol.org.data.define.BankFormModel;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Data
@Document(collection = "clt_country")
public class Country extends DocumentAuditing {

    @Id
    private String id;
    private String name;

    @Indexed(unique = true, name = "country_iso2code_index")
    private String iso2code;

    @Indexed(unique = true, name = "country_iso3code_index")
    private String iso3code;

    private String phoneCode;
    private int phoneLength;
    private int agencyLength;
    private int accountNumberLength;
    private int accountKeyLength;
    private String flag;
    private List<City> cities = new ArrayList<>();
    private List<CountryCurrency> countryCurrencies = new ArrayList<>();
    private String apps;
    private List<String> services = new ArrayList<>();

    /**
     * Liste des numéros blacklistés pour ce pays
     */
    private List<String> blacklistedNumbers = new ArrayList<>();

    /**
     * Indique si le pays doit ou pas être afficher en 1er lors de la création d'un compte
     * dans @fric Remit ou lors de la connexion à @fric Remit
     */
    private boolean defaultSource;

    /**
     * Indique si le pays doit ou pas être afficher en 1er lors des envois d'argent
     */
    private boolean defaultDestination;

    /**
     * Indique que dans ce pays on peut procéder à la recharge automatique d'un compte @fric Remit
     */
    private boolean canAutoRefillAccount;

    /**
     * Indique si le pays doit être visible ou pas au niveau du frontend (app web et mobile)
     */
    private boolean visible;

    /**
     * Indique si le frontend doit ou non vérifier si le numéro de téléphone saisi pour ce pays est correct ou pas
     */
    private boolean mustCheckPhone;

    /**
     * Indique si les régions de ce pays sont correctement prises en compte par Plaid pour la vérification d'identité
     */
    private boolean enabledPlaidRegions;

    private String isoName;
    private BankFormModel bankFormModel;

    public boolean canRegister() {
        if(this.apps == null) return false;

        List<String> appsTab = Arrays.asList(this.apps.split(","));
        return appsTab.contains("DIASPO") || appsTab.contains("DIASPO_REGISTER");
    }

    public boolean hasCurrency(String sourceCurrency) {
        return this.countryCurrencies
                .stream()
                .filter(countryCurrency -> countryCurrency.getCurrency().equals(sourceCurrency))
                .findFirst()
                .orElse(null) != null;
    }

    @Override
    public boolean equals(Object object) {
        if(object instanceof Country) {
            Country country = (Country) object;
            return Objects.equals(this.getId(), country.getId())
                    || Objects.equals(this.iso2code.toUpperCase(), country.getIso2code().toUpperCase())
                    || Objects.equals(this.iso3code.toUpperCase(), country.getIso3code().toUpperCase());
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.iso2code, this.iso3code);
    }

}
