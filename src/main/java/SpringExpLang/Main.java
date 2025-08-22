package SpringExpLang;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        Demo d1 = context.getBean("demo", Demo.class);

        System.out.println(d1);
        System.out.println(d1.getX());
        System.out.println(d1.getZ());
        System.out.println(d1.getIsActive());
    }
}

/*
  <context:component-scan base-package="SpringExpLang"/>
 */