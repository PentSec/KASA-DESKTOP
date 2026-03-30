package kotlin.jvm.internal;

import fg0.j;
import fg0.k;

/* JADX INFO: loaded from: classes8.dex */
public abstract class PropertyReference0 extends PropertyReference implements fg0.k {
    public PropertyReference0() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected fg0.b computeReflected() {
        return m.g(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // fg0.k
    public Object getDelegate() {
        return ((fg0.k) getReflected()).getDelegate();
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ j.a getGetter() {
        getGetter();
        return null;
    }

    @Override // yf0.a
    public Object invoke() {
        return get();
    }

    public PropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public k.a getGetter() {
        ((fg0.k) getReflected()).getGetter();
        return null;
    }

    public PropertyReference0(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }
}
