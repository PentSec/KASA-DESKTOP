package com.tplink.iot.view.quicksetup.plug;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.net.wifi.ScanResult;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.Utils.extension.w;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.quicksetup.base.wifi.d;
import com.tplink.iot.view.quicksetup.bulb.SoftAPBulbSSIDEmptyActivity;
import com.tplink.iot.view.quicksetup.bulb.SoftAPBulbSSIDListActivity;
import com.tplink.iot.view.quicksetup.bulb.SoftAPConnectBulbActivity;
import com.tplink.iot.view.quicksetup.bulb.WifiLocationAllowActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.widget.plug.g;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.quicksetup.DeviceLocationInfo;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import com.tplink.libtpwifi.TPWifiScanReceiver;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.db.android.model.Device;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import uo.s;
import wc0.i;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: SoftApPlugGuideActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 k2\u00020\u00012\u00020\u0002:\u00012B\u0007¢\u0006\u0004\bi\u0010jJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0003H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0002J\u0012\u0010\u001c\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u0010 \u001a\u00020\u00032\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0002J\u0012\u0010#\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014J\b\u0010$\u001a\u00020\u0003H\u0014J\b\u0010%\u001a\u00020\u0003H\u0014J\b\u0010&\u001a\u00020\u0003H\u0016J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010'\u001a\u00020!H\u0015J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010*\u001a\u00020)H\u0016J\"\u00101\u001a\u00020\u00032\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\b\u00100\u001a\u0004\u0018\u00010/H\u0014R\u0016\u00104\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010I\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0018\u0010^\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010]R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006l"}, d2 = {"Lcom/tplink/iot/view/quicksetup/plug/SoftApPlugGuideActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "uh", "initView", "Lh", "ph", "Mh", "Nh", "Oh", "Dh", "qh", "Gh", "rh", "Ih", "th", "xh", "Eh", "", "Jh", "vh", "zh", "Ah", "Ch", "sh", "", "ssid", "wh", "", "Landroid/net/wifi/ScanResult;", "scanResultList", "yh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onStop", "onDestroy", "onBackPressed", "outState", "onSaveInstanceState", "Landroid/view/View;", "v", "onClick", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "a", "Landroid/view/View;", "layoutFirst", "b", "layoutSecond", "Landroid/widget/ImageView;", "c", "Landroid/widget/ImageView;", "imgLedFirst", "d", "imgLedSecond", "Lcom/tplink/libbaseui/base/widget/TPRefreshableButton2;", "e", "Lcom/tplink/libbaseui/base/widget/TPRefreshableButton2;", "btnRefreshNext", "Landroid/widget/TextView;", "f", "Landroid/widget/TextView;", "tvBottomTip", "g", "tvPowerUpHint", "i", "Ljava/lang/String;", Device.DEVICE_MODEL, "k", "Z", "isDefaultPage", "Lcom/tplink/iot/widget/plug/g;", "o", "Lcom/tplink/iot/widget/plug/g;", "firstLedAnim", "p", "secondLedAnim", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV2;", "q", "Lcom/tplink/libbaseui/base/utils/TPMaterialDialogV2;", "saveModeDialog", "r", "Ljava/lang/Integer;", "longitude", "s", "latitude", "Lio/reactivex/disposables/b;", "Lio/reactivex/disposables/b;", "locationDisposable", "w", "checkWifiScanDisposable", "Lcom/tplink/libtpwifi/TPWifiScanReceiver;", "x", "Lcom/tplink/libtpwifi/TPWifiScanReceiver;", "tpWifiScanReceiver", "", "y", "J", "obStartTime", "<init>", "()V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SoftApPlugGuideActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private View layoutFirst;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View layoutSecond;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ImageView imgLedFirst;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ImageView imgLedSecond;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TPRefreshableButton2 btnRefreshNext;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private TextView tvBottomTip;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private TextView tvPowerUpHint;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private g firstLedAnim;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private g secondLedAnim;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private TPMaterialDialogV2 saveModeDialog;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Integer longitude;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private Integer latitude;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b locationDisposable;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b checkWifiScanDisposable;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private TPWifiScanReceiver tpWifiScanReceiver;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private long obStartTime;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Map<Integer, View> f56434z = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String deviceModel = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isDefaultPage = true;

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.plug.SoftApPlugGuideActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SoftApPlugGuideActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/quicksetup/plug/SoftApPlugGuideActivity$a;", "", "Landroid/content/Context;", "activity", "", Device.DEVICE_MODEL, "Lpf0/j;", "a", "", "REQUEST_LOCATION", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Context activity, String str) {
            j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) SoftApPlugGuideActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("device_model", str);
            intent.putExtras(bundle);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void Ah() {
        q<Long> qVarO0 = q.f0(1L, 15L, 1L, 1L, TimeUnit.SECONDS).R0(jf0.a.c()).o0(bf0.a.a());
        final l<Long, pf0.j> lVar = new l<Long, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.plug.SoftApPlugGuideActivity$handleCheckWifiScanResult$1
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
                if ((aLong.longValue() > 5 || this.this$0.longitude == null || this.this$0.latitude == null || !this.this$0.Ch()) && ((aLong.longValue() <= 5 || !this.this$0.Ch()) && aLong.longValue() != 15)) {
                    return;
                }
                qb0.a.e("handleCheckWifiScanResult aLong=" + aLong);
                this.this$0.sh();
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
        this.checkWifiScanDisposable = qVarO0.M0(new df0.g() { // from class: com.tplink.iot.view.quicksetup.plug.b
            @Override // df0.g
            public final void accept(Object obj) {
                SoftApPlugGuideActivity.Bh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Ch() {
        List<ScanResult> listA;
        if (!d.a(this)) {
            return false;
        }
        TPWifiScanReceiver tPWifiScanReceiver = this.tpWifiScanReceiver;
        if (!((tPWifiScanReceiver == null || (listA = tPWifiScanReceiver.a()) == null || listA.isEmpty()) ? false : true)) {
            return false;
        }
        TPWifiScanReceiver tPWifiScanReceiver2 = this.tpWifiScanReceiver;
        List<ScanResult> listC = com.tplink.iot.view.quicksetup.base.j.C(tPWifiScanReceiver2 != null ? tPWifiScanReceiver2.a() : null, EnumDeviceType.TAPO_PLUG, this.deviceModel);
        j.g(listC, "getSplitDeviceWifiScanRe…e.TAPO_PLUG, deviceModel)");
        return listC.isEmpty() ^ true;
    }

    private final void Dh() {
        Drawable[] drawableArr = new Drawable[2];
        ImageView imageView = null;
        Drawable drawable = ResourcesCompat.getDrawable(getResources(), com.tplink.iot.view.quicksetup.base.c.A0(this.deviceModel), null);
        if (drawable == null) {
            return;
        }
        drawableArr[0] = drawable;
        Drawable drawable2 = ResourcesCompat.getDrawable(getResources(), com.tplink.iot.view.quicksetup.base.c.n0(this.deviceModel), null);
        if (drawable2 == null) {
            return;
        }
        drawableArr[1] = drawable2;
        g gVar = new g(drawableArr, 1000L);
        ImageView imageView2 = this.imgLedFirst;
        if (imageView2 == null) {
            j.y("imgLedFirst");
        } else {
            imageView = imageView2;
        }
        gVar.a(imageView);
        gVar.c();
        this.firstLedAnim = gVar;
    }

    private final void Eh() {
        q<DeviceLocationInfo> qVarG = m00.c.h().g(5000L);
        final l<DeviceLocationInfo, pf0.j> lVar = new l<DeviceLocationInfo, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.plug.SoftApPlugGuideActivity$initLongitudeLatitude$1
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
        this.locationDisposable = qVarG.G(new df0.g() { // from class: com.tplink.iot.view.quicksetup.plug.a
            @Override // df0.g
            public final void accept(Object obj) {
                SoftApPlugGuideActivity.Fh(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Gh() {
        Drawable[] drawableArr = new Drawable[2];
        ImageView imageView = null;
        Drawable drawable = ResourcesCompat.getDrawable(getResources(), com.tplink.iot.view.quicksetup.base.c.R0(this.deviceModel), null);
        if (drawable == null) {
            return;
        }
        drawableArr[0] = drawable;
        Drawable drawable2 = ResourcesCompat.getDrawable(getResources(), com.tplink.iot.view.quicksetup.base.c.O0(this.deviceModel), null);
        if (drawable2 == null) {
            return;
        }
        drawableArr[1] = drawable2;
        g gVar = new g(drawableArr, 1000L);
        ImageView imageView2 = this.imgLedSecond;
        if (imageView2 == null) {
            j.y("imgLedSecond");
        } else {
            imageView = imageView2;
        }
        gVar.a(imageView);
        gVar.c();
        this.secondLedAnim = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(SoftApPlugGuideActivity this$0) {
        j.h(this$0, "this$0");
        this$0.Nh();
    }

    private final void Ih() {
        if (this.tpWifiScanReceiver == null) {
            TPWifiScanReceiver tPWifiScanReceiver = new TPWifiScanReceiver();
            this.tpWifiScanReceiver = tPWifiScanReceiver;
            IntentFilter intentFilterB = TPWifiScanReceiver.b();
            j.g(intentFilterB, "makeWifiScanIntentFilter()");
            k10.a.a(this, tPWifiScanReceiver, intentFilterB);
        }
    }

    private final boolean Jh() {
        return r10.d.H0().c("has_refused_location_permission", false);
    }

    public static final void Kh(Context context, String str) {
        INSTANCE.a(context, str);
    }

    private final void Lh() {
        TextView textView = this.tvPowerUpHint;
        TPRefreshableButton2 tPRefreshableButton2 = null;
        if (textView == null) {
            j.y("tvPowerUpHint");
            textView = null;
        }
        textView.setText(com.tplink.iot.view.quicksetup.base.c.f1(this.deviceModel));
        TPRefreshableButton2 tPRefreshableButton22 = this.btnRefreshNext;
        if (tPRefreshableButton22 == null) {
            j.y("btnRefreshNext");
        } else {
            tPRefreshableButton2 = tPRefreshableButton22;
        }
        tPRefreshableButton2.setText(getString(com.tplink.iot.view.quicksetup.base.c.d1(this.deviceModel)));
        w.d(findViewById(R.id.tv_led_blinking), com.tplink.iot.view.quicksetup.base.c.i1(this.deviceModel));
        w.d(findViewById(R.id.tv_led_blinking_hint), com.tplink.iot.view.quicksetup.base.c.g1(this.deviceModel));
        w.d(findViewById(R.id.tv_led_not_blinking), getString(com.tplink.iot.view.quicksetup.base.c.j1(this.deviceModel)));
        w.d(findViewById(R.id.tv_led_not_blinking_hint), com.tplink.iot.view.quicksetup.base.c.h1(this, this.deviceModel));
    }

    private final void Mh() {
        this.isDefaultPage = true;
        View view = this.layoutFirst;
        View view2 = null;
        if (view == null) {
            j.y("layoutFirst");
            view = null;
        }
        view.setVisibility(0);
        View view3 = this.layoutSecond;
        if (view3 == null) {
            j.y("layoutSecond");
        } else {
            view2 = view3;
        }
        view2.setVisibility(8);
        Dh();
        rh();
    }

    private final void Nh() {
        s.H(this.deviceModel);
        this.isDefaultPage = false;
        View view = this.layoutFirst;
        View view2 = null;
        if (view == null) {
            j.y("layoutFirst");
            view = null;
        }
        view.setVisibility(8);
        View view3 = this.layoutSecond;
        if (view3 == null) {
            j.y("layoutSecond");
        } else {
            view2 = view3;
        }
        view2.setVisibility(0);
        Gh();
        qh();
    }

    private final void Oh() {
        if (this.saveModeDialog == null) {
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
            builder.j(getString(R.string.quicksetup_save_mode_off));
            builder.o(R.string.common_ok, R.color.common_iot_main_blue, null);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            this.saveModeDialog = builder.create();
        }
        TPMaterialDialogV2 tPMaterialDialogV2 = this.saveModeDialog;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.show();
        }
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.layout_first);
        j.g(viewFindViewById, "findViewById(R.id.layout_first)");
        this.layoutFirst = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.layout_second);
        j.g(viewFindViewById2, "findViewById(R.id.layout_second)");
        this.layoutSecond = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.img_led_first);
        j.g(viewFindViewById3, "findViewById(R.id.img_led_first)");
        this.imgLedFirst = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.img_led_second);
        j.g(viewFindViewById4, "findViewById(R.id.img_led_second)");
        this.imgLedSecond = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.quicksetup_introduce_commmon_refresh_next);
        j.g(viewFindViewById5, "findViewById(R.id.quicks…uce_commmon_refresh_next)");
        this.btnRefreshNext = (TPRefreshableButton2) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.tv_power_up_hint);
        j.g(viewFindViewById6, "findViewById(R.id.tv_power_up_hint)");
        this.tvPowerUpHint = (TextView) viewFindViewById6;
        TPRefreshableButton2 tPRefreshableButton2 = this.btnRefreshNext;
        TextView textView = null;
        if (tPRefreshableButton2 == null) {
            j.y("btnRefreshNext");
            tPRefreshableButton2 = null;
        }
        tPRefreshableButton2.setOnClickListener(this);
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        ((ImageView) findViewById(R.id.img_first)).setImageResource(com.tplink.iot.view.quicksetup.base.c.s0(this.deviceModel));
        ((ImageView) findViewById(R.id.img_second)).setImageResource(com.tplink.iot.view.quicksetup.base.c.Q0(this.deviceModel));
        Lh();
        View viewFindViewById7 = findViewById(R.id.tv_bottom_tip);
        j.g(viewFindViewById7, "findViewById(R.id.tv_bottom_tip)");
        TextView textView2 = (TextView) viewFindViewById7;
        this.tvBottomTip = textView2;
        if (textView2 == null) {
            j.y("tvBottomTip");
        } else {
            textView = textView2;
        }
        w0.o(textView, getString(ix.b.a(this.deviceModel)), ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.quicksetup.plug.c
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                SoftApPlugGuideActivity.Hh(this.f56437a);
            }
        });
        Mh();
        if (com.tplink.iot.view.quicksetup.base.j.a0(this)) {
            Oh();
        }
    }

    private final void ph() {
        if (this.isDefaultPage) {
            finish();
        } else {
            Mh();
        }
    }

    private final void qh() {
        g gVar = this.firstLedAnim;
        if (gVar != null) {
            gVar.b();
            this.firstLedAnim = null;
        }
    }

    private final void rh() {
        g gVar = this.secondLedAnim;
        if (gVar != null) {
            gVar.b();
            this.secondLedAnim = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sh() {
        if (!d.a(this)) {
            qb0.a.e("checkWifiScanResult is not AllWiFiPrepared");
            vh();
            return;
        }
        String strR = com.tplink.iot.view.quicksetup.base.j.r();
        if (com.tplink.iot.view.quicksetup.base.j.Z(strR)) {
            qb0.a.e("checkWifiScanResult currentSSID isPlugSSID");
            wh(strR);
            return;
        }
        TPWifiScanReceiver tPWifiScanReceiver = this.tpWifiScanReceiver;
        if (tPWifiScanReceiver == null) {
            qb0.a.e("checkWifiScanResult tpWifiScanReceiver = null");
            vh();
            return;
        }
        List<ScanResult> listA = tPWifiScanReceiver != null ? tPWifiScanReceiver.a() : null;
        if (listA == null || listA.isEmpty()) {
            qb0.a.e("checkWifiScanResult scanResultList == null || scanResultList.isEmpty()");
            vh();
            return;
        }
        List<ScanResult> listC = com.tplink.iot.view.quicksetup.base.j.C(listA, EnumDeviceType.TAPO_PLUG, this.deviceModel);
        if (listC == null || listC.isEmpty()) {
            qb0.a.e("checkWifiScanResult split == null || split.isEmpty()");
            vh();
        } else if (listC.size() == 1) {
            qb0.a.e("checkWifiScanResult splitScanResultList.size() == 1");
            wh(listC.get(0).SSID);
        } else {
            qb0.a.e("checkWifiScanResult gotoBulbSSIDList");
            yh(listC);
        }
    }

    private final void th() {
        TPRefreshableButton2 tPRefreshableButton2 = this.btnRefreshNext;
        if (tPRefreshableButton2 == null) {
            j.y("btnRefreshNext");
            tPRefreshableButton2 = null;
        }
        tPRefreshableButton2.h();
        if (d.a(this)) {
            qb0.a.e("isAllWiFiPrepared startScan");
            xh();
        } else if (Jh()) {
            qb0.a.e("HasDenyLocationPermission gotoBulbSSIDListEmpty");
            vh();
        } else {
            qb0.a.e("gotoWifiLocationAllowActivity");
            zh();
        }
        s.J(this.deviceModel);
    }

    private final void uh() {
        Bundle extras;
        Intent intent = getIntent();
        String string = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("device_model");
        if (string == null) {
            string = "";
        }
        this.deviceModel = string;
    }

    private final void vh() {
        SoftAPBulbSSIDEmptyActivity.mh(this, new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime));
    }

    private final void wh(String str) {
        SoftAPConnectBulbActivity.oi(this, str, new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime));
    }

    private final void xh() {
        Eh();
        TPRefreshableButton2 tPRefreshableButton2 = this.btnRefreshNext;
        TextView textView = null;
        if (tPRefreshableButton2 == null) {
            j.y("btnRefreshNext");
            tPRefreshableButton2 = null;
        }
        tPRefreshableButton2.g();
        TextView textView2 = this.tvBottomTip;
        if (textView2 == null) {
            j.y("tvBottomTip");
            textView2 = null;
        }
        textView2.setEnabled(false);
        TextView textView3 = this.tvBottomTip;
        if (textView3 == null) {
            j.y("tvBottomTip");
        } else {
            textView = textView3;
        }
        textView.setAlpha(0.5f);
        i.k().s();
        Ah();
    }

    private final void yh(List<ScanResult> list) {
        Intent intent = new Intent(this, (Class<?>) SoftAPBulbSSIDListActivity.class);
        if (list != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("bulb_ssid_list", (Serializable) list);
            bundle.putSerializable("quick_setup_bundle", new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime));
            intent.putExtras(bundle);
        }
        startActivity(intent);
    }

    private final void zh() {
        WifiLocationAllowActivity.ph(this, new QuickSetupInfoBundle(this.longitude, this.latitude, this.deviceModel, this.obStartTime));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 500 && i12 == -1) {
            xh();
        } else {
            super.onActivityResult(i11, i12, intent);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ph();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == R.id.img_back) {
            ph();
        } else {
            if (id2 != R.id.quicksetup_introduce_commmon_refresh_next) {
                return;
            }
            th();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_softap_plug_guide);
        uh();
        initView();
        Ih();
        this.obStartTime = System.currentTimeMillis();
        s.I(this.deviceModel);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (k.a() == 0) {
            return;
        }
        TPMaterialDialogV2 tPMaterialDialogV2 = this.saveModeDialog;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.saveModeDialog = null;
        }
        TPWifiScanReceiver tPWifiScanReceiver = this.tpWifiScanReceiver;
        if (tPWifiScanReceiver != null) {
            unregisterReceiver(tPWifiScanReceiver);
        }
        qh();
        rh();
        io.reactivex.disposables.b bVar = this.locationDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        io.reactivex.disposables.b bVar2 = this.checkWifiScanDisposable;
        if (bVar2 != null) {
            bVar2.dispose();
        }
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    protected void onSaveInstanceState(Bundle outState) {
        j.h(outState, "outState");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        TPRefreshableButton2 tPRefreshableButton2 = this.btnRefreshNext;
        TextView textView = null;
        if (tPRefreshableButton2 == null) {
            j.y("btnRefreshNext");
            tPRefreshableButton2 = null;
        }
        tPRefreshableButton2.h();
        TextView textView2 = this.tvBottomTip;
        if (textView2 == null) {
            j.y("tvBottomTip");
            textView2 = null;
        }
        textView2.setEnabled(true);
        TextView textView3 = this.tvBottomTip;
        if (textView3 == null) {
            j.y("tvBottomTip");
        } else {
            textView = textView3;
        }
        textView.setAlpha(1.0f);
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
