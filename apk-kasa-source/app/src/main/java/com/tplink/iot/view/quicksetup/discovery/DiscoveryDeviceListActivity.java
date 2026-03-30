package com.tplink.iot.view.quicksetup.discovery;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.OnboardingCriteria;
import com.tplink.hellotp.features.onboarding.OnboardingDeviceActivity;
import com.tplink.iot.adapter.quicksetup.DiscoveryDevicesAdapter;
import com.tplink.iot.databinding.ActivityDiscoveredDevicesBinding;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.view.quicksetup.discovery.kasa.DiscoveryDeviceConnectKasaActivity;
import com.tplink.iot.viewmodel.quicksetup.QuickDiscoveryViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.util.d;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import df0.g;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m00.c;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/discovery/deviceList")
public class DiscoveryDeviceListActivity extends BaseActivity implements DiscoveryDevicesAdapter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityDiscoveredDevicesBinding f56344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DiscoveryDevicesAdapter f56345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QuickDiscoveryViewModel f56346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f56347d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f56348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f56349f;

    public static class a implements SmartREAuthenticationDialogFragment.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TPDiscoverDevice f56350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final DeviceContext f56351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final QuickDiscoveryViewModel f56352c;

        public a(TPDiscoverDevice tPDiscoverDevice, QuickDiscoveryViewModel quickDiscoveryViewModel) {
            this.f56350a = tPDiscoverDevice;
            this.f56351b = tPDiscoverDevice.getKasaUdpDevice();
            this.f56352c = quickDiscoveryViewModel;
        }

        @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
        public void a() {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f56351b;
            deviceContextImpl.setUsername("admin");
            deviceContextImpl.setPassword("");
        }

        @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
        public void b(String str) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f56351b;
            deviceContextImpl.setUsername("admin");
            deviceContextImpl.setPassword(str);
            this.f56352c.v(this.f56350a);
        }
    }

    public static void gh(Context context, @NonNull TPDiscoverDevice tPDiscoverDevice, @Nullable Integer num, @Nullable Integer num2) {
        DeviceLocationInfo deviceLocationInfoI;
        TDPIoTDevice tdpIoTDevice = tPDiscoverDevice.getTdpIoTDevice();
        if (tdpIoTDevice == null) {
            return;
        }
        QuickSetupInfoBundle quickSetupInfoBundle = new QuickSetupInfoBundle();
        if ((num == null || num2 == null) && (deviceLocationInfoI = c.h().i()) != null) {
            num = deviceLocationInfoI.getLongitude();
            num2 = deviceLocationInfoI.getLatitude();
        }
        quickSetupInfoBundle.setLongitude(num);
        quickSetupInfoBundle.setLatitude(num2);
        quickSetupInfoBundle.setDeviceIdMD5(tdpIoTDevice.getDeviceIdMd5());
        quickSetupInfoBundle.setDeviceModel(hh(tdpIoTDevice.getDeviceModel()));
        quickSetupInfoBundle.setOnboardingStartTime(System.currentTimeMillis());
        quickSetupInfoBundle.setFromQuickDiscovery(true);
        ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).t3(tdpIoTDevice);
        if (m.i()) {
            DiscoveryDeviceConnectKasaActivity.wh(context, quickSetupInfoBundle);
        } else {
            DiscoveryDeviceConnectActivity.Jh(context, quickSetupInfoBundle);
        }
    }

    private static String hh(String str) {
        return TextUtils.isEmpty(str) ? "" : str.contains("-") ? str.substring(0, str.indexOf("-")) : str.matches(".*\\(.*\\)$") ? str.substring(0, str.indexOf("(")) : str.contains(SSLClient.WHITE_SPACE) ? str.substring(0, str.indexOf(SSLClient.WHITE_SPACE)) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih(@Nullable List<TPDiscoverDevice> list) {
        if (list == null || list.isEmpty()) {
            finish();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<TPDiscoverDevice> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new qp.c(it.next()));
        }
        this.f56345b.o(arrayList);
    }

    private void initView() {
        DiscoveryDevicesAdapter discoveryDevicesAdapter = new DiscoveryDevicesAdapter();
        this.f56345b = discoveryDevicesAdapter;
        discoveryDevicesAdapter.n(this);
        this.f56344a.f26528a.setAdapter(this.f56345b);
    }

    private void jh() {
        this.f56347d = c.h().g(5000L).G(new g() { // from class: mx.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f83017a.kh((DeviceLocationInfo) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(DeviceLocationInfo deviceLocationInfo) throws Exception {
        if (deviceLocationInfo == null || deviceLocationInfo.getLatitude() == null || deviceLocationInfo.getLongitude() == null) {
            return;
        }
        this.f56349f = deviceLocationInfo.getLatitude();
        this.f56348e = deviceLocationInfo.getLongitude();
    }

    private void lh(TPDiscoverDevice tPDiscoverDevice) {
        SmartREAuthenticationDialogFragment smartREAuthenticationDialogFragmentKd = SmartREAuthenticationDialogFragment.kd(tPDiscoverDevice.getKasaUdpDevice());
        smartREAuthenticationDialogFragmentKd.pd(new a(tPDiscoverDevice, this.f56346c));
        smartREAuthenticationDialogFragmentKd.qd(tPDiscoverDevice.getKasaUdpDevice());
        smartREAuthenticationDialogFragmentKd.sd(this);
    }

    private void subscribeToViewModel() {
        this.f56346c.q().observe(this, new Observer() { // from class: mx.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f83016a.ih((List) obj);
            }
        });
    }

    @Override // com.tplink.iot.adapter.quicksetup.DiscoveryDevicesAdapter.b
    public void Ma(@NonNull TPDiscoverDevice tPDiscoverDevice) {
        if (d.d(tPDiscoverDevice)) {
            gh(this, tPDiscoverDevice, this.f56348e, this.f56349f);
            return;
        }
        if (d.b(tPDiscoverDevice)) {
            qb0.a.d("DiscoveryDeviceListActivity", "onAddClick GSSPreconfiguredDevice true");
            if (tPDiscoverDevice.getKasaUdpDevice() != null) {
                this.f56346c.v(tPDiscoverDevice);
                DeviceContextImpl kasaUdpDevice = tPDiscoverDevice.getKasaUdpDevice();
                if (kasaUdpDevice != null) {
                    OnboardingDeviceActivity.zh(this, new OnboardingCriteria(AddDeviceViewType.DEVICE_SMART_PLUG_MINI.getValue(), false, true, kasaUdpDevice.getDeviceId(), null));
                    return;
                }
                return;
            }
            return;
        }
        if (d.e(tPDiscoverDevice)) {
            qb0.a.d("DiscoveryDeviceListActivity", "onAddClick isThirdPartyPreconfiguredDevice true");
            gh(this, tPDiscoverDevice, this.f56348e, this.f56349f);
        } else if (tPDiscoverDevice.getKasaUdpDevice() != null) {
            qb0.a.d("DiscoveryDeviceListActivity", "onAddClick GSSPreconfiguredDevice false");
            if (td0.b.c(tPDiscoverDevice.getKasaUdpDevice())) {
                lh(tPDiscoverDevice);
            } else {
                this.f56346c.v(tPDiscoverDevice);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f56344a = (ActivityDiscoveredDevicesBinding) DataBindingUtil.setContentView(this, R.layout.activity_discovered_devices);
        this.f56346c = (QuickDiscoveryViewModel) new ViewModelProvider(this).get(QuickDiscoveryViewModel.class);
        initView();
        subscribeToViewModel();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        b bVar = this.f56347d;
        if (bVar != null) {
            bVar.dispose();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f56348e == null || this.f56349f == null) {
            jh();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        b bVar = this.f56347d;
        if (bVar != null) {
            bVar.dispose();
        }
        super.onStop();
    }
}
