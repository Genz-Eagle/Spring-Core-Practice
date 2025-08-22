package StandaloneCollection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

        Person p1 =  context.getBean("p1", Person.class);
        System.out.println(p1);
        System.out.println(p1.getCourses().getClass().getName());
    }
}

/*
<util:list list-class="java.util.LinkedList" id="allProvidedCourses">
        <value>Java</value>
        <value>MySql</value>
        <value>Hibernate</value>
        <value>Not Spring</value>
    </util:list>

    <util:map map-class="java.util.HashMap" id="fees">
        <entry key="FJWP" value="1000"></entry>
        <entry key="PJWP" value="1300"></entry>
    </util:map>

    <util:properties  id="fet"  >
        <prop key="Username">AF04888777 </prop>
        <prop key="Password">mis123 </prop>
    </util:properties>
    <bean class="StandaloneCollection.Person" name="p1">
        <property name="name" value="Arun" />
        <property name="courses" >
            <ref bean="allProvidedCourses" />
        </property>
        <property name="feesStructure" ref="fees"/>
        <property name="features" ref="fet" />
    </bean>
 */