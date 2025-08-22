package ConstructorInjection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        Person obj1 = (Person) context.getBean("obj1");
        Person obj2 = (Person) context.getBean("obj2");

        System.out.println(obj1);
        System.out.println(obj2);
    }
}
/*
<bean class="ConstructorInjection.Person" name="obj1">
       <constructor-arg value="222"></constructor-arg>
       <constructor-arg value="Arun"/>
       <constructor-arg value="28"/>
   </bean>

    <bean class="ConstructorInjection.Person" name="obj2">
        <constructor-arg value="333"/>
        <constructor-arg value="Ashu"/>
        <constructor-arg value="18"/>
    </bean>

 */