package org.example.config;

import org.example.Batter;
import org.example.Bike;
import org.example.Engine;
import org.example.Vehicle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Myconfig {
//    @Bean
//    public Vehicle engine() {
//        return new Engine();
//    }
//    @Bean
//    public Vehicle engine1() {
//        return new Batter();
//    }
//    @Bean
//    public Bike BMW() {
//        return new Bike("BWM", 320, engine());
//    }
@Bean
public Vehicle engine() {
    return new Engine();
}

    @Bean
    public Vehicle engine1() {
        return new Batter();
    }
    @Bean
    public Bike BMW() {
        Bike b = new Bike();
        b.setBrand("BWM");
        b.setTop_speed(320);
        b.setV(engine());
        return b;
    }

}
