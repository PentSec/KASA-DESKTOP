package com.tplink.hellotp.features.clientlist;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import ka.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractClientItemView<VM extends ka.b> extends FrameLayout {
    public AbstractClientItemView(Context context) {
        super(context);
    }

    public abstract void a(VM vm2);

    public AbstractClientItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AbstractClientItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
