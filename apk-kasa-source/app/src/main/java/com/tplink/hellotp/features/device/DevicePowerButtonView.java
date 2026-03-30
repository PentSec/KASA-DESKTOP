package com.tplink.hellotp.features.device;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.ui.CheckableImageView;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DevicePowerButtonView extends FrameLayout implements in.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CheckableImageView f12549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CircularProgressView f12550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f12551c;

    public DevicePowerButtonView(Context context) {
        super(context);
    }

    public boolean a() {
        return this.f12549a.isChecked();
    }

    public boolean b() {
        return this.f12550b.getVisibility() == 0;
    }

    public void c(boolean z11) {
        this.f12550b.setVisibility(z11 ? 0 : 4);
        this.f12549a.setVisibility(z11 ? 4 : 0);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f12549a = (CheckableImageView) findViewById(i.device_switch);
        CircularProgressView circularProgressView = (CircularProgressView) findViewById(i.switch_progress);
        this.f12550b = circularProgressView;
        circularProgressView.setClickable(true);
        View.OnClickListener onClickListener = this.f12551c;
        if (onClickListener != null) {
            this.f12549a.setOnClickListener(onClickListener);
        }
    }

    public void setButtonDescription(boolean z11, String str) {
        CheckableImageView checkableImageView = this.f12549a;
        if (checkableImageView != null) {
            if (z11) {
                checkableImageView.setContentDescription(str + ", " + getContext().getString(p.talkback_status_on));
                return;
            }
            checkableImageView.setContentDescription(str + ", " + getContext().getString(p.talkback_status_off));
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f12549a.setEnabled(z11);
    }

    @Override // in.a
    public void setImageDrawable(Drawable drawable) {
        this.f12549a.setImageDrawable(drawable);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f12551c = onClickListener;
        CheckableImageView checkableImageView = this.f12549a;
        if (checkableImageView != null) {
            checkableImageView.setOnClickListener(onClickListener);
        }
    }

    public void setPowerState(boolean z11) {
        this.f12549a.setChecked(z11);
    }

    public DevicePowerButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DevicePowerButtonView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
