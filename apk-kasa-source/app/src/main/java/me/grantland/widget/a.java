package me.grantland.widget;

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
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f82820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextPaint f82821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f82822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f82824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f82825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f82826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f82827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f82828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<d> f82829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextWatcher f82830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View.OnLayoutChangeListener f82831l;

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
        this.f82830k = new c();
        this.f82831l = new b();
        float f11 = textView.getContext().getResources().getDisplayMetrics().scaledDensity;
        this.f82820a = textView;
        this.f82821b = new TextPaint();
        v(textView.getTextSize());
        this.f82823d = i(textView);
        this.f82824e = f11 * 8.0f;
        this.f82825f = this.f82822c;
        this.f82826g = 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        float textSize = this.f82820a.getTextSize();
        this.f82828i = true;
        d(this.f82820a, this.f82821b, this.f82824e, this.f82825f, this.f82823d, this.f82826g);
        this.f82828i = false;
        float textSize2 = this.f82820a.getTextSize();
        if (textSize2 != textSize) {
            m(textSize2, textSize);
        }
    }

    private static void d(TextView textView, TextPaint textPaint, float f11, float f12, int i11, float f13) {
        int width;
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
        textPaint.set(textView.getPaint());
        textPaint.setTextSize(f12);
        float fG = ((i11 != 1 || textPaint.measureText(text, 0, text.length()) <= ((float) width)) && h(text, textPaint, f12, (float) width, displayMetrics) <= i11) ? f12 : g(text, textPaint, width, i11, 0.0f, f12, f13, displayMetrics);
        if (fG < f11) {
            fG = f11;
        }
        textView.setTextSize(0, fG);
    }

    public static a e(TextView textView) {
        return f(textView, null, 0);
    }

    public static a f(TextView textView, AttributeSet attributeSet, int i11) {
        a aVar = new a(textView);
        boolean z11 = true;
        if (attributeSet != null) {
            Context context = textView.getContext();
            int iK = (int) aVar.k();
            float fL = aVar.l();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ig0.a.AutofitTextView, i11, 0);
            z11 = typedArrayObtainStyledAttributes.getBoolean(ig0.a.AutofitTextView_sizeToFit, true);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(ig0.a.AutofitTextView_minTextSize, iK);
            float f11 = typedArrayObtainStyledAttributes.getFloat(ig0.a.AutofitTextView_precision, fL);
            typedArrayObtainStyledAttributes.recycle();
            aVar.r(0, dimensionPixelSize).s(f11);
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
        ArrayList<d> arrayList = this.f82829j;
        if (arrayList == null) {
            return;
        }
        Iterator<d> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a(f11, f12);
        }
    }

    private void t(float f11) {
        if (f11 != this.f82825f) {
            this.f82825f = f11;
            c();
        }
    }

    private void u(float f11) {
        if (f11 != this.f82824e) {
            this.f82824e = f11;
            c();
        }
    }

    private void v(float f11) {
        if (this.f82822c != f11) {
            this.f82822c = f11;
        }
    }

    public a b(d dVar) {
        if (this.f82829j == null) {
            this.f82829j = new ArrayList<>();
        }
        this.f82829j.add(dVar);
        return this;
    }

    public float j() {
        return this.f82825f;
    }

    public float k() {
        return this.f82824e;
    }

    public float l() {
        return this.f82826g;
    }

    public a n(boolean z11) {
        if (this.f82827h != z11) {
            this.f82827h = z11;
            if (z11) {
                this.f82820a.addTextChangedListener(this.f82830k);
                this.f82820a.addOnLayoutChangeListener(this.f82831l);
                c();
            } else {
                this.f82820a.removeTextChangedListener(this.f82830k);
                this.f82820a.removeOnLayoutChangeListener(this.f82831l);
                this.f82820a.setTextSize(0, this.f82822c);
            }
        }
        return this;
    }

    public a o(int i11) {
        if (this.f82823d != i11) {
            this.f82823d = i11;
            c();
        }
        return this;
    }

    public a p(float f11) {
        return q(2, f11);
    }

    public a q(int i11, float f11) {
        Context context = this.f82820a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        t(TypedValue.applyDimension(i11, f11, system.getDisplayMetrics()));
        return this;
    }

    public a r(int i11, float f11) {
        Context context = this.f82820a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        u(TypedValue.applyDimension(i11, f11, system.getDisplayMetrics()));
        return this;
    }

    public a s(float f11) {
        if (this.f82826g != f11) {
            this.f82826g = f11;
            c();
        }
        return this;
    }

    public void w(int i11, float f11) {
        if (this.f82828i) {
            return;
        }
        Context context = this.f82820a.getContext();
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
