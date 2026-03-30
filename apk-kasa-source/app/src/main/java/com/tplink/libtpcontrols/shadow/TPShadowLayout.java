package com.tplink.libtpcontrols.shadow;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import com.hitomi.cslibrary.base.view.CornerShadowView;
import com.hitomi.cslibrary.base.view.EdgeShadowView;
import com.tplink.libtpcontrols.f;
import com.tplink.libtpcontrols.n;
import e60.c;
import qb0.a;

/* JADX INFO: loaded from: classes6.dex */
public class TPShadowLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f69151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f69152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f69153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f69154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EdgeShadowView f69155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EdgeShadowView f69156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EdgeShadowView f69157g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EdgeShadowView f69158i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CornerShadowView f69159k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CornerShadowView f69160o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CornerShadowView f69161p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CornerShadowView f69162q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int[] f69163r;

    public TPShadowLayout(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        e();
        g();
        i();
        k();
        h();
        l();
        j();
        f();
    }

    private void d() {
        this.f69163r[0] = ColorUtils.setAlphaComponent(this.f69153c, 255);
        this.f69163r[1] = ColorUtils.setAlphaComponent(this.f69153c, 128);
        this.f69163r[2] = ColorUtils.setAlphaComponent(this.f69153c, 0);
    }

    private void e() {
        this.f69155e = new EdgeShadowView.b().b(this.f69154d).e(this.f69163r).c(this.f69152b).f(this.f69151a).g(getWidth() - ((this.f69151a + this.f69152b) * 2.0f)).d(8).a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int height = getHeight();
        float f11 = this.f69151a;
        layoutParams.topMargin = height - ((int) f11);
        layoutParams.leftMargin = (int) (f11 + this.f69152b);
        addView(this.f69155e, layoutParams);
    }

    private void f() {
        this.f69162q = new CornerShadowView.b().b(this.f69154d).e(this.f69163r).f(this.f69151a).c(this.f69152b).d(128).a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = getHeight() - ((int) (this.f69151a + this.f69152b));
        addView(this.f69162q, layoutParams);
    }

    private void g() {
        this.f69157g = new EdgeShadowView.b().b(this.f69154d).e(this.f69163r).c(this.f69152b).f(this.f69151a).g(getHeight() - ((this.f69151a + this.f69152b) * 2.0f)).d(1).a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        float f11 = this.f69151a;
        float f12 = this.f69152b;
        layoutParams.topMargin = (int) (f11 + f12);
        layoutParams.bottomMargin = (int) (f11 + f12);
        addView(this.f69157g, layoutParams);
    }

    private void h() {
        this.f69159k = new CornerShadowView.b().b(this.f69154d).e(this.f69163r).f(this.f69151a).c(this.f69152b).d(16).a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = 0;
        layoutParams.leftMargin = 0;
        addView(this.f69159k, layoutParams);
    }

    private void i() {
        this.f69158i = new EdgeShadowView.b().b(this.f69154d).e(this.f69163r).c(this.f69152b).f(this.f69151a).g(getHeight() - ((this.f69151a + this.f69152b) * 2.0f)).d(4).a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = (int) (this.f69151a + this.f69152b);
        layoutParams.leftMargin = getWidth() - ((int) this.f69151a);
        addView(this.f69158i, layoutParams);
    }

    private void j() {
        this.f69161p = new CornerShadowView.b().b(this.f69154d).e(this.f69163r).f(this.f69151a).c(this.f69152b).d(64).a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = getHeight() - ((int) (this.f69151a + this.f69152b));
        layoutParams.leftMargin = getWidth() - ((int) (this.f69151a + this.f69152b));
        addView(this.f69161p, layoutParams);
    }

    private void k() {
        a.e("TPShadowLayout getWidth = " + getWidth());
        this.f69156f = new EdgeShadowView.b().b(this.f69154d).e(this.f69163r).c(this.f69152b).f(this.f69151a).g(((float) getWidth()) - ((this.f69151a + this.f69152b) * 2.0f)).d(2).a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = 0;
        layoutParams.leftMargin = (int) (this.f69151a + this.f69152b);
        addView(this.f69156f, layoutParams);
    }

    private void l() {
        this.f69160o = new CornerShadowView.b().b(this.f69154d).e(this.f69163r).f(this.f69151a).c(this.f69152b).d(32).a();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = 0;
        layoutParams.leftMargin = getWidth() - ((int) (this.f69151a + this.f69152b));
        addView(this.f69160o, layoutParams);
    }

    private void m(Context context, AttributeSet attributeSet) {
        this.f69154d = context;
        this.f69153c = ContextCompat.getColor(context, f.common_tplink_teal);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = this.f69154d.obtainStyledAttributes(attributeSet, n.TPShadowLayout);
            this.f69151a = typedArrayObtainStyledAttributes.getDimension(n.TPShadowLayout_sl_shadow_radius, this.f69151a);
            this.f69152b = typedArrayObtainStyledAttributes.getDimension(n.TPShadowLayout_sl_shadow_corner_radius, this.f69152b);
            this.f69153c = typedArrayObtainStyledAttributes.getColor(n.TPShadowLayout_sl_shadow_color, this.f69153c);
            typedArrayObtainStyledAttributes.recycle();
        }
        d();
        post(new c(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.f69157g.setShadowColors(this.f69163r);
        this.f69156f.setShadowColors(this.f69163r);
        this.f69158i.setShadowColors(this.f69163r);
        this.f69155e.setShadowColors(this.f69163r);
        this.f69159k.setShadowColors(this.f69163r);
        this.f69160o.setShadowColors(this.f69163r);
        this.f69161p.setShadowColors(this.f69163r);
        this.f69162q.setShadowColors(this.f69163r);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
    }

    public void setShadowColor(int i11) {
        this.f69153c = i11;
        d();
        post(new Runnable() { // from class: e60.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f74969a.n();
            }
        });
    }

    public void setShadowCornerRadius(float f11) {
        this.f69152b = f11;
        removeAllViews();
        requestLayout();
        post(new c(this));
    }

    public void setShadowRadius(float f11) {
        this.f69151a = f11;
        removeAllViews();
        requestLayout();
        post(new c(this));
    }

    public TPShadowLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPShadowLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        this.f69151a = 9.0f;
        this.f69152b = 0.0f;
        this.f69153c = -1;
        this.f69154d = null;
        this.f69155e = null;
        this.f69156f = null;
        this.f69157g = null;
        this.f69158i = null;
        this.f69159k = null;
        this.f69160o = null;
        this.f69161p = null;
        this.f69162q = null;
        this.f69163r = new int[3];
        m(context, attributeSet);
    }
}
