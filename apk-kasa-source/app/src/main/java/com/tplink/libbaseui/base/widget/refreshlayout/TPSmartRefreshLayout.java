package com.tplink.libbaseui.base.widget.refreshlayout;

import android.content.Context;
import android.util.AttributeSet;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: loaded from: classes6.dex */
public class TPSmartRefreshLayout extends SmartRefreshLayout {
    public TPSmartRefreshLayout(Context context) {
        super(context);
        U();
    }

    private void U() {
        E(0.6f);
        J(3.0f);
        I(3.0f);
        K(1.5f);
        K(1.5f);
    }

    public TPSmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        U();
    }
}
