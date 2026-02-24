import java.util.Objects;

public class InvoiceTotal {
    private int id;
    private String customerName;
    private InvoiceStatus status;
    private Double total;

    public InvoiceTotal() {
    }

    public InvoiceTotal(int id, String customerName, InvoiceStatus status, Double total) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
        this.total = total;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public InvoiceStatus getStatus() {
        return status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setStatus(InvoiceStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof InvoiceTotal that)) return false;
        return getId() == that.getId();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        String toReturn = "";
        toReturn += getId() + "|";
        if (getCustomerName() != null) toReturn += getCustomerName() + "|";
        if (getStatus() != null) toReturn += getStatus() + "|";
        if (getTotal() != null) toReturn += getTotal();
        return toReturn;
    }
}
