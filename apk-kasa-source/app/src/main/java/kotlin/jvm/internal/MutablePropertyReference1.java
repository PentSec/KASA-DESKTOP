package kotlin.jvm.internal;

import fg0.h;
import fg0.j;
import fg0.l;

/* JADX INFO: loaded from: classes8.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements fg0.h {
    public MutablePropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected fg0.b computeReflected() {
        return m.e(this);
    }

    public abstract /* synthetic */ Object get(Object obj);

    @Override // fg0.l
    public Object getDelegate(Object obj) {
        return ((fg0.h) getReflected()).getDelegate(obj);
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

    @Override // yf0.l
    public Object invoke(Object obj) {
        return get(obj);
    }

    public abstract /* synthetic */ void set(Object obj, Object obj2);

    public MutablePropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public l.a getGetter() {
        ((fg0.h) getReflected()).getGetter();
        return null;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public h.a getSetter() {
        ((fg0.h) getReflected()).getSetter();
        return null;
    }

    public MutablePropertyReference1(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, i11);
    }
}
