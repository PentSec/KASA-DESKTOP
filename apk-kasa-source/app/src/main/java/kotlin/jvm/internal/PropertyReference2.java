package kotlin.jvm.internal;

import fg0.j;
import fg0.m;

/* JADX INFO: loaded from: classes8.dex */
public abstract class PropertyReference2 extends PropertyReference implements fg0.m {
    public PropertyReference2() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected fg0.b computeReflected() {
        return m.i(this);
    }

    public abstract /* synthetic */ Object get(Object obj, Object obj2);

    @Override // fg0.m
    public Object getDelegate(Object obj, Object obj2) {
        return ((fg0.m) getReflected()).getDelegate(obj, obj2);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ j.a getGetter() {
        getGetter();
        return null;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke */
    public Object mo6invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    public PropertyReference2(Class cls, String str, String str2, int i11) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i11);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public m.a getGetter() {
        ((fg0.m) getReflected()).getGetter();
        return null;
    }
}
