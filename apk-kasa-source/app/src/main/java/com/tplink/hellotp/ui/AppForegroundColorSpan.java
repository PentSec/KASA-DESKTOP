package com.tplink.hellotp.ui;

import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class AppForegroundColorSpan extends ForegroundColorSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21954a;

    public AppForegroundColorSpan(int i11) {
        super(i11);
        this.f21954a = i11;
    }

    @Override // android.text.style.ForegroundColorSpan
    public int getForegroundColor() {
        return this.f21954a;
    }

    @Override // android.text.style.ForegroundColorSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NonNull TextPaint textPaint) {
        textPaint.setColor(this.f21954a);
    }
}
