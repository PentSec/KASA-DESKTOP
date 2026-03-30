package com.tplink.hellotp.ui;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AppClickSpan.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC0353a f22273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f22274b;

    /* JADX INFO: renamed from: com.tplink.hellotp.ui.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppClickSpan.java */
    public interface InterfaceC0353a {
        void d();
    }

    public void a(InterfaceC0353a interfaceC0353a) {
        this.f22273a = interfaceC0353a;
    }

    public void b(Integer num) {
        this.f22274b = num;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        InterfaceC0353a interfaceC0353a = this.f22273a;
        if (interfaceC0353a != null) {
            interfaceC0353a.d();
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NonNull TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.f22274b.intValue());
    }
}
