package com.tplink.hellotp.ui.blur;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bumptech.glide.c;
import nf0.b;
import u7.i;
import u7.r;

/* JADX INFO: loaded from: classes3.dex */
public class BlurOverlayLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f22342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ImageView f22343b;

    public BlurOverlayLayout(Context context) {
        super(context);
    }

    private ImageView b() {
        ImageView imageView = (ImageView) findViewById(i.blur_overlay_view);
        if (imageView != null) {
            return imageView;
        }
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof ImageView) {
                return (ImageView) childAt;
            }
        }
        return imageView;
    }

    private void setupAttributes(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, r.BlurOverlayLayout, 0, 0);
        try {
            this.f22342a = typedArrayObtainStyledAttributes.getResourceId(r.BlurOverlayLayout_bol_imageResourceToBlur, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void a() {
        if (c()) {
            c.u(getContext()).t(Integer.valueOf(this.f22342a)).s0(new b(10, 8)).I0(this.f22343b);
        }
    }

    protected boolean c() {
        return (this.f22343b == null || this.f22342a == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f22343b = b();
        a();
    }

    public BlurOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setupAttributes(attributeSet);
    }

    public BlurOverlayLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setupAttributes(attributeSet);
    }
}
