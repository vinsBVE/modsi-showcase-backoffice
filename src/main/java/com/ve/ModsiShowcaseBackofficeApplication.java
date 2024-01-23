package com.ve;

import com.ve.sb.starter.web.autoconfigure.security.WebSecurityAutoConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.actuate.autoconfigure.security.servlet.ManagementWebSecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication (exclude = {DataSourceAutoConfiguration.class, WebSecurityAutoConfiguration.class,
                                   SecurityAutoConfiguration.class, ManagementWebSecurityAutoConfiguration.class})
@ComponentScan (basePackages = {"com.ve.modsi.showcase.rest.client", "com.ve.modsi.showcase.backoffice",
                                "com.ve.starter.dft.layout.bo"})
public class ModsiShowcaseBackofficeApplication {

    public static void main(String[] args) {
        SpringApplication.run(ModsiShowcaseBackofficeApplication.class, args);
    }
}
