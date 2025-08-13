package com.consol.org.data.define;

public enum ETransferMethod {//Méthode pour recharger le compte d'un client

    DIRECT,//Le client se connecte dans son compte bancaire et autorise le prélèvement
    INDIRECT,//Le client envoie un interac (externe à notre app)
    DIRECT_INDIRECT,//Pour l'ancienne approche : v1

}
