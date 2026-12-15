package problema3;

import java.math.BigDecimal;

public class Receipt {
    private BigDecimal total = BigDecimal.ZERO;
    private boolean closed = false;

    public void addLine(BigDecimal pricePerUnit, int numUnits) throws IsClosedException{
        if(closed) throw new IsClosedException("recibo cerrado");
        BigDecimal lineTotal = pricePerUnit.multiply(BigDecimal.valueOf(numUnits));
        total = total.add(lineTotal);
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException{
        if (closed) throw new IsClosedException("recibo cerrado");
        BigDecimal taxes = total.multiply(percent).divide(BigDecimal.valueOf(100));
        total = total.add(taxes);
        closed = true;

    }

     public BigDecimal getTotal(){
        return total;
     }

}
