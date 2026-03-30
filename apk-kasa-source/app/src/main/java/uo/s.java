package uo;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentExtraInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.common.DeviceCommonConstant;
import f00.EventValuePair;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnboardingFireBaseUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u0010\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0000\u001a$\u0010\f\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0006\u0010\r\u001a\u00020\u0002\u001a,\u0010\u0010\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u000f\u001a\u00020\u000e\u001a$\u0010\u0011\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a$\u0010\u0012\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u001a$\u0010\u0016\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a4\u0010\u001a\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0000\u001a$\u0010\u001b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a$\u0010\u001c\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a$\u0010\u001d\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u001e\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u001a$\u0010\u001f\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010 \u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u001a$\u0010!\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\"\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u001a,\u0010$\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010#\u001a\u00020\u0017\u001a$\u0010%\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010&\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u001a,\u0010'\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010#\u001a\u00020\u0017\u001a,\u0010(\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010#\u001a\u00020\u0017\u001a,\u0010)\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010#\u001a\u00020\u0017\u001a$\u0010*\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010+\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u001a$\u0010,\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010-\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u001a\u0010\u0010/\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010.\u001a.\u00101\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\b\u00100\u001a\u0004\u0018\u00010\u0000\u001a$\u00102\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u00103\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u001a\u0010\u00104\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010.\u001a6\u00107\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\b\u00105\u001a\u0004\u0018\u00010\u00002\u0006\u00106\u001a\u00020\u000e\u001a$\u00108\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u00109\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u001a\u0010\u0010:\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010.\u001a$\u0010;\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a$\u0010<\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a,\u0010=\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010#\u001a\u00020\u0017\u001a6\u0010@\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u00002\b\u0010>\u001a\u0004\u0018\u00010\u00002\u0006\u0010?\u001a\u00020\u000e\u001a$\u0010A\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010C\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010B\u001a$\u0010D\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a$\u0010E\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a$\u0010F\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a$\u0010H\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0001\u0010G\u001a\u00020\u0000\u001a\u0006\u0010I\u001a\u00020\u0002\u001a$\u0010J\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0006\u0010K\u001a\u00020\u0002\u001a\u001a\u0010L\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u001a\u0010M\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a.\u0010O\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000H\u0002\u001a$\u0010Q\u001a\u00020P2\b\u0010\n\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000\u001a\u0017\u0010T\u001a\u00020P*\u00020\u00002\b\u0010S\u001a\u0004\u0018\u00010RH\u0082\u0004¨\u0006U"}, d2 = {"", "model", "Lpf0/j;", "I", "H", "J", "P", "Q", "softApName", "d0", "type", "deviceIdMD5", "b0", "c0", "", "ssidUsed", "F", ExifInterface.LONGITUDE_EAST, "f0", "Lcom/tplink/iot/view/quicksetup/bulb/utils/QuickSetupInfoBundle;", "quickSetupInfo", "e0", "D", "", "rssi", "keyType", "G", "h", "O", ExifInterface.LATITUDE_SOUTH, "R", ExifInterface.LONGITUDE_WEST, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "U", ExifInterface.GPS_DIRECTION_TRUE, FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "L", "Y", "X", "Z", "K", "a0", "N", "M", "y", "x", "Lcom/tplink/iot/view/quicksetup/base/QuickSetupInfoBean;", "w", Device.DEVICE_NAME, "n", "v", "u", "t", FirebaseAnalytics.Param.LOCATION, "manual", "m", "s", "r", "q", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "z", "j", DeviceCommonConstant.KEY_FW_VER, "needToUpgrade", "l", "p", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "o", "k", "B", "C", "breakPage", "i", "d", "b", "c", "e", "g", "action", "f", "Lf00/d;", "a", "", "value", "g0", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class s {
    public static final void A(String str, String str2, String str3) {
        f00.c.i(ResetParams.ON_BOARDING, "quicksetup_save_device_info_succeed", a(str, str2, str3));
    }

    public static final void B(String str, String str2, String str3) {
        f("quick_setup_select_sub_device", str, str2, str3);
    }

    public static final void C(String str, String str2, String str3) {
        f("quick_setup_unselect_sub_device", str, str2, str3);
    }

    public static final void D(String str, String str2, String str3) {
        f("softap_rescan_wifilist", str, str2, str3);
    }

    public static final void E(String str, String str2, String str3) {
        f("softap_wifilist_failed", str, str2, str3);
    }

    public static final void F(String str, String str2, String str3, boolean z11) {
        f00.c.i(ResetParams.ON_BOARDING, "softap_wifilist_succeed", a(str, str2, str3), g0("ssid_used", Boolean.valueOf(z11)));
    }

    public static final void G(String str, String str2, String str3, int i11, String keyType) {
        kotlin.jvm.internal.j.h(keyType, "keyType");
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.q("rssi", Integer.valueOf(i11));
        jVar.r("key_type", keyType);
        f00.c.i(ResetParams.ON_BOARDING, "softap_select_ssid", a(str, str2, str3), g0("ssid_info", jVar));
    }

    public static final void H(String str) {
        f00.c.i(ResetParams.ON_BOARDING, "led_error", g0("model", str));
    }

    public static final void I(String str) {
        f00.c.i(ResetParams.ON_BOARDING, "led_status", g0("model", str));
    }

    public static final void J(String str) {
        f00.c.i(ResetParams.ON_BOARDING, "connect_ap", g0("model", str));
    }

    public static final void K(String str, String str2, String str3, int i11) {
        f00.c.i(ResetParams.ON_BOARDING, "ap_cloud_discovery_succeed", a(str, str2, str3), g0(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(i11)));
    }

    public static final void L(String str, String str2, String str3, int i11) {
        f00.c.i(ResetParams.ON_BOARDING, "softap_connect_succeed", a(str, str2, str3), g0(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(i11)));
    }

    public static final void M(QuickSetupInfoBundle quickSetupInfoBundle) {
        N(quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceType() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceIdMD5() : null);
    }

    public static final void N(String str, String str2, String str3) {
        f("softap_connect_qs_failed", str, str2, str3);
    }

    public static final void O(String str, String str2, String str3) {
        f("softap_connect_to_ap", str, str2, str3);
    }

    public static final void P(String str) {
        f00.c.i(ResetParams.ON_BOARDING, "softap_device_scan_begin", g0("model", str));
    }

    public static final void Q(String str) {
        f00.c.i(ResetParams.ON_BOARDING, "softap_device_scan_failed", g0("model", str));
    }

    public static final void R(QuickSetupInfoBundle quickSetupInfoBundle) {
        S(quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceType() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceIdMD5() : null);
    }

    public static final void S(String str, String str2, String str3) {
        f("softap_inherit_begin", str, str2, str3);
    }

    public static final void T(QuickSetupInfoBundle quickSetupInfoBundle) {
        U(quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceType() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceIdMD5() : null);
    }

    public static final void U(String str, String str2, String str3) {
        f("softap_inherit_no", str, str2, str3);
    }

    public static final void V(QuickSetupInfoBundle quickSetupInfoBundle) {
        W(quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceType() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceIdMD5() : null);
    }

    public static final void W(String str, String str2, String str3) {
        f("softap_inherit_yes", str, str2, str3);
    }

    public static final void X(QuickSetupInfoBundle quickSetupInfoBundle) {
        Y(quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceType() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceIdMD5() : null);
    }

    public static final void Y(String str, String str2, String str3) {
        f("softap_pair_begin", str, str2, str3);
    }

    public static final void Z(String str, String str2, String str3, int i11) {
        f00.c.i(ResetParams.ON_BOARDING, "ap_scan_succeed", a(str, str2, str3), g0(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(i11)));
    }

    public static final EventValuePair a(String str, String str2, String str3) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        return g0("device_info", new DeviceInfo(str, str2, str3));
    }

    public static final void a0(String str, String str2, String str3, int i11) {
        f00.c.i(ResetParams.ON_BOARDING, "ap_pairing_failed", a(str, str2, str3), g0(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(i11)));
    }

    public static final void b(String str, String str2, String str3) {
        f00.c.i(ResetParams.ON_BOARDING, "bluetooth_scan_succeed", a(str, str2, str3));
    }

    public static final void b0(String str, String str2, String str3) {
        f("softap_scan_succeed", str, str2, str3);
    }

    public static final void c() {
        f00.c.i(ResetParams.ON_BOARDING, "bluetooth_scan_timeout", new EventValuePair[0]);
    }

    public static final void c0() {
        f00.c.i(ResetParams.ON_BOARDING, "softap_scan_timeout", new EventValuePair[0]);
    }

    public static final void d() {
        f00.c.i(ResetParams.ON_BOARDING, "bluetooth_succeed", new EventValuePair[0]);
    }

    public static final void d0(String str) {
        f00.c.i(ResetParams.ON_BOARDING, "softap_succeed", g0("softap_name", str));
    }

    public static final void e(String str, String str2) {
        f00.c.j(ResetParams.ON_BOARDING, "onboarding_process", a(str, str2, null), new EventValuePair("process", "start"));
    }

    public static final void e0(QuickSetupInfoBundle quickSetupInfoBundle) {
        f0(quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceType() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceIdMD5() : null);
    }

    private static final void f(String str, String str2, String str3, String str4) {
        f00.c.i(ResetParams.ON_BOARDING, str, a(str2, str3, str4));
    }

    public static final void f0(String str, String str2, String str3) {
        f("wifilist_select_ssid_ssid_unfound", str, str2, str3);
    }

    public static final void g(String str, String str2) {
        f00.c.j(ResetParams.ON_BOARDING, "onboarding_process", a(str, str2, null), new EventValuePair("process", StreamFinish.StreamFinishReason.FINISH));
    }

    private static final EventValuePair g0(String str, Object obj) {
        if (obj == null) {
            obj = "";
        }
        return new EventValuePair(str, obj);
    }

    public static final void h(String str, String str2, String str3) {
        f("softap_manual_ssid", str, str2, str3);
    }

    public static final void i(String str, String str2, String breakPage) {
        kotlin.jvm.internal.j.h(breakPage, "breakPage");
        f00.c.i(ResetParams.ON_BOARDING, "onboarding_break", a(str, str2, null), g0("break_page", breakPage));
    }

    public static final void j(String str, String str2, String str3, int i11) {
        f00.c.i(ResetParams.ON_BOARDING, "onboarding_succeed", a(str, str2, str3), g0(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(i11)));
    }

    public static final void k(String str, String str2, String str3) {
        f("quick_setup_add_sub_device", str, str2, str3);
    }

    public static final void l(String str, String str2, String str3, String str4, boolean z11) {
        f00.c.i(ResetParams.ON_BOARDING, "quicksetup_check_firmware", a(str, str2, str3), g0("fw_ver", str4), g0("need_to_upgrade", Boolean.valueOf(z11)));
    }

    public static final void m(String str, String str2, String str3, String str4, boolean z11) {
        EventValuePair[] eventValuePairArr = new EventValuePair[3];
        eventValuePairArr[0] = a(str, str2, str3);
        eventValuePairArr[1] = g0("manual", Boolean.valueOf(z11));
        if (str4 == null) {
            str4 = "";
        }
        eventValuePairArr[2] = g0(FirebaseAnalytics.Param.LOCATION, str4);
        f00.c.i(ResetParams.ON_BOARDING, "quicksetup_edit_location", eventValuePairArr);
    }

    public static final void n(String str, String str2, String str3, String str4) {
        EventValuePair[] eventValuePairArr = new EventValuePair[2];
        eventValuePairArr[0] = a(str, str2, str3);
        if (str4 == null) {
            str4 = "";
        }
        eventValuePairArr[1] = g0("device_name", str4);
        f00.c.i(ResetParams.ON_BOARDING, "quicksetup_edit_name", eventValuePairArr);
    }

    public static final void o(CommonQuickSetupBean commonQuickSetupBean) {
        QuickSetupComponentResult componentResult;
        QuickSetupComponentExtraInfoBean extraInfo;
        QuickSetupComponentResult componentResult2;
        QuickSetupComponentExtraInfoBean extraInfo2;
        p((commonQuickSetupBean == null || (componentResult2 = commonQuickSetupBean.getComponentResult()) == null || (extraInfo2 = componentResult2.getExtraInfo()) == null) ? null : extraInfo2.getDeviceType(), (commonQuickSetupBean == null || (componentResult = commonQuickSetupBean.getComponentResult()) == null || (extraInfo = componentResult.getExtraInfo()) == null) ? null : extraInfo.getDeviceModel(), commonQuickSetupBean != null ? commonQuickSetupBean.getDeviceIdMD5() : null);
    }

    public static final void p(String str, String str2, String str3) {
        f("quick_setup_auto_update", str, str2, str3);
    }

    public static final void q(QuickSetupInfoBean quickSetupInfoBean) {
        s(quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceType() : null, quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceModel() : null, quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceIdMD5() : null);
    }

    public static final void r(QuickSetupInfoBundle quickSetupInfoBundle) {
        s(quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceType() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceIdMD5() : null);
    }

    public static final void s(String str, String str2, String str3) {
        f("quick_setup_icon", str, str2, str3);
    }

    public static final void t(QuickSetupInfoBean quickSetupInfoBean) {
        v(quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceType() : null, quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceModel() : null, quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceIdMD5() : null);
    }

    public static final void u(QuickSetupInfoBundle quickSetupInfoBundle) {
        v(quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceType() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceIdMD5() : null);
    }

    public static final void v(String str, String str2, String str3) {
        f("quick_setup_location", str, str2, str3);
    }

    public static final void w(QuickSetupInfoBean quickSetupInfoBean) {
        y(quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceType() : null, quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceModel() : null, quickSetupInfoBean != null ? quickSetupInfoBean.getDeviceIdMD5() : null);
    }

    public static final void x(QuickSetupInfoBundle quickSetupInfoBundle) {
        y(quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceType() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceModel() : null, quickSetupInfoBundle != null ? quickSetupInfoBundle.getDeviceIdMD5() : null);
    }

    public static final void y(String str, String str2, String str3) {
        f("quick_setup_nickname", str, str2, str3);
    }

    public static final void z(String str, String str2, String str3) {
        f00.c.i(ResetParams.ON_BOARDING, "quicksetup_save_device_info_failed", a(str, str2, str3));
    }
}
