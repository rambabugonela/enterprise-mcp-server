package com.rambabu.ai.mcpserver.service;


import com.rambabu.ai.mcpserver.domain.DatabaseInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;

import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariPoolMXBean;

@Service
@RequiredArgsConstructor
public class DatabaseService {

    private final DataSource dataSource;

    public DatabaseInfo databaseStatus() {

        try (Connection connection = dataSource.getConnection()) {

            DatabaseMetaData metaData = connection.getMetaData();

            HikariDataSource hikariDataSource = (HikariDataSource) dataSource;

            HikariPoolMXBean pool = hikariDataSource.getHikariPoolMXBean();

            return new DatabaseInfo(
                    metaData.getDatabaseProductName(),
                    metaData.getDatabaseProductVersion(),
                    connection.isValid(2),
                    pool.getActiveConnections(),
                    pool.getIdleConnections(),
                    pool.getTotalConnections(),
                    hikariDataSource.getMaximumPoolSize()
            );

        }
        catch (Exception ex) {
            throw new RuntimeException("Unable to fetch database status", ex);
        }

    }

}
