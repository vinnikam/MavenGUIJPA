package co.vinni.mavenguijpa;

import co.vinni.mavenguijpa.gui.Ventana;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.boot.builder.SpringApplicationBuilder;

import java.awt.*;

@SpringBootApplication
public class MavenGuijpaApplication {

    public static void main(String[] args) {
//        SpringApplication.run(MavenGuijpaApplication.class, args);
        ConfigurableApplicationContext context = new SpringApplicationBuilder(MavenGuijpaApplication.class)
                .headless(false)
                .run(args);

        // Lanzamos la ventana en el hilo de eventos de Swing
        EventQueue.invokeLater(() -> {
            Ventana ventana = context.getBean(Ventana.class);
            ventana.setVisible(true);
        });
    }

}
