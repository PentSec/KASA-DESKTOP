package com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DeleteSmartModeButton extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f13629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f13630b;

    public DeleteSmartModeButton(Context context) {
        super(context);
    }

    public void a(boolean z11) {
        this.f13629a.setVisibility(z11 ? 4 : 0);
        this.f13630b.setVisibility(z11 ? 0 : 4);
        setClickable(!z11);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f13629a = (TextView) findViewById(i.delete_button_text);
        this.f13630b = findViewById(i.progress_indicator);
    }

    public void setEnable(boolean z11) {
        setClickable(z11);
        this.f13629a.setAlpha(z11 ? 1.0f : 0.3f);
    }

    public DeleteSmartModeButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DeleteSmartModeButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
