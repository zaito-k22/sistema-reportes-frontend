package com.universidad.reportes_client;

import com.universidad.reportes_client.ui.MainFrame;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.ConfigurableApplicationContext;

import javax.swing.*;

@SpringBootApplication(scanBasePackages = "com.universidad.reportes_client")
@EnableFeignClients(basePackages = "com.universidad.reportes_client.feign")
public class SistemaReportesClientApplication {

    public static void main(String[] args) {

        // Permitir GUI
        System.setProperty("java.awt.headless", "false");

        // Levantar contexto Spring
        ConfigurableApplicationContext context =
                SpringApplication.run(SistemaReportesClientApplication.class, args);

        // Información inicial
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Sistema de Reportes Universitario - Cliente");
        System.out.println("=".repeat(60));
        System.out.println(" Interfaz Web en: http://localhost:8081/web");
        System.out.println(" Iniciando interfaz Swing...");
        System.out.println("=".repeat(60) + "\n");

        // Ejecutar Swing
        SwingUtilities.invokeLater(() -> {
            try {
                MainFrame frame = context.getBean(MainFrame.class);
                frame.setVisible(true);
            } catch (Exception e) {
                System.err.println(" Error iniciando Swing: " + e.getMessage());
                System.out.println(" Usa la interfaz web en: http://localhost:8081/web");
            }
        });
    }
}
