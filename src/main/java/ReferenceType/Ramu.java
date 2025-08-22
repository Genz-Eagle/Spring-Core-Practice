package ReferenceType;

public class Ramu {
    private int id;
    private String name;
    private Geeta gan;

    public Ramu() {
    }

    public Ramu(Geeta gan, String name, int id) {
        this.gan = gan;
        this.name = name;
        this.id = id;
    }

    public Geeta getGan() {
        return gan;
    }

    public void setGan(Geeta gan) {
        this.gan = gan;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
