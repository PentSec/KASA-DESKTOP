package com.tplink.iot.kasadevices.onboarding.softap.view.common;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.os.Bundle;
import android.view.View;
import com.tplink.iot.kasadevicescommon.view.FragmentPagerBaseActivity;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libtpwifi.TPWifiScanReceiver;
import com.tplinkra.db.android.model.Device;
import df0.g;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import wc0.i;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: KasaSoftApStartGuideBaseActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\b&\u0018\u0000 =2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b;\u0010<J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0002H\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0002H\u0002J\u0012\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002J\u0018\u0010\u0016\u001a\u00020\u00022\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002J\u0012\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u001a\u001a\u00020\u0002H\u0014J\u0006\u0010\u001b\u001a\u00020\u0002J\u0006\u0010\u001c\u001a\u00020\u0002J\"\u0010\"\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0014J\b\u0010#\u001a\u00020\u0002H\u0014J\b\u0010$\u001a\u00020\u0002H\u0014R\u0018\u0010'\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006?"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/softap/view/common/KasaSoftApStartGuideBaseActivity;", "Lcom/tplink/iot/kasadevicescommon/view/FragmentPagerBaseActivity;", "Lpf0/j;", "initData", "Mh", "Qh", "Kh", "", "Nh", "Oh", "Ch", "Gh", "Eh", "Hh", "Jh", "Ah", "", "ssid", "Dh", "", "Landroid/net/wifi/ScanResult;", "scanResultList", "Fh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onStop", "Bh", "zh", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "onDestroy", "Ph", "g", "Ljava/lang/String;", Device.DEVICE_MODEL, "i", "Ljava/lang/Integer;", "longitude", "k", "latitude", "Lcom/tplink/libtpwifi/TPWifiScanReceiver;", "o", "Lcom/tplink/libtpwifi/TPWifiScanReceiver;", "tpWifiScanReceiver", "Lio/reactivex/disposables/b;", "p", "Lio/reactivex/disposables/b;", "locationDisposable", "q", "checkWifiScanDisposable", "", "r", "J", "obStartTime", "<init>", "()V", "v", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class KasaSoftApStartGuideBaseActivity extends FragmentPagerBaseActivity {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String deviceModel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Integer longitude;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Integer latitude;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TPWifiScanReceiver tpWifiScanReceiver;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b locationDisposable;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b checkWifiScanDisposable;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long obStartTime;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f44470s = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ah() {
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
            qb0.a.e("checkWifiScanResult is not AllWiFiPrepared");
            Ch();
            return;
        }
        String strR = j.r();
        if (j.X(strR, this.deviceModel)) {
            qb0.a.e("checkWifiScanResult currentSSID isDeviceSSID");
            Dh(strR);
            return;
        }
        TPWifiScanReceiver tPWifiScanReceiver = this.tpWifiScanReceiver;
        if (tPWifiScanReceiver == null) {
            qb0.a.e("checkWifiScanResult tpWifiScanReceiver = null");
            Ch();
            return;
        }
        List<ScanResult> listA = tPWifiScanReceiver != null ? tPWifiScanReceiver.a() : null;
        if (listA == null || listA.isEmpty()) {
            qb0.a.e("checkWifiScanResult scanResultList == null || scanResultList.isEmpty()");
            Ch();
            return;
        }
        List<ScanResult> listD = j.D(listA, this.deviceModel);
        if (listD == null || listD.isEmpty()) {
            qb0.a.e("checkWifiScanResult split == null || split.isEmpty()");
            Ch();
        } else if (listD.size() == 1) {
            qb0.a.e("checkWifiScanResult splitScanResultList.size() == 1");
            Dh(listD.get(0).SSID);
        } else {
            qb0.a.e("checkWifiScanResult gotoBulbSSIDList");
            Fh(listD);
        }
    }

    private final void Ch() {
        Ph();
        KasaSoftApDeviceSsidEmptyActivity.lh(this, new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime));
    }

    private final void Dh(String str) {
        Ph();
        KasaSoftApConnectDeviceApActivity.Qh(this, str, new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime));
    }

    private final void Eh() {
        Ph();
        KasaNearByDeviceAllowActivity.INSTANCE.a(this, new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime), 499);
    }

    private final void Fh(List<ScanResult> list) {
        Ph();
        Intent intent = new Intent(this, (Class<?>) KasaSoftApDeviceSsidListActivity.class);
        if (list != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("bulb_ssid_list", (Serializable) list);
            bundle.putSerializable("quick_setup_bundle", new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime));
            intent.putExtras(bundle);
        }
        startActivity(intent);
    }

    private final void Gh() {
        Ph();
        KasaWifiLocationAllowActivity.ph(this, new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime));
    }

    private final void Hh() {
        q<Long> qVarO0 = q.f0(1L, 15L, 1L, 1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        final l<Long, pf0.j> lVar = new l<Long, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.softap.view.common.KasaSoftApStartGuideBaseActivity$handleCheckWifiScanResult$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long aLong) {
                kotlin.jvm.internal.j.g(aLong, "aLong");
                if ((aLong.longValue() > 5 || this.this$0.longitude == null || this.this$0.latitude == null || !this.this$0.Jh()) && ((aLong.longValue() <= 5 || !this.this$0.Jh()) && aLong.longValue() != 15)) {
                    return;
                }
                qb0.a.e("handleCheckWifiScanResult aLong=" + aLong);
                this.this$0.Ah();
                this.this$0.Bh();
            }
        };
        this.checkWifiScanDisposable = qVarO0.M0(new g() { // from class: com.tplink.iot.kasadevices.onboarding.softap.view.common.d
            @Override // df0.g
            public final void accept(Object obj) {
                KasaSoftApStartGuideBaseActivity.Ih(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Jh() {
        List<ScanResult> listA;
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
            return false;
        }
        TPWifiScanReceiver tPWifiScanReceiver = this.tpWifiScanReceiver;
        if (!((tPWifiScanReceiver == null || (listA = tPWifiScanReceiver.a()) == null || listA.isEmpty()) ? false : true)) {
            return false;
        }
        TPWifiScanReceiver tPWifiScanReceiver2 = this.tpWifiScanReceiver;
        List<ScanResult> listD = j.D(tPWifiScanReceiver2 != null ? tPWifiScanReceiver2.a() : null, this.deviceModel);
        kotlin.jvm.internal.j.g(listD, "getSplitDeviceWifiScanRe…nResultList, deviceModel)");
        return listD.isEmpty() ^ true;
    }

    private final void Kh() {
        q<DeviceLocationInfo> qVarG = m00.c.h().g(5000L);
        final l<DeviceLocationInfo, pf0.j> lVar = new l<DeviceLocationInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.onboarding.softap.view.common.KasaSoftApStartGuideBaseActivity$initLongitudeLatitude$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DeviceLocationInfo deviceLocationInfo) {
                invoke2(deviceLocationInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceLocationInfo deviceLocationInfo) {
                if (deviceLocationInfo == null || deviceLocationInfo.getLatitude() == null || deviceLocationInfo.getLongitude() == null) {
                    return;
                }
                qb0.a.e("SoftApCommonGuideActivity deviceLocationInfo latitude: " + deviceLocationInfo.getLatitude() + " longitude: " + deviceLocationInfo.getLongitude());
                this.this$0.latitude = deviceLocationInfo.getLatitude();
                this.this$0.longitude = deviceLocationInfo.getLongitude();
            }
        };
        this.locationDisposable = qVarG.G(new g() { // from class: com.tplink.iot.kasadevices.onboarding.softap.view.common.c
            @Override // df0.g
            public final void accept(Object obj) {
                KasaSoftApStartGuideBaseActivity.Lh(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Mh() {
        if (this.tpWifiScanReceiver == null) {
            TPWifiScanReceiver tPWifiScanReceiver = new TPWifiScanReceiver();
            this.tpWifiScanReceiver = tPWifiScanReceiver;
            IntentFilter intentFilterB = TPWifiScanReceiver.b();
            kotlin.jvm.internal.j.g(intentFilterB, "makeWifiScanIntentFilter()");
            k10.a.a(this, tPWifiScanReceiver, intentFilterB);
        }
    }

    private final boolean Nh() {
        return r10.d.H0().c("has_refused_location_permission", false);
    }

    private final boolean Oh() {
        return r10.d.H0().c("has_refused_nearby_device_permission", false);
    }

    private final void Qh() {
        Kh();
        i.k().s();
        Hh();
    }

    private final void initData() {
        this.deviceModel = getIntent().getStringExtra("device_model");
    }

    public final void Bh() {
        io.reactivex.disposables.b bVar = this.locationDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.checkWifiScanDisposable;
        if (bVar2 != null) {
            bVar2.dispose();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 != 499) {
            if (i11 == 500 && i12 == -1) {
                Qh();
                return;
            }
            return;
        }
        if (i12 == -1) {
            if (com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
                Qh();
            } else if (Nh()) {
                qb0.a.e("HasDenyLocationPermission gotoBulbSSIDListEmpty");
                Ch();
            } else {
                qb0.a.e("gotoWifiLocationAllowActivity");
                Gh();
            }
        }
    }

    @Override // com.tplink.iot.kasadevicescommon.view.FragmentPagerBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        Mh();
        this.obStartTime = System.currentTimeMillis();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (k.a() == 0) {
            return;
        }
        TPWifiScanReceiver tPWifiScanReceiver = this.tpWifiScanReceiver;
        if (tPWifiScanReceiver != null) {
            unregisterReceiver(tPWifiScanReceiver);
        }
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        Bh();
        super.onStop();
    }

    public final void zh() {
        if (com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
            qb0.a.e("isAllWiFiPrepared startScan");
            Qh();
            return;
        }
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.d(this)) {
            if (Oh()) {
                Ch();
                return;
            } else {
                Eh();
                return;
            }
        }
        if (Nh() || (!com.tplink.iot.view.quicksetup.base.wifi.d.d(this) && Oh())) {
            qb0.a.e("HasDenyLocationPermission gotoBulbSSIDListEmpty");
            Ch();
        } else {
            qb0.a.e("gotoWifiLocationAllowActivity");
            Gh();
        }
    }

    protected void Ph() {
    }
}
