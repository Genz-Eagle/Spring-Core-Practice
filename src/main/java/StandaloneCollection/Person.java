package StandaloneCollection;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class Person {
    private String name;
    private List<String> courses;
    private Map<String, Integer> feesStructure;
    private Properties features;

    public void setFeatures(Properties features){
        this.features = features;
    }

    public Properties getFeatures(){
        return features;
    }

    public void setFeesStructure(Map<String, Integer> feesStructure){
        this.feesStructure = feesStructure;
    }

    public Map<String, Integer> getFeesStructure(){
        return feesStructure;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setCourses(List<String> courses){
        this.courses = courses;
    }

    public List<String> getCourses(){
        return courses;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name=" + name + " " +
                "courses=" + courses +
                "feesStructure=" + feesStructure +
                "Features= " + features +
                '}';
    }
}
