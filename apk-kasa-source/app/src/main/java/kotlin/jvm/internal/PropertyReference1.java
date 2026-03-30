package kotlin.jvm.internal;

import fg0.j;
import fg0.l;

/* JADX INFO: loaded from: classes8.dex */
public abstract class PropertyReference1 extends PropertyReference implements fg0.l {
    public PropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected fg0.b computeReflected() {
        return m.h(this);
    }

    public abstract /* synthetic */ Object get(Object obj);

    @Override // fg0.l
    public Object getDelegate(Object obj) {
        return ((fg0.l) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ j.a getGetter() {
        getGetter();
        return null;
    }

    @Override // yf0.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    public PropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public l.a getGetter() {
        ((fg0.l) getReflected()).getGetter();
        return null;
    }

    public PropertyReference1(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }
}
