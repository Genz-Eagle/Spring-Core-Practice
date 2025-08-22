package Lifecycle;
// 2. bean lifecycle mein implementing init and destroy method through interface
//and method of interface which we have to override---
// InitializingBean interface for init method
// DisposableBean interface for destroy method

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Pepsi implements InitializingBean, DisposableBean{
    private int price;

    //in this ethod the signature is same just like init method
//    public void init(){
//}
//    but name is change and we can change the name of this method
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("Init method is run after the initializing the property of bean");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("for CleanUp the code!!");
    }


    public Pepsi() {
    }

    public Pepsi(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Pepsi{" +
                "price=" + price +
                '}';
    }
}
