package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: ServiceMethod.java */
/* JADX INFO: loaded from: classes8.dex */
abstract class x<T> {
    x() {
    }

    static <T> x<T> b(w wVar, Method method) {
        u uVarB = u.b(wVar, method);
        Type genericReturnType = method.getGenericReturnType();
        if (a0.j(genericReturnType)) {
            throw a0.m(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
        }
        if (genericReturnType != Void.TYPE) {
            return j.f(wVar, method, uVarB);
        }
        throw a0.m(method, "Service methods cannot return void.", new Object[0]);
    }

    abstract T a(Object[] objArr);
}
