package com.tplink.hellotp.model;

import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import cn.f;
import com.tplink.hellotp.discovery.DeviceList;
import com.tplink.hellotp.discovery.d;
import com.tplink.hellotp.service.AppManagerService;
import com.tplink.hellotp.shared.AppManagerNotification;
import com.tplink.hellotp.shared.AppServiceTask;
import com.tplink.hellotp.shared.ReachabilityEnum;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.v;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplink.smarthome.model.SmartDevice;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.WirelessSecurity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import u7.p;
import ve0.c;
import x7.i;
import x7.k;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class AppManager {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Map<String, String> f21560q = new HashMap<String, String>() { // from class: com.tplink.hellotp.model.AppManager.1
        {
            put(DeviceType.SMART_PLUG.getValue(), "TP-LINK_Smart Plug_");
            put(DeviceType.SMART_PLUG_MINI.getValue(), "TP-LINK_Smart Plug_");
            put(DeviceType.SMART_SWITCH.getValue(), "TP-LINK_Smart Switch_");
            put(DeviceType.SMART_DIMMER.getValue(), "TP-LINK_Smart Dimmer_");
            put(DeviceType.SMART_BULB.getValue(), "TP-LINK_Smart Bulb_");
            put(DeviceType.EXTENDER_SMART_PLUG.getValue(), "TP-LINK_2G_EXT");
            put(DeviceType.UNKNOWN.getValue(), "");
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Map<String, Integer> f21561r = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.model.AppManager.2
        {
            put(DeviceType.SMART_PLUG.getValue(), 23);
            put(DeviceType.SMART_PLUG_MINI.getValue(), 23);
            put(DeviceType.SMART_SWITCH.getValue(), 25);
            put(DeviceType.SMART_DIMMER.getValue(), 25);
            put(DeviceType.SMART_BULB.getValue(), 23);
            put(DeviceType.EXTENDER_SMART_PLUG.getValue(), 19);
            put(DeviceType.UNKNOWN.getValue(), 0);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f21562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f21563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f21564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<APInfo> f21565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<HostInfo> f21566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HostInfo f21567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HostInfo f21568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private org.json.a f21569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private org.json.a f21570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private org.json.a f21571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AppServiceTask f21572k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f21573l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HostInfo f21574m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private d f21575n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Integer f21576o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Handler f21577p;

    class a implements Comparator<HostInfo> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(HostInfo hostInfo, HostInfo hostInfo2) {
            if (hostInfo == null || hostInfo2 == null || l.x().J(AppManager.this.f21562a, hostInfo.getAvailableAP().getSSID(), hostInfo.getAnyBSSID())) {
                return -1;
            }
            if (l.x().J(AppManager.this.f21562a, hostInfo2.getAvailableAP().getSSID(), hostInfo2.getAnyBSSID())) {
                return 1;
            }
            if (AppManager.this.F(hostInfo.getAvailableAP()) && !AppManager.this.F(hostInfo2.getAvailableAP())) {
                return -1;
            }
            if (!AppManager.this.F(hostInfo2.getAvailableAP()) || AppManager.this.F(hostInfo.getAvailableAP())) {
                return Integer.compare(hostInfo2.getAvailableAP().getRSSI(), hostInfo.getAvailableAP().getRSSI());
            }
            return 1;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21580b;

        static {
            int[] iArr = new int[AppServiceTask.values().length];
            f21580b = iArr;
            try {
                iArr[AppServiceTask.DISCOVER_WIFI_HOST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21580b[AppServiceTask.DISCOVER_DIRECT_HOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21580b[AppServiceTask.DISCOVER_NEARBY_HOST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21580b[AppServiceTask.DISCOVER_NEARBY_RE_HOST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21580b[AppServiceTask.DISCOVER_SMART_PLUGS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21580b[AppServiceTask.CONNECT_TO_HOST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21580b[AppServiceTask.CONNECT_TO_AP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21580b[AppServiceTask.CONNECT_TO_ANY_NEW_DEVICE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21580b[AppServiceTask.CONNECT_TO_HOST_RETRY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21580b[AppServiceTask.WAIT_FOR_WIFI_RECONNECT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21580b[AppServiceTask.ONBOARDING_TEST.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21580b[AppServiceTask.ADD_WIFI_CONFIGURATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21580b[AppServiceTask.ENABLE_ALL_WIFI_CONFIGURATION.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21580b[AppServiceTask.RESET_WIFI_INTERFACE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21580b[AppServiceTask.ENABLE_WIFI.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21580b[AppServiceTask.SLEEP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            int[] iArr2 = new int[DeviceType.values().length];
            f21579a = iArr2;
            try {
                iArr2[DeviceType.SMART_PLUG_MINI.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f21579a[DeviceType.SMART_DIMMER.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f21579a[DeviceType.EXTENDER_SMART_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f21579a[DeviceType.SMART_BULB.ordinal()] = 4;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f21579a[DeviceType.SMART_PLUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f21579a[DeviceType.SMART_SWITCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f21579a[DeviceType.RANGE_EXTENDER.ordinal()] = 7;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f21579a[DeviceType.IP_CAMERA.ordinal()] = 8;
            } catch (NoSuchFieldError unused24) {
            }
        }
    }

    public AppManager(i iVar, Context context) {
        r.e("AppManager", "object created");
        this.f21563b = iVar;
        this.f21562a = context;
        this.f21564c = new k(context, "AppManager");
        this.f21569h = new org.json.a();
        this.f21570i = new org.json.a();
        this.f21575n = new d();
        this.f21576o = 0;
        this.f21577p = new Handler();
        f0();
        c.b().n(this);
    }

    private void E(List<APInfo> list, APInfo aPInfo, DeviceType deviceType) {
        if (G(aPInfo.getSSID(), deviceType)) {
            if (aPInfo.getSecurity() != WirelessSecurity.NONE) {
                r.e("AppManager", aPInfo.getSSID() + " security mode is " + aPInfo.getSecurity().toString() + " for type " + deviceType.getValue());
                return;
            }
            r.e("AppManager", "new AP found " + aPInfo.getSSID() + SSLClient.WHITE_SPACE + aPInfo.getBSSID() + " for type " + deviceType.getValue());
            list.add(aPInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean F(APInfo aPInfo) {
        return aPInfo.getSSID().startsWith(AuthenticationConstants.CLIENT_TYPE_TP_LINK) && aPInfo.getSSID().endsWith("_EXT") && aPInfo.getSecurity() == WirelessSecurity.NONE;
    }

    private boolean G(String str, DeviceType deviceType) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return (str.toLowerCase().startsWith(Utils.M(f21560q.get(deviceType.getValue()), "").toLowerCase()) && str.length() == Utils.J(f21561r.get(deviceType.getValue()), 0)) || c(str, deviceType);
    }

    private boolean H(String str) {
        if (str.toLowerCase().startsWith("Kasa_Camera_".toLowerCase()) && str.length() == 16) {
            return true;
        }
        return str.toLowerCase().startsWith("Kasa_Cam_".toLowerCase()) && str.length() == 13;
    }

    private boolean I(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str.toLowerCase().startsWith("TP-LINK_Smart Bulb_".toLowerCase()) && str.length() == 23;
        }
        str2.hashCode();
        switch (str2) {
            case "KL400L5":
            case "KL420L5":
            case "KL430":
            case "KL400L10":
                if (!str.toLowerCase().startsWith("TP-LINK_Light Strip_".toLowerCase()) || str.length() != 24) {
                    break;
                }
                break;
            default:
                if (!str.toLowerCase().startsWith("TP-LINK_Smart Bulb_".toLowerCase()) || str.length() != 23) {
                    break;
                }
                break;
        }
    }

    private boolean J(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str.toLowerCase().startsWith("TP-LINK_Smart Plug_".toLowerCase()) && str.length() == 23;
        }
        str2.hashCode();
        if (str2.equals(DeviceRegistry.SmartPlug.HS300)) {
            return str.toLowerCase().toLowerCase().startsWith("TP-LINK_Power Strip_".toLowerCase()) && str.length() == 24;
        }
        if (!str2.equals(DeviceRegistry.SmartPlug.KP405)) {
            return str.toLowerCase().startsWith("TP-LINK_Smart Plug_".toLowerCase()) && str.length() == 23;
        }
        if (str.toLowerCase().toLowerCase().startsWith("TP-LINK_Smart Dimmer_".toLowerCase()) && str.length() == 25) {
            return true;
        }
        return str.toLowerCase().toLowerCase().startsWith("TP-LINK_Smart Plug_".toLowerCase()) && str.length() == 23;
    }

    private boolean K(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str.toLowerCase().startsWith("TP-LINK_Smart Switch_".toLowerCase()) && str.length() == 25;
        }
        str2.hashCode();
        switch (str2) {
            case "KS200M":
            case "HS200":
                if (!str.toLowerCase().startsWith("TP-LINK_Smart Switch_".toLowerCase()) || str.length() != 25) {
                    break;
                }
                break;
            case "HS210":
                if (!str.toLowerCase().startsWith("TP-LINK_HS210_".toLowerCase()) || str.length() != 18) {
                    break;
                }
                break;
        }
    }

    private void M(StatusType statusType, String str) {
        t(AppManagerNotification.ADD_WIFI_CONFIGURATION, statusType, str);
    }

    private void N(StatusType statusType, String str) {
        r.e("AppManager", "connect to AP | " + statusType.toString() + " | " + str);
        StatusType statusType2 = StatusType.SUCCESS;
        if (statusType == statusType2) {
            setConnectedHost(this.f21567f);
        } else if (statusType == StatusType.SUCCESS_WITH_IP) {
            setConnectedHost(this.f21567f);
            t(AppManagerNotification.CONNECTED_HOST_IP_CHANGED, statusType2, str);
        }
        t(AppManagerNotification.CONNECT_TO_AP_ACTION, statusType, str);
    }

    private void O(StatusType statusType, String str) {
        r.e("AppManager", "connect to any new device | " + statusType.toString() + " | " + str);
        StatusType statusType2 = StatusType.SUCCESS;
        if (statusType == statusType2) {
            setConnectedHost(this.f21567f);
        } else if (statusType == StatusType.SUCCESS_WITH_IP) {
            setConnectedHost(this.f21567f);
            t(AppManagerNotification.CONNECTED_HOST_IP_CHANGED, statusType2, str);
        }
        t(AppManagerNotification.CONNECT_TO_ANY_NEW_HOST_ACTION, statusType, str);
    }

    private void P(StatusType statusType, String str) {
        r.e("AppManager", "connect to AP | " + statusType.toString() + " | " + str);
        StatusType statusType2 = StatusType.SUCCESS;
        if (statusType == statusType2) {
            setConnectedHost(this.f21567f);
        } else if (statusType == StatusType.SUCCESS_WITH_IP) {
            setConnectedHost(this.f21567f);
            t(AppManagerNotification.CONNECTED_HOST_IP_CHANGED, statusType2, str);
        }
        t(AppManagerNotification.CONNECT_TO_HOST_ACTION, statusType, str);
    }

    private void Q(StatusType statusType, String str) {
        r.e("AppManager", "connect to AP retry | " + statusType.toString() + " | " + str);
        if (statusType == StatusType.SUCCESS) {
            setConnectedHost(this.f21567f);
        }
        t(AppManagerNotification.CONNECT_TO_HOST_RETRY_ACTION, statusType, str);
    }

    private void R(StatusType statusType, String str) {
        r.e("AppManager", "on discover direct host " + str);
        if (d0(str, this.f21574m.getAnyBSSID().toLowerCase()).booleanValue()) {
            t(AppManagerNotification.DISCOVER_DIRECT_HOST_ACTION, StatusType.SUCCESS, str);
            return;
        }
        if (this.f21576o.intValue() < f.f2101l.intValue()) {
            Integer numValueOf = Integer.valueOf(this.f21576o.intValue() + 1);
            this.f21576o = numValueOf;
            v(AppServiceTask.DISCOVER_DIRECT_HOST, Boolean.valueOf(numValueOf.intValue() % 2 == 1).toString());
        } else {
            this.f21576o = 0;
            AppManagerNotification appManagerNotification = AppManagerNotification.CONNECTED_HOST_IP_CHANGED;
            StatusType statusType2 = StatusType.FAILED;
            t(appManagerNotification, statusType2, "");
            t(AppManagerNotification.DISCOVER_DIRECT_HOST_ACTION, statusType2, str);
        }
    }

    private void S(StatusType statusType, String str) {
        r.e("AppManager", "on discover nearby host " + str);
        t(AppManagerNotification.DISCOVER_NEARBY_HOST_ACTION, statusType, str);
    }

    private void T(StatusType statusType, String str) {
        r.e("AppManager", "on discover nearby host " + str);
        t(AppManagerNotification.DISCOVER_NEARBY_RE_HOST_ACTION, statusType, str);
    }

    private void U(StatusType statusType, String str) {
        r.e("AppManager", "on discover smart plugs: " + str);
        if (statusType == StatusType.SUCCESS) {
            c0(str);
        }
        t(AppManagerNotification.DISCOVER_SMART_PLUGS_ACTION, statusType, str);
    }

    private void V() {
        this.f21566e = new ArrayList();
        this.f21565d = l.x().B(this.f21562a);
        t(AppManagerNotification.DISCOVER_WIFI_HOST_ACTION, StatusType.SUCCESS, "");
    }

    private void W(StatusType statusType, String str) {
        t(AppManagerNotification.ENABLE_ALL_WIFI_CONFIGURATION, statusType, str);
    }

    private void X(StatusType statusType, String str) {
        t(AppManagerNotification.ENABLE_WIFI, statusType, str);
    }

    private void Y(StatusType statusType, String str) {
        t(AppManagerNotification.RESET_WIFI_INTERFACE, statusType, str);
    }

    private void Z(StatusType statusType, String str) {
        t(AppManagerNotification.SLEEP_ACTION, statusType, str);
    }

    private void a0(StatusType statusType, String str) {
        t(AppManagerNotification.ONBOARDING_TEST_ACTION, statusType, str);
    }

    private void b0(StatusType statusType, String str) {
        t(AppManagerNotification.WAIT_FOR_WIFI_RECONNECT_ACTION, statusType, str);
    }

    private boolean c(String str, DeviceType deviceType) {
        return str != null && deviceType != null && DeviceType.SMART_PLUG_MINI == deviceType && str.toLowerCase().startsWith("TP-LINK_Smart Plug_".toLowerCase()) && str.length() == 25;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [org.json.a] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [org.json.a] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, org.json.b] */
    /* JADX WARN: Type inference failed for: r11v1, types: [org.json.b] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v6, types: [org.json.a] */
    /* JADX WARN: Type inference failed for: r9v15, types: [org.json.a] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [int] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void c0(String str) {
        ?? r11;
        r.a("AppManager", "Checked processSmartPlugResponse " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            org.json.a aVar = new org.json.a(str);
            if (aVar.g() <= 0) {
                return;
            }
            this.f21571j = new org.json.a();
            ?? r02 = 0;
            int i11 = 0;
            while (i11 < aVar.g()) {
                org.json.b bVarK = aVar.k(i11);
                if (bVarK != null && bVarK.has("system")) {
                    ?? bVar = new org.json.b();
                    ?? jSONObject = bVarK.getJSONObject("system").getJSONObject("get_sysinfo");
                    bVar.put("KEY_DEVICE_TYPE", DeviceType.SMART_PLUG.toString());
                    bVar.put("KEY_DEVICE_DATE_ADDED", new Date().getTime());
                    bVar.put("KEY_DEVICE_IP_ADDRESS", bVarK.optString("KEY_DEVICE_IP_ADDRESS"));
                    bVar.put("KEY_DEVICE_BSSID_2G", jSONObject.optString("mac", "").toUpperCase());
                    bVar.put("KEY_DEVICE_NAME", jSONObject.optString("dev_name", ""));
                    bVar.put("KEY_SP_TYPE_NAME", jSONObject.optString("type", ""));
                    bVar.put("KEY_SP_MODEL", jSONObject.optString("model", ""));
                    bVar.put("KEY_SP_HARDWARE_VER", jSONObject.optString("hw_ver", ""));
                    bVar.put("KEY_SP_SOFTWARE_VER", jSONObject.optString("sw_ver", ""));
                    bVar.put("KEY_RE_REACHABILITY", ReachabilityEnum.REACHABLE_SAME_NETWORK.toString());
                    bVar.put("KEY_SP_FEATURE", jSONObject.optString("feature", ""));
                    if (jSONObject.optInt("relay_state", r02) > 0) {
                        bVar.put("KEY_SP_STATE", true);
                    } else {
                        bVar.put("KEY_SP_STATE", r02);
                    }
                    this.f21571j.r(bVar);
                    if (this.f21569h != null) {
                        ?? r92 = r02;
                        r11 = r92;
                        ?? r93 = r92;
                        while (r93 < this.f21569h.g()) {
                            org.json.b bVarK2 = this.f21569h.k(r93);
                            String upperCase = bVarK2.optString("KEY_DEVICE_BSSID_2G", "").toUpperCase();
                            String upperCase2 = bVarK2.optString("KEY_DEVICE_BSSID_5G", "").toUpperCase();
                            String upperCase3 = bVar.optString("KEY_DEVICE_BSSID_2G", "").toUpperCase();
                            String upperCase4 = bVar.optString("KEY_DEVICE_BSSID_5G", "").toUpperCase();
                            if ((!TextUtils.isEmpty(upperCase3) && upperCase3.equals(upperCase)) || (!TextUtils.isEmpty(upperCase4) && upperCase4.equals(upperCase2))) {
                                this.f21569h.q(r93, bVar);
                                r11 = 1;
                            }
                            r93++;
                            r11 = r11;
                        }
                    } else {
                        r11 = 0;
                    }
                    if (r11 == 0) {
                        this.f21569h.r(bVar);
                    }
                }
                i11++;
                r02 = 0;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private Boolean d0(String str, String str2) {
        org.json.a aVar;
        int i11;
        String str3;
        org.json.a aVar2;
        String str4 = "Direct Host";
        Boolean bool = Boolean.FALSE;
        this.f21570i = new org.json.a();
        String strV = str2.isEmpty() ? l.x().v(this.f21562a) : str2;
        try {
            aVar = new org.json.a(str);
            r.e("AppManager", "discovered " + aVar.g() + " devices.");
            i11 = 0;
        } catch (JSONException e11) {
            r.b("AppManager", e11.getMessage());
        }
        while (i11 < aVar.g()) {
            org.json.b bVar = new org.json.b(aVar.c(i11).toString());
            if (bVar.has(str4)) {
                t(AppManagerNotification.CONNECTED_HOST_IP_CHANGED, StatusType.SUCCESS, bVar.optString(str4, ""));
                return Boolean.TRUE;
            }
            String lowerCase = bVar.optString("W2.4G Mac", "").toLowerCase();
            String lowerCase2 = bVar.optString("W5G Mac", "").toLowerCase();
            String strOptString = bVar.optString("IP Address", "");
            bool = Boolean.FALSE;
            if (lowerCase.equals(strV) || lowerCase2.equals(strV)) {
                t(AppManagerNotification.CONNECTED_HOST_IP_CHANGED, StatusType.SUCCESS, strOptString);
                bool = Boolean.TRUE;
            }
            String str5 = "KEY_DEVICE_BSSID_5G";
            String str6 = str4;
            String str7 = "KEY_DEVICE_BSSID_2G";
            String str8 = strV;
            if (this.f21569h != null) {
                aVar2 = aVar;
                int i12 = 0;
                while (i12 < this.f21569h.g()) {
                    org.json.b bVarK = this.f21569h.k(i12);
                    int i13 = i11;
                    String strOptString2 = bVarK.optString(str7, "");
                    String str9 = str7;
                    String strOptString3 = bVarK.optString(str5, "");
                    String str10 = str5;
                    r.b("AppManager", lowerCase + SSLClient.WHITE_SPACE + strOptString2 + SSLClient.WHITE_SPACE + lowerCase2 + SSLClient.WHITE_SPACE + strOptString3);
                    if (lowerCase.equals(strOptString2) || lowerCase2.equals(strOptString3)) {
                        bVarK.put("KEY_DEVICE_IP_ADDRESS", strOptString);
                        if (bool.booleanValue()) {
                            r.b("AppManager", "reachable is host " + strOptString);
                            bVarK.put("KEY_RE_REACHABILITY", ReachabilityEnum.REACHABLE_IS_HOST.toString());
                        } else {
                            r.b("AppManager", "reachable same network " + strOptString);
                            bVarK.put("KEY_RE_REACHABILITY", ReachabilityEnum.REACHABLE_SAME_NETWORK.toString());
                        }
                        this.f21569h.q(i12, bVarK);
                    }
                    i12++;
                    i11 = i13;
                    str7 = str9;
                    str5 = str10;
                }
                str3 = str7;
            } else {
                str3 = "KEY_DEVICE_BSSID_2G";
                aVar2 = aVar;
            }
            int i14 = i11;
            r.b("AppManager", "device found on network " + strOptString);
            org.json.b bVar2 = new org.json.b();
            bVar2.put("KEY_DEVICE_NAME", bVar.optString("Device Name", ""));
            bVar2.put("KEY_RE_MODEL", bVar.optString(ExifInterface.TAG_MODEL, ""));
            bVar2.put("KEY_RE_FIRMWARE", bVar.optString("Firmware Version", ""));
            bVar2.put(str3, lowerCase);
            bVar2.put(str5, lowerCase2);
            bVar2.put("KEY_DEVICE_IP_ADDRESS", strOptString);
            bVar2.put("KEY_RE_REACHABILITY", ReachabilityEnum.REACHABLE_SAME_NETWORK.toString());
            this.f21570i.r(bVar2);
            i11 = i14 + 1;
            strV = str8;
            str4 = str6;
            aVar = aVar2;
            return bool;
        }
        return bool;
    }

    private void s(AppServiceTask appServiceTask, APInfo aPInfo, String str) {
        r.e("AppManager", "emit " + appServiceTask.toString() + SSLClient.WHITE_SPACE + str);
        this.f21572k = appServiceTask;
        this.f21573l = str;
        Intent intent = new Intent(this.f21562a, (Class<?>) AppManagerService.class);
        intent.putExtra("KEY_TASK", appServiceTask);
        intent.putExtra("KEY_PARAMETER", str);
        Bundle bundle = new Bundle();
        bundle.putSerializable("KEY_AP_INFO", aPInfo);
        intent.putExtras(bundle);
        AppManagerService.B(this.f21562a, intent);
    }

    private void t(AppManagerNotification appManagerNotification, StatusType statusType, String str) {
        r.a("AppManager", "emit " + appManagerNotification.toString() + SSLClient.WHITE_SPACE + statusType.toString());
        c.b().i(new cn.c(appManagerNotification, statusType, str));
    }

    private void u(AppServiceTask appServiceTask, String str, HostInfo hostInfo) {
        r.e("AppManager", "emit " + appServiceTask.toString() + SSLClient.WHITE_SPACE + str);
        this.f21572k = appServiceTask;
        this.f21573l = str;
        Intent intent = new Intent(this.f21562a, (Class<?>) AppManagerService.class);
        intent.putExtra("KEY_TASK", appServiceTask);
        intent.putExtra("KEY_PARAMETER", str);
        Bundle bundle = new Bundle();
        bundle.putSerializable("KEY_HOST_INFO", hostInfo);
        intent.putExtras(bundle);
        AppManagerService.B(this.f21562a, intent);
    }

    private void v(AppServiceTask appServiceTask, String str) {
        r.e("AppManager", "emit " + appServiceTask.toString() + SSLClient.WHITE_SPACE + str);
        this.f21572k = appServiceTask;
        this.f21573l = str;
        Intent intent = new Intent(this.f21562a, (Class<?>) AppManagerService.class);
        intent.putExtra("KEY_TASK", appServiceTask);
        intent.putExtra("KEY_PARAMETER", str);
        AppManagerService.B(this.f21562a, intent);
    }

    public List<DeviceContext> A(List<String> list) {
        return t7.a.f(list);
    }

    public DeviceContext B(String str) {
        return ((DeviceList) this.f21575n.q()).getByDeviceId(str);
    }

    public List<APInfo> C(DeviceType deviceType, String str) {
        ArrayList arrayList = new ArrayList();
        for (APInfo aPInfo : l.x().B(this.f21562a)) {
            switch (b.f21579a[deviceType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    E(arrayList, aPInfo, deviceType);
                    break;
                case 4:
                    if (I(aPInfo.getSSID(), str)) {
                        if (aPInfo.getSecurity() == WirelessSecurity.NONE) {
                            r.e("AppManager", "new AP found " + aPInfo.getSSID() + SSLClient.WHITE_SPACE + aPInfo.getBSSID());
                            arrayList.add(aPInfo);
                        } else {
                            r.e("AppManager", aPInfo.getSSID() + " security mode is " + aPInfo.getSecurity().toString());
                        }
                    }
                    break;
                case 5:
                    if (J(aPInfo.getSSID(), str)) {
                        if (aPInfo.getSecurity() == WirelessSecurity.NONE) {
                            r.e("AppManager", "new AP found " + aPInfo.getSSID() + SSLClient.WHITE_SPACE + aPInfo.getBSSID());
                            arrayList.add(aPInfo);
                        } else {
                            r.e("AppManager", aPInfo.getSSID() + " security mode is " + aPInfo.getSecurity().toString());
                        }
                    }
                    break;
                case 6:
                    if (K(aPInfo.getSSID(), str)) {
                        if (aPInfo.getSecurity() == WirelessSecurity.NONE) {
                            r.e("AppManager", "new AP found " + aPInfo.getSSID() + SSLClient.WHITE_SPACE + aPInfo.getBSSID());
                            arrayList.add(aPInfo);
                        } else {
                            r.e("AppManager", aPInfo.getSSID() + " security mode is " + aPInfo.getSecurity().toString());
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (H(aPInfo.getSSID())) {
                        if (aPInfo.getSecurity() == WirelessSecurity.NONE) {
                            r.e("AppManager", "new AP found " + aPInfo.getSSID() + SSLClient.WHITE_SPACE + aPInfo.getBSSID());
                            arrayList.add(aPInfo);
                        } else {
                            r.e("AppManager", aPInfo.getSSID() + " security mode is " + aPInfo.getSecurity().toString());
                        }
                    }
                    break;
                default:
                    r.g("AppManager", "Unable to find matching ssid " + aPInfo.getSSID() + " for device type " + deviceType.getValue());
                    break;
            }
        }
        return arrayList;
    }

    public List<DeviceContext> D(String str) {
        return t7.a.h(str);
    }

    public boolean L() {
        return Build.VERSION.SDK_INT >= 27 && !this.f21563b.i().b().k();
    }

    public void d(APInfo aPInfo) {
        r.e("AppManager", "do add wifi configuration");
        s(AppServiceTask.ADD_WIFI_CONFIGURATION, aPInfo, "");
    }

    public void e(APInfo aPInfo) {
        s(AppServiceTask.CONNECT_TO_AP, aPInfo, "");
    }

    public void e0(String str) {
        TextUtils.isEmpty(str);
    }

    public void f(DeviceType deviceType) {
        r.e("AppManager", "do connect to any new device");
        v(AppServiceTask.CONNECT_TO_ANY_NEW_DEVICE, deviceType.toString());
    }

    public void f0() {
        if (this.f21569h == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f21569h.g(); i11++) {
            org.json.b bVarK = this.f21569h.k(i11);
            try {
                bVarK.put("KEY_RE_REACHABILITY", ReachabilityEnum.NOT_REACHABLE.toString());
                this.f21569h.q(i11, bVarK);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    public void g(HostInfo hostInfo) {
        r.e("AppManager", "do connect to host");
        this.f21567f = hostInfo;
        u(AppServiceTask.CONNECT_TO_HOST, "", hostInfo);
    }

    public void g0() {
        this.f21575n.A();
        r.f("AppManager", "saving device list to disk");
    }

    public List<DeviceContext> getCameraDevices() {
        return t7.a.e(DeviceRegistry.IOT_CAMERA);
    }

    public String getConnectedHostIP() {
        HostInfo hostInfo = this.f21568g;
        return hostInfo != null ? hostInfo.getIpAdress() : "";
    }

    public d getDiscoveryManager() {
        return this.f21575n;
    }

    public List<BaseDevice> getFilteredNewBaseDevices() {
        List<DeviceContext> filteredNewDevices = getFilteredNewDevices();
        ArrayList arrayList = new ArrayList();
        if (filteredNewDevices == null) {
            return arrayList;
        }
        for (DeviceContext deviceContext : filteredNewDevices) {
            arrayList.add("IOT.RANGEEXTENDER".equalsIgnoreCase(deviceContext.getDeviceType()) ? new RangeExtender(deviceContext) : SmartDevice.getSmartDevice(deviceContext));
        }
        return arrayList;
    }

    public List<DeviceContext> getFilteredNewDevices() {
        return this.f21575n.p();
    }

    public List<DeviceContext> getIOTDevices() {
        return t7.a.g();
    }

    public org.json.a getNearbyDeviceList() {
        return this.f21570i;
    }

    public List<BaseDevice> getNewBaseDevices() {
        List<DeviceContext> newDevices = getNewDevices();
        ArrayList arrayList = new ArrayList();
        if (newDevices == null) {
            return arrayList;
        }
        for (DeviceContext deviceContext : newDevices) {
            arrayList.add("IOT.RANGEEXTENDER".equalsIgnoreCase(deviceContext.getDeviceType()) ? new RangeExtender(deviceContext) : SmartDevice.getSmartDevice(deviceContext));
        }
        return arrayList;
    }

    public List<DeviceContext> getNewDevices() {
        return this.f21575n.q();
    }

    public List<HostInfo> getNewHostList() {
        boolean z11;
        List<HostInfo> list = this.f21566e;
        Collections.sort(list, new a());
        if (this.f21570i == null) {
            return list;
        }
        for (int i11 = 0; i11 < this.f21570i.g(); i11++) {
            org.json.b bVarK = this.f21570i.k(i11);
            int i12 = 0;
            while (true) {
                if (i12 >= list.size()) {
                    z11 = false;
                    break;
                }
                HostInfo hostInfo = list.get(i12);
                if (bVarK == null || !hostInfo.equals(bVarK)) {
                    i12++;
                } else {
                    String strV = l.x().v(this.f21562a);
                    String bssid = hostInfo.hasWireless24() ? hostInfo.getWireless24().getBSSID() : "";
                    String bssid2 = hostInfo.hasWireless5() ? hostInfo.getWireless5().getBSSID() : "";
                    if ((TextUtils.isEmpty(strV) || !bssid.equals(strV)) && !bssid2.equals(strV)) {
                        hostInfo.setReachability(ReachabilityEnum.valueOf(bVarK.optString("KEY_RE_REACHABILITY", "")));
                    } else {
                        hostInfo.setReachability(ReachabilityEnum.REACHABLE_IS_HOST);
                    }
                    hostInfo.setIpAddress(bVarK.optString("KEY_DEVICE_IP_ADDRESS", ""));
                    list.set(i12, hostInfo);
                    z11 = true;
                }
            }
            if (!z11) {
                list.add(cn.l.b(bVarK));
            }
        }
        return list;
    }

    public Integer getPhoneRssi() {
        return Integer.valueOf(((WifiManager) this.f21562a.getSystemService(ResetParams.WIFI)).getConnectionInfo().getRssi());
    }

    public DeviceContext getRouterDevice() {
        List<DeviceContext> listE = t7.a.e("IOT.ROUTER");
        if (listE == null || listE.size() <= 0) {
            return null;
        }
        return listE.get(0);
    }

    public List<BaseALIoTDevice> getSaveTapoDevices() {
        return ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).v1();
    }

    public List<BaseDevice> getSavedBaseDevices() {
        List<DeviceContext> savedDevices = getSavedDevices();
        ArrayList arrayList = new ArrayList();
        if (savedDevices == null) {
            return arrayList;
        }
        for (DeviceContext deviceContext : savedDevices) {
            arrayList.add("IOT.RANGEEXTENDER".equalsIgnoreCase(deviceContext.getDeviceType()) ? new RangeExtender(deviceContext) : SmartDevice.getSmartDevice(deviceContext));
        }
        return arrayList;
    }

    public List<DeviceContext> getSavedDeviceEndpoints() {
        return this.f21575n.r();
    }

    public List<DeviceContext> getSavedDevices() {
        return t7.a.a();
    }

    public List<APInfo> getWifiScanList() {
        return this.f21565d;
    }

    public void h(HostInfo hostInfo, int i11) {
        r.e("AppManager", "do connect to host");
        this.f21567f = hostInfo;
        u(AppServiceTask.CONNECT_TO_HOST_RETRY, Integer.toString(i11), hostInfo);
    }

    public String h0(org.json.b bVar, DeviceType deviceType, boolean z11) {
        DeviceContextImpl deviceContextImpl = null;
        if (bVar == null) {
            r.b("AppManager", "updateDevice - new Device is null");
            return null;
        }
        RangeExtender rangeExtenderB = v.b(bVar);
        if (TextUtils.isEmpty(rangeExtenderB.getMac())) {
            r.b("AppManager", "updateDevice - mac address is empty");
            return null;
        }
        DeviceContextImpl deviceContextImpl2 = (DeviceContextImpl) rangeExtenderB.getDeviceContext();
        String deviceId = deviceContextImpl2.getDeviceId();
        if (Utils.h0(deviceId)) {
            return null;
        }
        for (DeviceContext deviceContext : t7.a.a()) {
            if (deviceContext != null && deviceId.equals(deviceContext.getDeviceId())) {
                deviceContextImpl = (DeviceContextImpl) deviceContext;
            }
        }
        if (deviceContextImpl != null) {
            deviceContextImpl.mergeFrom(deviceContextImpl2);
        } else if (z11) {
            this.f21575n.z(deviceContextImpl2);
        }
        return deviceId;
    }

    public void i(HostInfo hostInfo) {
        r.e("AppManager", "do discover direct host: " + hostInfo.getAnyBSSID());
        this.f21574m = hostInfo;
        v(AppServiceTask.DISCOVER_DIRECT_HOST, "");
    }

    public void i0(DeviceContext deviceContext) {
        this.f21575n.G(deviceContext);
    }

    public void j() {
        r.e("AppManager", "do discover nearby host");
        v(AppServiceTask.DISCOVER_NEARBY_HOST, "");
    }

    public void k(String str) {
        r.e("AppManager", "do discover nearby RE host: " + str);
        v(AppServiceTask.DISCOVER_NEARBY_RE_HOST, str);
    }

    public void l() {
        r.e("AppManager", "do discover wifi host");
        v(AppServiceTask.DISCOVER_WIFI_HOST, "");
    }

    public void m() {
        r.e("AppManager", "doEnableAllWifiConfiguration()");
        v(AppServiceTask.ENABLE_ALL_WIFI_CONFIGURATION, "");
    }

    public void n() {
        r.e("AppManager", "doEnableWifi");
        v(AppServiceTask.ENABLE_WIFI, "");
    }

    public void o(String str) {
        r.e("AppManager", "do onboarding test");
        v(AppServiceTask.ONBOARDING_TEST, str);
    }

    public void onEventBackgroundThread(cn.d dVar) {
        r.e("AppManager", "on event");
        AppServiceTask appServiceTask = dVar.f2084a;
        StatusType statusType = dVar.f2085b;
        String str = dVar.f2086c;
        switch (b.f21580b[appServiceTask.ordinal()]) {
            case 1:
                V();
                return;
            case 2:
                R(statusType, str);
                return;
            case 3:
                S(statusType, str);
                return;
            case 4:
                T(statusType, str);
                return;
            case 5:
                U(statusType, str);
                return;
            case 6:
                P(statusType, str);
                return;
            case 7:
                N(statusType, str);
                return;
            case 8:
                O(statusType, str);
                return;
            case 9:
                Q(statusType, str);
                return;
            case 10:
                b0(statusType, str);
                break;
            case 11:
                break;
            case 12:
                M(statusType, str);
                return;
            case 13:
                W(statusType, str);
                return;
            case 14:
                Y(statusType, str);
                return;
            case 15:
                X(statusType, str);
                return;
            case 16:
                Z(statusType, str);
                return;
            default:
                r.b("AppManager", "unhandled task " + appServiceTask);
                return;
        }
        a0(statusType, str);
    }

    public void p() {
        r.e("AppManager", "do reset wifi interface");
        v(AppServiceTask.RESET_WIFI_INTERFACE, "");
    }

    public void q(int i11) {
        r.e("AppManager", "do sleep");
        v(AppServiceTask.SLEEP, Integer.toString(i11));
    }

    public void r() {
        r.e("AppManager", "do wait for wifi reconnect");
        v(AppServiceTask.WAIT_FOR_WIFI_RECONNECT, "");
    }

    public void setConnectedHost(HostInfo hostInfo) {
        this.f21568g = hostInfo;
    }

    public void setConnectedHostIP(String str) {
        if (this.f21568g == null) {
            this.f21568g = new HostInfo();
        }
        this.f21568g.setIpAddress(str);
    }

    public String w(HostInfo hostInfo) {
        return (hostInfo.hasWireless24() && F(hostInfo.getWireless24())) ? this.f21562a.getResources().getString(p.device_brand_new) : (hostInfo.hasWireless5() && F(hostInfo.getWireless5())) ? this.f21562a.getResources().getString(p.device_brand_new) : this.f21562a.getResources().getString(p.device_configured);
    }

    @NonNull
    public List<DeviceContext> x(DeviceContext deviceContext) {
        return deviceContext == null ? Collections.emptyList() : t7.a.c(deviceContext);
    }

    @Nullable
    public org.json.b y(String str) {
        DeviceContext deviceContextZ;
        if (TextUtils.isEmpty(str) || (deviceContextZ = z(str)) == null) {
            return null;
        }
        return v.a(new RangeExtender(deviceContextZ));
    }

    public DeviceContext z(String str) {
        return t7.a.d(str);
    }
}
