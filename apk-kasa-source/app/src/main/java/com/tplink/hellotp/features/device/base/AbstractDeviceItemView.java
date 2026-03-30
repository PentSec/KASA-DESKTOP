package com.tplink.hellotp.features.device.base;

import android.content.Context;
import android.util.AttributeSet;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import xa.a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDeviceItemView<V extends c, P extends b<V>, VM extends a> extends AbstractMvpFrameLayout<V, P> {
    public AbstractDeviceItemView(Context context) {
        super(context);
    }

    public abstract void f(VM vm2);

    public AbstractDeviceItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AbstractDeviceItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
