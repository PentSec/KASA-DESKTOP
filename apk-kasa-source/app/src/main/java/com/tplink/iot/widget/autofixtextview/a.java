package com.tplink.iot.widget.autofixtextview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.SingleLineTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: AutofitHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f62836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextPaint f62837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f62838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f62839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f62840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f62841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f62842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f62843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f62844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<d> f62845j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextWatcher f62846k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View.OnLayoutChangeListener f62847l;

    /* JADX INFO: compiled from: AutofitHelper.java */
    private class b implements View.OnLayoutChangeListener {
        private b() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            a.this.c();
        }
    }

    /* JADX INFO: compiled from: AutofitHelper.java */
    public interface d {
        void a(float f11, float f12);
    }

    private a(TextView textView) {
        this.f62846k = new c();
        this.f62847l = new b();
        float f11 = textView.getContext().getResources().getDisplayMetrics().scaledDensity;
        this.f62836a = textView;
        this.f62837b = new TextPaint();
        v(textView.getTextSize());
        this.f62839d = i(textView);
        this.f62840e = f11 * 8.0f;
        this.f62841f = this.f62838c;
        this.f62842g = 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        float textSize = this.f62836a.getTextSize();
        this.f62844i = true;
        d(this.f62836a, this.f62837b, this.f62841f, this.f62840e, this.f62839d, this.f62842g);
        this.f62844i = false;
        float textSize2 = this.f62836a.getTextSize();
        if (textSize2 != textSize) {
            m(textSize2, textSize);
        }
    }

    private static void d(TextView textView, TextPaint textPaint, float f11, float f12, int i11, float f13) {
        int width;
        float textSize = textView.getTextSize();
        if (i11 <= 0 || i11 == Integer.MAX_VALUE || (width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight()) <= 0) {
            return;
        }
        CharSequence text = textView.getText();
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (transformationMethod != null) {
            text = transformationMethod.getTransformation(text, textView);
        }
        Context context = textView.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        DisplayMetrics displayMetrics = system.getDisplayMetrics();
        if (textSize >= f11) {
            textSize = f11;
        }
        textPaint.set(textView.getPaint());
        textPaint.setTextSize(textSize);
        if ((i11 == 1 && textPaint.measureText(text, 0, text.length()) > width) || h(text, textPaint, textSize, width, displayMetrics) > i11) {
            textSize = g(text, textPaint, width, i11, 0.0f, f11, f13, displayMetrics);
            if (textSize < f12) {
                textSize = f12;
            }
        }
        textView.setTextSize(0, textSize);
    }

    public static a e(TextView textView, AttributeSet attributeSet, int i11) {
        a aVar = new a(textView);
        boolean z11 = true;
        if (attributeSet != null) {
            Context context = textView.getContext();
            int iK = (int) aVar.k();
            float fL = aVar.l();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.AutofitTextView, i11, 0);
            boolean z12 = typedArrayObtainStyledAttributes.getBoolean(2, true);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, iK);
            float f11 = typedArrayObtainStyledAttributes.getFloat(1, fL);
            typedArrayObtainStyledAttributes.recycle();
            aVar.r(0, dimensionPixelSize).s(f11);
            z11 = z12;
        }
        aVar.n(z11);
        return aVar;
    }

    public static a f(TextView textView, AttributeSet attributeSet, int i11) {
        a aVar = new a(textView);
        boolean z11 = true;
        if (attributeSet != null) {
            Context context = textView.getContext();
            int iK = (int) aVar.k();
            float fL = aVar.l();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.AutofitRadioButton, i11, 0);
            boolean z12 = typedArrayObtainStyledAttributes.getBoolean(2, true);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, iK);
            float f11 = typedArrayObtainStyledAttributes.getFloat(1, fL);
            typedArrayObtainStyledAttributes.recycle();
            aVar.r(0, dimensionPixelSize).s(f11);
            z11 = z12;
        }
        aVar.n(z11);
        return aVar;
    }

    private static float g(CharSequence charSequence, TextPaint textPaint, float f11, int i11, float f12, float f13, float f14, DisplayMetrics displayMetrics) {
        StaticLayout staticLayout;
        int lineCount;
        float fMeasureText;
        float f15 = (f12 + f13) / 2.0f;
        textPaint.setTextSize(TypedValue.applyDimension(0, f15, displayMetrics));
        if (i11 != 1) {
            staticLayout = new StaticLayout(charSequence, textPaint, (int) f11, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            lineCount = staticLayout.getLineCount();
        } else {
            staticLayout = null;
            lineCount = 1;
        }
        if (lineCount > i11) {
            return f13 - f12 < f14 ? f12 : g(charSequence, textPaint, f11, i11, f12, f15, f14, displayMetrics);
        }
        if (lineCount < i11) {
            return g(charSequence, textPaint, f11, i11, f15, f13, f14, displayMetrics);
        }
        if (i11 == 1) {
            fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            float lineWidth = 0.0f;
            for (int i12 = 0; i12 < lineCount; i12++) {
                if (staticLayout.getLineWidth(i12) > lineWidth) {
                    lineWidth = staticLayout.getLineWidth(i12);
                }
            }
            fMeasureText = lineWidth;
        }
        return f13 - f12 < f14 ? f12 : fMeasureText > f11 ? g(charSequence, textPaint, f11, i11, f12, f15, f14, displayMetrics) : fMeasureText < f11 ? g(charSequence, textPaint, f11, i11, f15, f13, f14, displayMetrics) : f15;
    }

    private static int h(CharSequence charSequence, TextPaint textPaint, float f11, float f12, DisplayMetrics displayMetrics) {
        textPaint.setTextSize(TypedValue.applyDimension(0, f11, displayMetrics));
        return new StaticLayout(charSequence, textPaint, (int) f12, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount();
    }

    private static int i(TextView textView) {
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (transformationMethod == null || !(transformationMethod instanceof SingleLineTransformationMethod)) {
            return textView.getMaxLines();
        }
        return 1;
    }

    private void m(float f11, float f12) {
        ArrayList<d> arrayList = this.f62845j;
        if (arrayList == null) {
            return;
        }
        Iterator<d> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a(f11, f12);
        }
    }

    private void t(float f11) {
        if (f11 != this.f62841f) {
            this.f62841f = f11;
            c();
        }
    }

    private void u(float f11) {
        if (f11 != this.f62840e) {
            this.f62840e = f11;
            c();
        }
    }

    private void v(float f11) {
        if (this.f62838c != f11) {
            this.f62838c = f11;
        }
    }

    public a b(d dVar) {
        if (this.f62845j == null) {
            this.f62845j = new ArrayList<>();
        }
        this.f62845j.add(dVar);
        return this;
    }

    public float j() {
        return this.f62841f;
    }

    public float k() {
        return this.f62840e;
    }

    public float l() {
        return this.f62842g;
    }

    public a n(boolean z11) {
        if (this.f62843h != z11) {
            this.f62843h = z11;
            if (z11) {
                this.f62836a.addTextChangedListener(this.f62846k);
                this.f62836a.addOnLayoutChangeListener(this.f62847l);
                c();
            } else {
                this.f62836a.removeTextChangedListener(this.f62846k);
                this.f62836a.removeOnLayoutChangeListener(this.f62847l);
                this.f62836a.setTextSize(0, this.f62838c);
            }
        }
        return this;
    }

    public a o(int i11) {
        if (this.f62839d != i11) {
            this.f62839d = i11;
            c();
        }
        return this;
    }

    public a p(float f11) {
        return q(2, f11);
    }

    public a q(int i11, float f11) {
        Context context = this.f62836a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        t(TypedValue.applyDimension(i11, f11, system.getDisplayMetrics()));
        return this;
    }

    public a r(int i11, float f11) {
        Context context = this.f62836a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        u(TypedValue.applyDimension(i11, f11, system.getDisplayMetrics()));
        return this;
    }

    public a s(float f11) {
        if (this.f62842g != f11) {
            this.f62842g = f11;
            c();
        }
        return this;
    }

    public void w(int i11, float f11) {
        if (this.f62844i) {
            return;
        }
        Context context = this.f62836a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        v(TypedValue.applyDimension(i11, f11, system.getDisplayMetrics()));
    }

    /* JADX INFO: compiled from: AutofitHelper.java */
    private class c implements TextWatcher {
        private c() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            a.this.c();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
