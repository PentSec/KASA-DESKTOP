package com.tplink.hellotp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import com.github.rahatarmanahmed.cpv.CircularProgressView;

/* JADX INFO: loaded from: classes3.dex */
public class SwitchWithProgressView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SilentSwitch f22190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CircularProgressView f22191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f22192c;

    public SwitchWithProgressView(Context context) {
        super(context);
    }

    public void a() {
        this.f22190a.setVisibility(0);
        this.f22191b.setVisibility(4);
    }

    public void b() {
        this.f22190a.setVisibility(4);
        this.f22191b.setVisibility(0);
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.f22190a.isChecked();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        SilentSwitch silentSwitch = (SilentSwitch) findViewById(u7.i.setting_switch);
        this.f22190a = silentSwitch;
        if (silentSwitch == null) {
            this.f22190a = (SilentSwitch) findViewById(u7.i.switch_view);
        }
        CircularProgressView circularProgressView = (CircularProgressView) findViewById(u7.i.progress_indicator);
        this.f22191b = circularProgressView;
        if (circularProgressView == null) {
            this.f22191b = (CircularProgressView) findViewById(u7.i.progress_control_view);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.f22192c;
        if (onCheckedChangeListener != null) {
            this.f22190a.setOnCheckedChangeListener(onCheckedChangeListener);
        }
    }

    public void setEnableState(boolean z11, boolean z12) {
        this.f22191b.setVisibility(4);
        this.f22190a.setChecked(z11, z12);
        this.f22190a.setVisibility(0);
    }

    public void setEnableStateWhileProgress(boolean z11, boolean z12) {
        if (this.f22191b.getVisibility() == 0) {
            this.f22190a.setVisibility(4);
        } else {
            this.f22190a.setVisibility(0);
        }
        this.f22190a.setChecked(z11, z12);
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f22192c = onCheckedChangeListener;
        SilentSwitch silentSwitch = this.f22190a;
        if (silentSwitch != null) {
            silentSwitch.setOnCheckedChangeListener(onCheckedChangeListener);
        }
    }

    public SwitchWithProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SwitchWithProgressView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
