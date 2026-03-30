package kotlin.jvm.internal;

import fg0.g;
import fg0.j;
import fg0.k;

/* JADX INFO: loaded from: classes8.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements fg0.g {
    public MutablePropertyReference0() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected fg0.b computeReflected() {
        return m.d(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // fg0.k
    public Object getDelegate() {
        return ((fg0.g) getReflected()).getDelegate();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public /* bridge */ /* synthetic */ j.a getGetter() {
        getGetter();
        return null;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public /* bridge */ /* synthetic */ fg0.f getSetter() {
        getSetter();
        return null;
    }

    @Override // yf0.a
    public Object invoke() {
        return get();
    }

    public abstract /* synthetic */ void set(Object obj);

    public MutablePropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public k.a getGetter() {
        ((fg0.g) getReflected()).getGetter();
        return null;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public g.a getSetter() {
        ((fg0.g) getReflected()).getSetter();
        return null;
    }

    public MutablePropertyReference0(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }
}
