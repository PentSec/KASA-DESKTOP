package com.tplink.hellotp.ui.nameedittext;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import com.tplink.hellotp.ui.ClearableEditTextPlus;
import sn.a;
import sn.b;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class SetNameEditTextPlus extends ClearableEditTextPlus {
    public SetNameEditTextPlus(Context context) {
        super(context);
    }

    private void g(AttributeSet attributeSet) {
        setupAttributes(attributeSet);
    }

    private void setupAttributes(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, r.SetNameEditTextPlus, 0, 0);
        try {
            setFilters(new InputFilter[]{new a(typedArrayObtainStyledAttributes.getInt(r.SetNameEditTextPlus_max_length_bytes, 32)), new b()});
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public SetNameEditTextPlus(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        g(attributeSet);
    }

    public SetNameEditTextPlus(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        g(attributeSet);
    }
}
