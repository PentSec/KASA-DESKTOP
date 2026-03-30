package wk0;

import java.text.SimpleDateFormat;
import java.util.Locale;
import pl.brightinventions.slf4android.LogRecord;

/* JADX INFO: compiled from: DateValueSupplier.java */
/* JADX INFO: loaded from: classes8.dex */
class d implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ThreadLocal<SimpleDateFormat> f92208a = new a();

    /* JADX INFO: compiled from: DateValueSupplier.java */
    static class a extends ThreadLocal<SimpleDateFormat> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy.MM.dd HH:mm:ss.SSS", Locale.US);
        }
    }

    d() {
    }

    @Override // wk0.n
    public void a(LogRecord logRecord, StringBuilder sb2) {
        sb2.append(f92208a.get().format(logRecord.getDate()));
    }
}
