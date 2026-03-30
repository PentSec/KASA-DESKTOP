package com.tplink.iot.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckBox;

/* JADX INFO: loaded from: classes6.dex */
public class NoninteractiveCheckBox extends AppCompatCheckBox {
    public NoninteractiveCheckBox(Context context) {
        super(context);
    }

    public NoninteractiveCheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NoninteractiveCheckBox(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
    }
}
