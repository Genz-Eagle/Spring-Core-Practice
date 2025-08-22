package autowiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

        Ramu ramu1 = (Ramu) context.getBean("ramu1");
        System.out.println(ramu1);
    }
}
/*
    <bean class="autowiring.Geeta" id="g1" name="object">
        <property name="address" value="Noida"/>
    </bean>

    <bean class="autowiring.Ramu" id="ramu1" autowire="constructor">
        <property name="name" value="Arun"/>
        <property name="age" value="28" />
<!--        <property name="object">-->
<!--            <ref bean="g1" />-->
<!--        </property>-->
    </bean>

<!-- byName mein yeh check karega....Ramu ke class mein jo object nam h vo iss configure file mein dundega  -->

<!-- byType mein Ramu class ke object type joki Geeta h usse configure file ..class="autowiring.Geeta".. yha check karega-->

<!--constructor mein vo Ramu ki file mein jo constructor h.. usmein object ko conngifure file
 ke name ke sath match karega-->
 */
