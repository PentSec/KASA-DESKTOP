package com.tplink.hellotp.features.setup.smartiotrouter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.manualwansetup.ManualWanSetupActivity;
import com.tplink.hellotp.features.setup.smartiotrouter.SRConfigureWirelessFragment;
import com.tplink.hellotp.features.setup.smartiotrouter.SRDetectInternetFragment;
import com.tplink.hellotp.features.setup.smartiotrouter.SREstablishProcessFragment;
import com.tplink.hellotp.features.setup.smartiotrouter.SRInternetTroubleshootFragment;
import com.tplink.hellotp.features.setup.smartiotrouter.SRNoInternetDetectedFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.AccountManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.ui.mvp.c;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.router.impl.OnboardingStatus;
import im.d;
import im.e;
import java.util.Stack;
import u7.i;
import u7.j;
import w00.a;

/* JADX INFO: loaded from: classes3.dex */
public class SRQuickSetupActivity extends AbstractMvpActivity<Object, d> implements c, SRConfigureWirelessFragment.d, SRNoInternetDetectedFragment.d, SRInternetTroubleshootFragment.c, SREstablishProcessFragment.a, SRDetectInternetFragment.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f21004k;

    private SRNoInternetDetectedFragment Ah() {
        SRNoInternetDetectedFragment sRNoInternetDetectedFragment = (SRNoInternetDetectedFragment) getSupportFragmentManager().findFragmentByTag("SRQuickSetupActivity.TAG_NO_INTERNET_DETECTED_FRAGMENT");
        return sRNoInternetDetectedFragment == null ? new SRNoInternetDetectedFragment() : sRNoInternetDetectedFragment;
    }

    private SRInternetTroubleshootFragment Bh() {
        SRInternetTroubleshootFragment sRInternetTroubleshootFragment = (SRInternetTroubleshootFragment) getSupportFragmentManager().findFragmentByTag("SRQuickSetupActivity.TAG_INTERNET_TROUBLESHOOT_FRAGMENT");
        return sRInternetTroubleshootFragment == null ? new SRInternetTroubleshootFragment() : sRInternetTroubleshootFragment;
    }

    private void th() {
        getSupportFragmentManager().beginTransaction().add(i.content, new SRConnectedFragment(), "SRQuickSetupActivity.TAG_CONNECTED_FRAGMENT").commit();
    }

    public static Intent vh(Context context, DeviceContext deviceContext) {
        Intent intent = new Intent(context, (Class<?>) SRQuickSetupActivity.class);
        if (deviceContext != null) {
            intent.putExtra("SRQuickSetupActivity.EXTRA_DEVICE_CONTEXT", JsonUtils.p(deviceContext));
        }
        return intent;
    }

    private SRConfigProgressFragment wh() {
        SRConfigProgressFragment sRConfigProgressFragment = (SRConfigProgressFragment) getSupportFragmentManager().findFragmentByTag("SRQuickSetupActivity.TAG_CONFIG_PROGRESS_FRAGMENT");
        if (sRConfigProgressFragment == null) {
            sRConfigProgressFragment = new SRConfigProgressFragment();
        }
        sRConfigProgressFragment.td(DeviceType.SMART_ROUTER);
        return sRConfigProgressFragment;
    }

    private SRConfigureWirelessFragment xh() {
        SRConfigureWirelessFragment sRConfigureWirelessFragment = (SRConfigureWirelessFragment) getSupportFragmentManager().findFragmentByTag("SRQuickSetupActivity.TAG_CONFIGURE_WIRELESS_FRAGMENT");
        return sRConfigureWirelessFragment == null ? new SRConfigureWirelessFragment() : sRConfigureWirelessFragment;
    }

    private SRDetectInternetFragment yh() {
        SRDetectInternetFragment sRDetectInternetFragment = (SRDetectInternetFragment) getSupportFragmentManager().findFragmentByTag("SRQuickSetupActivity.TAG_DETECT_INTERNET_FRAGMENT");
        return sRDetectInternetFragment == null ? new SRDetectInternetFragment() : sRDetectInternetFragment;
    }

    private SREstablishProcessFragment zh() {
        SREstablishProcessFragment sREstablishProcessFragment = (SREstablishProcessFragment) getSupportFragmentManager().findFragmentByTag("SRTestNetworkActivity.TAG_SHOW_ESTABLISH_FRAGMENT");
        if (sREstablishProcessFragment == null) {
            sREstablishProcessFragment = new SREstablishProcessFragment();
        }
        sREstablishProcessFragment.Ed(this);
        return sREstablishProcessFragment;
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRDetectInternetFragment.b
    public void Cb() {
        Fh("SRQuickSetupActivity.TAG_NO_INTERNET_DETECTED_FRAGMENT", null);
    }

    public void Ch(OnboardingStatus onboardingStatus) {
        getPresenter().d4(this.f21004k, onboardingStatus);
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRDetectInternetFragment.b
    public void De() {
        getPresenter().h6(this.f21004k);
    }

    public void Dh() {
        Fh("SRQuickSetupActivity.TAG_DETECT_INTERNET_FRAGMENT", null);
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRNoInternetDetectedFragment.d
    public void E() {
        a.i(this);
    }

    public void Eh(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("SREstablishProcessFragment.NEW_SSID", str);
        bundle.putString("SREstablishProcessFragment.NEW_PWD", str2);
        bundle.putString("SRQuickSetupActivity.EXTRA_DEVICE_CONTEXT", JsonUtils.p(this.f21004k));
        Fh("SRTestNetworkActivity.TAG_SHOW_ESTABLISH_FRAGMENT", bundle);
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRDetectInternetFragment.b
    public void Fc() {
        ((d) this.f22603g).b5(this.f21004k);
        Fh("SRQuickSetupActivity.TAG_CONFIGURE_WIRELESS_FRAGMENT", null);
    }

    public void Fh(String str, Bundle bundle) {
        Fragment fragmentZh;
        r.e("SRQuickSetupActivity", "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        str.hashCode();
        switch (str) {
            case "SRTestNetworkActivity.TAG_SHOW_ESTABLISH_FRAGMENT":
                fragmentZh = zh();
                break;
            case "SRQuickSetupActivity.TAG_NO_INTERNET_DETECTED_FRAGMENT":
                fragmentZh = Ah();
                break;
            case "SRQuickSetupActivity.TAG_DETECT_INTERNET_FRAGMENT":
                fragmentZh = yh();
                break;
            case "SRQuickSetupActivity.TAG_CONFIGURE_WIRELESS_FRAGMENT":
                fragmentZh = xh();
                break;
            case "SRQuickSetupActivity.TAG_INTERNET_TROUBLESHOOT_FRAGMENT":
                fragmentZh = Bh();
                break;
            case "SRQuickSetupActivity.TAG_CONFIG_PROGRESS_FRAGMENT":
                fragmentZh = wh();
                break;
            default:
                fragmentZh = null;
                break;
        }
        ih(fragmentZh, str, bundle);
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRDetectInternetFragment.b
    public void Gb() {
        getPresenter().z5(this.f21004k);
    }

    public void Gh() {
        a.i(this);
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRConfigureWirelessFragment.d
    public void If(String str, String str2) {
        Eh(str, str2);
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRInternetTroubleshootFragment.c
    public void Ig() {
        Fh("SRQuickSetupActivity.TAG_NO_INTERNET_DETECTED_FRAGMENT", null);
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRDetectInternetFragment.b
    public void J0() {
        getPresenter().S5(this.f21004k);
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SREstablishProcessFragment.a
    public void V1() {
        this.f10589a.i().b().q();
        this.f10589a.i().b().s().d().b();
        SRSpeedTestFragment sRSpeedTestFragment = (SRSpeedTestFragment) getSupportFragmentManager().findFragmentByTag("SRTestNetworkActivity.TAG_SHOW_SPEED_TEST_FRAGMENT");
        if (sRSpeedTestFragment == null) {
            sRSpeedTestFragment = new SRSpeedTestFragment();
            Bundle bundle = new Bundle();
            bundle.putString("SRQuickSetupActivity.EXTRA_DEVICE_CONTEXT", JsonUtils.p(this.f21004k));
            sRSpeedTestFragment.setArguments(bundle);
        }
        getSupportFragmentManager().beginTransaction().setCustomAnimations(u7.d.enter_from_right, u7.d.exit_to_left).replace(i.content, sRSpeedTestFragment, "SRTestNetworkActivity.TAG_SHOW_SPEED_TEST_FRAGMENT").commit();
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRNoInternetDetectedFragment.d
    public void f() {
        Fh("SRQuickSetupActivity.TAG_INTERNET_TROUBLESHOOT_FRAGMENT", null);
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SREstablishProcessFragment.a
    public void f6() {
        SRConnectToNewWifiFragment sRConnectToNewWifiFragment = (SRConnectToNewWifiFragment) getSupportFragmentManager().findFragmentByTag("SRTestNetworkActivity.TAG_SHOW_CONNECT_NEW_WIFI_FRAGMENT");
        if (sRConnectToNewWifiFragment == null) {
            sRConnectToNewWifiFragment = new SRConnectToNewWifiFragment();
        }
        getSupportFragmentManager().beginTransaction().setCustomAnimations(u7.d.enter_from_right, u7.d.exit_to_left).replace(i.content, sRConnectToNewWifiFragment, "SRTestNetworkActivity.TAG_SHOW_CONNECT_NEW_WIFI_FRAGMENT").commit();
    }

    public DeviceContext getDeviceContext() {
        return this.f21004k;
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRNoInternetDetectedFragment.d
    public void le() {
        ManualWanSetupActivity.Dh(this, Utils.A0(this.f21004k));
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SREstablishProcessFragment.a
    public void o(DeviceContext deviceContext) {
        this.f21004k = deviceContext;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (ManualWanSetupActivity.f18357w == i11 && i12 == -1) {
            String str = ManualWanSetupActivity.f18356v;
            if (intent.hasExtra(str) && intent.getBooleanExtra(str, false)) {
                startActivity(new Intent(this, (Class<?>) SRQuickSetupActivity.class));
                finish();
            }
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        r.e("SRQuickSetupActivity", "onBackPressed");
        TPFragment tPFragment = (TPFragment) getSupportFragmentManager().findFragmentById(i.content);
        if (this.f10592d.size() <= 1 || (tPFragment instanceof SRDetectInternetFragment) || (tPFragment instanceof SRConfigureWirelessFragment) || (tPFragment instanceof SRNoInternetDetectedFragment) || (tPFragment instanceof SREstablishProcessFragment) || (tPFragment instanceof SRSpeedTestFragment) || (tPFragment instanceof SRConnectToNewWifiFragment)) {
            r.e("SRQuickSetupActivity", "finish activity if 1 page left");
            return;
        }
        if (this.f10592d.isEmpty()) {
            return;
        }
        r.e("SRQuickSetupActivity", "popping page stack: " + this.f10592d.peek().f10597a);
        Stack<TPActivity.e> stack = this.f10592d;
        stack.remove(stack.pop());
        TPActivity.e eVarPop = this.f10592d.pop();
        Fh(eVarPop.f10597a, eVarPop.a());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFormat(-3);
        setContentView(j.activity_base_layout);
        String stringExtra = getIntent().getStringExtra("SRQuickSetupActivity.EXTRA_DEVICE_CONTEXT");
        if (!TextUtils.isEmpty(stringExtra)) {
            JsonUtils.m(DeviceState.class, DeviceState.DeviceStateDeserializer.class);
            DeviceContext deviceContext = (DeviceContext) JsonUtils.c(stringExtra, DeviceContextImpl.class);
            this.f21004k = deviceContext;
            if (deviceContext != null) {
                ((DeviceContextImpl) deviceContext).setUsername("admin");
                ((DeviceContextImpl) this.f21004k).setPassword("admin");
            }
        }
        if (bundle == null) {
            th();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: uh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public d i1() {
        zd0.a aVarT = zd0.a.t(this.f10589a);
        String timezoneId = this.f10589a.d().getTimezoneId();
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(x7.i.e());
        if (TextUtils.isEmpty(timezoneId)) {
            timezoneId = timeZoneInfo.getTimezoneId();
        }
        x7.i iVar = this.f10589a;
        return new e(iVar, iVar.d(), aVarT, AccountManager.getInstance(), timezoneId, timeZoneInfo, new vm.a(this.f10589a.i().b()), this.f10589a.i().b());
    }

    @Override // com.tplink.hellotp.features.setup.smartiotrouter.SRInternetTroubleshootFragment.c
    public void ve() {
        Fh("SRQuickSetupActivity.TAG_DETECT_INTERNET_FRAGMENT", null);
    }
}
