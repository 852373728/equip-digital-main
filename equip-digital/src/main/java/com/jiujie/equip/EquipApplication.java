package com.jiujie.equip;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.jiujie.equip.mapper")
@Slf4j
public class EquipApplication {
    public static void main(String[] args) {
        org.springframework.boot.SpringApplication.run(EquipApplication.class, args);
        log.debug("==============================");
        log.debug("============启动成功============");
        log.debug("==============================");

    }

}