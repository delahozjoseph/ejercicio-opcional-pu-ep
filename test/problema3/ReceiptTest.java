package problema3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReceiptTest {
    private Receipt receipt;

    @BeforeEach
    void setUp() {
        receipt = new Receipt();
    }

    @Test
    void emptyReceipt() {
        assertEquals(0, BigDecimal.ZERO.compareTo(receipt.getTotal()));
    }

    @Test
    void receiptWithOneLine() throws IsClosedException {
        receipt.addLine(new BigDecimal("1.50"), 3);
        assertEquals(0, new BigDecimal("4.50").compareTo(receipt.getTotal()));
    }

    @Test
    void lineAfterTaxes() throws IsClosedException {
        receipt.addTaxes(new BigDecimal("21"));
        assertThrows(IsClosedException.class, () -> receipt.addLine(new BigDecimal("1.00"), 1));
    }

    @Test
    void receiptWithMultipleLines() throws IsClosedException {
        receipt.addLine(new BigDecimal("2.00"), 2);
        receipt.addLine(new BigDecimal("3.50"), 1);
        assertEquals(0, new BigDecimal("7.50").compareTo(receipt.getTotal()));
    }

    @Test
    void receiptWithTaxes() throws IsClosedException {
        receipt.addLine(new BigDecimal("100"), 1);
        receipt.addTaxes(new BigDecimal("21"));
        assertEquals(0, new BigDecimal("121").compareTo(receipt.getTotal()));
    }

    @Test
    void taxesTwice() throws IsClosedException {
        receipt.addTaxes(new BigDecimal("21"));
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(new BigDecimal("21")));
    }

    @Test
    void totalAfterFailedLine() throws IsClosedException {
        receipt.addLine(new BigDecimal("10"), 1);
        receipt.addTaxes(new BigDecimal("10"));
        assertThrows(IsClosedException.class, () -> receipt.addLine(new BigDecimal("5"), 1));
        assertEquals(0, new BigDecimal("11").compareTo(receipt.getTotal()));
    }

    @Test
    void zeroUnits() throws IsClosedException {
        receipt.addLine(new BigDecimal("5.00"), 0);
        assertEquals(0, BigDecimal.ZERO.compareTo(receipt.getTotal()));
    }

    @Test
    void decimalPrices() throws IsClosedException {
        receipt.addLine(new BigDecimal("0.10"), 1);
        receipt.addLine(new BigDecimal("0.20"), 1);
        assertEquals(0, new BigDecimal("0.30").compareTo(receipt.getTotal()));
    }
}
