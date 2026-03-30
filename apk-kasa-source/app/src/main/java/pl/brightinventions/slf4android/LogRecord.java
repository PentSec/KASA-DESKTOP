package pl.brightinventions.slf4android;

import java.util.Date;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes8.dex */
public class LogRecord extends java.util.logging.LogRecord {
    private static ThreadLocal<String> currentThreadName = new a();
    private final Date date;
    private final LogLevel logLevel;
    private final String threadName;

    static class a extends ThreadLocal<String> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String initialValue() {
            return Thread.currentThread().getName();
        }
    }

    public LogRecord(Level level, String str) {
        super(level, str);
        this.threadName = currentThreadName.get();
        this.logLevel = LogLevel.valueOf(getLevel());
        this.date = new Date(getMillis());
    }

    public static LogRecord fromRecord(java.util.logging.LogRecord logRecord) {
        if (logRecord instanceof LogRecord) {
            return (LogRecord) logRecord;
        }
        LogRecord logRecord2 = new LogRecord(logRecord.getLevel(), logRecord.getMessage());
        logRecord2.setParameters(logRecord.getParameters());
        logRecord2.setLoggerName(logRecord.getLoggerName());
        logRecord2.setThreadID(logRecord.getThreadID());
        return logRecord2;
    }

    public Date getDate() {
        return this.date;
    }

    public LogLevel getLogLevel() {
        return this.logLevel;
    }

    public String getThreadName() {
        return this.threadName;
    }
}
