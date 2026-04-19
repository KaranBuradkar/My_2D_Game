package src.utilz;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

public final class CustomLogging {

    // --- ADD THIS BLOCK FOR COLORS ---
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_BLUE = "\u001B[34m";

    public static boolean debug = false;
    public static boolean info = true;
    public static boolean warn = true;
    public static boolean error = true;
    public static boolean load = true;
    private final Map<String, Long> timestamp = new HashMap<>();

    private final String location;
    private static final  DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm:ss");

    private CustomLogging(String location) {
        this.location = location;
    }

    public static CustomLogging instance(String classPath) {
        return new CustomLogging(classPath);
    }

    public void log(Level level, String message) {
        this.log(level.toString().substring(0, 5), message);
    }

    private void log(String level, String message) {
        StackTraceElement element = Thread.currentThread().getStackTrace()[3];
        String timestamp = LocalDateTime.now().format(formatter);
        String logMessage = timestamp + " " + level + " " +
                location + ":" + element.getLineNumber() + " " + message;

        String color;
        // Trim the level string to handle "INFO ", "WARN ", etc.
        String cleanLevel = level.trim();

        // Special case for log(Level.WARNING, ...) which passes "WARNI"
        if (cleanLevel.startsWith("WARN")) {
            cleanLevel = "WARN";
        }

        switch (cleanLevel) {
            case "ERROR":
                color = ANSI_RED;
                break;
            case "WARN":
                color = ANSI_YELLOW;
                break;
            case "INFO":
                color = ANSI_GREEN;
                break;
            case "DEBUG":
                color = ANSI_CYAN;
                break;
            case "LOAD":
                color = ANSI_BLUE;
                break;
            default:
                color = ANSI_RESET; // No color
                break;
        }

        if ("ERROR".equals(cleanLevel)) {
            // System.err is often red by default, but this is explicit
            System.err.println(color + logMessage + ANSI_RESET);
        } else {
            // Print the colored message and then reset the color
            System.out.println(color + logMessage + ANSI_RESET);
        }
    }

    public void info(String message) {
        if (info) this.log("INFO", message); // No Level.INFO or extra space
    }

    public void debug(String message) {
        if (debug) log("DEBUG", message);
    }

    public void error(String message) {
        if (error) this.log("ERROR", message);
    }

    public void warn(String message) {
        if (warn) this.log("WARN", message); // No extra space
    }

    public void load(String message) {
        if (load) this.log("LOAD", message); // No extra space
    }

    /**
     * Records the current system time (in milliseconds) against a unique key.
     * <p>
     * This method is typically used to mark a starting point or timestamp for
     * measuring durations or tracking events. If the key has already been recorded,
     * the method does nothing to avoid overwriting existing timestamps.
     * </p>
     *
     * @param key a unique identifier representing the event or operation to timestamp;
     *            must not be {@code null} or blank.
     */
    public void mark(String key) {
        if (!debug || key == null || key.isBlank()) return;
        timestamp.putIfAbsent(key, System.currentTimeMillis());
    }

    public void scratch(String key, String message) {
        if (!debug) return;
        if (!timestamp.containsKey(key)) {
            System.out.println("Big problem in key register "+key);
            return;
        }
        long loadingTime = System.currentTimeMillis() - timestamp.remove(key);
        log("DEBUG", "[" + loadingTime+" ms] " + message);
    }
}
