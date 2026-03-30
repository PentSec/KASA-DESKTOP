package com.j256.ormlite.logger;

import com.j256.ormlite.logger.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class Logger {
    private static final String ARG_STRING = "{}";
    private static final int ARG_STRING_LENGTH = 2;
    private static final Object UNKNOWN_ARG = new Object();
    private final Log log;

    public Logger(Log log) {
        this.log = log;
    }

    private void appendArg(StringBuilder sb2, Object obj) {
        if (obj == UNKNOWN_ARG) {
            return;
        }
        if (obj == null) {
            sb2.append("null");
        } else if (obj.getClass().isArray()) {
            sb2.append(Arrays.toString((Object[]) obj));
        } else {
            sb2.append(obj);
        }
    }

    private String buildFullMessage(String str, Object obj, Object obj2, Object obj3, Object[] objArr) {
        StringBuilder sb2 = null;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int iIndexOf = str.indexOf(ARG_STRING, i11);
            if (iIndexOf == -1) {
                break;
            }
            if (sb2 == null) {
                sb2 = new StringBuilder(128);
            }
            sb2.append((CharSequence) str, i11, iIndexOf);
            i11 = ARG_STRING_LENGTH + iIndexOf;
            if (objArr == null) {
                if (i12 == 0) {
                    appendArg(sb2, obj);
                } else if (i12 == 1) {
                    appendArg(sb2, obj2);
                } else if (i12 == 2) {
                    appendArg(sb2, obj3);
                }
            } else if (i12 < objArr.length) {
                appendArg(sb2, objArr[i12]);
            }
            i12++;
        }
        if (sb2 == null) {
            return str;
        }
        sb2.append((CharSequence) str, i11, str.length());
        return sb2.toString();
    }

    private void innerLog(Log.Level level, Throwable th2, String str, Object obj, Object obj2, Object obj3, Object[] objArr) {
        if (this.log.isLevelEnabled(level)) {
            String strBuildFullMessage = buildFullMessage(str, obj, obj2, obj3, objArr);
            if (th2 == null) {
                this.log.log(level, strBuildFullMessage);
            } else {
                this.log.log(level, strBuildFullMessage, th2);
            }
        }
    }

    public void debug(String str) {
        Log.Level level = Log.Level.DEBUG;
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, null);
    }

    public void error(String str) {
        Log.Level level = Log.Level.ERROR;
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, null);
    }

    public void fatal(String str) {
        Log.Level level = Log.Level.FATAL;
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, null);
    }

    public void info(String str) {
        Log.Level level = Log.Level.INFO;
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, null);
    }

    public boolean isLevelEnabled(Log.Level level) {
        return this.log.isLevelEnabled(level);
    }

    public void log(Log.Level level, String str) {
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, null);
    }

    public void trace(String str) {
        Log.Level level = Log.Level.TRACE;
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, null);
    }

    public void warn(String str) {
        Log.Level level = Log.Level.WARNING;
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, null);
    }

    public void debug(String str, Object obj) {
        Log.Level level = Log.Level.DEBUG;
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj2, obj2, null);
    }

    public void error(String str, Object obj) {
        Log.Level level = Log.Level.ERROR;
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj2, obj2, null);
    }

    public void fatal(String str, Object obj) {
        Log.Level level = Log.Level.FATAL;
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj2, obj2, null);
    }

    public void info(String str, Object obj) {
        Log.Level level = Log.Level.INFO;
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj2, obj2, null);
    }

    public void log(Log.Level level, String str, Object obj) {
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj2, obj2, null);
    }

    public void trace(String str, Object obj) {
        Log.Level level = Log.Level.TRACE;
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj2, obj2, null);
    }

    public void warn(String str, Object obj) {
        Log.Level level = Log.Level.WARNING;
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj2, obj2, null);
    }

    public void debug(String str, Object obj, Object obj2) {
        innerLog(Log.Level.DEBUG, null, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void error(String str, Object obj, Object obj2) {
        innerLog(Log.Level.ERROR, null, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void fatal(String str, Object obj, Object obj2) {
        innerLog(Log.Level.FATAL, null, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void info(String str, Object obj, Object obj2) {
        innerLog(Log.Level.INFO, null, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void log(Log.Level level, String str, Object obj, Object obj2) {
        innerLog(level, null, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void trace(String str, Object obj, Object obj2) {
        innerLog(Log.Level.TRACE, null, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void warn(String str, Object obj, Object obj2) {
        innerLog(Log.Level.WARNING, null, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void debug(String str, Object obj, Object obj2, Object obj3) {
        innerLog(Log.Level.DEBUG, null, str, obj, obj2, obj3, null);
    }

    public void error(String str, Object obj, Object obj2, Object obj3) {
        innerLog(Log.Level.ERROR, null, str, obj, obj2, obj3, null);
    }

    public void fatal(String str, Object obj, Object obj2, Object obj3) {
        innerLog(Log.Level.FATAL, null, str, obj, obj2, obj3, null);
    }

    public void info(String str, Object obj, Object obj2, Object obj3) {
        innerLog(Log.Level.INFO, null, str, obj, obj2, obj3, null);
    }

    public void log(Log.Level level, String str, Object obj, Object obj2, Object obj3) {
        innerLog(level, null, str, obj, obj2, obj3, null);
    }

    public void trace(String str, Object obj, Object obj2, Object obj3) {
        innerLog(Log.Level.TRACE, null, str, obj, obj2, obj3, null);
    }

    public void warn(String str, Object obj, Object obj2, Object obj3) {
        innerLog(Log.Level.WARNING, null, str, obj, obj2, obj3, null);
    }

    public void debug(String str, Object[] objArr) {
        Log.Level level = Log.Level.DEBUG;
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, objArr);
    }

    public void error(String str, Object[] objArr) {
        Log.Level level = Log.Level.ERROR;
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, objArr);
    }

    public void fatal(String str, Object[] objArr) {
        Log.Level level = Log.Level.FATAL;
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, objArr);
    }

    public void info(String str, Object[] objArr) {
        Log.Level level = Log.Level.INFO;
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, objArr);
    }

    public void log(Log.Level level, String str, Object[] objArr) {
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, objArr);
    }

    public void trace(String str, Object[] objArr) {
        Log.Level level = Log.Level.TRACE;
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, objArr);
    }

    public void warn(String str, Object[] objArr) {
        Log.Level level = Log.Level.WARNING;
        Object obj = UNKNOWN_ARG;
        innerLog(level, null, str, obj, obj, obj, objArr);
    }

    public void debug(Throwable th2, String str) {
        Log.Level level = Log.Level.DEBUG;
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, null);
    }

    public void error(Throwable th2, String str) {
        Log.Level level = Log.Level.ERROR;
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, null);
    }

    public void fatal(Throwable th2, String str) {
        Log.Level level = Log.Level.FATAL;
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, null);
    }

    public void info(Throwable th2, String str) {
        Log.Level level = Log.Level.INFO;
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, null);
    }

    public void log(Log.Level level, Throwable th2, String str) {
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, null);
    }

    public void trace(Throwable th2, String str) {
        Log.Level level = Log.Level.TRACE;
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, null);
    }

    public void warn(Throwable th2, String str) {
        Log.Level level = Log.Level.WARNING;
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, null);
    }

    public void debug(Throwable th2, String str, Object obj) {
        Log.Level level = Log.Level.DEBUG;
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj2, obj2, null);
    }

    public void error(Throwable th2, String str, Object obj) {
        Log.Level level = Log.Level.ERROR;
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj2, obj2, null);
    }

    public void fatal(Throwable th2, String str, Object obj) {
        Log.Level level = Log.Level.FATAL;
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj2, obj2, null);
    }

    public void info(Throwable th2, String str, Object obj) {
        Log.Level level = Log.Level.INFO;
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj2, obj2, null);
    }

    public void log(Log.Level level, Throwable th2, String str, Object obj) {
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj2, obj2, null);
    }

    public void trace(Throwable th2, String str, Object obj) {
        Log.Level level = Log.Level.TRACE;
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj2, obj2, null);
    }

    public void warn(Throwable th2, String str, Object obj) {
        Log.Level level = Log.Level.WARNING;
        Object obj2 = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj2, obj2, null);
    }

    public void debug(Throwable th2, String str, Object obj, Object obj2) {
        innerLog(Log.Level.DEBUG, th2, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void error(Throwable th2, String str, Object obj, Object obj2) {
        innerLog(Log.Level.ERROR, th2, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void fatal(Throwable th2, String str, Object obj, Object obj2) {
        innerLog(Log.Level.FATAL, th2, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void info(Throwable th2, String str, Object obj, Object obj2) {
        innerLog(Log.Level.INFO, th2, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void log(Log.Level level, Throwable th2, String str, Object obj, Object obj2) {
        innerLog(level, th2, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void trace(Throwable th2, String str, Object obj, Object obj2) {
        innerLog(Log.Level.TRACE, th2, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void warn(Throwable th2, String str, Object obj, Object obj2) {
        innerLog(Log.Level.WARNING, th2, str, obj, obj2, UNKNOWN_ARG, null);
    }

    public void debug(Throwable th2, String str, Object obj, Object obj2, Object obj3) {
        innerLog(Log.Level.DEBUG, th2, str, obj, obj2, obj3, null);
    }

    public void error(Throwable th2, String str, Object obj, Object obj2, Object obj3) {
        innerLog(Log.Level.ERROR, th2, str, obj, obj2, obj3, null);
    }

    public void fatal(Throwable th2, String str, Object obj, Object obj2, Object obj3) {
        innerLog(Log.Level.FATAL, th2, str, obj, obj2, obj3, null);
    }

    public void info(Throwable th2, String str, Object obj, Object obj2, Object obj3) {
        innerLog(Log.Level.INFO, th2, str, obj, obj2, obj3, null);
    }

    public void log(Log.Level level, Throwable th2, String str, Object obj, Object obj2, Object obj3) {
        innerLog(level, th2, str, obj, obj2, obj3, null);
    }

    public void trace(Throwable th2, String str, Object obj, Object obj2, Object obj3) {
        innerLog(Log.Level.TRACE, th2, str, obj, obj2, obj3, null);
    }

    public void warn(Throwable th2, String str, Object obj, Object obj2, Object obj3) {
        innerLog(Log.Level.WARNING, th2, str, obj, obj2, obj3, null);
    }

    public void debug(Throwable th2, String str, Object[] objArr) {
        Log.Level level = Log.Level.DEBUG;
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, objArr);
    }

    public void error(Throwable th2, String str, Object[] objArr) {
        Log.Level level = Log.Level.ERROR;
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, objArr);
    }

    public void fatal(Throwable th2, String str, Object[] objArr) {
        Log.Level level = Log.Level.FATAL;
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, objArr);
    }

    public void info(Throwable th2, String str, Object[] objArr) {
        Log.Level level = Log.Level.INFO;
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, objArr);
    }

    public void log(Log.Level level, Throwable th2, String str, Object[] objArr) {
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, objArr);
    }

    public void trace(Throwable th2, String str, Object[] objArr) {
        Log.Level level = Log.Level.TRACE;
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, objArr);
    }

    public void warn(Throwable th2, String str, Object[] objArr) {
        Log.Level level = Log.Level.WARNING;
        Object obj = UNKNOWN_ARG;
        innerLog(level, th2, str, obj, obj, obj, objArr);
    }
}
