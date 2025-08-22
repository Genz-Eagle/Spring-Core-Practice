package SpringExpLang;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Demo {

    @Value("#{2+ 8}")
    private int x;

    @Value("#{ T(java.lang.Math).sqrt(144) }")
    private double z;

    @Value("#{ T(java.lang.Math).PI }")
    private double pi;

    @Value("#{ new java.lang.String('Simran Tihal') }")
    private String name;

    @Value("#{13>9}")
    private boolean isActive;

    public int getX(){
        return x;
    }

    public double getZ(){
        return z;
    }

    public double getPI(){
        return pi;
    }

    public String name(){
        return name;
    }

    public boolean getIsActive(){
        return isActive;
    }

    public String toString(){
        return "X= "+ x
                + " Z= " +z
                + " PI= " +pi
                + " Name= " + name
                + " isActive= " + isActive;
    }
}
