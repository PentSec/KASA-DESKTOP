package com.tplink.hellotp.features.devicesettings.common.networkinfo;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.hellotp.network.SignalStrength;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import gh.b;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkInfoComponentView extends AbstractMvpLinearLayout<b, com.tplink.hellotp.features.devicesettings.common.networkinfo.a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private gh.a f16889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AccessPoint f16891g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f16892i;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NetworkInfoComponentView.this.w();
        }
    }

    public NetworkInfoComponentView(Context context) {
        super(context);
        this.f16890f = true;
        this.f16892i = new a();
    }

    private void setSignalStrengthImage(AccessPoint accessPoint) {
        int iC;
        if (accessPoint == null || accessPoint.getRssi() == null || (iC = SignalStrength.c(accessPoint.getRssi().intValue())) == 0) {
            return;
        }
        this.f16889e.k(iC);
        this.f16889e.B(true);
    }

    private void setWifiNetworkView(AccessPoint accessPoint) {
        if (accessPoint != null) {
            String ssid = accessPoint.getSsid();
            if (TextUtils.isEmpty(ssid)) {
                ssid = "";
            }
            this.f16889e.x(ssid);
        }
    }

    private void setWifiStrengthValue(AccessPoint accessPoint) {
        if (accessPoint == null || accessPoint.getRssi() == null) {
            return;
        }
        this.f16889e.x(String.valueOf(accessPoint.getRssi()) + " dBm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        if (this.f16890f) {
            setWifiStrengthValue(this.f16891g);
        } else {
            setWifiNetworkView(this.f16891g);
        }
        this.f16890f = !this.f16890f;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.common.networkinfo.a i1() {
        return new c(zd0.a.s(getContext()));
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
        gh.a aVar = new gh.a(findViewById(i.layout_wifi_network));
        this.f16889e = aVar;
        aVar.B(false);
        this.f16889e.a(new b.C0502b().o(getContext().getString(p.device_settings_wifi_network)).p(this.f16892i).n());
    }

    public void p(DeviceContext deviceContext) {
        if (deviceContext == null || getPresenter() == null) {
            return;
        }
        getPresenter().S4(deviceContext);
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.networkinfo.b
    public void p9(AccessPoint accessPoint) {
        this.f16891g = accessPoint;
        setSignalStrengthImage(accessPoint);
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.networkinfo.b
    public void pc(AccessPoint accessPoint) {
        this.f16891g = accessPoint;
        setWifiNetworkView(accessPoint);
        setSignalStrengthImage(accessPoint);
    }

    public NetworkInfoComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16890f = true;
        this.f16892i = new a();
    }

    public NetworkInfoComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16890f = true;
        this.f16892i = new a();
    }
}
