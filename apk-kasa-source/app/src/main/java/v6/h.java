package v6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: compiled from: LoggerPrinter.java */
/* JADX INFO: loaded from: classes3.dex */
class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal<String> f91230a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f91231b = new ArrayList();

    h() {
    }

    @NonNull
    private String k(@NonNull String str, @Nullable Object... objArr) {
        return (objArr == null || objArr.length == 0) ? str : String.format(str, objArr);
    }

    @Nullable
    private String l() {
        String str = this.f91230a.get();
        if (str == null) {
            return null;
        }
        this.f91230a.remove();
        return str;
    }

    private synchronized void n(int i11, @Nullable Throwable th2, @NonNull String str, @Nullable Object... objArr) {
        k.a(str);
        m(i11, l(), k(str, objArr), th2);
    }

    @Override // v6.j
    public void a(@Nullable String str) {
        if (k.d(str)) {
            b("Empty/Null json content");
            return;
        }
        try {
            String strTrim = str.trim();
            if (strTrim.startsWith("{")) {
                b(new org.json.b(strTrim).toString(2));
            } else if (strTrim.startsWith("[")) {
                b(new org.json.a(strTrim).s(2));
            } else {
                g("Invalid Json", new Object[0]);
            }
        } catch (JSONException unused) {
            g("Invalid Json", new Object[0]);
        }
    }

    @Override // v6.j
    public void b(@Nullable Object obj) {
        n(3, null, k.e(obj), new Object[0]);
    }

    @Override // v6.j
    public void c(@Nullable Throwable th2, @NonNull String str, @Nullable Object... objArr) {
        n(6, th2, str, objArr);
    }

    @Override // v6.j
    public void d(@NonNull String str, @Nullable Object... objArr) {
        n(7, null, str, objArr);
    }

    @Override // v6.j
    public void e(@NonNull String str, @Nullable Object... objArr) {
        n(4, null, str, objArr);
    }

    @Override // v6.j
    public j f(String str) {
        if (str != null) {
            this.f91230a.set(str);
        }
        return this;
    }

    @Override // v6.j
    public void g(@NonNull String str, @Nullable Object... objArr) {
        c(null, str, objArr);
    }

    @Override // v6.j
    public void h(@NonNull d dVar) {
        this.f91231b.add((d) k.a(dVar));
    }

    @Override // v6.j
    public void i(@NonNull String str, @Nullable Object... objArr) {
        n(2, null, str, objArr);
    }

    @Override // v6.j
    public void j(@NonNull String str, @Nullable Object... objArr) {
        n(5, null, str, objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0039 A[Catch: all -> 0x004b, TryCatch #0 {, blocks: (B:5:0x0005, B:8:0x0021, B:9:0x0025, B:12:0x002d, B:13:0x0033, B:15:0x0039, B:17:0x0045), top: B:24:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void m(int r3, @androidx.annotation.Nullable java.lang.String r4, @androidx.annotation.Nullable java.lang.String r5, @androidx.annotation.Nullable java.lang.Throwable r6) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r6 == 0) goto L1d
            if (r5 == 0) goto L1d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4b
            r0.<init>()     // Catch: java.lang.Throwable -> L4b
            r0.append(r5)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r5 = " : "
            r0.append(r5)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r5 = v6.k.c(r6)     // Catch: java.lang.Throwable -> L4b
            r0.append(r5)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> L4b
        L1d:
            if (r6 == 0) goto L25
            if (r5 != 0) goto L25
            java.lang.String r5 = v6.k.c(r6)     // Catch: java.lang.Throwable -> L4b
        L25:
            boolean r6 = v6.k.d(r5)     // Catch: java.lang.Throwable -> L4b
            if (r6 == 0) goto L2d
            java.lang.String r5 = "Empty/NULL log message"
        L2d:
            java.util.List<v6.d> r6 = r2.f91231b     // Catch: java.lang.Throwable -> L4b
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L4b
        L33:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L49
            java.lang.Object r0 = r6.next()     // Catch: java.lang.Throwable -> L4b
            v6.d r0 = (v6.d) r0     // Catch: java.lang.Throwable -> L4b
            boolean r1 = r0.b(r3, r4)     // Catch: java.lang.Throwable -> L4b
            if (r1 == 0) goto L33
            r0.a(r3, r4, r5)     // Catch: java.lang.Throwable -> L4b
            goto L33
        L49:
            monitor-exit(r2)
            return
        L4b:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: v6.h.m(int, java.lang.String, java.lang.String, java.lang.Throwable):void");
    }
}
