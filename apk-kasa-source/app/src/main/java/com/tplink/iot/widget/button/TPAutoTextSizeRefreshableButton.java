package com.tplink.iot.widget.button;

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
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;
import oo.b;

/* JADX INFO: loaded from: classes6.dex */
public class TPAutoTextSizeRefreshableButton extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LayoutInflater f62858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f62859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f62860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPCircleProgressBar f62861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f62862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f62863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f62864g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62865i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f62866k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f62867o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f62868p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f62869q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f62870r;

    public TPAutoTextSizeRefreshableButton(Context context) {
        this(context, null);
    }

    private void c(Context context, @Nullable AttributeSet attributeSet) {
        this.f62859b = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f62858a = layoutInflaterFrom;
        layoutInflaterFrom.inflate(R.layout.auto_text_size_refreshable_button, this);
        this.f62860c = (Button) findViewById(R.id.refreshablebutton_Button);
        TPCircleProgressBar tPCircleProgressBar = (TPCircleProgressBar) findViewById(R.id.refreshablebutton_TPCircleProgressBar);
        this.f62861d = tPCircleProgressBar;
        tPCircleProgressBar.setVisibility(8);
        this.f62861d.setProgressBarColor(ContextCompat.getColor(this.f62859b, R.color.white));
        this.f62860c.setOnClickListener(new View.OnClickListener() { // from class: gz.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76800a.d(view);
            }
        });
        setClickable(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.TPRefreshableButton);
        String string = typedArrayObtainStyledAttributes.getString(3);
        this.f62863f = string;
        this.f62860c.setText(string);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.f62864g);
        this.f62865i = dimensionPixelSize;
        this.f62860c.setTextSize(0, dimensionPixelSize);
        int color = typedArrayObtainStyledAttributes.getColor(1, ContextCompat.getColor(context, R.color.white));
        this.f62866k = color;
        this.f62860c.setTextColor(color);
        int i11 = typedArrayObtainStyledAttributes.getInt(2, this.f62867o);
        this.f62867o = i11;
        this.f62860c.setGravity(i11);
        this.f62868p = typedArrayObtainStyledAttributes.getDrawable(6);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        if (resourceId == 0) {
            this.f62860c.setStateListAnimator(new StateListAnimator());
        } else {
            this.f62860c.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, resourceId));
        }
        Drawable drawable = this.f62868p;
        if (drawable != null) {
            this.f62860c.setBackground(drawable);
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            this.f62860c.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(4, false));
        }
        this.f62869q = typedArrayObtainStyledAttributes.getLayoutDimension(8, -2);
        this.f62870r = typedArrayObtainStyledAttributes.getLayoutDimension(7, -2);
        typedArrayObtainStyledAttributes.recycle();
        post(new Runnable() { // from class: gz.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f76801a.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        if (this.f62861d.e()) {
            this.f62860c.setClickable(false);
        } else {
            f();
        }
        View.OnClickListener onClickListener = this.f62862e;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f62860c.getLayoutParams();
        layoutParams.setMarginStart(this.f62860c.getCompoundPaddingStart());
        layoutParams.setMarginEnd(this.f62860c.getCompoundPaddingEnd());
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.f62860c.getCompoundPaddingTop();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.f62860c.getCompoundPaddingBottom();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = this.f62869q;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = this.f62870r;
        this.f62860c.setLayoutParams(layoutParams);
    }

    public void f() {
        this.f62860c.setText("");
        this.f62860c.setClickable(false);
        this.f62861d.setVisibility(0);
        this.f62861d.h();
        setClickable(false);
    }

    public void g() {
        this.f62861d.setVisibility(8);
        this.f62861d.i();
        this.f62860c.setText(this.f62863f);
        this.f62860c.setClickable(true);
        setClickable(true);
    }

    public Button getButton() {
        return this.f62860c;
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f62860c.setEnabled(z11);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f62862e = onClickListener;
    }

    public void setText(CharSequence charSequence) {
        this.f62863f = charSequence;
        this.f62860c.setText(charSequence);
    }

    public TPAutoTextSizeRefreshableButton(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public TPAutoTextSizeRefreshableButton(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62858a = null;
        this.f62859b = null;
        this.f62860c = null;
        this.f62861d = null;
        this.f62862e = null;
        this.f62863f = "";
        this.f62864g = (int) (getResources().getDisplayMetrics().density * 18.0f);
        this.f62865i = 15;
        this.f62866k = -1;
        this.f62867o = BadgeDrawable.TOP_START;
        this.f62868p = null;
        this.f62869q = 0;
        this.f62870r = 0;
        c(context, attributeSet);
    }
}
