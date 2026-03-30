package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f6004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6006c;

    public interface b {
    }

    private final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f6007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f6008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f6009c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f6010d;

        private c() {
        }

        public void a(float targetAspectRatio, float naturalAspectRatio, boolean aspectRatioMismatch) {
            this.f6007a = targetAspectRatio;
            this.f6008b = naturalAspectRatio;
            this.f6009c = aspectRatioMismatch;
            if (this.f6010d) {
                return;
            }
            this.f6010d = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6010d = false;
            AspectRatioFrameLayout.a(AspectRatioFrameLayout.this);
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    static /* synthetic */ b a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.f6006c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        float f11;
        float f12;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.f6005b <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f13 = measuredWidth;
        float f14 = measuredHeight;
        float f15 = f13 / f14;
        float f16 = (this.f6005b / f15) - 1.0f;
        if (Math.abs(f16) <= 0.01f) {
            this.f6004a.a(this.f6005b, f15, false);
            return;
        }
        int i11 = this.f6006c;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    f11 = this.f6005b;
                } else if (i11 == 4) {
                    if (f16 > 0.0f) {
                        f11 = this.f6005b;
                    } else {
                        f12 = this.f6005b;
                    }
                }
                measuredWidth = (int) (f14 * f11);
            } else {
                f12 = this.f6005b;
            }
            measuredHeight = (int) (f13 / f12);
        } else if (f16 > 0.0f) {
            f12 = this.f6005b;
            measuredHeight = (int) (f13 / f12);
        } else {
            f11 = this.f6005b;
            measuredWidth = (int) (f14 * f11);
        }
        this.f6004a.a(this.f6005b, f15, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float widthHeightRatio) {
        if (this.f6005b != widthHeightRatio) {
            this.f6005b = widthHeightRatio;
            requestLayout();
        }
    }

    public void setResizeMode(int resizeMode) {
        if (this.f6006c != resizeMode) {
            this.f6006c = resizeMode;
            requestLayout();
        }
    }

    public AspectRatioFrameLayout(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f6006c = 0;
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, t.AspectRatioFrameLayout, 0, 0);
            try {
                this.f6006c = typedArrayObtainStyledAttributes.getInt(t.AspectRatioFrameLayout_resize_mode, 0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.f6004a = new c();
    }

    public void setAspectRatioListener(@Nullable b listener) {
    }
}
