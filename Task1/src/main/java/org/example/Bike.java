package org.example;

public class Bike {
    private String brand;
    private int top_speed;
    private Vehicle v;

//    public Bike(String brand,int top_speed,Vehicle v){
//        this.brand=brand;
//        this.top_speed= top_speed;
//        this.v=v;
//        System.out.println(brand);
//        System.out.println(top_speed);
//    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setTop_speed(int top_speed) {
        this.top_speed = top_speed;
    }
    public void setV(Vehicle v) {
        this.v = v;
    }
    public void work(){
        System.out.println(brand);
        System.out.println(top_speed);
        v.move();
    }
}
