package retrofit2;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Invocation.java */
/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f88110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<?> f88111b;

    k(Method method, List<?> list) {
        this.f88110a = method;
        this.f88111b = Collections.unmodifiableList(list);
    }

    public Method a() {
        return this.f88110a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f88110a.getDeclaringClass().getName(), this.f88110a.getName(), this.f88111b);
    }
}
