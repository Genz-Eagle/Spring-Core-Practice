package StereotypePackage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.util.List;

//@Component("ob")
@Component
@Scope("prototype")
public class Student {
    @Value("Simran")
    private String studentName;
    @Value("22")
    private int age;

    @Value("#{addr}")
    private List<String> address;

    public void setAddress(List<String> address){
        this.address = address;
    }

    public List<String> getAddress(){
        return address;
    }
    public void setStudentName(String studentName){
        this.studentName = studentName;
    }

    public String getStudentName(){
        return studentName;
    }

    public void setAge(int age){
        this.age = age;
    }

    public int getAge(){
        return age;
    }

    public String toString(){
        return "StudentName: " + studentName
                + " Age: " + age
                + " Address: " + address;
    }
}
