package org.example;
import java.util.List;
import java.util.Set;
import java.util.Map;

public class Employee
{
    private String name;
    private List<String> phones;
    private Set<String> addresses;
    private Map<String, String> courses;

    public Employee() {
    }

    public Employee(Map<String, String> courses, String id, List<String> phones, Set<String> addresses) {
        this.courses = courses;
        this.name = id;
        this.phones = phones;
        this.addresses = addresses;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "addresses=" + addresses +
                ", name='" + name + '\'' +
                ", phones=" + phones +
                ", courses=" + courses +
                '}';
    }

    public Set<String> getAddresses() {
        return addresses;
    }

    public void setAddresses(Set<String> addresses) {
        this.addresses = addresses;
    }

    public List<String> getPhones() {
        return phones;
    }

    public void setPhones(List<String> phones) {
        this.phones = phones;
    }

    public Map<String, String> getCourses() {
        return courses;
    }

    public void setCourses(Map<String, String> courses) {
        this.courses = courses;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
