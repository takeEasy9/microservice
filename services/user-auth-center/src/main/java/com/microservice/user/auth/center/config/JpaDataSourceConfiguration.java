package com.microservice.user.auth.center.config;

import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description JPA 数据源配置（HikariCP 连接池）
 * @createDate 2024/10/3 20:06
 * @since 1.0.0
 */
@Configuration
public class JpaDataSourceConfiguration {
    private final Logger log = LoggerFactory.getLogger(JpaDataSourceConfiguration.class);

    @Primary
    @Bean("mysqlGilgameshDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.hikari.mysql.gilgamesh")
    public DataSource mysqlGilgameshDataSource() {
        log.info("Init mysqlGilgameshDataSource with HikariCP");
        return new HikariDataSource();
    }
}
