package com.tplink.hellotp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: classes3.dex */
public class SilentSwitch extends SwitchCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f22168a;

    public SilentSwitch(Context context) {
        super(context);
    }

    public void setChecked(boolean z11, boolean z12) {
        if (z12) {
            super.setOnCheckedChangeListener(null);
        }
        setChecked(z11);
        if (z12) {
            super.setOnCheckedChangeListener(this.f22168a);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        super.setOnCheckedChangeListener(onCheckedChangeListener);
        this.f22168a = onCheckedChangeListener;
    }

    public SilentSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SilentSwitch(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
