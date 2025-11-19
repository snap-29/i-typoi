// Logger.java
package creational.singleton;

public class Logger {
    private static Logger instance;
    private StringBuilder log = new StringBuilder();

    private Logger() {}

    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        log.append(message).append("\n");
    }

    public String getLog() {
        return log.toString();
    }

    public void clear() {
        log = new StringBuilder();
    }
}

// Config.java
package creational.singleton;

public class Config {
    private static Config instance;
    private String databaseUrl;
    private int port;

    private Config() {
        // Загрузка конфигурации из файла
        databaseUrl = "jdbc:mysql://localhost:3306/mydb";
        port = 8080;
    }

    public static Config getInstance() {
        if (instance == null) {
            synchronized (Config.class) {
                if (instance == null) {
                    instance = new Config();
                }
            }
        }
        return instance;
    }

    public String getDatabaseUrl() { return databaseUrl; }
    public int getPort() { return port; }
}