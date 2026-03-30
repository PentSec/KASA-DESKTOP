package f5;

import com.jayway.jsonpath.InvalidJsonException;
import java.util.Collection;

/* JADX INFO: compiled from: JsonProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public interface c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f75672a = new Object();

    void a(Object obj, Object obj2, Object obj3);

    Object b();

    Collection<String> c(Object obj);

    void d(Object obj, int i11, Object obj2);

    Object e(Object obj, int i11);

    Iterable<?> f(Object obj);

    boolean g(Object obj);

    Object h(Object obj, String str);

    Object i(Object obj);

    boolean j(Object obj);

    int k(Object obj);

    Object l();

    Object parse(String str) throws InvalidJsonException;
}
