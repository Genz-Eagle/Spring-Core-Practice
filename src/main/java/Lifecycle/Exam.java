package Lifecycle;
// 3. this is the third way of implementing beanLifecycle means make init and destroy method through Annotation

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class Exam {
    private String subject;

// PostConstruct means properties ko cnstruct karne ke baad function chlana that means ye init method ka kaam krege
    @PostConstruct
    public void init(){
        System.out.println("Initializing resources");
    }

// For Destroy method
    @PreDestroy
    public void destroy() {
        System.out.println("Close all resources!!");
    }
// Since it is not working bcz Bydefault all the annotation is Disabled and we have to enabled all the annotation in our Xml file


    public Exam() {
    }

    public Exam(String subject) {
        this.subject = subject;
    }

    @Override
    public String toString() {
        return "Exam{" +
                "subject='" + subject + '\'' +
                '}';
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
