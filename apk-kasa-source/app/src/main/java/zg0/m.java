package zg0;

import java.util.Iterator;

/* JADX INFO: compiled from: IteratorUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f93850a = ah0.f.f445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f93851b = ah0.g.f447a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f93852c = ah0.i.f450a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f93853d = ah0.h.f449a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f93854e = ah0.j.f451a;

    public static <E> y<E> a() {
        return ah0.f.b();
    }

    public static int b(Iterator<?> it) {
        int i11 = 0;
        if (it != null) {
            while (it.hasNext()) {
                it.next();
                i11++;
            }
        }
        return i11;
    }

    public static <E> String c(Iterator<E> it) {
        return d(it, e0.a(), ", ", "[", "]");
    }

    public static <E> String d(Iterator<E> it, d0<? super E, String> d0Var, String str, String str2, String str3) {
        if (d0Var == null) {
            throw new NullPointerException("transformer may not be null");
        }
        if (str == null) {
            throw new NullPointerException("delimiter may not be null");
        }
        if (str2 == null) {
            throw new NullPointerException("prefix may not be null");
        }
        if (str3 == null) {
            throw new NullPointerException("suffix may not be null");
        }
        StringBuilder sb2 = new StringBuilder(str2);
        if (it != null) {
            while (it.hasNext()) {
                sb2.append(d0Var.transform(it.next()));
                sb2.append(str);
            }
            if (sb2.length() > str2.length()) {
                sb2.setLength(sb2.length() - str.length());
            }
        }
        sb2.append(str3);
        return sb2.toString();
    }

    public static <I, O> Iterator<O> e(Iterator<? extends I> it, d0<? super I, ? extends O> d0Var) {
        if (it == null) {
            throw new NullPointerException("Iterator must not be null");
        }
        if (d0Var != null) {
            return new ah0.q(it, d0Var);
        }
        throw new NullPointerException("Transformer must not be null");
    }
}
