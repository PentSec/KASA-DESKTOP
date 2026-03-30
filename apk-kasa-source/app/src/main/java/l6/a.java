package l6;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* JADX INFO: compiled from: ReflectUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class[] f81730a = {InvocationHandler.class};

    public static Constructor a(ClassLoader classLoader, Class cls) throws NoSuchMethodException {
        return b(classLoader, new Class[]{cls});
    }

    public static Constructor b(ClassLoader classLoader, Class[] clsArr) throws NoSuchMethodException {
        return Proxy.getProxyClass(classLoader, clsArr).getConstructor(f81730a);
    }
}
