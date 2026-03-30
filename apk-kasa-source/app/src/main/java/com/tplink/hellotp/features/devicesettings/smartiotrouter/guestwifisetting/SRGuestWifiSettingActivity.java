package com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.router.impl.PasswordChangeFrequency;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SRGuestWifiSettingActivity extends AbstractMvpActivity<b, a> implements b, bh.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RouterDeviceState f17434k;

    private SRGuestWifiPasswordFragment uh() {
        SRGuestWifiPasswordFragment sRGuestWifiPasswordFragment = (SRGuestWifiPasswordFragment) getSupportFragmentManager().findFragmentByTag("SRGuestWifiSettingActivity.TAG_GUEST_WIFI_PASSWORD_FRAGMENT");
        return sRGuestWifiPasswordFragment == null ? SRGuestWifiPasswordFragment.Gd() : sRGuestWifiPasswordFragment;
    }

    private SRGuestWifiSettingFragment vh() {
        return SRGuestWifiSettingFragment.ce();
    }

    private SRGuestWifiUpdatePeriodFragment wh() {
        SRGuestWifiUpdatePeriodFragment sRGuestWifiUpdatePeriodFragment = (SRGuestWifiUpdatePeriodFragment) getSupportFragmentManager().findFragmentByTag("SRGuestWifiSettingActivity.TAG_GUEST_WIFI_PW_FREQUENCY_FRAGMENT");
        return sRGuestWifiUpdatePeriodFragment == null ? SRGuestWifiUpdatePeriodFragment.Ed() : sRGuestWifiUpdatePeriodFragment;
    }

    private void xh() {
        AccessPoint guestAccessPoint2g = this.f17434k.getGuestAccessPoint2g();
        AccessPoint guestAccessPoint5g = this.f17434k.getGuestAccessPoint5g();
        if (guestAccessPoint2g == null || guestAccessPoint5g == null) {
            getPresenter().U7();
        } else {
            yh("SRGuestWifiSettingActivity.TAG_GUEST_WIFI_SETTING_FRAGMENT");
            getPresenter().U7();
        }
    }

    private void yh(String str) {
        Fragment fragmentUh;
        r.e("SRGuestWifiSettingActivity", "showing fragment: " + str);
        str.hashCode();
        switch (str) {
            case "SRGuestWifiSettingActivity.TAG_GUEST_WIFI_PASSWORD_FRAGMENT":
                fragmentUh = uh();
                break;
            case "SRGuestWifiSettingActivity.TAG_GUEST_WIFI_PW_FREQUENCY_FRAGMENT":
                fragmentUh = wh();
                break;
            case "SRGuestWifiSettingActivity.TAG_GUEST_WIFI_SETTING_FRAGMENT":
                fragmentUh = vh();
                break;
            default:
                fragmentUh = null;
                break;
        }
        ih(fragmentUh, str, null);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting.b
    public void E7(AccessPoint accessPoint, AccessPoint accessPoint2) {
        this.f17434k.setGuestAccessPoint2g(accessPoint);
        this.f17434k.setGuestAccessPoint5g(accessPoint2);
        yh("SRGuestWifiSettingActivity.TAG_GUEST_WIFI_SETTING_FRAGMENT");
    }

    @Override // bh.c
    public void dg() {
        yh("SRGuestWifiSettingActivity.TAG_GUEST_WIFI_PW_FREQUENCY_FRAGMENT");
    }

    @Override // bh.c
    public void k3(String str) {
        getPresenter().I3(str);
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting.b, bh.c
    public void m() {
        onBackPressed();
    }

    @Override // bh.c
    public void n3(PasswordChangeFrequency passwordChangeFrequency) {
        getPresenter().W3(passwordChangeFrequency);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        r.e("SRGuestWifiSettingActivity", "onBackPressed");
        if (this.f10592d.isEmpty()) {
            return;
        }
        if (this.f10592d.size() <= 1) {
            r.e("SRGuestWifiSettingActivity", "finish activity if 1 page left");
            finish();
            return;
        }
        r.e("SRGuestWifiSettingActivity", "popping page stack: " + this.f10592d.peek().f10597a);
        this.f10592d.pop();
        yh(this.f10592d.pop().f10597a);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        xh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: th, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a i1() {
        DeviceContext deviceContextC = zd0.c.i().c();
        UserContext userContextO = td0.c.o(zd0.a.r());
        if (deviceContextC != null && "IOT.ROUTER".equals(deviceContextC.getDeviceType()) && deviceContextC.getDeviceState() != null && (deviceContextC.getDeviceState() instanceof RouterDeviceState)) {
            this.f17434k = (RouterDeviceState) deviceContextC.getDeviceState();
        }
        return new c(new b.C0358b().g(deviceContextC).j(userContextO).i(Boolean.TRUE).f());
    }

    @Override // bh.c
    public void yd() {
        yh("SRGuestWifiSettingActivity.TAG_GUEST_WIFI_PASSWORD_FRAGMENT");
    }
}
