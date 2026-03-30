package wm;

import android.text.TextUtils;
import android.util.Log;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: compiled from: AndroidLoggingHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends Handler {
    static int a(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue >= 1000) {
            return 6;
        }
        if (iIntValue >= 900) {
            return 5;
        }
        return iIntValue >= 800 ? 4 : 3;
    }

    public static void b(Handler handler) {
        Logger logger = LogManager.getLogManager().getLogger("");
        for (Handler handler2 : logger.getHandlers()) {
            logger.removeHandler(handler2);
        }
        logger.addHandler(handler);
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        if (super.isLoggable(logRecord)) {
            String loggerName = logRecord.getLoggerName();
            if (loggerName.length() > 30) {
                loggerName = loggerName.substring(loggerName.length() - 30);
            }
            try {
                int iA = a(logRecord.getLevel());
                if (!TextUtils.isEmpty(logRecord.getMessage())) {
                    Log.println(iA, loggerName, logRecord.getMessage());
                }
                if (logRecord.getThrown() != null) {
                    Log.println(iA, loggerName, Log.getStackTraceString(logRecord.getThrown()));
                }
            } catch (RuntimeException e11) {
                Log.e("AndroidLoggingHandler", "Error logging message.", e11);
            }
        }
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }
}
