package sn.isi.l3gl.api.product_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
@ComponentScan({
        "sn.isi.l3gl.api.product_api",
        "sn.isi.l3gl.core.product_core"
})
@EnableJpaRepositories("sn.isi.l3gl.core.product_core.repository")
@EntityScan("sn.isi.l3gl.core.product_core.model")
public class ProductApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductApiApplication.class, args);
    }

}