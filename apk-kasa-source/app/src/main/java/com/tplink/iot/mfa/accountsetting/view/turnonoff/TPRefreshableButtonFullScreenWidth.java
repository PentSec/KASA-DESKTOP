package com.tplink.iot.mfa.accountsetting.view.turnonoff;

import android.animation.AnimatorInflater;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.google.android.material.badge.BadgeDrawable;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public class TPRefreshableButtonFullScreenWidth extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LayoutInflater f46368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f46369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f46370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPCircleProgressBar f46371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f46372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f46373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f46374g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f46375i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f46376k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f46377o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f46378p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f46379q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f46380r;

    public TPRefreshableButtonFullScreenWidth(Context context) {
        this(context, null);
    }

    private void b(Context context, @Nullable AttributeSet attributeSet) {
        this.f46369b = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f46368a = layoutInflaterFrom;
        layoutInflaterFrom.inflate(R.layout.refreshable_button_full_screen, this);
        this.f46370c = (Button) findViewById(R.id.refreshablebutton_Button);
        TPCircleProgressBar tPCircleProgressBar = (TPCircleProgressBar) findViewById(R.id.refreshablebutton_TPCircleProgressBar);
        this.f46371d = tPCircleProgressBar;
        tPCircleProgressBar.setVisibility(8);
        this.f46371d.setProgressBarColor(ContextCompat.getColor(this.f46369b, R.color.white));
        this.f46370c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f46416a.d(view);
            }
        });
        setClickable(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.TPRefreshableButton);
        String string = typedArrayObtainStyledAttributes.getString(3);
        this.f46373f = string;
        this.f46370c.setText(string);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.f46374g);
        this.f46375i = dimensionPixelSize;
        this.f46370c.setTextSize(0, dimensionPixelSize);
        int color = typedArrayObtainStyledAttributes.getColor(1, ContextCompat.getColor(context, R.color.white));
        this.f46376k = color;
        this.f46370c.setTextColor(color);
        int i11 = typedArrayObtainStyledAttributes.getInt(2, this.f46377o);
        this.f46377o = i11;
        this.f46370c.setGravity(i11);
        this.f46378p = typedArrayObtainStyledAttributes.getDrawable(6);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        if (resourceId == 0) {
            this.f46370c.setStateListAnimator(new StateListAnimator());
        } else {
            this.f46370c.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, resourceId));
        }
        Drawable drawable = this.f46378p;
        if (drawable != null) {
            this.f46370c.setBackground(drawable);
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            this.f46370c.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(4, false));
        }
        this.f46379q = typedArrayObtainStyledAttributes.getLayoutDimension(8, -2);
        this.f46380r = typedArrayObtainStyledAttributes.getLayoutDimension(7, -2);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        if (this.f46371d.e()) {
            this.f46370c.setClickable(false);
        } else {
            e();
        }
        View.OnClickListener onClickListener = this.f46372e;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public boolean c() {
        return this.f46371d.e();
    }

    public void e() {
        this.f46370c.setText("");
        this.f46370c.setClickable(false);
        this.f46371d.setVisibility(0);
        this.f46371d.h();
        setClickable(false);
    }

    public void f() {
        this.f46371d.setVisibility(8);
        this.f46371d.i();
        this.f46370c.setText(this.f46373f);
        this.f46370c.setClickable(true);
        setClickable(true);
    }

    public Button getButton() {
        return this.f46370c;
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f46370c.setEnabled(z11);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f46372e = onClickListener;
    }

    public void setText(CharSequence charSequence) {
        this.f46373f = charSequence;
        this.f46370c.setText(charSequence);
    }

    public TPRefreshableButtonFullScreenWidth(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public TPRefreshableButtonFullScreenWidth(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f46368a = null;
        this.f46369b = null;
        this.f46370c = null;
        this.f46371d = null;
        this.f46372e = null;
        this.f46373f = "";
        this.f46374g = (int) (getResources().getDisplayMetrics().density * 18.0f);
        this.f46375i = 15;
        this.f46376k = -1;
        this.f46377o = BadgeDrawable.TOP_START;
        this.f46378p = null;
        this.f46379q = 0;
        this.f46380r = 0;
        b(context, attributeSet);
    }
}
