package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        Employee emp1 = (Employee) context.getBean("employee1");

        System.out.println(emp1);
    }
}
/*
 <bean name="employee1" class="org.example.Employee">
        <property name="name" value="Arun"> </property>

        <property name="phones">
            <list>
                <value>999865214</value>
                <value>632568998</value>
                <value>124508</value>
                <null/>
            </list>
        </property>

        <property name="addresses" >
            <set>
                <value>Noida</value>
                <value>Delhi</value>
                <value>Sonipat</value>
            </set>
        </property>

        <property name="courses">
            <map>
                <entry key="Java" value="2month"></entry>
                <entry key="Python" value="3month"></entry>
            </map>
        </property>
    </bean>*/