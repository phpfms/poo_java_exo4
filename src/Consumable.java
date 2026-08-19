import java.time.LocalDate;

public interface Consumable {
	
	//Retourne true si le produit est à sa maturité idéale de consommation.
	boolean isRipe();
	// : Calcule et retourne true si la date de vérification est postérieure à la Date Limite de Consommation
	boolean  isExpired(LocalDate dateVerification) ;
	// Retourne le nombre de jours restants avant la DLC.
	long daysRemainingBeforeExpiration(LocalDate dateVerification, LocalDate dateExpirate);
	

}
