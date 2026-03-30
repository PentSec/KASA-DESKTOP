package w5;

/* JADX INFO: compiled from: IdentityHashCodeIdenticator.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static f f92012a = new f();

    @Override // w5.e
    public int a(Object obj) {
        return System.identityHashCode(obj);
    }

    @Override // w5.e
    public boolean b(Object obj, Object obj2) {
        return System.identityHashCode(obj) == System.identityHashCode(obj2);
    }
}
