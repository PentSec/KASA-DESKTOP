package com.tplink.libtpcontrols.tprefreshablebutton;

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
import com.tplink.libtpcontrols.f;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.n;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;

/* JADX INFO: loaded from: classes6.dex */
public class TPRefreshableButton extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LayoutInflater f69314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f69315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f69316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPCircleProgressBar f69317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f69318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f69319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f69320g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f69321i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f69322k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f69323o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f69324p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f69325q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f69326r;

    public TPRefreshableButton(Context context) {
        this(context, null);
    }

    private void c(Context context, @Nullable AttributeSet attributeSet) {
        this.f69315b = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f69314a = layoutInflaterFrom;
        layoutInflaterFrom.inflate(j.refreshable_button, this);
        this.f69316c = (Button) findViewById(i.refreshablebutton_Button);
        TPCircleProgressBar tPCircleProgressBar = (TPCircleProgressBar) findViewById(i.refreshablebutton_TPCircleProgressBar);
        this.f69317d = tPCircleProgressBar;
        tPCircleProgressBar.setVisibility(8);
        TPCircleProgressBar tPCircleProgressBar2 = this.f69317d;
        Context context2 = this.f69315b;
        int i11 = f.white;
        tPCircleProgressBar2.setProgressBarColor(ContextCompat.getColor(context2, i11));
        this.f69316c.setOnClickListener(new View.OnClickListener() { // from class: h60.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f77053a.e(view);
            }
        });
        setClickable(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPRefreshableButton);
        String string = typedArrayObtainStyledAttributes.getString(n.TPRefreshableButton_android_text);
        this.f69319f = string;
        this.f69316c.setText(string);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.TPRefreshableButton_android_textSize, this.f69320g);
        this.f69321i = dimensionPixelSize;
        this.f69316c.setTextSize(0, dimensionPixelSize);
        int color = typedArrayObtainStyledAttributes.getColor(n.TPRefreshableButton_android_textColor, ContextCompat.getColor(context, i11));
        this.f69322k = color;
        this.f69316c.setTextColor(color);
        int i12 = typedArrayObtainStyledAttributes.getInt(n.TPRefreshableButton_android_gravity, this.f69323o);
        this.f69323o = i12;
        this.f69316c.setGravity(i12);
        this.f69324p = typedArrayObtainStyledAttributes.getDrawable(n.TPRefreshableButton_button_background);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(n.TPRefreshableButton_android_stateListAnimator, 0);
        if (resourceId == 0) {
            this.f69316c.setStateListAnimator(new StateListAnimator());
        } else {
            this.f69316c.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, resourceId));
        }
        Drawable drawable = this.f69324p;
        if (drawable != null) {
            this.f69316c.setBackground(drawable);
        }
        int i13 = n.TPRefreshableButton_android_textAllCaps;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            this.f69316c.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(i13, false));
        }
        this.f69325q = typedArrayObtainStyledAttributes.getLayoutDimension(n.TPRefreshableButton_button_width, -2);
        this.f69326r = typedArrayObtainStyledAttributes.getLayoutDimension(n.TPRefreshableButton_button_height, -2);
        typedArrayObtainStyledAttributes.recycle();
        post(new Runnable() { // from class: h60.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f77054a.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        if (this.f69317d.e()) {
            this.f69316c.setClickable(false);
        } else {
            g();
        }
        View.OnClickListener onClickListener = this.f69318e;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f69316c.getLayoutParams();
        layoutParams.setMarginStart(this.f69316c.getCompoundPaddingStart());
        layoutParams.setMarginEnd(this.f69316c.getCompoundPaddingEnd());
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = this.f69316c.getCompoundPaddingTop();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.f69316c.getCompoundPaddingBottom();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = this.f69325q;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = this.f69326r;
        this.f69316c.setLayoutParams(layoutParams);
    }

    public boolean d() {
        return this.f69317d.e();
    }

    public void g() {
        this.f69316c.setText("");
        this.f69316c.setClickable(false);
        this.f69317d.setVisibility(0);
        this.f69317d.h();
        setClickable(false);
    }

    public Button getButton() {
        return this.f69316c;
    }

    public void h() {
        this.f69317d.setVisibility(8);
        this.f69317d.i();
        this.f69316c.setText(this.f69319f);
        this.f69316c.setClickable(true);
        setClickable(true);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f69316c.setEnabled(z11);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f69318e = onClickListener;
    }

    public void setText(CharSequence charSequence) {
        this.f69319f = charSequence;
        this.f69316c.setText(charSequence);
    }

    public TPRefreshableButton(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public TPRefreshableButton(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69314a = null;
        this.f69315b = null;
        this.f69316c = null;
        this.f69317d = null;
        this.f69318e = null;
        this.f69319f = "";
        this.f69320g = (int) (getResources().getDisplayMetrics().density * 18.0f);
        this.f69321i = 15;
        this.f69322k = -1;
        this.f69323o = BadgeDrawable.TOP_START;
        this.f69324p = null;
        this.f69325q = 0;
        this.f69326r = 0;
        c(context, attributeSet);
    }
}
