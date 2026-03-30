package com.tplink.hellotp.ui;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: loaded from: classes3.dex */
public class CenteredIconToggleButton extends ToggleButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Rect f21971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f21972b;

    public CenteredIconToggleButton(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11) {
            CharSequence text = getText();
            if (TextUtils.isEmpty(text)) {
                this.f21971a.setEmpty();
            } else {
                getPaint().getTextBounds(text.toString(), 0, text.length(), this.f21971a);
            }
            int width = getWidth() - (getPaddingLeft() + getPaddingRight());
            Drawable[] compoundDrawables = getCompoundDrawables();
            Drawable drawable = compoundDrawables[0];
            if (drawable != null) {
                drawable.copyBounds(this.f21972b);
                this.f21972b.offset((((width - (this.f21971a.width() + this.f21972b.width())) + getRightPaddingOffset()) / 2) - getCompoundDrawablePadding(), 0);
                compoundDrawables[0].setBounds(this.f21972b);
            }
            Drawable drawable2 = compoundDrawables[2];
            if (drawable2 != null) {
                drawable2.copyBounds(this.f21972b);
                this.f21972b.offset(((((this.f21971a.width() + this.f21972b.width()) - width) + getLeftPaddingOffset()) / 2) + getCompoundDrawablePadding(), 0);
                compoundDrawables[2].setBounds(this.f21972b);
            }
        }
    }

    public CenteredIconToggleButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    public CenteredIconToggleButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f21971a = new Rect();
        this.f21972b = new Rect();
    }
}
