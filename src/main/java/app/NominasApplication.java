package app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication(scanBasePackages = {"config", "controlador", "negocio", "dao", "dto", "modelo"})
public class NominasApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(NominasApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(NominasApplication.class);
    }
}
