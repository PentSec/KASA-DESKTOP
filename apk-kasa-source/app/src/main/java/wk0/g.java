package wk0;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import pl.brightinventions.slf4android.LogRecord;

/* JADX INFO: compiled from: ListLogRecordFormatter.java */
/* JADX INFO: loaded from: classes8.dex */
class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentLinkedQueue<n> f92210a = new ConcurrentLinkedQueue<>();

    g() {
    }

    @Override // wk0.h
    public String a(LogRecord logRecord) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<n> it = this.f92210a.iterator();
        while (it.hasNext()) {
            it.next().a(logRecord, sb2);
        }
        return sb2.toString();
    }

    public void b(n nVar) {
        if (nVar == null) {
            throw new IllegalArgumentException("supplier must not be null");
        }
        this.f92210a.add(nVar);
    }
}
