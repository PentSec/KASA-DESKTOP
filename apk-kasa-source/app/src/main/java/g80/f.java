package g80;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: GsonParameterizedType.java */
/* JADX INFO: loaded from: classes6.dex */
public class f implements ParameterizedType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f76465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type[] f76466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Type f76467c;

    public f(Class cls, Type[] typeArr, Type type) {
        this.f76465a = cls;
        this.f76466b = typeArr;
        this.f76467c = type;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.f76466b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f76467c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f76465a;
    }
}
