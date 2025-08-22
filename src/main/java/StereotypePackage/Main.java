package StereotypePackage;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

        Student student = context.getBean("student", Student.class);

        System.out.println(student);
//        System.out.println(student.getAddress());
//        System.out.println(student.getAddress().getClass().getName());

        System.out.println(student.hashCode());

        Student student1 = context.getBean("student", Student.class);
        System.out.println(student1);
        System.out.println(student1.hashCode());
    }
}

/*
 <context:component-scan base-package="StereotypePackage" />

<!--    Standalone Collection-->
    <util:list list-class="java.util.ArrayList" id="addr">
        <value>Noida</value>
        <value>Sonipat</value>
        <value>Delhi</value>
    </util:list>

 */
