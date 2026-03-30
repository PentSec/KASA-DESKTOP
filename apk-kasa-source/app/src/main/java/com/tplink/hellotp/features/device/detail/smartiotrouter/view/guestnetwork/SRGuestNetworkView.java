package com.tplink.hellotp.features.device.detail.smartiotrouter.view.guestnetwork;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import ed.a;
import ed.b;
import u7.i;
import u7.p;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
public class SRGuestNetworkView extends AbstractMvpFrameLayout<b, a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f14486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f14487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f14488g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceContext f14489i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private zd0.a f14490k;

    public SRGuestNetworkView(Context context) {
        super(context);
        k(context);
    }

    private void k(Context context) {
        if (isInEditMode()) {
            return;
        }
        this.f14489i = c.i().c();
        this.f14490k = zd0.a.s(context);
    }

    private void p() {
        DeviceContext deviceContextC = c.i().c();
        this.f14489i = deviceContextC;
        if (deviceContextC.getDeviceState() == null || !(this.f14489i.getDeviceState() instanceof RouterDeviceState)) {
            return;
        }
        RouterDeviceState routerDeviceState = (RouterDeviceState) this.f14489i.getDeviceState();
        if (routerDeviceState.getGuestAccessPoint2g() == null && routerDeviceState.getGuestAccessPoint5g() == null) {
            return;
        }
        AccessPoint guestAccessPoint5g = (routerDeviceState.getGuestAccessPoint2g() == null || !routerDeviceState.getGuestAccessPoint2g().isEnabled().booleanValue()) ? (routerDeviceState.getGuestAccessPoint5g() == null || !routerDeviceState.getGuestAccessPoint5g().isEnabled().booleanValue()) ? null : routerDeviceState.getGuestAccessPoint5g() : routerDeviceState.getGuestAccessPoint2g();
        if (guestAccessPoint5g != null) {
            ad(guestAccessPoint5g.getSsid(), guestAccessPoint5g.getPassword());
        } else {
            ja();
        }
    }

    @Override // ed.b
    public void a(String str) {
        if (getContext() != null) {
            Toast.makeText(getContext(), str, 0).show();
        }
    }

    @Override // ed.b
    public void ad(String str, String str2) {
        if (getContext() != null) {
            this.f14486e.setText(str);
            this.f14487f.setText(str2);
            this.f14488g.setVisibility(0);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a i1() {
        return new ed.c(this.f14490k, this.f14489i);
    }

    @Override // ed.b
    public void ja() {
        if (getContext() != null) {
            this.f14486e.setText(getResources().getText(p.smart_router_message_no_guest_network));
            this.f14488g.setVisibility(8);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        if (getContext() == null || getPresenter() == null) {
            return;
        }
        getPresenter().Z3();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f14486e = (TextView) findViewById(i.guest_network_ssid_view);
        this.f14487f = (TextView) findViewById(i.guest_network_password_view);
        this.f14488g = findViewById(i.password_info);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i11) {
        if (isInEditMode()) {
            return;
        }
        super.onVisibilityChanged(view, i11);
        if (i11 == 0) {
            p();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        if (z11) {
            p();
        }
    }

    public SRGuestNetworkView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k(context);
    }

    public SRGuestNetworkView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        k(context);
    }
}
