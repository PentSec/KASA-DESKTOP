package com.tplink.hellotp.features.setup.installguide.installguideitems;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.tplink.hellotp.features.setup.installguide.installguideitems.a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractInstallItemView<VM extends a> extends RelativeLayout {
    public AbstractInstallItemView(Context context) {
        super(context);
    }

    public abstract void a(VM vm2);

    public AbstractInstallItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AbstractInstallItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    public void setDelegate(com.tplink.hellotp.features.setup.installguide.a aVar) {
    }
}
