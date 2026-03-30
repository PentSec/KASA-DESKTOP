package sg0;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: DynamicClassLoader.java */
/* JADX INFO: loaded from: classes8.dex */
class i extends ClassLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f88963a = d.class.getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?>[] f88964b;

    static {
        Class<?> cls = Integer.TYPE;
        f88964b = new Class[]{String.class, byte[].class, cls, cls};
    }

    i(ClassLoader classLoader) {
        super(classLoader);
    }

    Class<?> a(String str, byte[] bArr) throws ClassFormatError {
        try {
            Method declaredMethod = ClassLoader.class.getDeclaredMethod("defineClass", f88964b);
            declaredMethod.setAccessible(true);
            return (Class) declaredMethod.invoke(getParent(), str, bArr, 0, Integer.valueOf(bArr.length));
        } catch (Exception unused) {
            return defineClass(str, bArr, 0, bArr.length);
        }
    }

    @Override // java.lang.ClassLoader
    protected synchronized Class<?> loadClass(String str, boolean z11) throws ClassNotFoundException {
        if (str.equals(f88963a)) {
            return d.class;
        }
        return super.loadClass(str, z11);
    }
}
