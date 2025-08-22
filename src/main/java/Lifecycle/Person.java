package Lifecycle;
// 1. bean lifecycle means implementing init and destroy method through Xml Configuration

public class Person {
    private String sok;

    public void init(){
        System.out.println("Initiate all the");
    }

    public void destroy(){
        System.out.println("close all the Resources");
    }
    public Person() {
        System.out.println("A Constructor");
    }

    public Person(String sok) {
        this.sok = sok;
    }

    public String getSok() {
        return sok;
    }

    public void setSok(String sok) {
        this.sok = sok;
    }
}
