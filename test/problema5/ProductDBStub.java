package problema5;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class ProductDBStub implements ProductsDB {
    private final Map<String, BigDecimal> products = new HashMap<>();

    public void addProduct(String productID, BigDecimal price) {
        products.put(productID, price);
    }

    @Override
    public BigDecimal getPrice(String productID) throws DoesNotExistException {
        if (!products.containsKey(productID)) {
            throw new DoesNotExistException("producto no existe");
        }
        return products.get(productID);
    }
}
