package com.tplink.libtpcontrols;

import android.content.Context;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes6.dex */
public class TPClearPswText extends TPClearEditText {
    public TPClearPswText(Context context) {
        super(context);
    }

    @Override // com.tplink.libtpcontrols.TPClearEditText, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTransformationMethod(PasswordTransformationMethod.getInstance());
    }

    public TPClearPswText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TPClearPswText(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
