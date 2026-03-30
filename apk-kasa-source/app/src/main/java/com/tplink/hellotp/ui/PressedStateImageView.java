package com.tplink.hellotp.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes3.dex */
public class PressedStateImageView extends AppCompatImageView {
    public PressedStateImageView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void setPressed(boolean z11) {
        super.setPressed(z11);
        setAlpha(z11 ? 0.5f : 1.0f);
    }

    public PressedStateImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PressedStateImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
