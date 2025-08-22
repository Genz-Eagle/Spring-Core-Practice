package Lifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {
        AbstractApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
//        Person p1 = (Person) context.getBean("p1");
//
//        System.out.println(p1.getSok());
//
        context.registerShutdownHook();
////context.close();

        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++");

        Pepsi pep1 = (Pepsi) context.getBean("pep1");
        System.out.println(pep1);

        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++");
        Exam exam1 = (Exam) context.getBean("exam1");
        System.out.println(exam1);
    }
}


/*
<!--    If u want to enable all annotation then use tag, otherwise
 if u enable only single or two annotation then use another way create bean or something else I don't know-->
    <context:annotation-config />

<!--    this is the 1st way of Bean Lifecycle-->
<!--    <bean class="Lifecycle.Person" name="p1" init-method="init" destroy-method="destroy" >-->
<!--        <property name="sok" value="Simran" />-->
<!--    </bean>-->

<!--    this bean is create for the 2nd way of Lifecycle-->
    <bean class="Lifecycle.Pepsi" id="pep1" >
        <property name="price" value="10"  ></property>
    </bean>

<!--    this is the 3rd way of bean LifeCycle through Annotation-->
    <bean class="Lifecycle.Exam" id="exam1">
        <property name="subject" value="Math" />
    </bean>

 */