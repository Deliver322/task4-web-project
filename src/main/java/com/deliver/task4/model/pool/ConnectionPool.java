package com.deliver.task4.model.pool;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Enumeration;
import java.util.Properties;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class ConnectionPool {
    private static final Logger logger = LogManager.getLogger(ConnectionPool.class);
    private static volatile ConnectionPool instance;

    private static final ReentrantLock lock = new ReentrantLock();

    private BlockingQueue<Connection> free;
    private BlockingQueue<Connection> used;

    private String url;
    private String user;
    private String password;
    private String driver;
    private int poolSize;

    private ConnectionPool() {
        loadProperties();
        initPool();
    }

    public static ConnectionPool getInstance() {
        if (instance == null) {
            lock.lock();
            try {
                if (instance == null) {
                    instance = new ConnectionPool();
                    logger.info("Connection pool is created");
                }
            } finally {
                lock.unlock();
            }
        }
        return instance;
    }

    private void loadProperties() {
        Properties properties = new Properties();

        try (InputStream inputStream = ConnectionPool.class.getClassLoader().getResourceAsStream("db.properties")) {
            properties.load(inputStream);
            url = properties.getProperty("db.url");
            user = properties.getProperty("db.user");
            password = properties.getProperty("db.password");
            driver = properties.getProperty("db.driver");
            poolSize = Integer.parseInt(properties.getProperty("db.poolSize"));
        } catch (IOException e) {
            throw new ExceptionInInitializerError("Properties file cannot be loaded");
        }
    }

    private void initPool() {
        try {
            Class.forName(driver);
            free = new ArrayBlockingQueue<>(poolSize);
            used = new ArrayBlockingQueue<>(poolSize);

            for (int i = 0; i < poolSize; i++) {
                Connection connection = DriverManager.getConnection(url, user, password);
                free.add(connection);
            }
            logger.info("Pool has been initialized");
        } catch (ClassNotFoundException | SQLException e) {
            logger.fatal("Error while initializing pool", e);
            throw new ExceptionInInitializerError("Error while initializing connection pool");
        }
    }

    public Connection getConnection() {
        Connection connection = null;
        try {
            connection = free.poll(10, TimeUnit.SECONDS);
            if (connection == null) {
                throw new RuntimeException("Time limit expired for connection");
            }
            used.put(connection);
        } catch (InterruptedException e) {
            logger.error("Error while getting connection", e);
            Thread.currentThread().interrupt();
        }
        return connection;
    }


    public void releaseConnection(Connection connection) {
        if (connection != null) {
            used.remove(connection);
            try {
                if (!free.offer(connection)) {
                    connection.close();
                    logger.warn("Connection pool is overloaded");
                }
            } catch (SQLException e) {
                logger.error("Error with releasing connection", e);
                Thread.currentThread().interrupt();
            }
        }
    }

    public void destroyPool() {
        closeConnections(free);
        closeConnections(used);
        deregistrateDrivers();
    }

    private void closeConnections(BlockingQueue<Connection> queue) {
        Connection connection;
        while ((connection = queue.poll()) != null) {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                }
            } catch (SQLException e) {
                logger.error("Error while closing connection", e);
            }
        }
    }

    private void deregistrateDrivers(){
        Enumeration<Driver> drivers = DriverManager.getDrivers();
        while (drivers.hasMoreElements()) {
            Driver driver = drivers.nextElement();
            try {
                DriverManager.deregisterDriver(driver);
                logger.info("Driver {} deregistered", driver);
            } catch (SQLException e) {
                logger.error("Error while deregistering driver", e);
            }
        }
    }
}
