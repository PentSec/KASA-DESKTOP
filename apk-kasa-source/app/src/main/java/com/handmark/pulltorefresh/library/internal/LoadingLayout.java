package com.handmark.pulltorefresh.library.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.extras.TPPullToRefreshWheel;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.l;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public abstract class LoadingLayout extends FrameLayout implements com.handmark.pulltorefresh.library.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final Interpolator f9553r = new LinearInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FrameLayout f9554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ImageView f9555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final ProgressBar f9556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPPullToRefreshWheel f9557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextView f9559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TextView f9560g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final PullToRefreshBase.Mode f9561i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final PullToRefreshBase.Orientation f9562k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f9563o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f9564p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f9565q;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f9567b;

        static {
            int[] iArr = new int[PullToRefreshBase.Mode.values().length];
            f9567b = iArr;
            try {
                iArr[PullToRefreshBase.Mode.PULL_FROM_END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9567b[PullToRefreshBase.Mode.PULL_FROM_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[PullToRefreshBase.Orientation.values().length];
            f9566a = iArr2;
            try {
                iArr2[PullToRefreshBase.Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9566a[PullToRefreshBase.Orientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public LoadingLayout(Context context, PullToRefreshBase.Mode mode, PullToRefreshBase.Orientation orientation, TypedArray typedArray) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable;
        super(context);
        this.f9561i = mode;
        this.f9562k = orientation;
        if (a.f9566a[orientation.ordinal()] != 1) {
            LayoutInflater.from(context).inflate(j.pull_to_refresh_header_vertical, this);
        } else {
            LayoutInflater.from(context).inflate(j.pull_to_refresh_header_horizontal, this);
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(i.fl_inner);
        this.f9554a = frameLayout;
        this.f9559f = (TextView) frameLayout.findViewById(i.pull_to_refresh_text);
        this.f9556c = (ProgressBar) this.f9554a.findViewById(i.pull_to_refresh_progress);
        this.f9560g = (TextView) this.f9554a.findViewById(i.pull_to_refresh_sub_text);
        this.f9555b = (ImageView) this.f9554a.findViewById(i.pull_to_refresh_image);
        this.f9557d = (TPPullToRefreshWheel) this.f9554a.findViewById(i.pull_to_refresh_wheel);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f9554a.getLayoutParams();
        int[] iArr = a.f9567b;
        if (iArr[mode.ordinal()] != 1) {
            layoutParams.gravity = orientation == PullToRefreshBase.Orientation.VERTICAL ? 80 : 5;
            this.f9563o = context.getString(l.pull_to_refresh_pull_label);
            this.f9564p = context.getString(l.pull_to_refresh_refreshing_label);
            this.f9565q = context.getString(l.pull_to_refresh_release_label);
        } else {
            layoutParams.gravity = orientation == PullToRefreshBase.Orientation.VERTICAL ? 48 : 3;
            this.f9563o = context.getString(l.pull_to_refresh_from_bottom_pull_label);
            this.f9564p = context.getString(l.pull_to_refresh_from_bottom_refreshing_label);
            this.f9565q = context.getString(l.pull_to_refresh_from_bottom_release_label);
        }
        int i11 = n.PullToRefresh_ptrHeaderBackground;
        if (typedArray.hasValue(i11) && (drawable = typedArray.getDrawable(i11)) != null) {
            c.b(this, drawable);
        }
        int i12 = n.PullToRefresh_ptrHeaderTextAppearance;
        if (typedArray.hasValue(i12)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i12, typedValue);
            setTextAppearance(typedValue.data);
        }
        int i13 = n.PullToRefresh_ptrSubHeaderTextAppearance;
        if (typedArray.hasValue(i13)) {
            TypedValue typedValue2 = new TypedValue();
            typedArray.getValue(i13, typedValue2);
            setSubTextAppearance(typedValue2.data);
        }
        int i14 = n.PullToRefresh_ptrHeaderTextColor;
        if (typedArray.hasValue(i14) && (colorStateList2 = typedArray.getColorStateList(i14)) != null) {
            setTextColor(colorStateList2);
        }
        int i15 = n.PullToRefresh_ptrHeaderSubTextColor;
        if (typedArray.hasValue(i15) && (colorStateList = typedArray.getColorStateList(i15)) != null) {
            setSubTextColor(colorStateList);
        }
        int i16 = n.PullToRefresh_ptrDrawable;
        Drawable drawable2 = typedArray.hasValue(i16) ? typedArray.getDrawable(i16) : null;
        if (iArr[mode.ordinal()] != 1) {
            int i17 = n.PullToRefresh_ptrDrawableStart;
            if (typedArray.hasValue(i17)) {
                drawable2 = typedArray.getDrawable(i17);
            } else {
                int i18 = n.PullToRefresh_ptrDrawableTop;
                if (typedArray.hasValue(i18)) {
                    b.a("ptrDrawableTop", "ptrDrawableStart");
                    drawable2 = typedArray.getDrawable(i18);
                }
            }
        } else {
            int i19 = n.PullToRefresh_ptrDrawableEnd;
            if (typedArray.hasValue(i19)) {
                drawable2 = typedArray.getDrawable(i19);
            } else {
                int i21 = n.PullToRefresh_ptrDrawableBottom;
                if (typedArray.hasValue(i21)) {
                    b.a("ptrDrawableBottom", "ptrDrawableEnd");
                    drawable2 = typedArray.getDrawable(i21);
                }
            }
        }
        setLoadingDrawable(drawable2 == null ? context.getResources().getDrawable(getDefaultDrawableResId()) : drawable2);
        k();
    }

    private void setSubHeaderText(CharSequence charSequence) {
        if (this.f9560g != null) {
            if (TextUtils.isEmpty(charSequence)) {
                this.f9560g.setVisibility(8);
                return;
            }
            this.f9560g.setText(charSequence);
            if (8 == this.f9560g.getVisibility()) {
                this.f9560g.setVisibility(0);
            }
        }
    }

    private void setSubTextAppearance(int i11) {
        TextView textView = this.f9560g;
        if (textView != null) {
            textView.setTextAppearance(getContext(), i11);
        }
    }

    private void setSubTextColor(ColorStateList colorStateList) {
        TextView textView = this.f9560g;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    private void setTextAppearance(int i11) {
        TextView textView = this.f9559f;
        if (textView != null) {
            textView.setTextAppearance(getContext(), i11);
        }
        TextView textView2 = this.f9560g;
        if (textView2 != null) {
            textView2.setTextAppearance(getContext(), i11);
        }
    }

    private void setTextColor(ColorStateList colorStateList) {
        TextView textView = this.f9559f;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.f9560g;
        if (textView2 != null) {
            textView2.setTextColor(colorStateList);
        }
    }

    public final void a() {
        if (this.f9559f.getVisibility() == 0) {
            this.f9559f.setVisibility(4);
        }
        if (this.f9556c.getVisibility() == 0) {
            this.f9556c.setVisibility(4);
        }
        if (this.f9555b.getVisibility() == 0) {
            this.f9555b.setVisibility(4);
        }
        if (this.f9560g.getVisibility() == 0) {
            this.f9560g.setVisibility(4);
        }
    }

    protected abstract void b(Drawable drawable);

    public final void c(float f11) {
        if (!this.f9558e) {
            d(f11);
        }
        float f12 = (f11 - 0.6f) / 0.39999998f;
        TPPullToRefreshWheel tPPullToRefreshWheel = this.f9557d;
        if (tPPullToRefreshWheel != null) {
            if (f11 < 0.6f) {
                tPPullToRefreshWheel.setInstantProgress(0.0f);
            } else if (f11 > 1.0f) {
                tPPullToRefreshWheel.setInstantProgress(1.0f);
            } else {
                tPPullToRefreshWheel.setInstantProgress(f12);
            }
        }
    }

    protected abstract void d(float f11);

    public final void e() {
        TextView textView = this.f9559f;
        if (textView != null) {
            textView.setText(this.f9563o);
        }
        f();
    }

    protected abstract void f();

    public final void g() {
        TextView textView = this.f9559f;
        if (textView != null) {
            textView.setText(this.f9564p);
        }
        if (this.f9558e) {
            ((AnimationDrawable) this.f9555b.getDrawable()).start();
        } else {
            h();
        }
        TextView textView2 = this.f9560g;
        if (textView2 != null) {
            if (TextUtils.isEmpty(textView2.getText())) {
                this.f9560g.setVisibility(8);
            } else {
                this.f9560g.setVisibility(0);
            }
        }
        TPPullToRefreshWheel tPPullToRefreshWheel = this.f9557d;
        if (tPPullToRefreshWheel != null) {
            tPPullToRefreshWheel.i();
        }
    }

    public final int getContentSize() {
        return a.f9566a[this.f9562k.ordinal()] != 1 ? this.f9554a.getHeight() : this.f9554a.getWidth();
    }

    protected abstract int getDefaultDrawableResId();

    protected abstract void h();

    public final void i() {
        TextView textView = this.f9559f;
        if (textView != null) {
            textView.setText(this.f9565q);
        }
        j();
    }

    protected abstract void j();

    public final void k() {
        TextView textView = this.f9559f;
        if (textView != null) {
            textView.setText(this.f9563o);
        }
        this.f9555b.setVisibility(0);
        if (this.f9558e) {
            ((AnimationDrawable) this.f9555b.getDrawable()).stop();
        } else {
            l();
        }
        TextView textView2 = this.f9560g;
        if (textView2 != null) {
            if (TextUtils.isEmpty(textView2.getText())) {
                this.f9560g.setVisibility(8);
            } else {
                this.f9560g.setVisibility(0);
            }
        }
        TPPullToRefreshWheel tPPullToRefreshWheel = this.f9557d;
        if (tPPullToRefreshWheel != null) {
            tPPullToRefreshWheel.j();
        }
    }

    protected abstract void l();

    public final void m() {
        if (4 == this.f9559f.getVisibility()) {
            this.f9559f.setVisibility(0);
        }
        if (4 == this.f9556c.getVisibility()) {
            this.f9556c.setVisibility(0);
        }
        if (4 == this.f9555b.getVisibility()) {
            this.f9555b.setVisibility(0);
        }
        if (4 == this.f9560g.getVisibility()) {
            this.f9560g.setVisibility(0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        Log.d("LoadingLayout", "loadinglayout onLayout innerLayout height = " + this.f9554a.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        Log.d("LoadingLayout", "loadinglayout onMeasure innerLayout height = " + this.f9554a.getHeight());
    }

    @Override // android.view.View
    protected void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        Log.d("LoadingLayout", "loadinglayout onSizeChanged innerLayout height = " + this.f9554a.getHeight());
    }

    public final void setHeaderWheelBarColor(int i11) {
        TPPullToRefreshWheel tPPullToRefreshWheel = this.f9557d;
        if (tPPullToRefreshWheel != null) {
            tPPullToRefreshWheel.setBarColor(i11);
        }
    }

    public final void setHeight(int i11) {
        getLayoutParams().height = i11;
        requestLayout();
    }

    @Override // com.handmark.pulltorefresh.library.a
    public void setLastUpdatedLabel(CharSequence charSequence) {
        setSubHeaderText(charSequence);
    }

    @Override // com.handmark.pulltorefresh.library.a
    public final void setLoadingDrawable(Drawable drawable) {
        this.f9555b.setImageDrawable(drawable);
        this.f9558e = drawable instanceof AnimationDrawable;
        b(drawable);
    }

    @Override // com.handmark.pulltorefresh.library.a
    public void setPullLabel(CharSequence charSequence) {
        this.f9563o = charSequence;
    }

    @Override // com.handmark.pulltorefresh.library.a
    public void setRefreshingLabel(CharSequence charSequence) {
        this.f9564p = charSequence;
    }

    @Override // com.handmark.pulltorefresh.library.a
    public void setReleaseLabel(CharSequence charSequence) {
        this.f9565q = charSequence;
    }

    public void setTextTypeface(Typeface typeface) {
        this.f9559f.setTypeface(typeface);
    }

    public final void setWidth(int i11) {
        getLayoutParams().width = i11;
        requestLayout();
    }
}
