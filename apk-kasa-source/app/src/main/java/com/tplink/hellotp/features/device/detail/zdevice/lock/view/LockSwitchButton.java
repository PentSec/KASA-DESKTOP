package com.tplink.hellotp.features.device.detail.zdevice.lock.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.ui.CheckableImageView;
import in.a;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class LockSwitchButton extends FrameLayout implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CircularProgressView f14658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CheckableImageView f14659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    View.OnClickListener f14660c;

    public LockSwitchButton(Context context) {
        super(context);
    }

    public void a(boolean z11) {
        this.f14658a.setVisibility(z11 ? 0 : 4);
        this.f14659b.setVisibility(z11 ? 4 : 0);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f14659b = (CheckableImageView) findViewById(i.device_switch);
        CircularProgressView circularProgressView = (CircularProgressView) findViewById(i.switch_progress);
        this.f14658a = circularProgressView;
        circularProgressView.setClickable(true);
        View.OnClickListener onClickListener = this.f14660c;
        if (onClickListener != null) {
            this.f14659b.setOnClickListener(onClickListener);
        }
    }

    @Override // android.view.View
    public void setActivated(boolean z11) {
        this.f14659b.setActivated(z11);
    }

    public void setChecked(boolean z11) {
        this.f14659b.setChecked(z11);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f14659b.setEnabled(z11);
    }

    @Override // in.a
    public void setImageDrawable(Drawable drawable) {
        this.f14659b.setImageDrawable(drawable);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f14660c = onClickListener;
        CheckableImageView checkableImageView = this.f14659b;
        if (checkableImageView != null) {
            checkableImageView.setOnClickListener(onClickListener);
        }
    }

    public LockSwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LockSwitchButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
