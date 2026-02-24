import java.util.List;
import java.util.Objects;

public class InvoiceTaxSummary {
    private int id;
    private double ht;
    //private List<Taxe> taxes;
    private Double taxes;
    private double ttc;

    public InvoiceTaxSummary() {
    }

    /*public InvoiceTaxSummary(double ht, List<Taxe> taxes, double ttc) {
        this.ht = ht;
        this.taxes = taxes;
        this.ttc = ttc;
    }*/

    public InvoiceTaxSummary(int id, double ht, Double taxes, double ttc) {
        this.id = id;
        this.ht = ht;
        this.taxes = taxes;
        this.ttc = ttc;
    }

    public Double getTaxes() {
        return taxes;
    }

    public void setTaxes(Double taxes) {
        this.taxes = taxes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getHt() {
        return ht;
    }

    public void setHt(double ht) {
        this.ht = ht;
    }

    /*public List<Taxe> getTaxes() {
        return taxes;
    }

    public void setTaxes(List<Taxe> taxes) {
        this.taxes = taxes;
    }

    public void addTaxe(Taxe taxe){
        this.taxes.add(taxe);
    }*/

    public double getTtc() {
        return ttc;
    }

    public void setTtc(double ttc) {
        this.ttc = ttc;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof InvoiceTaxSummary that)) return false;
        return Double.compare(getHt(), that.getHt()) == 0 && Double.compare(getTtc(), that.getTtc()) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getHt(), getTaxes(), getTtc());
    }

    @Override
    public String toString() {
        return "InvoiceTaxSummary{" +
                "id=" + id +
                ", ht=" + ht +
                ", tva=" + taxes +
                ", ttc=" + ttc +
                '}';
    }
}
