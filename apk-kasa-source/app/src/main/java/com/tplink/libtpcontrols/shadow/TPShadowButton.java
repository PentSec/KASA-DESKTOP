package com.tplink.libtpcontrols.shadow;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import com.tplink.libtpcontrols.f;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import com.tplink.libtpcontrols.n;

/* JADX INFO: loaded from: classes6.dex */
public class TPShadowButton extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f69136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f69137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f69138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppCompatButton f69139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPShadowLayout f69140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f69141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f69142g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f69143i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f69144k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f69145o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f69146p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f69147q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f69148r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f69149s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f69150v;

    public TPShadowButton(Context context) {
        this(context, null, 0);
    }

    private void c(Context context, AttributeSet attributeSet) {
        View viewInflate = LayoutInflater.from(context).inflate(j.shadow_button_main, (ViewGroup) this, true);
        this.f69145o = viewInflate;
        this.f69139d = (AppCompatButton) viewInflate.findViewById(i.sb_button);
        this.f69140e = (TPShadowLayout) this.f69145o.findViewById(i.sb_shadow);
        this.f69149s = this.f69145o.findViewById(i.button_background_cover);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.TPShadowButton);
        this.f69139d.setBackground(typedArrayObtainStyledAttributes.getDrawable(n.TPShadowButton_sb_background));
        this.f69143i = typedArrayObtainStyledAttributes.getDimension(n.TPShadowButton_sb_shadow_radius, this.f69136a);
        this.f69144k = typedArrayObtainStyledAttributes.getDimension(n.TPShadowButton_sb_shadow_corner_radius, this.f69137b);
        this.f69141f = typedArrayObtainStyledAttributes.getColor(n.TPShadowButton_sb_shadow_color_normal, ContextCompat.getColor(context, f.common_tplink_teal));
        this.f69142g = typedArrayObtainStyledAttributes.getColor(n.TPShadowButton_sb_shadow_color_pressed, ContextCompat.getColor(context, f.common_tplink_teal_pressed));
        String string = typedArrayObtainStyledAttributes.getString(n.TPShadowButton_android_text);
        this.f69146p = string;
        this.f69139d.setText(string);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(n.TPShadowButton_android_textSize, this.f69138c);
        this.f69147q = dimensionPixelSize;
        this.f69139d.setTextSize(0, dimensionPixelSize);
        int color = typedArrayObtainStyledAttributes.getColor(n.TPShadowButton_android_textColor, ContextCompat.getColor(context, f.white));
        this.f69148r = color;
        this.f69139d.setTextColor(color);
        post(new Runnable() { // from class: e60.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f74967a.e();
            }
        });
        this.f69139d.setEnabled(isEnabled());
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        if (this.f69150v) {
            return;
        }
        this.f69140e.setShadowColor(this.f69142g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f69140e.getLayoutParams();
        layoutParams.topMargin = (int) this.f69143i;
        this.f69140e.setLayoutParams(layoutParams);
        this.f69140e.setShadowRadius(this.f69143i);
        this.f69140e.setShadowCornerRadius(this.f69144k);
        this.f69140e.setShadowColor(this.f69141f);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f69139d.getLayoutParams();
        layoutParams2.bottomMargin = (int) this.f69143i;
        this.f69139d.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f69149s.getLayoutParams();
        layoutParams3.bottomMargin = (int) this.f69143i;
        this.f69149s.setLayoutParams(layoutParams3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f69150v = false;
            postDelayed(new Runnable() { // from class: e60.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f74966a.d();
                }
            }, 200L);
        } else if (action == 1 || action == 3) {
            this.f69150v = true;
            this.f69140e.setShadowColor(this.f69141f);
            performClick();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f69139d.setEnabled(z11);
    }

    public void setText(int i11) {
        this.f69139d.setText(i11);
    }

    public TPShadowButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setText(CharSequence charSequence) {
        this.f69139d.setText(charSequence);
    }

    public TPShadowButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69136a = getResources().getDisplayMetrics().density * 6.0f;
        this.f69137b = getResources().getDisplayMetrics().density * 18.0f;
        this.f69138c = (int) (getResources().getDisplayMetrics().density * 18.0f);
        this.f69141f = -1;
        this.f69142g = -1;
        this.f69147q = 15;
        this.f69148r = -1;
        this.f69150v = false;
        c(context, attributeSet);
    }
}
