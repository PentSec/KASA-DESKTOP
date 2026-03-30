package wk0;

import pl.brightinventions.slf4android.LogRecord;

/* JADX INFO: compiled from: LoggerPattern.java */
/* JADX INFO: loaded from: classes8.dex */
class l implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f92217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f92218b;

    public l(String str, n nVar) {
        if (!p.a(str)) {
            this.f92217a = str;
            this.f92218b = nVar;
        } else {
            throw new IllegalArgumentException("patter is required got '" + str + "'");
        }
    }

    @Override // wk0.n
    public void a(LogRecord logRecord, StringBuilder sb2) {
        this.f92218b.a(logRecord, sb2);
    }

    public String b() {
        return this.f92217a;
    }
}
