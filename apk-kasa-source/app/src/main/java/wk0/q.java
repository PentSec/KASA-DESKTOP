package wk0;

import pl.brightinventions.slf4android.LogRecord;

/* JADX INFO: compiled from: ThreadValueSupplier.java */
/* JADX INFO: loaded from: classes8.dex */
class q implements n {
    q() {
    }

    @Override // wk0.n
    public void a(LogRecord logRecord, StringBuilder sb2) {
        sb2.append(logRecord.getThreadName());
    }
}
