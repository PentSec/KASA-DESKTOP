package com.tplink.hellotp.ui;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class CustomTypefaceSpan extends TypefaceSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient Typeface f22057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private String f22058b;

    public CustomTypefaceSpan(String str, Typeface typeface) {
        super(str);
        this.f22057a = typeface;
    }

    private static void a(Paint paint, Typeface typeface) {
        Typeface typeface2 = paint.getTypeface();
        int style = (typeface2 == null ? 0 : typeface2.getStyle()) & (~typeface.getStyle());
        if ((style & 1) != 0) {
            paint.setFakeBoldText(true);
        }
        if ((style & 2) != 0) {
            paint.setTextSkewX(-0.25f);
        }
        paint.setTypeface(typeface);
    }

    public String b() {
        return this.f22058b;
    }

    public void c(String str) {
        this.f22058b = str;
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        Typeface typeface = this.f22057a;
        if (typeface == null) {
            super.updateDrawState(textPaint);
        } else {
            a(textPaint, typeface);
        }
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        Typeface typeface = this.f22057a;
        if (typeface == null) {
            super.updateMeasureState(textPaint);
        } else {
            a(textPaint, typeface);
        }
    }
}
