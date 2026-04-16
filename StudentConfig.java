package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentConfig {

    @Bean(name = "stu1")
    public Student student() {
        Student s = new Student();
        s.setId(101);
        s.setName("Ais");
      
        return s;
    }

    @Bean(name = "col1")
    public College college() {
        College c = new College();
        c.setCid(1111);
        c.setCname("RIT");
        c.setS1(student());

        return c;
    }

}
