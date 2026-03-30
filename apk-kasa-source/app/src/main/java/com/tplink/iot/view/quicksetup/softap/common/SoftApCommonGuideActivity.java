package com.tplink.iot.view.quicksetup.softap.common;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.net.wifi.ScanResult;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivitySoftApCommonGuideBinding;
import com.tplink.iot.devices.lightstrip.view.LightStripSoftApResetHintActivity;
import com.tplink.iot.view.quicksetup.bulb.SoftAPBulbSSIDEmptyActivity;
import com.tplink.iot.view.quicksetup.bulb.SoftAPBulbSSIDListActivity;
import com.tplink.iot.view.quicksetup.bulb.SoftAPConnectBulbActivity;
import com.tplink.iot.view.quicksetup.bulb.WifiLocationAllowActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libtpwifi.TPWifiScanReceiver;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import df0.g;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import r10.d;
import uo.s;
import wc0.i;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: SoftApCommonGuideActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/onboarding/SoftApCommonGuide")
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001.B\u0007¢\u0006\u0004\bH\u0010IJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\nH\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0003H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\nH\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002J\u0018\u0010\u001e\u001a\u00020\u00032\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002J\u0012\u0010!\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010\"\u001a\u00020\u0003H\u0014J\b\u0010#\u001a\u00020\u0003H\u0014J\u0012\u0010&\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010$H\u0016J\"\u0010,\u001a\u00020\u00032\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010+\u001a\u0004\u0018\u00010*H\u0014J\b\u0010-\u001a\u00020\u0003H\u0014R\u0018\u00100\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006K"}, d2 = {"Lcom/tplink/iot/view/quicksetup/softap/common/SoftApCommonGuideActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "Dh", "Fh", "vh", "Jh", "Ih", "", AbstractAuthentication.cancel, "Lh", "Ah", "Kh", "qh", "th", "Bh", "Gh", "rh", "wh", "xh", "zh", "ph", "", "ssid", "sh", "", "Landroid/net/wifi/ScanResult;", "scanResultList", "uh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "onStop", "Landroid/view/View;", "v", "onClick", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "onDestroy", "a", "Ljava/lang/String;", Device.DEVICE_MODEL, "Lcom/tplink/iot/databinding/ActivitySoftApCommonGuideBinding;", "b", "Lcom/tplink/iot/databinding/ActivitySoftApCommonGuideBinding;", "binding", "c", "Ljava/lang/Integer;", "longitude", "d", "latitude", "Lcom/tplink/libtpwifi/TPWifiScanReceiver;", "e", "Lcom/tplink/libtpwifi/TPWifiScanReceiver;", "tpWifiScanReceiver", "Lio/reactivex/disposables/b;", "f", "Lio/reactivex/disposables/b;", "locationDisposable", "g", "checkWifiScanDisposable", "", "i", "J", "obStartTime", "<init>", "()V", "o", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SoftApCommonGuideActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String deviceModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivitySoftApCommonGuideBinding binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Integer longitude;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Integer latitude;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TPWifiScanReceiver tpWifiScanReceiver;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b locationDisposable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b checkWifiScanDisposable;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long obStartTime;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f56504k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.softap.common.SoftApCommonGuideActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SoftApCommonGuideActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/quicksetup/softap/common/SoftApCommonGuideActivity$a;", "", "Landroid/content/Context;", "activity", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "", "REQUEST_LOCATION", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context activity, String str) {
            j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) SoftApCommonGuideActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("device_model", str);
            intent.putExtras(bundle);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void Ah() {
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        Drawable drawable = activitySoftApCommonGuideBinding.f29817d.getDrawable();
        j.g(drawable, "binding.imageCheckLed.drawable");
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).start();
        }
    }

    private final void Bh() {
        q<DeviceLocationInfo> qVarG = m00.c.h().g(5000L);
        final l<DeviceLocationInfo, pf0.j> lVar = new l<DeviceLocationInfo, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.softap.common.SoftApCommonGuideActivity$initLongitudeLatitude$1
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
        this.locationDisposable = qVarG.G(new g() { // from class: com.tplink.iot.view.quicksetup.softap.common.a
            @Override // df0.g
            public final void accept(Object obj) {
                SoftApCommonGuideActivity.Ch(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Dh() {
        String string = getString(ix.b.a(this.deviceModel));
        j.g(string, "getString(SoftApOnboardi…ttomTipText(deviceModel))");
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding2 = null;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        w0.o(activitySoftApCommonGuideBinding.f29820g, string, ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.quicksetup.softap.common.b
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                SoftApCommonGuideActivity.Eh(this.f56513a);
            }
        });
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding3 = this.binding;
        if (activitySoftApCommonGuideBinding3 == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding3 = null;
        }
        activitySoftApCommonGuideBinding3.f29823o.setText(ix.b.i(this.deviceModel));
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding4 = this.binding;
        if (activitySoftApCommonGuideBinding4 == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding4 = null;
        }
        activitySoftApCommonGuideBinding4.f29821i.setText(ix.b.d(this.deviceModel));
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding5 = this.binding;
        if (activitySoftApCommonGuideBinding5 == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding5 = null;
        }
        activitySoftApCommonGuideBinding5.f29822k.setText(ix.b.h(this.deviceModel));
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding6 = this.binding;
        if (activitySoftApCommonGuideBinding6 == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding6 = null;
        }
        activitySoftApCommonGuideBinding6.f29815b.setText(getString(ix.b.b(this.deviceModel)));
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding7 = this.binding;
        if (activitySoftApCommonGuideBinding7 == null) {
            j.y("binding");
        } else {
            activitySoftApCommonGuideBinding2 = activitySoftApCommonGuideBinding7;
        }
        activitySoftApCommonGuideBinding2.f29817d.setImageResource(ix.b.c(this.deviceModel));
        Jh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(SoftApCommonGuideActivity this$0) {
        j.h(this$0, "this$0");
        this$0.vh();
    }

    private final void Fh() {
        if (this.tpWifiScanReceiver == null) {
            TPWifiScanReceiver tPWifiScanReceiver = new TPWifiScanReceiver();
            this.tpWifiScanReceiver = tPWifiScanReceiver;
            IntentFilter intentFilterB = TPWifiScanReceiver.b();
            j.g(intentFilterB, "makeWifiScanIntentFilter()");
            k10.a.a(this, tPWifiScanReceiver, intentFilterB);
        }
    }

    private final boolean Gh() {
        return d.H0().c("has_refused_location_permission", false);
    }

    public static final void Hh(Context context, String str) {
        INSTANCE.a(context, str);
    }

    private final void Ih() {
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        LottieAnimationView it = activitySoftApCommonGuideBinding.f29819f;
        j.g(it, "it");
        if (!(it.getVisibility() == 0) || it.n()) {
            return;
        }
        it.u();
    }

    private final void Jh() {
        if (jr.b.j(this.deviceModel)) {
            ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
            ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding2 = null;
            if (activitySoftApCommonGuideBinding == null) {
                j.y("binding");
                activitySoftApCommonGuideBinding = null;
            }
            ImageView imageView = activitySoftApCommonGuideBinding.f29817d;
            j.g(imageView, "binding.imageCheckLed");
            imageView.setVisibility(8);
            try {
                ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding3 = this.binding;
                if (activitySoftApCommonGuideBinding3 == null) {
                    j.y("binding");
                } else {
                    activitySoftApCommonGuideBinding2 = activitySoftApCommonGuideBinding3;
                }
                LottieAnimationView setupViewsForMarqueeLightStripIfNeeded$lambda$1 = activitySoftApCommonGuideBinding2.f29819f;
                setupViewsForMarqueeLightStripIfNeeded$lambda$1.h();
                setupViewsForMarqueeLightStripIfNeeded$lambda$1.setAnimation(R.raw.light_strip_marquee_ap_mode);
                setupViewsForMarqueeLightStripIfNeeded$lambda$1.setProgress(0.0f);
                setupViewsForMarqueeLightStripIfNeeded$lambda$1.q();
                j.g(setupViewsForMarqueeLightStripIfNeeded$lambda$1, "setupViewsForMarqueeLightStripIfNeeded$lambda$1");
                setupViewsForMarqueeLightStripIfNeeded$lambda$1.setVisibility(0);
            } catch (Exception unused) {
                qb0.a.f("Lottie", "Load local json lottie anim error.");
            }
        }
    }

    private final void Kh() {
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        Drawable drawable = activitySoftApCommonGuideBinding.f29817d.getDrawable();
        j.g(drawable, "binding.imageCheckLed.drawable");
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).stop();
        }
        Lh(false);
    }

    private final void Lh(boolean z11) {
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = null;
        if (z11) {
            ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding2 = this.binding;
            if (activitySoftApCommonGuideBinding2 == null) {
                j.y("binding");
            } else {
                activitySoftApCommonGuideBinding = activitySoftApCommonGuideBinding2;
            }
            activitySoftApCommonGuideBinding.f29819f.h();
            return;
        }
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding3 = this.binding;
        if (activitySoftApCommonGuideBinding3 == null) {
            j.y("binding");
        } else {
            activitySoftApCommonGuideBinding = activitySoftApCommonGuideBinding3;
        }
        activitySoftApCommonGuideBinding.f29819f.p();
    }

    private final void initData() {
        this.deviceModel = getIntent().getStringExtra("device_model");
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        activitySoftApCommonGuideBinding.d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ph() {
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
            qb0.a.e("checkWifiScanResult is not AllWiFiPrepared");
            rh();
            return;
        }
        String strR = com.tplink.iot.view.quicksetup.base.j.r();
        if (com.tplink.iot.view.quicksetup.base.j.X(strR, this.deviceModel)) {
            qb0.a.e("checkWifiScanResult currentSSID isDeviceSSID");
            sh(strR);
            return;
        }
        TPWifiScanReceiver tPWifiScanReceiver = this.tpWifiScanReceiver;
        if (tPWifiScanReceiver == null) {
            qb0.a.e("checkWifiScanResult tpWifiScanReceiver = null");
            rh();
            return;
        }
        List<ScanResult> listA = tPWifiScanReceiver != null ? tPWifiScanReceiver.a() : null;
        if (listA == null || listA.isEmpty()) {
            qb0.a.e("checkWifiScanResult scanResultList == null || scanResultList.isEmpty()");
            rh();
            return;
        }
        List<ScanResult> listD = com.tplink.iot.view.quicksetup.base.j.D(listA, this.deviceModel);
        if (listD == null || listD.isEmpty()) {
            qb0.a.e("checkWifiScanResult split == null || split.isEmpty()");
            rh();
        } else if (listD.size() == 1) {
            qb0.a.e("checkWifiScanResult splitScanResultList.size() == 1");
            sh(listD.get(0).SSID);
        } else {
            qb0.a.e("checkWifiScanResult gotoBulbSSIDList");
            uh(listD);
        }
    }

    private final void qh() {
        s.J(this.deviceModel);
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        activitySoftApCommonGuideBinding.f29815b.h();
        if (com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
            qb0.a.e("isAllWiFiPrepared startScan");
            th();
        } else if (Gh()) {
            qb0.a.e("HasDenyLocationPermission gotoBulbSSIDListEmpty");
            rh();
        } else {
            qb0.a.e("gotoWifiLocationAllowActivity");
            wh();
        }
    }

    private final void rh() {
        SoftAPBulbSSIDEmptyActivity.mh(this, new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime));
    }

    private final void sh(String str) {
        SoftAPConnectBulbActivity.oi(this, str, new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime));
    }

    private final void th() {
        Bh();
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding2 = null;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        activitySoftApCommonGuideBinding.f29815b.g();
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding3 = this.binding;
        if (activitySoftApCommonGuideBinding3 == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding3 = null;
        }
        activitySoftApCommonGuideBinding3.f29820g.setEnabled(false);
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding4 = this.binding;
        if (activitySoftApCommonGuideBinding4 == null) {
            j.y("binding");
        } else {
            activitySoftApCommonGuideBinding2 = activitySoftApCommonGuideBinding4;
        }
        activitySoftApCommonGuideBinding2.f29820g.setAlpha(0.5f);
        i.k().s();
        xh();
    }

    private final void uh(List<ScanResult> list) {
        Intent intent = new Intent(this, (Class<?>) SoftAPBulbSSIDListActivity.class);
        if (list != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("bulb_ssid_list", (Serializable) list);
            bundle.putSerializable("quick_setup_bundle", new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime));
            intent.putExtras(bundle);
        }
        startActivity(intent);
    }

    private final void vh() {
        s.H(this.deviceModel);
        if (this.deviceModel == null || !com.tplink.iot.view.quicksetup.base.d.f().contains(this.deviceModel)) {
            SoftApResetHintActivity.INSTANCE.a(this, this.deviceModel);
        } else {
            LightStripSoftApResetHintActivity.INSTANCE.a(this, this.deviceModel);
        }
    }

    private final void wh() {
        WifiLocationAllowActivity.ph(this, new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime));
    }

    private final void xh() {
        q<Long> qVarO0 = q.f0(1L, 15L, 1L, 1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        final l<Long, pf0.j> lVar = new l<Long, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.softap.common.SoftApCommonGuideActivity$handleCheckWifiScanResult$1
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
                j.g(aLong, "aLong");
                if ((aLong.longValue() > 5 || this.this$0.longitude == null || this.this$0.latitude == null || !this.this$0.zh()) && ((aLong.longValue() <= 5 || !this.this$0.zh()) && aLong.longValue() != 15)) {
                    return;
                }
                qb0.a.e("handleCheckWifiScanResult aLong=" + aLong);
                this.this$0.ph();
                io.reactivex.disposables.b bVar = this.this$0.locationDisposable;
                if (bVar != null) {
                    bVar.dispose();
                }
                io.reactivex.disposables.b bVar2 = this.this$0.checkWifiScanDisposable;
                if (bVar2 != null) {
                    bVar2.dispose();
                }
            }
        };
        this.checkWifiScanDisposable = qVarO0.M0(new g() { // from class: com.tplink.iot.view.quicksetup.softap.common.c
            @Override // df0.g
            public final void accept(Object obj) {
                SoftApCommonGuideActivity.yh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zh() {
        List<ScanResult> listA;
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.a(this)) {
            return false;
        }
        TPWifiScanReceiver tPWifiScanReceiver = this.tpWifiScanReceiver;
        if (!((tPWifiScanReceiver == null || (listA = tPWifiScanReceiver.a()) == null || listA.isEmpty()) ? false : true)) {
            return false;
        }
        TPWifiScanReceiver tPWifiScanReceiver2 = this.tpWifiScanReceiver;
        List<ScanResult> listD = com.tplink.iot.view.quicksetup.base.j.D(tPWifiScanReceiver2 != null ? tPWifiScanReceiver2.a() : null, this.deviceModel);
        j.g(listD, "getSplitDeviceWifiScanRe…nResultList, deviceModel)");
        return listD.isEmpty() ^ true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 500 && i12 == -1) {
            th();
        } else {
            super.onActivityResult(i11, i12, intent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            onBackPressed();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_refresh_next) {
            qh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_soft_ap_common_guide);
        j.g(contentView, "setContentView(this, R.l…ity_soft_ap_common_guide)");
        this.binding = (ActivitySoftApCommonGuideBinding) contentView;
        initData();
        Dh();
        Fh();
        this.obStartTime = System.currentTimeMillis();
        s.I(this.deviceModel);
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
        Lh(true);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Ah();
        Ih();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        Kh();
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding = this.binding;
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding2 = null;
        if (activitySoftApCommonGuideBinding == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding = null;
        }
        activitySoftApCommonGuideBinding.f29815b.h();
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding3 = this.binding;
        if (activitySoftApCommonGuideBinding3 == null) {
            j.y("binding");
            activitySoftApCommonGuideBinding3 = null;
        }
        activitySoftApCommonGuideBinding3.f29820g.setEnabled(true);
        ActivitySoftApCommonGuideBinding activitySoftApCommonGuideBinding4 = this.binding;
        if (activitySoftApCommonGuideBinding4 == null) {
            j.y("binding");
        } else {
            activitySoftApCommonGuideBinding2 = activitySoftApCommonGuideBinding4;
        }
        activitySoftApCommonGuideBinding2.f29820g.setAlpha(1.0f);
        io.reactivex.disposables.b bVar = this.locationDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.checkWifiScanDisposable;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        super.onStop();
    }
}
