package com.dt180g.project.support;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Singleton class for logging game activity.
 * Logs round info, turns, attacks, healing, damage and deaths.
 * Not for error logging – only game simulation feedback.
 * @author Marjan Motafeghizenoz
 */
public final class ActivityLogger {
    /** Eager singleton instance of the logger */
    public static final ActivityLogger INSTANCE = new ActivityLogger();

    /** Java Logger used for printing log messages to the console */
    private final Logger logger;

    /**
     * Private constructor to set up the logger.
     * Initializes the console handler and disables parent handlers to avoid duplicate logs.
     */
    private ActivityLogger() {
        logger = Logger.getLogger("GameLogger");
        logger.setUseParentHandlers(false);

        ConsoleHandler handler = new ConsoleHandler();
        handler.setFormatter(new SimpleFormatter() {
            @Override
            public synchronized String format(java.util.logging.LogRecord record) {
                return record.getMessage() + "\n";
            }
        });

        handler.setLevel(Level.INFO);
        logger.addHandler(handler);
        logger.setLevel(Level.INFO);
    }

    /**
     * Pauses execution for a short delay if configured.
     * Useful for simulating game pacing and visual flow.
     */
    private void delayExecution() {
        if (AppConfig.USE_SLEEP_DELAY) {
            try {
                Thread.sleep(AppConfig.SLEEP_DELAY);
            } catch (InterruptedException e) {
                System.out.println(e.getStackTrace());
            }
        }
    }

    /**
     * Logs a formatted and color-coded message to the console.
     * Automatically delays execution if configured.
     *
     * @param message The message to log, including ANSI color codes
     */
    private void performLog(final String message) {
        delayExecution();

        String coloredMsg = message;

        if (message.contains("DUNGEON LEVEL")) {
            coloredMsg = AppConfig.ANSI_MAGENTA + message + AppConfig.ANSI_RESET;
        } else if (message.contains("[HERO TURN]") || message.contains("[ENEMY TURN]")) {
            coloredMsg = AppConfig.ANSI_CYAN + message + AppConfig.ANSI_RESET;
        } else if (message.contains("targeting")) {
            coloredMsg = AppConfig.ANSI_GREEN + message + AppConfig.ANSI_RESET;
        } else if (message.contains("deflects")) {
            coloredMsg = AppConfig.ANSI_YELLOW + message + AppConfig.ANSI_RESET;
        } else if (message.contains("causing death")) {
            coloredMsg = AppConfig.ANSI_RED + message + AppConfig.ANSI_RESET;
        }

        logger.info(coloredMsg);
    }

    /**
     * Logs round-related information in magenta color.
     *
     * @param msg The round information to log
     */
    public void logRoundInfo(final String msg) {
        performLog(AppConfig.ANSI_MAGENTA + msg + AppConfig.ANSI_RESET + "\n");
    }

    /**
     * Logs turn-related information (hero/enemy turns) in cyan color.
     *
     * @param msg The turn information to log
     */
    public void logTurnInfo(final String msg) {
        performLog(AppConfig.ANSI_CYAN + "[HERO TURN] " + msg + AppConfig.ANSI_RESET);
    }

    /**
     * Logs an attack action in green color.
     *
     * @param msg The attack message to log
     */
    public void logAttack(final String msg) {
        performLog(AppConfig.ANSI_GREEN + "    " + msg + AppConfig.ANSI_RESET);
    }
    /**
     * Logs detailed damage information, including deflection and HP left.
     * Uses yellow color to highlight damage events.
     * Additionally removes the "The" word in character names (like "Elvira The Wizard" → "Elvira Wizard")
     * to make logs cleaner and easier to read.
     *
     * @param msg The damage message to log
     */
    public void logDamage(final String msg) {
        String formatted;

        // Check if the message includes "deflects" and "and has" (typical damage log format)
        if (msg.contains("deflects") && msg.contains("and has")) {
            String[] parts = msg.split("deflects");
            if (parts.length >= 2) {
                // Remove " The " from the name to display "Elvira Wizard" instead of "Elvira The Wizard"
                String name = parts[0].trim().replace(" The ", " ");

                // Split the remainder of the message into deflection part and HP part
                String[] rest = parts[1].split("and has");
                if (rest.length >= 2) {
                    String deflectPart = rest[0].trim();
                    String hpPart = rest[1].trim();

                    // Format the final log message with yellow color
                    formatted = String.format(
                            "\t\t%s%s deflects %s and has %s%s",
                            AppConfig.ANSI_YELLOW,
                            name,
                            deflectPart,
                            hpPart,
                            AppConfig.ANSI_RESET
                    );
                } else {
                    // Fallback: show the original message if splitting failed
                    formatted = "\t\t" + AppConfig.ANSI_YELLOW + msg + AppConfig.ANSI_RESET;
                }
            } else {
                // Fallback: show the original message if splitting failed
                formatted = "\t\t" + AppConfig.ANSI_YELLOW + msg + AppConfig.ANSI_RESET;
            }
        } else {
            // Fallback: show the original message if it's not in expected format
            formatted = "\t\t" + AppConfig.ANSI_YELLOW + msg + AppConfig.ANSI_RESET;
        }

        // Actually log the formatted message
        performLog(formatted);
    }


    /**
     * Logs a death event in red color.
     *
     * @param msg The death message to log
     */
    public void logDeath(final String msg) {
        String fullMsg = "\t\t" + AppConfig.ANSI_RED + msg + AppConfig.ANSI_RESET;
        performLog(fullMsg);
    }


    /**
     * Logs a healing event in green color.
     *
     * @param msg The healing message to log
     */
    public void logHealing(final String msg) {
        performLog(AppConfig.ANSI_GREEN + msg + AppConfig.ANSI_RESET);
    }
}
