package ReferenceType;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        Ramu ramu1 = (Ramu) context.getBean("ramu1");

        System.out.println(ramu1.getId());
        System.out.println(ramu1.getName());
        System.out.println(ramu1.getGan().getCourse());
        System.out.println(ramu1.getGan().getFees());
    }
}

/*
 <bean name="geet1" class="ReferenceType.Geeta">
        <property name="course" value="English" />
        <property name="fees" value="1100" />
    </bean>
    <bean name="ramu1" class="ReferenceType.Ramu">
        <property name="id" value="221" />

        <property name="name" value="arun"/>

        <property name="gan" >
            <ref bean="geet1"></ref>
        </property>
    </bean>
 */