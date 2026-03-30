package com.tplinkra.common.logging;

import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfigParams;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.logging.LoggingConfig;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import qb0.a;

/* JADX INFO: loaded from: classes7.dex */
public class SDKLogger extends Logger {
    protected SDKLogger(String str) {
        super(str, null);
    }

    public static void i() {
        if (Configuration.getConfig() == null || Configuration.getConfig().getLogging() == null) {
            return;
        }
        j(Configuration.getConfig().getLogging());
    }

    public static void j(LoggingConfig loggingConfig) {
        if (loggingConfig == null) {
            throw new RuntimeException("Logging Config cannot be found in SDKConfig");
        }
        try {
            LogManager logManager = LogManager.getLogManager();
            logManager.reset();
            logManager.readConfiguration(loggingConfig.c());
            Logger.getLogger(RobotCleanConfigParams.TYPE_GLOBAL).setLevel(Level.INFO);
        } catch (IOException e11) {
            throw new RuntimeException("cannot config SDKLogging", e11);
        }
    }

    private String p(Throwable th2) {
        if (th2 == null) {
            return null;
        }
        return th2.getClass().getCanonicalName() + ": " + th2.getMessage();
    }

    private StackTraceElement q(int i11) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace == null || stackTrace.length < i11) {
            return null;
        }
        return stackTrace[i11];
    }

    private LogRecord r(int i11, Level level, String str, Throwable th2, Object... objArr) {
        return s(null, i11, level, str, th2, objArr);
    }

    private LogRecord s(String str, int i11, Level level, String str2, Throwable th2, Object... objArr) {
        String strSubstring;
        String methodName;
        StackTraceElement stackTraceElementQ = q(i11);
        if (objArr != null && objArr.length > 0 && str2 != null) {
            str2 = String.format(str2, objArr);
        }
        SDKLogRecord sDKLogRecord = new SDKLogRecord(level, str2);
        sDKLogRecord.setRequestId(str);
        if (stackTraceElementQ != null) {
            strSubstring = stackTraceElementQ.getClassName().substring(stackTraceElementQ.getClassName().lastIndexOf(".") + 1);
            methodName = stackTraceElementQ.getMethodName();
        } else {
            strSubstring = "Unknown";
            methodName = "unknown";
        }
        sDKLogRecord.setSourceClassName(strSubstring);
        sDKLogRecord.setSourceMethodName(methodName);
        sDKLogRecord.setThrown(th2);
        sDKLogRecord.setLoggerName(getName());
        return sDKLogRecord;
    }

    private LogRecord t(String str, Level level, String str2, Throwable th2, Object... objArr) {
        return s(str, 5, level, str2, th2, objArr);
    }

    private LogRecord u(Level level, String str, Throwable th2, Object... objArr) {
        return s(null, 5, level, str, th2, objArr);
    }

    public static SDKLogger v(Class cls) {
        return w(cls.getName());
    }

    public static SDKLogger w(String str) {
        LogManager logManager = LogManager.getLogManager();
        if (logManager.getLogger(str) == null) {
            logManager.addLogger(new SDKLogger(str));
        }
        return (SDKLogger) logManager.getLogger(str);
    }

    public void a(String str, String str2) {
        log(t(str, Level.FINE, str2, null, new Object[0]));
    }

    public void b(String str, String str2) {
        log(t(str, Level.SEVERE, str2, null, new Object[0]));
    }

    public void c(String str, String str2, Throwable th2) {
        log(t(str, Level.SEVERE, str2, th2, new Object[0]));
    }

    public void d(String str, Throwable th2) {
        log(t(str, Level.SEVERE, p(th2), th2, new Object[0]));
    }

    public void e(String str, String str2) {
        log(t(str, Level.INFO, str2, null, new Object[0]));
    }

    public void f(String str, int i11, String str2) {
        log(s(str, i11, Level.SEVERE, str2, null, new Object[0]));
    }

    public void g(String str, int i11, Throwable th2) {
        log(s(str, i11, Level.SEVERE, null, th2, new Object[0]));
    }

    public void h(String str, int i11) {
        log(r(i11, Level.INFO, str, null, new Object[0]));
    }

    @Override // java.util.logging.Logger
    public void info(String str) {
        log(u(Level.INFO, str, null, new Object[0]));
    }

    public void k(String str) {
        log(u(Level.FINE, str, null, new Object[0]));
    }

    public void l(String str, Throwable th2) {
        log(u(Level.FINE, str, th2, new Object[0]));
    }

    @Override // java.util.logging.Logger
    public void log(LogRecord logRecord) {
        String str;
        str = logRecord.getSourceClassName() + MqttTopic.TOPIC_LEVEL_SEPARATOR + logRecord.getSourceMethodName() + ": " + logRecord.getMessage();
        String name = logRecord.getLevel().getName();
        name.hashCode();
        switch (name) {
            case "SEVERE":
                if (logRecord.getThrown() != null) {
                    if (!(logRecord.getThrown() instanceof Exception)) {
                        a.f(logRecord.getLoggerName(), "[" + logRecord.getThrown().getClass().getCanonicalName() + ": " + logRecord.getThrown().getMessage() + "] " + str);
                    } else {
                        a.g(logRecord.getLoggerName(), logRecord.getThrown(), str, new Object[0]);
                    }
                    break;
                } else {
                    a.f(logRecord.getLoggerName(), str);
                    break;
                }
                break;
            case "FINE":
            case "FINER":
            case "FINEST":
                a.d(logRecord.getLoggerName(), str);
                break;
            case "INFO":
                a.k(logRecord.getLoggerName(), str);
                break;
            case "WARN":
                a.q(logRecord.getLoggerName(), str);
                break;
        }
    }

    public void m(String str) {
        log(u(Level.SEVERE, str, null, new Object[0]));
    }

    public void n(String str, Throwable th2) {
        log(u(Level.SEVERE, str, th2, new Object[0]));
    }

    public void o(String str, Object... objArr) {
        log(u(Level.SEVERE, str, null, objArr));
    }

    public void x(String str, Object... objArr) {
        log(u(Level.INFO, str, null, objArr));
    }

    public boolean y() {
        return true;
    }

    public void z(String str) {
        log(u(Level.WARNING, str, null, new Object[0]));
    }
}
