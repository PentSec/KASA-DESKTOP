package net.lucode.hackware.magicindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import ng0.a;

/* JADX INFO: loaded from: classes8.dex */
public class MagicIndicator extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f83333a;

    public MagicIndicator(Context context) {
        super(context);
    }

    public void a(int i11) {
        a aVar = this.f83333a;
        if (aVar != null) {
            aVar.onPageScrollStateChanged(i11);
        }
    }

    public void b(int i11, float f11, int i12) {
        a aVar = this.f83333a;
        if (aVar != null) {
            aVar.onPageScrolled(i11, f11, i12);
        }
    }

    public void c(int i11) {
        a aVar = this.f83333a;
        if (aVar != null) {
            aVar.onPageSelected(i11);
        }
    }

    public a getNavigator() {
        return this.f83333a;
    }

    public void setNavigator(a aVar) {
        a aVar2 = this.f83333a;
        if (aVar2 == aVar) {
            return;
        }
        if (aVar2 != null) {
            aVar2.f();
        }
        this.f83333a = aVar;
        removeAllViews();
        if (this.f83333a instanceof View) {
            addView((View) this.f83333a, new FrameLayout.LayoutParams(-1, -1));
            this.f83333a.e();
        }
    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
