package wk0;

import pl.brightinventions.slf4android.LogRecord;

/* JADX INFO: compiled from: LoggerNameValueSupplier.java */
/* JADX INFO: loaded from: classes8.dex */
class k implements n {
    k() {
    }

    @Override // wk0.n
    public void a(LogRecord logRecord, StringBuilder sb2) {
        sb2.append(logRecord.getLoggerName());
    }
}
