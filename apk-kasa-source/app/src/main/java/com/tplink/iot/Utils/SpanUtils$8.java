package com.tplink.iot.Utils;

import android.text.TextPaint;
import android.text.style.UnderlineSpan;

/* JADX INFO: loaded from: classes3.dex */
class SpanUtils$8 extends UnderlineSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f23055a;

    @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.f23055a);
    }
}
