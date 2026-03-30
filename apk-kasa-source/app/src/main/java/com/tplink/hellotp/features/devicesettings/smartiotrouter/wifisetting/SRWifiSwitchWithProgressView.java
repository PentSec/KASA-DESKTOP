package com.tplink.hellotp.features.devicesettings.smartiotrouter.wifisetting;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.ui.SilentSwitch;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplink.hellotp.util.b;
import com.tplinkra.iot.devices.DeviceContext;
import dh.b;
import x7.i;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
public class SRWifiSwitchWithProgressView extends AbstractMvpFrameLayout<b, dh.a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SilentSwitch f17548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CircularProgressView f17549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WirelessBand f17550g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f17551i;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (SRWifiSwitchWithProgressView.this.getPresenter() != null) {
                SRWifiSwitchWithProgressView.this.p();
                if (z11) {
                    if (SRWifiSwitchWithProgressView.this.f17550g != null) {
                        SRWifiSwitchWithProgressView.this.getPresenter().D2(SRWifiSwitchWithProgressView.this.f17550g);
                    }
                } else if (SRWifiSwitchWithProgressView.this.f17550g != null) {
                    SRWifiSwitchWithProgressView.this.getPresenter().W2(SRWifiSwitchWithProgressView.this.f17550g);
                }
            }
        }
    }

    public SRWifiSwitchWithProgressView(Context context) {
        super(context);
        this.f17551i = new a();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public dh.a i1() {
        i.u();
        DeviceContext deviceContextC = c.i().c();
        return new dh.c(new b.C0358b().g(deviceContextC).j(td0.c.o(zd0.a.r())).i(Boolean.TRUE).f());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f17548e = (SilentSwitch) findViewById(u7.i.wifi_setting_switch);
        this.f17549f = (CircularProgressView) findViewById(u7.i.progress_indicator);
        this.f17548e.setOnCheckedChangeListener(this.f17551i);
    }

    public void p() {
        this.f17548e.setVisibility(4);
        this.f17549f.setVisibility(0);
    }

    @Override // dh.b
    public void setEnableState(boolean z11, boolean z12) {
        this.f17548e.setChecked(z11, z12);
        this.f17548e.setVisibility(0);
        this.f17549f.setVisibility(4);
    }

    public void setWirelessBand(WirelessBand wirelessBand) {
        this.f17550g = wirelessBand;
    }

    public SRWifiSwitchWithProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17551i = new a();
    }

    public SRWifiSwitchWithProgressView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17551i = new a();
    }
}
