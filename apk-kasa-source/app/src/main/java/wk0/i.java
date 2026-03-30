package wk0;

import android.util.Log;
import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* JADX INFO: compiled from: LogcatHandler.java */
/* JADX INFO: loaded from: classes8.dex */
public class i extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f92211a;

    public i(h hVar) {
        this.f92211a = hVar;
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        if (isLoggable(logRecord)) {
            pl.brightinventions.slf4android.LogRecord logRecordFromRecord = pl.brightinventions.slf4android.LogRecord.fromRecord(logRecord);
            try {
                Log.println(logRecordFromRecord.getLogLevel().getAndroidLevel(), logRecord.getLoggerName(), this.f92211a.a(logRecordFromRecord));
            } catch (RuntimeException e11) {
                Log.e("LogcatHandler", "Error logging message.", e11);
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
