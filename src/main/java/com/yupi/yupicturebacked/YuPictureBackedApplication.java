package com.yupi.yupicturebacked;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@MapperScan("com/yupi/yupicturebacked/mapper")
@EnableAspectJAutoProxy(exposeProxy = true)
@EnableAsync
public class YuPictureBackedApplication {

    public static void main(String[] args) {
        SpringApplication.run(YuPictureBackedApplication.class, args);

    }

}
