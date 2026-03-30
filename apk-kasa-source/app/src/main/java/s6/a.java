package s6;

/* JADX INFO: compiled from: FloatProperty.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<T> extends c<T, Float> {
    public a(String str) {
        super(Float.class, str);
    }

    @Override // s6.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void c(T t11, Float f11) {
        e(t11, f11.floatValue());
    }

    public abstract void e(T t11, float f11);
}
