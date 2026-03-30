package com.tplink.iot.widget.autofixtextview;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.tplink.iot.widget.autofixtextview.a;

/* JADX INFO: loaded from: classes6.dex */
public class AutofitTextView extends AppCompatTextView implements a.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f62835a;

    public AutofitTextView(Context context) {
        super(context);
        b(context, null, 0);
    }

    private void b(Context context, AttributeSet attributeSet, int i11) {
        this.f62835a = a.e(this, attributeSet, i11).b(this);
    }

    public a getAutofitHelper() {
        return this.f62835a;
    }

    public float getMaxTextSize() {
        return this.f62835a.j();
    }

    public float getMinTextSize() {
        return this.f62835a.k();
    }

    public float getPrecision() {
        return this.f62835a.l();
    }

    @Override // android.widget.TextView
    public void setLines(int i11) {
        super.setLines(i11);
        a aVar = this.f62835a;
        if (aVar != null) {
            aVar.o(i11);
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i11) {
        super.setMaxLines(i11);
        a aVar = this.f62835a;
        if (aVar != null) {
            aVar.o(i11);
        }
    }

    public void setMaxTextSize(float f11) {
        this.f62835a.p(f11);
    }

    public void setMinTextSize(int i11) {
        this.f62835a.r(2, i11);
    }

    public void setPrecision(float f11) {
        this.f62835a.s(f11);
    }

    public void setSizeToFit() {
        setSizeToFit(true);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int i11, float f11) {
        super.setTextSize(i11, f11);
        a aVar = this.f62835a;
        if (aVar != null) {
            aVar.w(i11, f11);
        }
    }

    public void setMaxTextSize(int i11, float f11) {
        this.f62835a.q(i11, f11);
    }

    public void setMinTextSize(int i11, float f11) {
        this.f62835a.r(i11, f11);
    }

    public void setSizeToFit(boolean z11) {
        this.f62835a.n(z11);
    }

    public AutofitTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet, 0);
    }

    public AutofitTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        b(context, attributeSet, i11);
    }

    @Override // com.tplink.iot.widget.autofixtextview.a.d
    public void a(float f11, float f12) {
    }
}
