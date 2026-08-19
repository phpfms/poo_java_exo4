import java.time.LocalDate;

public class main {

    public static void main(String[] args) {

        Stock stock = new Stock();

        LocalDate aujourdHui = LocalDate.of(2026, 8, 25);
        //LocalDate aujourdHui = LocalDate.now();

        for (Product produit : stock.getProducts().values()) {

            System.out.println("*******************************");
            System.out.println("Produit : " + produit.getName());
            System.out.println("Prix : " + produit.getUnitPrice() + " €");
            System.out.println("Stock : " + produit.getStockQuantity() + " " + produit.getUnite());

            System.out.println("Date de cueillette : "
                    + produit.getPickingDate());

            LocalDate dateExpiration =
                    produit.calculateExpirationDate(produit.getPickingDate());

            System.out.println("Date d'expiration : "
                    + dateExpiration);

            System.out.println("Mûr : "
                    + ((Consumable) produit).isRipe());

            System.out.println("Expiré : "
                    + ((Consumable) produit).isExpired(aujourdHui));

            System.out.println("Jours restants : "
                    + ((Consumable) produit).daysRemainingBeforeExpiration(
                            aujourdHui,
                            dateExpiration));

            System.out.println("Stock avant vente : "
                    + produit.getStockQuantity());

            produit.f_update_stock_after_sell();

            System.out.println("Stock après vente : "
                    + produit.getStockQuantity());
        }
    }
}