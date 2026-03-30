package wk0;

import pl.brightinventions.slf4android.LogRecord;

/* JADX INFO: compiled from: ConstLoggerValueSupplier.java */
/* JADX INFO: loaded from: classes8.dex */
class c implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f92207a;

    public c(String str) {
        this.f92207a = str;
    }

    @Override // wk0.n
    public void a(LogRecord logRecord, StringBuilder sb2) {
        sb2.append(this.f92207a);
    }
}
