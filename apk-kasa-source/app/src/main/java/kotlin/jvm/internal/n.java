package kotlin.jvm.internal;

/* JADX INFO: compiled from: ReflectionFactory.java */
/* JADX INFO: loaded from: classes8.dex */
public class n {
    public fg0.c b(Class cls) {
        return new d(cls);
    }

    public fg0.d c(Class cls, String str) {
        return new l(cls, str);
    }

    public String j(h hVar) {
        String string = hVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String k(Lambda lambda) {
        return j(lambda);
    }

    public fg0.e a(FunctionReference functionReference) {
        return functionReference;
    }

    public fg0.g d(MutablePropertyReference0 mutablePropertyReference0) {
        return mutablePropertyReference0;
    }

    public fg0.h e(MutablePropertyReference1 mutablePropertyReference1) {
        return mutablePropertyReference1;
    }

    public fg0.i f(MutablePropertyReference2 mutablePropertyReference2) {
        return mutablePropertyReference2;
    }

    public fg0.k g(PropertyReference0 propertyReference0) {
        return propertyReference0;
    }

    public fg0.l h(PropertyReference1 propertyReference1) {
        return propertyReference1;
    }

    public fg0.m i(PropertyReference2 propertyReference2) {
        return propertyReference2;
    }
}
