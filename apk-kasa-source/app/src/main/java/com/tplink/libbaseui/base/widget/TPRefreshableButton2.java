package com.tplink.libbaseui.base.widget;

import android.animation.AnimatorInflater;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;

/* JADX INFO: loaded from: classes6.dex */
public class TPRefreshableButton2 extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LayoutInflater f64739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f64740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f64741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LottieAnimationView f64742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPCircleProgressBar f64743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnClickListener f64744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f64745g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f64746i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f64747k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f64748o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f64749p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f64750q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f64751r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f64752s;

    public TPRefreshableButton2(Context context) {
        this(context, null);
    }

    private void c(Context context, @Nullable AttributeSet attributeSet) {
        this.f64740b = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f64739a = layoutInflaterFrom;
        layoutInflaterFrom.inflate(rz.g.refreshable_button2, this);
        this.f64741c = (Button) findViewById(rz.f.refreshablebutton_Button);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(rz.f.refreshablebutton_LottieAnimationView);
        this.f64742d = lottieAnimationView;
        lottieAnimationView.setVisibility(8);
        TPCircleProgressBar tPCircleProgressBar = (TPCircleProgressBar) findViewById(rz.f.refreshablebutton_TPCircleProgressBar);
        this.f64743e = tPCircleProgressBar;
        tPCircleProgressBar.setVisibility(8);
        TPCircleProgressBar tPCircleProgressBar2 = this.f64743e;
        Context context2 = this.f64740b;
        int i11 = rz.d.white;
        tPCircleProgressBar2.setProgressBarColor(ContextCompat.getColor(context2, i11));
        this.f64741c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libbaseui.base.widget.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f65255a.e(view);
            }
        });
        setClickable(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rz.k.TPRefreshableButton);
        String string = typedArrayObtainStyledAttributes.getString(rz.k.TPRefreshableButton_android_text);
        this.f64745g = string;
        this.f64741c.setText(string);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(rz.k.TPRefreshableButton_android_textSize, this.f64746i);
        this.f64747k = dimensionPixelSize;
        this.f64741c.setTextSize(0, dimensionPixelSize);
        int color = typedArrayObtainStyledAttributes.getColor(rz.k.TPRefreshableButton_android_textColor, ContextCompat.getColor(context, i11));
        this.f64748o = color;
        this.f64741c.setTextColor(color);
        int i12 = typedArrayObtainStyledAttributes.getInt(rz.k.TPRefreshableButton_android_gravity, this.f64749p);
        this.f64749p = i12;
        this.f64741c.setGravity(i12);
        this.f64750q = typedArrayObtainStyledAttributes.getDrawable(rz.k.TPRefreshableButton_button_background);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(rz.k.TPRefreshableButton_android_stateListAnimator, 0);
        if (resourceId == 0) {
            this.f64741c.setStateListAnimator(new StateListAnimator());
        } else {
            this.f64741c.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, resourceId));
        }
        Drawable drawable = this.f64750q;
        if (drawable != null) {
            this.f64741c.setBackground(drawable);
        }
        int i13 = rz.k.TPRefreshableButton_android_textAllCaps;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            this.f64741c.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(i13, false));
        }
        this.f64751r = typedArrayObtainStyledAttributes.getLayoutDimension(rz.k.TPRefreshableButton_button_width, -2);
        this.f64752s = typedArrayObtainStyledAttributes.getLayoutDimension(rz.k.TPRefreshableButton_button_height, -2);
        typedArrayObtainStyledAttributes.recycle();
        post(new Runnable() { // from class: com.tplink.libbaseui.base.widget.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f65256a.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        if (com.tplink.libbaseui.base.core.m.i() ? this.f64743e.e() : this.f64742d.getVisibility() == 0) {
            this.f64741c.setClickable(false);
        } else {
            g();
        }
        View.OnClickListener onClickListener = this.f64744f;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f64741c.getLayoutParams();
        layoutParams.setMarginStart(this.f64741c.getCompoundPaddingStart());
        layoutParams.setMarginEnd(this.f64741c.getCompoundPaddingEnd());
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.f64741c.getCompoundPaddingTop();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.f64741c.getCompoundPaddingBottom();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = this.f64751r;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = this.f64752s;
        this.f64741c.setLayoutParams(layoutParams);
    }

    public boolean d() {
        return com.tplink.libbaseui.base.core.m.i() ? this.f64743e.e() : this.f64742d.getVisibility() == 0;
    }

    public void g() {
        this.f64741c.setText("");
        this.f64741c.setClickable(false);
        if (com.tplink.libbaseui.base.core.m.i()) {
            this.f64743e.setVisibility(0);
            this.f64743e.h();
        } else {
            this.f64742d.setVisibility(0);
        }
        setEnabled(false);
    }

    public Button getButton() {
        return this.f64741c;
    }

    public void h() {
        if (com.tplink.libbaseui.base.core.m.i()) {
            this.f64743e.setVisibility(8);
            this.f64743e.i();
        } else {
            this.f64742d.setVisibility(8);
        }
        this.f64741c.setText(this.f64745g);
        this.f64741c.setClickable(true);
        setEnabled(true);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f64741c.setEnabled(z11);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f64744f = onClickListener;
    }

    public void setText(CharSequence charSequence) {
        this.f64745g = charSequence;
        this.f64741c.setText(charSequence);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        if ((i11 == 8 || i11 == 4) && d()) {
            h();
        }
        super.setVisibility(i11);
    }

    public TPRefreshableButton2(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public TPRefreshableButton2(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64739a = null;
        this.f64740b = null;
        this.f64741c = null;
        this.f64742d = null;
        this.f64743e = null;
        this.f64744f = null;
        this.f64745g = "";
        this.f64746i = (int) (getResources().getDisplayMetrics().density * 18.0f);
        this.f64747k = 15;
        this.f64748o = -1;
        this.f64749p = BadgeDrawable.TOP_START;
        this.f64750q = null;
        this.f64751r = 0;
        this.f64752s = 0;
        c(context, attributeSet);
    }
}
