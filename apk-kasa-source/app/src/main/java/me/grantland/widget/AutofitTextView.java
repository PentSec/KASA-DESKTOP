package me.grantland.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import me.grantland.widget.a;

/* JADX INFO: loaded from: classes8.dex */
public class AutofitTextView extends TextView implements a.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f82819a;

    public AutofitTextView(Context context) {
        super(context);
        b(context, null, 0);
    }

    private void b(Context context, AttributeSet attributeSet, int i11) {
        this.f82819a = a.f(this, attributeSet, i11).b(this);
    }

    public a getAutofitHelper() {
        return this.f82819a;
    }

    public float getMaxTextSize() {
        return this.f82819a.j();
    }

    public float getMinTextSize() {
        return this.f82819a.k();
    }

    public float getPrecision() {
        return this.f82819a.l();
    }

    @Override // android.widget.TextView
    public void setLines(int i11) {
        super.setLines(i11);
        a aVar = this.f82819a;
        if (aVar != null) {
            aVar.o(i11);
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i11) {
        super.setMaxLines(i11);
        a aVar = this.f82819a;
        if (aVar != null) {
            aVar.o(i11);
        }
    }

    public void setMaxTextSize(float f11) {
        this.f82819a.p(f11);
    }

    public void setMinTextSize(int i11) {
        this.f82819a.r(2, i11);
    }

    public void setPrecision(float f11) {
        this.f82819a.s(f11);
    }

    public void setSizeToFit() {
        setSizeToFit(true);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i11, float f11) {
        super.setTextSize(i11, f11);
        a aVar = this.f82819a;
        if (aVar != null) {
            aVar.w(i11, f11);
        }
    }

    public void setMaxTextSize(int i11, float f11) {
        this.f82819a.q(i11, f11);
    }

    public void setMinTextSize(int i11, float f11) {
        this.f82819a.r(i11, f11);
    }

    public void setSizeToFit(boolean z11) {
        this.f82819a.n(z11);
    }

    public AutofitTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet, 0);
    }

    public AutofitTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        b(context, attributeSet, i11);
    }

    @Override // me.grantland.widget.a.d
    public void a(float f11, float f12) {
    }
}
