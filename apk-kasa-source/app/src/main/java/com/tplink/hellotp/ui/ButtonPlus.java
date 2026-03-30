package com.tplink.hellotp.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class ButtonPlus extends AppCompatButton {
    public ButtonPlus(Context context) {
        super(context);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.TextViewPlus);
        b(context, typedArrayObtainStyledAttributes.getString(r.TextViewPlus_customFont));
        typedArrayObtainStyledAttributes.recycle();
    }

    public boolean b(Context context, String str) {
        Typeface typefaceA = o.a(context, str);
        if (typefaceA == null) {
            return false;
        }
        setTypeface(typefaceA);
        return true;
    }

    public ButtonPlus(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public ButtonPlus(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a(context, attributeSet);
    }
}
