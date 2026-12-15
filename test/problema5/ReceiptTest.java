package problema5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReceiptTest {
    private Receipt receipt;

    @BeforeEach
    void setUp() {
        ProductDBStub db = new ProductDBStub();
        db.addProduct("apple", new BigDecimal("0.50"));
        db.addProduct("milk", new BigDecimal("1.20"));
        receipt = new Receipt(db);
    }

    @Test
    void emptyReceipt() {
        assertEquals(0, BigDecimal.ZERO.compareTo(receipt.getTotal()));
    }

    @Test
    void receiptWithOneLine() throws IsClosedException, DoesNotExistException {
        receipt.addLine("apple", 4);
        assertEquals(0, new BigDecimal("2.00").compareTo(receipt.getTotal()));
    }

    @Test
    void receiptWithMultipleLines() throws IsClosedException, DoesNotExistException {
        receipt.addLine("apple", 2);
        receipt.addLine("milk", 1);
        assertEquals(0, new BigDecimal("2.20").compareTo(receipt.getTotal()));
    }

    @Test
    void unknownProduct() {
        assertThrows(DoesNotExistException.class, () -> receipt.addLine("bread", 1));
    }

    @Test
    void totalAfterUnknownProduct() throws IsClosedException, DoesNotExistException {
        receipt.addLine("apple", 2);
        assertThrows(DoesNotExistException.class, () -> receipt.addLine("bread", 1));
        assertEquals(0, new BigDecimal("1.00").compareTo(receipt.getTotal()));
    }

    @Test
    void receiptWithTaxes() throws IsClosedException, DoesNotExistException {
        receipt.addLine("milk", 10);
        receipt.addTaxes(new BigDecimal("10"));
        assertEquals(0, new BigDecimal("13.20").compareTo(receipt.getTotal()));
    }

    @Test
    void lineAfterTaxes() throws IsClosedException {
        receipt.addTaxes(new BigDecimal("21"));
        assertThrows(IsClosedException.class, () -> receipt.addLine("apple", 1));
    }

    @Test
    void taxesTwice() throws IsClosedException {
        receipt.addTaxes(new BigDecimal("21"));
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(new BigDecimal("21")));
    }

    @Test
    void unknownProductAfterTaxes() throws IsClosedException {
        receipt.addTaxes(new BigDecimal("21"));
        assertThrows(IsClosedException.class, () -> receipt.addLine("bread", 1));
    }
}
