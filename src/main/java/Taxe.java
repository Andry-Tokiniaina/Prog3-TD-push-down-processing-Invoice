import java.util.Objects;

public class Taxe {
    private int id;
    private String label;
    private double rate;

    public Taxe() {
    }

    public Taxe(int id, String label, double rate) {
        this.id = id;
        this.label = label;
        this.rate = rate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Taxe taxe)) return false;
        return getId() == taxe.getId();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }

    @Override
    public String toString() {
        return "Taxe{" +
                "id=" + id +
                ", label='" + label + '\'' +
                ", rate=" + rate +
                '}';
    }
}
