package pl.brightinventions.slf4android;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes8.dex */
public enum LogLevel {
    TRACE(Level.FINEST, 2),
    DEBUG(Level.FINE, 3),
    INFO(Level.INFO, 4),
    WARNING(Level.WARNING, 5),
    ERROR(Level.SEVERE, 6);

    private final int androidLogLevel;
    private final Level utilLogLevel;

    LogLevel(Level level, int i11) {
        this.utilLogLevel = level;
        this.androidLogLevel = i11;
    }

    public int getAndroidLevel() {
        return this.androidLogLevel;
    }

    public Level getUtilLogLevel() {
        return this.utilLogLevel;
    }

    public boolean isSmallerOrEqualTo(Level level) {
        return this.utilLogLevel.intValue() <= level.intValue();
    }

    public static LogLevel valueOf(Level level) {
        for (LogLevel logLevel : values()) {
            if (logLevel.utilLogLevel == level) {
                return logLevel;
            }
        }
        return TRACE;
    }
}
