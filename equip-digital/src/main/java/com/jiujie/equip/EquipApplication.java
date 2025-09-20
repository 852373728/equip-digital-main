package com.jiujie.equip;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.jiujie.equip.mapper")
public class EquipApplication {
    public static void main(String[] args) {
        org.springframework.boot.SpringApplication.run(EquipApplication.class, args);
        System.out.println("==============================");
        System.out.println("============启动成功============");
        System.out.println("==============================");
    }

}