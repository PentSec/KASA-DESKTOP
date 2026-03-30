package kotlin.jvm.internal;

/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: classes8.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n f81169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final fg0.c[] f81170b;

    static {
        n nVar = null;
        try {
            nVar = (n) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (nVar == null) {
            nVar = new n();
        }
        f81169a = nVar;
        f81170b = new fg0.c[0];
    }

    public static fg0.e a(FunctionReference functionReference) {
        return f81169a.a(functionReference);
    }

    public static fg0.c b(Class cls) {
        return f81169a.b(cls);
    }

    public static fg0.d c(Class cls) {
        return f81169a.c(cls, "");
    }

    public static fg0.g d(MutablePropertyReference0 mutablePropertyReference0) {
        return f81169a.d(mutablePropertyReference0);
    }

    public static fg0.h e(MutablePropertyReference1 mutablePropertyReference1) {
        return f81169a.e(mutablePropertyReference1);
    }

    public static fg0.i f(MutablePropertyReference2 mutablePropertyReference2) {
        return f81169a.f(mutablePropertyReference2);
    }

    public static fg0.k g(PropertyReference0 propertyReference0) {
        return f81169a.g(propertyReference0);
    }

    public static fg0.l h(PropertyReference1 propertyReference1) {
        return f81169a.h(propertyReference1);
    }

    public static fg0.m i(PropertyReference2 propertyReference2) {
        return f81169a.i(propertyReference2);
    }

    public static String j(h hVar) {
        return f81169a.j(hVar);
    }

    public static String k(Lambda lambda) {
        return f81169a.k(lambda);
    }
}
