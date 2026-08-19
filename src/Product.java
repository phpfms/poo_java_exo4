import java.time.LocalDate;

public abstract class Product {

	String name;
	Double unitPrice;
	String unite;
	Double stockQuantity;
	LocalDate pickingDate;
	int shelfLifeDays;

	public Product(String name, Double unitPrice, String unite, double stockQuantity) {
		this.name = name;
		this.unitPrice = unitPrice;
		this.unite = unite;
		this.stockQuantity = stockQuantity;
		this.pickingDate = null;
		this.shelfLifeDays = 0;
	}

	abstract LocalDate calculateExpirationDate(LocalDate day_arrive);

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public String getUnite() {
		return unite;
	}

	public void setUnite(String unite) {
		this.unite = unite;
	}

	public Double getStockQuantity() {
		return stockQuantity;
	}

	public void setStockQuantity(Double stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	public LocalDate getPickingDate() {
		return pickingDate;
	}

	public void setPickingDate(LocalDate pickingDate) {
		this.pickingDate = pickingDate;
	}

	public int getShelfLifeDays() {
		return shelfLifeDays;
	}

	public void setShelfLifeDays(int shelfLifeDays) {
		this.shelfLifeDays = shelfLifeDays;
	}

	public void f_update_stock_after_sell() {
		if (stockQuantity > 0) {
			stockQuantity--;
		}
	}
}
