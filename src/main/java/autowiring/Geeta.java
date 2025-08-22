package autowiring;

public class Geeta {
    private String address;

    public Geeta() {
    }

    public Geeta(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Geeta{" +
                "address='" + address + '\'' +
                '}';
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
