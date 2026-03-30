package com.tplink.hellotp.features.devicesettings.smartiotrouter.wifisetting;

import android.os.Bundle;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import dh.d;
import dh.e;
import dh.f;
import dh.g;
import java.util.Stack;
import u7.i;
import u7.j;
import u7.p;
import zd0.a;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
public class SRWifiSettingActivity extends AbstractMvpActivity<e, d> implements e, f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AccessPoint f17533k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AccessPoint f17534o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AccessPoint f17535p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AccessPoint f17536q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f17537r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f17538s = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private RouterDeviceState f17539v;

    private AccessPoint uh() {
        return this.f17538s ? this.f17537r ? this.f17533k : this.f17535p : this.f17537r ? this.f17534o : this.f17536q;
    }

    private SRWifiSecurityFragment vh() {
        SRWifiSecurityFragment sRWifiSecurityFragmentCd = (SRWifiSecurityFragment) getSupportFragmentManager().findFragmentByTag("SRWifiSettingActivity.TAG_SECURITY_TYPE_FRAGMENT");
        if (sRWifiSecurityFragmentCd == null) {
            sRWifiSecurityFragmentCd = SRWifiSecurityFragment.Cd(uh().getKeyType().getValue());
        }
        this.f17537r = false;
        return sRWifiSecurityFragmentCd;
    }

    private SRWifiNameFragment wh() {
        SRWifiNameFragment sRWifiNameFragment = (SRWifiNameFragment) getSupportFragmentManager().findFragmentByTag("SRWifiSettingActivity.TAG_WIFI_NAME_FRAGMENT");
        return sRWifiNameFragment == null ? SRWifiNameFragment.de(this.f17533k.getSsid(), this.f17534o.getSsid()) : sRWifiNameFragment;
    }

    private SRWifiPasswordFragment xh() {
        SRWifiPasswordFragment sRWifiPasswordFragment = (SRWifiPasswordFragment) getSupportFragmentManager().findFragmentByTag("SRWifiSettingActivity.TAG_WIFI_PASSWORD_FRAGMENT");
        return sRWifiPasswordFragment == null ? this.f17537r ? SRWifiPasswordFragment.le(this.f17533k.getPassword(), this.f17534o.getPassword(), this.f17533k.getKeyType().getValue(), this.f17534o.getKeyType().getValue(), this.f17538s) : SRWifiPasswordFragment.le(this.f17535p.getPassword(), this.f17536q.getPassword(), this.f17535p.getKeyType().getValue(), this.f17536q.getKeyType().getValue(), this.f17538s) : sRWifiPasswordFragment;
    }

    private SRWifiSettingFragment yh() {
        SRWifiSettingFragment sRWifiSettingFragment = (SRWifiSettingFragment) getSupportFragmentManager().findFragmentByTag("SRWifiSettingActivity.TAG_WIFI_SETTING_FRAGMENT");
        if (sRWifiSettingFragment == null) {
            sRWifiSettingFragment = new SRWifiSettingFragment();
        }
        AccessPoint accessPoint = this.f17533k;
        if (accessPoint != null && this.f17534o != null) {
            sRWifiSettingFragment.ud(accessPoint.getEnabled().booleanValue(), this.f17534o.getEnabled().booleanValue());
        }
        this.f17537r = true;
        this.f17538s = true;
        return sRWifiSettingFragment;
    }

    @Override // dh.f
    public void A5() {
        getPresenter().z0(this.f17535p, this.f17536q);
    }

    public void Ah() {
        zh("SRWifiSettingActivity.TAG_WIFI_SETTING_FRAGMENT", null);
    }

    @Override // dh.f
    public void C9() {
        if (this.f17533k == null || this.f17534o == null) {
            return;
        }
        zh("SRWifiSettingActivity.TAG_WIFI_NAME_FRAGMENT", null);
    }

    @Override // dh.e
    public void F8() {
        Toast.makeText(this, getString(p.network_setting_changed_message1), 1).show();
    }

    @Override // dh.e
    public void Fg() {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (fragmentFindFragmentById == null || "SRWifiSettingActivity.TAG_WIFI_SETTING_FRAGMENT".equals(fragmentFindFragmentById.getTag())) {
            Ah();
        }
    }

    @Override // dh.f
    public void Ka(WirelessBand wirelessBand, String str) {
        if (wirelessBand == WirelessBand.BAND_2G) {
            this.f17535p.setSsid(str);
        } else {
            this.f17536q.setSsid(str);
        }
    }

    @Override // dh.f
    public void fb() {
        zh("SRWifiSettingActivity.TAG_SECURITY_TYPE_FRAGMENT", null);
    }

    @Override // dh.f
    public void gd(boolean z11) {
        this.f17538s = z11;
    }

    @Override // dh.f
    public void je(AccessPointKeyType accessPointKeyType) {
        if (this.f17538s) {
            if (accessPointKeyType != null) {
                this.f17535p.setKeyType(accessPointKeyType);
            }
        } else if (accessPointKeyType != null) {
            this.f17536q.setKeyType(accessPointKeyType);
        }
    }

    @Override // dh.e
    public void kg(AccessPoint accessPoint, AccessPoint accessPoint2) {
        RouterDeviceState routerDeviceState = this.f17539v;
        if (routerDeviceState != null) {
            routerDeviceState.setAccessPoint2g(accessPoint);
            this.f17539v.setAccessPoint5g(accessPoint2);
        }
    }

    @Override // dh.e, dh.f
    public void m() {
        onBackPressed();
    }

    @Override // dh.f
    public void mb(WirelessBand wirelessBand, String str) {
        if (wirelessBand == WirelessBand.BAND_2G) {
            this.f17535p.setPassword(str);
        } else {
            this.f17536q.setPassword(str);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        r.e("SRWifiSettingActivity", "onBackPressed");
        if (this.f10592d.isEmpty()) {
            super.onBackPressed();
            return;
        }
        if (this.f10592d.size() <= 1) {
            r.e("SRWifiSettingActivity", "finish activity if 1 page left");
            finish();
            return;
        }
        r.e("SRWifiSettingActivity", "popping page stack: " + this.f10592d.peek().f10597a);
        this.f10592d.pop();
        TPActivity.e eVarPop = this.f10592d.pop();
        zh(eVarPop.f10597a, eVarPop.a());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        DeviceContext deviceContextC = c.i().c();
        if (deviceContextC == null || !"IOT.ROUTER".equals(deviceContextC.getDeviceType()) || deviceContextC.getDeviceState() == null || !(deviceContextC.getDeviceState() instanceof RouterDeviceState)) {
            return;
        }
        RouterDeviceState routerDeviceState = (RouterDeviceState) deviceContextC.getDeviceState();
        this.f17539v = routerDeviceState;
        AccessPoint accessPoint2g = routerDeviceState.getAccessPoint2g();
        AccessPoint accessPoint5g = this.f17539v.getAccessPoint5g();
        if (accessPoint2g == null || accessPoint5g == null) {
            getPresenter().Z5();
            Ah();
        } else {
            r4(accessPoint2g, accessPoint5g);
            Ah();
            getPresenter().Z5();
        }
    }

    @Override // dh.f
    public void qd() {
        if (this.f17533k == null || this.f17534o == null) {
            return;
        }
        zh("SRWifiSettingActivity.TAG_WIFI_PASSWORD_FRAGMENT", null);
    }

    @Override // dh.e
    public void r4(AccessPoint accessPoint, AccessPoint accessPoint2) {
        this.f17533k = accessPoint;
        this.f17534o = accessPoint2;
        this.f17535p = accessPoint.copy();
        this.f17536q = accessPoint2.copy();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: th, reason: merged with bridge method [inline-methods] */
    public d i1() {
        DeviceContext deviceContextC = c.i().c();
        return new g(new b.C0358b().g(deviceContextC).j(td0.c.o(a.t(this.f10589a))).i(Boolean.TRUE).f());
    }

    public void zh(String str, Bundle bundle) {
        Fragment fragmentWh;
        r.e("SRWifiSettingActivity", "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        str.hashCode();
        switch (str) {
            case "SRWifiSettingActivity.TAG_WIFI_NAME_FRAGMENT":
                fragmentWh = wh();
                break;
            case "SRWifiSettingActivity.TAG_WIFI_PASSWORD_FRAGMENT":
                fragmentWh = xh();
                break;
            case "SRWifiSettingActivity.TAG_SECURITY_TYPE_FRAGMENT":
                fragmentWh = vh();
                break;
            case "SRWifiSettingActivity.TAG_WIFI_SETTING_FRAGMENT":
                fragmentWh = yh();
                break;
            default:
                fragmentWh = null;
                break;
        }
        Stack<TPActivity.e> stack = this.f10592d;
        if (stack != null && !stack.isEmpty() && this.f10592d.peek().f10597a.equals(str)) {
            this.f10592d.pop();
        }
        ih(fragmentWh, str, bundle);
    }
}
