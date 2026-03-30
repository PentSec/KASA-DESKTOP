package com.tplink.hellotp.features.devicesettings.camera.motiontracking;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SpotPanTiltMotionTrackingComponentView extends AbstractMvpLinearLayout<b, com.tplink.hellotp.features.devicesettings.camera.motiontracking.a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SwitchWithProgressView f16393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f16394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f16395g;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (SpotPanTiltMotionTrackingComponentView.this.getPresenter() == null || SpotPanTiltMotionTrackingComponentView.this.f16394f == null) {
                return;
            }
            SpotPanTiltMotionTrackingComponentView.this.l0(true);
            SpotPanTiltMotionTrackingComponentView.this.getPresenter().x7(SpotPanTiltMotionTrackingComponentView.this.f16394f, z11);
        }
    }

    public SpotPanTiltMotionTrackingComponentView(Context context) {
        super(context);
        this.f16395g = new a();
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.motiontracking.b
    public void d4(boolean z11) {
        AbstractMvpLinearLayout.a aVar = this.f22619d;
        if (aVar != null) {
            aVar.a(z11);
        }
        this.f16393e.setEnableState(z11, true);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.camera.motiontracking.a td() {
        return new c(zd0.a.s(getContext()));
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.motiontracking.b
    public void l0(boolean z11) {
        if (z11) {
            this.f16393e.b();
        } else {
            this.f16393e.a();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        if (this.f16393e == null) {
            this.f16393e = (SwitchWithProgressView) findViewById(i.switch_with_progress_view);
        }
        this.f16393e.setOnCheckedChangeListener(this.f16395g);
        setPresenter(td());
    }

    public void p(DeviceContext deviceContext) {
        if (deviceContext != null) {
            this.f16394f = deviceContext;
            if (getPresenter() != null) {
                l0(this.f22619d == null);
                getPresenter().t7(deviceContext);
            }
        }
    }

    public SpotPanTiltMotionTrackingComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16395g = new a();
    }

    public SpotPanTiltMotionTrackingComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16395g = new a();
    }
}
