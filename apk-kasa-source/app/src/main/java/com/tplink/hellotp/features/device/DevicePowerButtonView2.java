package com.tplink.hellotp.features.device;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.hellotp.ui.CheckableImageParentView;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DevicePowerButtonView2 extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CheckableImageParentView f12552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f12553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f12554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f12555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f12556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private KasaLottieAnimationView f12557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f12558g;

    public DevicePowerButtonView2(Context context) {
        super(context);
    }

    private void A(boolean z11, boolean z12) {
        this.f12554c.setVisibility(z11 ? 0 : 4);
        this.f12555d.setVisibility(z12 ? 0 : 4);
    }

    private void y() {
        KasaLottieAnimationView kasaLottieAnimationView = this.f12557f;
        if (kasaLottieAnimationView == null) {
            return;
        }
        kasaLottieAnimationView.setProgress(0.0f);
        this.f12557f.q();
    }

    public void B(boolean z11) {
        this.f12556e.setVisibility(z11 ? 0 : 4);
        this.f12552a.setVisibility(z11 ? 4 : 0);
        if (z11) {
            y();
        } else {
            this.f12552a.setPressed(false);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f12552a = (CheckableImageParentView) findViewById(i.button_power);
        this.f12553b = findViewById(i.btn_disable_foreground);
        this.f12556e = findViewById(i.progress_view);
        KasaLottieAnimationView kasaLottieAnimationView = (KasaLottieAnimationView) findViewById(i.animation_view);
        this.f12557f = kasaLottieAnimationView;
        kasaLottieAnimationView.setAnimation("lottie/device/power_button_loading.json");
        this.f12556e.setClickable(true);
        View.OnClickListener onClickListener = this.f12558g;
        if (onClickListener != null) {
            this.f12552a.setOnClickListener(onClickListener);
        }
        this.f12554c = (TextView) findViewById(i.text_primary);
        this.f12555d = (TextView) findViewById(i.text_secondary);
    }

    public void setButtonTextView(@Nullable String str, @Nullable String str2) {
        boolean z11 = !TextUtils.isEmpty(str);
        if (z11) {
            this.f12554c.setText(str);
        }
        boolean z12 = !TextUtils.isEmpty(str2);
        if (z12) {
            this.f12555d.setText(str2);
        }
        A(z11, z12);
    }

    public void setContentDescription(boolean z11) {
        CheckableImageParentView checkableImageParentView = this.f12552a;
        if (checkableImageParentView != null) {
            if (z11) {
                checkableImageParentView.setContentDescription(getContext().getString(p.talkback_status_on));
            } else {
                checkableImageParentView.setContentDescription(getContext().getString(p.talkback_status_off));
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        this.f12552a.setEnabled(z11);
        View view = this.f12553b;
        if (view != null) {
            view.setVisibility(z11 ? 8 : 0);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f12558g = onClickListener;
        CheckableImageParentView checkableImageParentView = this.f12552a;
        if (checkableImageParentView != null) {
            checkableImageParentView.setOnClickListener(onClickListener);
        }
    }

    public void setPowerState(boolean z11) {
        this.f12552a.setChecked(z11);
        setContentDescription(z11);
    }

    public boolean w() {
        return this.f12552a.isChecked();
    }

    public DevicePowerButtonView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DevicePowerButtonView2(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
