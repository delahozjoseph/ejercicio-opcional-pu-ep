package problema5;

import java.math.BigDecimal;

public class Receipt {
    private final ProductsDB db;
    private BigDecimal total = BigDecimal.ZERO;
    private boolean closed = false;

    public Receipt(ProductsDB db) {
        this.db = db;
    }

    public void addLine(String productID, int numUnits) throws IsClosedException, DoesNotExistException {
        if (closed) {
            throw new IsClosedException("recibo cerrado");
        }
        BigDecimal price = db.getPrice(productID);
        total = total.add(price.multiply(BigDecimal.valueOf(numUnits)));
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("recibo cerrado");
        }
        BigDecimal taxes = total.multiply(percent).divide(BigDecimal.valueOf(100));
        total = total.add(taxes);
        closed = true;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
