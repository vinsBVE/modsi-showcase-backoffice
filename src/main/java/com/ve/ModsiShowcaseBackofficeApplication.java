package com.ve;

import com.ve.modsi.showcase.backoffice.configure.ModsiShowcaseBackofficeConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Import;

@SpringBootApplication (exclude = {DataSourceAutoConfiguration.class}, scanBasePackages = {"com.ve.modsi.showcase.rest.client", "com.ve.modsi.showcase.backoffice"})
@Import (ModsiShowcaseBackofficeConfiguration.class)
public class ModsiShowcaseBackofficeApplication {

    public static void main(String[] args) {
        SpringApplication.run(ModsiShowcaseBackofficeApplication.class, args);
    }
}
