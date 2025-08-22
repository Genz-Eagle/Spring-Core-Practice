package autowiring;

public class Ramu {
    private int age;
    private String name;
    private Geeta object;

    public Ramu() {
    }

    public Ramu(int age, String name, Geeta object) {
        this.age = age;
        this.name = name;
        this.object = object;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Geeta getObject(){
        return object;
    }
    public void setObject(Geeta object){
        this.object = object;
    }

    @Override
    public String toString() {
        return "Ramu{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", object=" + object +
                '}';
    }
}
