package s6;

/* JADX INFO: compiled from: IntProperty.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b<T> extends c<T, Integer> {
    public b(String str) {
        super(Integer.class, str);
    }

    @Override // s6.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void c(T t11, Integer num) {
        c(t11, Integer.valueOf(num.intValue()));
    }
}
