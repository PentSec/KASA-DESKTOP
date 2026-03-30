package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes8.dex */
public class PropertyReference2Impl extends PropertyReference2 {
    public PropertyReference2Impl(fg0.d dVar, String str, String str2) {
        super(((c) dVar).a(), str, str2, !(dVar instanceof fg0.c) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference2
    public Object get(Object obj, Object obj2) {
        getGetter();
        throw null;
    }

    public PropertyReference2Impl(Class cls, String str, String str2, int i11) {
        super(cls, str, str2, i11);
    }
}
