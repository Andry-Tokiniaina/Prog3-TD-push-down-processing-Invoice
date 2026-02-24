import java.util.Objects;

public class InvoiceStatusTotal {
    private Double totalPaid;
    private Double totalConfirmed;
    private Double totalDraft;

    public InvoiceStatusTotal() {
    }

    public InvoiceStatusTotal(Double totalPaid, Double totalConfirmed, Double totalDraft) {
        this.totalPaid = totalPaid;
        this.totalConfirmed = totalConfirmed;
        this.totalDraft = totalDraft;
    }

    public Double getTotalPaid() {
        return totalPaid;
    }

    public void setTotalPaid(Double totalPaid) {
        this.totalPaid = totalPaid;
    }

    public Double getTotalConfirmed() {
        return totalConfirmed;
    }

    public void setTotalConfirmed(Double totalConfirmed) {
        this.totalConfirmed = totalConfirmed;
    }

    public Double getTotalDraft() {
        return totalDraft;
    }

    public void setTotalDraft(Double totalDraft) {
        this.totalDraft = totalDraft;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof InvoiceStatusTotal that)) return false;
        return Objects.equals(getTotalPaid(), that.getTotalPaid()) && Objects.equals(getTotalConfirmed(), that.getTotalConfirmed()) && Objects.equals(getTotalDraft(), that.getTotalDraft());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTotalPaid(), getTotalConfirmed(), getTotalDraft());
    }

    @Override
    public String toString() {
        return "InvoiceStatusTotal{\n"+
                "totalPaid=" + totalPaid +",\n"+
                "totalConfirmed=" + totalConfirmed +",\n"+
                "totalDraft=" + totalDraft +"\n"+
                '}';
    }
}
