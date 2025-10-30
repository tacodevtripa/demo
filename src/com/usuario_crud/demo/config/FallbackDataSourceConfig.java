package com.usuario_crud.demo.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
public class FallbackDataSourceConfig {
    private static final Logger logger = LoggerFactory.getLogger(FallbackDataSourceConfig.class);

    @Value("${spring.datasource.url}")
    private String datasourceUrl;
    @Value("${spring.datasource.username}")
    private String datasourceUsername;
    @Value("${spring.datasource.password}")
    private String datasourcePassword;
    @Value("${spring.datasource.driver-class-name}")
    private String datasourceDriver;

    @Bean
    @ConditionalOnMissingBean(DataSource.class)
    @Profile("!h2")
    public DataSource fallbackDataSource() {
        try {
            // Intenta conectar a MySQL
            DriverManagerDataSource ds = new DriverManagerDataSource();
            ds.setUrl(datasourceUrl);
            ds.setUsername(datasourceUsername);
            ds.setPassword(datasourcePassword);
            ds.setDriverClassName(datasourceDriver);
            ds.getConnection().close(); // test connection
            logger.info("Conexión a MySQL exitosa");
            return ds;
        } catch (Exception ex) {
            logger.warn("No se pudo conectar a MySQL, usando H2 en memoria");
            DriverManagerDataSource h2 = new DriverManagerDataSource();
            h2.setUrl("jdbc:h2:mem:bootdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE");
            h2.setUsername("sa");
            h2.setPassword("");
            h2.setDriverClassName("org.h2.Driver");
            return h2;
        }
    }
}
