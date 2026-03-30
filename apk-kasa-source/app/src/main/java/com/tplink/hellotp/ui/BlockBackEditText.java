package com.tplink.hellotp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes3.dex */
public class BlockBackEditText extends EditTextPlus {
    public BlockBackEditText(Context context) {
        super(context);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i11, KeyEvent keyEvent) {
        return true;
    }

    public BlockBackEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BlockBackEditText(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
