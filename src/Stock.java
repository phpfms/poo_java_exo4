import java.util.HashMap;
import java.util.Map;
import java.time.LocalDate;

public class Stock extends Product implements Consumable {

	private Map<String, Product> products = new HashMap<>();

	public Stock() {
	    super(null, null, null, 0);

	    // Fruits
	    Stock clementine = new Stock("Clémentine", 2.90, "kg", 6);
	    clementine.setPickingDate(LocalDate.of(2026, 8, 5));
	    clementine.setShelfLifeDays(14);
	    products.put("Clémentine", clementine);

	    Stock date = new Stock("Date", 7.00, "kg", 4);
	    date.setPickingDate(LocalDate.of(2026, 8, 1));
	    date.setShelfLifeDays(30);
	    products.put("Date", date);

	    Stock grenade = new Stock("Grenade", 3.50, "kg", 3);
	    grenade.setPickingDate(LocalDate.of(2026, 7, 25));
	    grenade.setShelfLifeDays(21);
	    products.put("Grenade", grenade);

	    Stock kaki = new Stock("Kaki", 4.50, "kg", 3);
	    kaki.setPickingDate(LocalDate.of(2026, 8, 8));
	    kaki.setShelfLifeDays(14);
	    products.put("Kaki", kaki);

	    Stock kiwi = new Stock("Kiwi", 3.50, "kg", 5);
	    kiwi.setPickingDate(LocalDate.of(2026, 8, 10));
	    kiwi.setShelfLifeDays(21);
	    products.put("Kiwi", kiwi);

	    Stock mandarine = new Stock("Mandarine", 2.80, "kg", 6);
	    mandarine.setPickingDate(LocalDate.of(2026, 8, 3));
	    mandarine.setShelfLifeDays(14);
	    products.put("Mandarine", mandarine);

	    Stock orange = new Stock("Orange", 1.50, "kg", 8);
	    orange.setPickingDate(LocalDate.of(2026, 7, 30));
	    orange.setShelfLifeDays(21);
	    products.put("Orange", orange);

	    Stock pamplemousse = new Stock("Pamplemousse", 2.00, "pièce", 8);
	    pamplemousse.setPickingDate(LocalDate.of(2026, 8, 2));
	    pamplemousse.setShelfLifeDays(21);
	    products.put("Pamplemousse", pamplemousse);

	    Stock poire = new Stock("Poire", 2.50, "kg", 5);
	    poire.setPickingDate(LocalDate.of(2026, 8, 12));
	    poire.setShelfLifeDays(10);
	    products.put("Poire", poire);

	    Stock pomme = new Stock("Pomme", 1.50, "kg", 8);
	    pomme.setPickingDate(LocalDate.of(2026, 8, 5));
	    pomme.setShelfLifeDays(30);
	    products.put("Pomme", pomme);

	    // Légumes
	    Stock carotte = new Stock("Carotte", 1.30, "kg", 7);
	    carotte.setPickingDate(LocalDate.of(2026, 8, 10));
	    carotte.setShelfLifeDays(30);
	    products.put("Carotte", carotte);

	    Stock chouxBruxelles = new Stock("Choux de Bruxelles", 4.00, "kg", 4);
	    chouxBruxelles.setPickingDate(LocalDate.of(2026, 8, 12));
	    chouxBruxelles.setShelfLifeDays(14);
	    products.put("Choux de Bruxelles", chouxBruxelles);

	    Stock chouVert = new Stock("Chou vert", 2.50, "pièce", 12);
	    chouVert.setPickingDate(LocalDate.of(2026, 8, 1));
	    chouVert.setShelfLifeDays(30);
	    products.put("Chou vert", chouVert);

	    Stock courge = new Stock("Courge butternut", 2.50, "pièce", 6);
	    courge.setPickingDate(LocalDate.of(2026, 7, 25));
	    courge.setShelfLifeDays(90);
	    products.put("Courge butternut", courge);

	    Stock endive = new Stock("Endive", 2.50, "kg", 5);
	    endive.setPickingDate(LocalDate.of(2026, 8, 14));
	    endive.setShelfLifeDays(7);
	    products.put("Endive", endive);

	    Stock epinard = new Stock("Épinard", 2.60, "kg", 4);
	    epinard.setPickingDate(LocalDate.of(2026, 8, 16));
	    epinard.setShelfLifeDays(5);
	    products.put("Épinard", epinard);

	    Stock poireau = new Stock("Poireau", 1.20, "kg", 5);
	    poireau.setPickingDate(LocalDate.of(2026, 8, 5));
	    poireau.setShelfLifeDays(21);
	    products.put("Poireau", poireau);

	    Stock potiron = new Stock("Potiron", 2.50, "pièce", 6);
	    potiron.setPickingDate(LocalDate.of(2026, 7, 20));
	    potiron.setShelfLifeDays(90);
	    products.put("Potiron", potiron);

	    Stock radisNoir = new Stock("Radis noir", 5.00, "pièce", 10);
	    radisNoir.setPickingDate(LocalDate.of(2026, 8, 8));
	    radisNoir.setShelfLifeDays(30);
	    products.put("Radis noir", radisNoir);

	    Stock salsifis = new Stock("Salsifis", 2.50, "kg", 3);
	    salsifis.setPickingDate(LocalDate.of(2026, 8, 10));
	    salsifis.setShelfLifeDays(14);
	    products.put("Salsifis", salsifis);
	}

	/**
	 * 
	 * @param name
	 * @param unitPrice
	 * @param unite
	 * @param stockQuantity
	 */
	public Stock(String name, Double unitPrice, String unite, double stockQuantity) {
		super(name, unitPrice, unite, stockQuantity);
	}
	
	/**
	 * 
	 * @return
	 */
	public Map<String, Product> getProducts() {
	    return products;
	}
	
	/**
	 * 
	 */
	@Override
	public LocalDate calculateExpirationDate(LocalDate dayArrive) {
	    return dayArrive.plusDays(shelfLifeDays);
	}

	/**
	 * 
	 */
	@Override
	public boolean isRipe() {
	    LocalDate today = LocalDate.now();
	    LocalDate ripeDate = pickingDate.plusDays(3);
	    return !today.isBefore(ripeDate);
	}


	// pour pas vendre des truc avec DLC du jour je mets isBefore
	@Override
	public boolean isExpired(LocalDate dateVerification) {
	    return !dateVerification.isBefore(
	        calculateExpirationDate(pickingDate)
	    );
	}

	@Override
	public long daysRemainingBeforeExpiration(LocalDate dateVerification, LocalDate dateExpirate) {
		return java.time.temporal.ChronoUnit.DAYS.between(dateVerification, dateExpirate);

	}

}
