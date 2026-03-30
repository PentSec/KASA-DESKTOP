package com.tplink.hellotp.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import com.google.android.material.textfield.TextInputEditText;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class EditTextPlus extends TextInputEditText {
    public EditTextPlus(Context context) {
        super(context);
    }

    private void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.TextViewPlus);
        c(context, typedArrayObtainStyledAttributes.getString(r.TextViewPlus_customFont));
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean c(Context context, String str) {
        Typeface typefaceA = o.a(context, str);
        if (typefaceA == null) {
            return false;
        }
        setTypeface(typefaceA);
        return true;
    }

    public EditTextPlus(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet);
    }

    public EditTextPlus(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        b(context, attributeSet);
    }
}
