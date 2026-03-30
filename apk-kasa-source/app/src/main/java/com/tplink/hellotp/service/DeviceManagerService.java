package com.tplink.hellotp.service;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.tplink.hellotp.model.ClientInfo;
import com.tplink.hellotp.model.MobileDeviceInfo;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.shared.ConnectionStatusEnum;
import com.tplink.hellotp.shared.DeviceServiceTask;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.events.EventConstants;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.Vector;
import org.json.JSONException;
import org.ksoap2.serialization.PropertyInfo;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceManagerService extends AppJobIntentService {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f21826x = com.tplink.hellotp.service.b.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private x7.k f21827r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private DeviceServiceTask f21828s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f21829v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f21830w;

    class a implements d20.a {
        a() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_ssid_uplink_wep");
        }
    }

    class a0 implements d20.a {
        a0() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_timezone");
        }
    }

    class b implements d20.a {
        b() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_ssid_uplink_wep");
        }
    }

    class b0 implements d20.a {
        b0() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "access_control_unblock_mac_all");
        }
    }

    class c implements d20.a {
        c() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_ssid_downlink_wep");
        }
    }

    class c0 implements d20.a {
        c0() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "reset_uplink_setting");
        }
    }

    class d implements d20.a {
        d() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_ssid_downlink_wep");
        }
    }

    class d0 implements d20.a {
        d0() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "reset_downlink_setting");
        }
    }

    class e implements d20.a {
        e() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_uplink_onoff");
        }
    }

    class e0 implements d20.a {
        e0() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "start_uplink_scan");
        }
    }

    class f implements d20.a {
        f() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_downlink_onoff");
        }
    }

    static /* synthetic */ class f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21842a;

        static {
            int[] iArr = new int[DeviceServiceTask.values().length];
            f21842a = iArr;
            try {
                iArr[DeviceServiceTask.LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21842a[DeviceServiceTask.LOGOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21842a[DeviceServiceTask.SET_LOGIN_CREDENTIALS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21842a[DeviceServiceTask.DISCOVER_WIFI_2G_HOST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21842a[DeviceServiceTask.DISCOVER_WIFI_5G_HOST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21842a[DeviceServiceTask.SET_WIFI_2G_UPLINK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21842a[DeviceServiceTask.SET_WIFI_5G_UPLINK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21842a[DeviceServiceTask.SET_WIFI_2G_DOWNLINK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21842a[DeviceServiceTask.SET_WIFI_5G_DOWNLINK.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21842a[DeviceServiceTask.SET_UPLINK_2G_WEP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21842a[DeviceServiceTask.SET_UPLINK_5G_WEP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21842a[DeviceServiceTask.SET_DOWNLINK_2G_WEP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21842a[DeviceServiceTask.SET_DOWNLINK_5G_WEP.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21842a[DeviceServiceTask.SET_UPLINK_ONOFF.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21842a[DeviceServiceTask.SET_DOWNLINK_ONOFF.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21842a[DeviceServiceTask.APPLY_CONFIG.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21842a[DeviceServiceTask.GET_UPLINK_RSSI_2G.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f21842a[DeviceServiceTask.GET_UPLINK_RSSI_5G.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f21842a[DeviceServiceTask.GET_UPLINK_RSSI_ALL.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f21842a[DeviceServiceTask.GET_UPLINK_INFO.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f21842a[DeviceServiceTask.GET_DOWNLINK_INFO.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f21842a[DeviceServiceTask.GET_CLIENT_LIST.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f21842a[DeviceServiceTask.GET_DEVICE_NAME.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f21842a[DeviceServiceTask.SET_DEVICE_NAME.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f21842a[DeviceServiceTask.SET_LED_ON.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f21842a[DeviceServiceTask.SET_LED_OFF.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f21842a[DeviceServiceTask.FACTORY_RESTORE.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f21842a[DeviceServiceTask.GET_DEVICE_INFO.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f21842a[DeviceServiceTask.ENABLE_ACCESS_CONTROL.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f21842a[DeviceServiceTask.GET_ACCESS_CONTROL_SETTING.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f21842a[DeviceServiceTask.ACCESS_CONTROL_BLOCK.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f21842a[DeviceServiceTask.ACCESS_CONTROL_UNBLOCK.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f21842a[DeviceServiceTask.GET_ACCESS_CONTROL_LIST.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f21842a[DeviceServiceTask.SET_TIMEZONE.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f21842a[DeviceServiceTask.UNBLOCK_ALL_CLIENTS.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f21842a[DeviceServiceTask.RESET_UPLINK_SETTING.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f21842a[DeviceServiceTask.RESET_DOWNLINK_SETTING.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f21842a[DeviceServiceTask.START_UPLINK_SCAN.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
        }
    }

    class g implements d20.a {
        g() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "apply_changes");
        }
    }

    class g0 implements d20.a {
        g0() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_login_credential");
        }
    }

    class h implements d20.a {
        h() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "get_uplink_rssi");
        }
    }

    class h0 implements d20.a {
        h0() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "get_ap_list");
        }
    }

    class i implements d20.a {
        i() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "get_uplink_rssi");
        }
    }

    class i0 implements d20.a {
        i0() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "get_ap_list");
        }
    }

    class j implements d20.a {
        j() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "get_uplink_rssi_all");
        }
    }

    class j0 implements d20.a {
        j0() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_ssid_uplink");
        }
    }

    class k implements d20.a {
        k() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "login");
        }
    }

    class k0 implements d20.a {
        k0() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_ssid_uplink");
        }
    }

    class l implements d20.a {
        l() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "get_uplink_info");
        }
    }

    class l0 implements d20.a {
        l0() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_ssid_downlink");
        }
    }

    class m implements d20.a {
        m() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "get_downlink_info");
        }
    }

    class m0 implements d20.a {
        m0() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_ssid_downlink");
        }
    }

    class n implements d20.a {
        n() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "get_client_list");
        }
    }

    class o implements d20.a {
        o() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "get_device_name");
        }
    }

    class p implements d20.a {
        p() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_device_name");
        }
    }

    class q implements d20.a {
        q() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_led");
        }
    }

    class r implements d20.a {
        r() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_led");
        }
    }

    class s implements d20.a {
        s() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "factory_restore");
        }
    }

    class t implements d20.a {
        t() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "get_device_info");
        }
    }

    class u implements d20.a {
        u() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "set_access_control_setting");
        }
    }

    class v implements d20.a {
        v() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "logout");
        }
    }

    class w implements d20.a {
        w() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "get_access_control_setting");
        }
    }

    class x implements d20.a {
        x() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "access_control_block_mac");
        }
    }

    class y implements d20.a {
        y() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "access_control_unblock_mac");
        }
    }

    class z implements d20.a {
        z() {
        }

        @Override // d20.a
        public void a(d20.e eVar) {
            DeviceManagerService.this.p(eVar, "get_access_control_list");
        }
    }

    private void E() {
        this.f21830w = "get_uplink_rssi";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("Band", WirelessBand.BAND_2G.toString());
        d20.f.a().b(new h(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    private void F() {
        this.f21830w = "get_uplink_rssi";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("Band", WirelessBand.BAND_5G.toString());
        d20.f.a().b(new i(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    private void G() {
        this.f21830w = "get_uplink_rssi_all";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        d20.f.a().b(new j(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    private void H(String str, String str2) {
        this.f21830w = "login";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        d20.f.a().b(new k(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, str, str2);
    }

    private void I() {
        this.f21830w = "logout";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        d20.f.a().b(new v(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    private void M(String str) {
        try {
            this.f21830w = "set_ssid_downlink_wep";
            MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
            org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
            hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
            org.json.b bVar = new org.json.b(str);
            Vector vector = new Vector();
            Class cls = PropertyInfo.STRING_CLASS;
            vector.add(new d20.d("ssid", cls, bVar.optString("KEY_DOWNLINK_2G_SSID", "")));
            vector.add(new d20.d("band", cls, WirelessBand.BAND_2G.toString()));
            vector.add(new d20.d("key_index", cls, "WEP_INDEX_" + bVar.optString("KEY_DOWNLINK_2G_WEP_INDEX", "")));
            vector.add(new d20.d("passphrase", cls, bVar.optString("KEY_DOWNLINK_2G_PASSPHRASE", "")));
            hVar.r("WirelessWepSetting", new d20.c(vector));
            d20.f.a().b(new c(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
        } catch (JSONException e11) {
            e11.printStackTrace();
            k(StatusType.ERROR, e11.getMessage());
        }
    }

    private void N(String str) {
        try {
            this.f21830w = "set_ssid_downlink_wep";
            MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
            org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
            hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
            org.json.b bVar = new org.json.b(str);
            Vector vector = new Vector();
            Class cls = PropertyInfo.STRING_CLASS;
            vector.add(new d20.d("ssid", cls, bVar.optString("KEY_DOWNLINK_5G_SSID", "")));
            vector.add(new d20.d("band", cls, WirelessBand.BAND_5G.toString()));
            vector.add(new d20.d("key_index", cls, "WEP_INDEX_" + bVar.optString("KEY_DOWNLINK_5G_WEP_INDEX", "")));
            vector.add(new d20.d("passphrase", cls, bVar.optString("KEY_DOWNLINK_5G_PASSPHRASE", "")));
            hVar.r("WirelessWepSetting", new d20.c(vector));
            d20.f.a().b(new d(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
        } catch (JSONException e11) {
            e11.printStackTrace();
            k(StatusType.ERROR, e11.getMessage());
        }
    }

    private void O(String str) {
        this.f21830w = "set_downlink_onoff";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.json.b bVarA = cn.l.a(str);
        if (bVarA == null) {
            com.tplink.hellotp.util.r.b("DeviceManagerService", "invalid json string");
            k(StatusType.ERROR, "invalid json string");
            return;
        }
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("Band", bVarA.optString("Band", ""));
        hVar.r("Enable", bVarA.optString("Enable", ""));
        d20.f.a().b(new f(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    private void R(String str, String str2) {
        this.f21830w = "set_login_credential";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        Vector vector = new Vector();
        Class cls = PropertyInfo.STRING_CLASS;
        vector.add(new d20.d(Device.USERNAME, cls, str));
        vector.add(new d20.d("password", cls, str2));
        hVar.r("UserCredential", new d20.c(vector));
        d20.f.a().b(new g0(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    private void T(String str) {
        try {
            this.f21830w = "set_ssid_uplink_wep";
            MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
            org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
            hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
            org.json.b bVar = new org.json.b(str);
            Vector vector = new Vector();
            Class cls = PropertyInfo.STRING_CLASS;
            vector.add(new d20.d("ssid", cls, bVar.optString("KEY_UPLINK_2G_SSID", "")));
            vector.add(new d20.d("bssid", cls, bVar.optString("KEY_UPLINK_2G_BSSID", "")));
            vector.add(new d20.d("band", cls, WirelessBand.BAND_2G.toString()));
            vector.add(new d20.d("key_index", cls, "WEP_INDEX_" + bVar.optString("KEY_UPLINK_2G_WEP_INDEX", "")));
            vector.add(new d20.d("passphrase", cls, bVar.optString("KEY_UPLINK_2G_PASSPHRASE", "")));
            hVar.r("WepConnInfo", new d20.c(vector));
            d20.f.a().b(new a(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
        } catch (JSONException e11) {
            e11.printStackTrace();
            k(StatusType.ERROR, e11.getMessage());
        }
    }

    private void U(String str) {
        try {
            this.f21830w = "set_ssid_uplink_wep";
            MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
            org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
            hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
            org.json.b bVar = new org.json.b(str);
            Vector vector = new Vector();
            Class cls = PropertyInfo.STRING_CLASS;
            vector.add(new d20.d("ssid", cls, bVar.optString("KEY_UPLINK_5G_SSID", "")));
            vector.add(new d20.d("bssid", cls, bVar.optString("KEY_UPLINK_5G_BSSID", "")));
            vector.add(new d20.d("band", cls, WirelessBand.BAND_5G.toString()));
            vector.add(new d20.d("key_index", cls, "WEP_INDEX_" + bVar.optString("KEY_UPLINK_5G_WEP_INDEX", "")));
            vector.add(new d20.d("passphrase", cls, bVar.optString("KEY_UPLINK_5G_PASSPHRASE", "")));
            hVar.r("WepConnInfo", new d20.c(vector));
            d20.f.a().b(new b(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
        } catch (JSONException e11) {
            e11.printStackTrace();
            k(StatusType.ERROR, e11.getMessage());
        }
    }

    private void V(String str) {
        this.f21830w = "set_uplink_onoff";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.json.b bVarA = cn.l.a(str);
        if (bVarA == null) {
            com.tplink.hellotp.util.r.b("DeviceManagerService", "invalid json string");
            k(StatusType.ERROR, "invalid json string");
            return;
        }
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("Band", bVarA.optString("Band", ""));
        hVar.r("Enable", bVarA.optString("Enable", ""));
        d20.f.a().b(new e(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    private void W(String str) {
        try {
            this.f21830w = "set_ssid_downlink";
            MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
            org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
            hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
            org.json.b bVar = new org.json.b(str);
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            Class cls = PropertyInfo.STRING_CLASS;
            vector.add(new d20.d("ssid", cls, bVar.optString("KEY_DOWNLINK_2G_SSID", "")));
            vector.add(new d20.d("band", cls, WirelessBand.BAND_2G.toString()));
            vector.add(new d20.d("wpa_mode", cls, bVar.optString("KEY_DOWNLINK_2G_SECURITY", "")));
            vector.add(new d20.d("passphrase", cls, bVar.optString("KEY_DOWNLINK_2G_PASSPHRASE", "")));
            vector.add(new d20.d("encryption", cls, bVar.optString("KEY_DOWNLINK_2G_ENCRYPTION", "")));
            vector2.add(new d20.d("radius_ip", cls, ""));
            vector2.add(new d20.d("radius_port", cls, ""));
            vector2.add(new d20.d("radius_secret", cls, ""));
            vector.add(new d20.d("radius_info", PropertyInfo.OBJECT_CLASS, new d20.c(vector2)));
            hVar.r("WirelessSetting", new d20.c(vector));
            d20.f.a().b(new l0(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
        } catch (JSONException e11) {
            e11.printStackTrace();
            k(StatusType.ERROR, e11.getMessage());
        }
    }

    private void X(String str) {
        try {
            this.f21830w = "set_ssid_uplink";
            MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
            org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
            hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
            org.json.b bVar = new org.json.b(str);
            Vector vector = new Vector();
            Class cls = PropertyInfo.STRING_CLASS;
            vector.add(new d20.d("ssid", cls, bVar.optString("KEY_UPLINK_2G_SSID", "")));
            vector.add(new d20.d("bssid", cls, bVar.optString("KEY_UPLINK_2G_BSSID", "")));
            vector.add(new d20.d("band", cls, WirelessBand.BAND_2G.toString()));
            vector.add(new d20.d("wpa_mode", cls, bVar.optString("KEY_UPLINK_2G_SECURITY", "")));
            vector.add(new d20.d("passphrase", cls, bVar.optString("KEY_UPLINK_2G_PASSPHRASE", "")));
            vector.add(new d20.d("encryption", cls, bVar.optString("KEY_UPLINK_2G_ENCRYPTION", "")));
            hVar.r("ConnectionInfo", new d20.c(vector));
            d20.f.a().b(new j0(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
        } catch (JSONException e11) {
            e11.printStackTrace();
            k(StatusType.ERROR, e11.getMessage());
        }
    }

    private void Y(String str) {
        try {
            this.f21830w = "set_ssid_downlink";
            MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
            org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
            hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
            org.json.b bVar = new org.json.b(str);
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            Class cls = PropertyInfo.STRING_CLASS;
            vector.add(new d20.d("ssid", cls, bVar.optString("KEY_DOWNLINK_5G_SSID", "")));
            vector.add(new d20.d("band", cls, WirelessBand.BAND_5G.toString()));
            vector.add(new d20.d("wpa_mode", cls, bVar.optString("KEY_DOWNLINK_5G_SECURITY", "")));
            vector.add(new d20.d("passphrase", cls, bVar.optString("KEY_DOWNLINK_5G_PASSPHRASE", "")));
            vector.add(new d20.d("encryption", cls, bVar.optString("KEY_DOWNLINK_5G_ENCRYPTION", "")));
            vector2.add(new d20.d("radius_ip", cls, ""));
            vector2.add(new d20.d("radius_port", cls, ""));
            vector2.add(new d20.d("radius_secret", cls, ""));
            vector.add(new d20.d("radius_info", PropertyInfo.OBJECT_CLASS, new d20.c(vector2)));
            hVar.r("WirelessSetting", new d20.c(vector));
            d20.f.a().b(new m0(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
        } catch (JSONException e11) {
            e11.printStackTrace();
            k(StatusType.ERROR, e11.getMessage());
        }
    }

    private void Z(String str) {
        try {
            this.f21830w = "set_ssid_uplink";
            MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
            org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
            hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
            org.json.b bVar = new org.json.b(str);
            Vector vector = new Vector();
            Class cls = PropertyInfo.STRING_CLASS;
            vector.add(new d20.d("ssid", cls, bVar.optString("KEY_UPLINK_5G_SSID", "")));
            vector.add(new d20.d("bssid", cls, bVar.optString("KEY_UPLINK_5G_BSSID", "")));
            vector.add(new d20.d("band", cls, WirelessBand.BAND_5G.toString()));
            vector.add(new d20.d("wpa_mode", cls, bVar.optString("KEY_UPLINK_5G_SECURITY", "")));
            vector.add(new d20.d("passphrase", cls, bVar.optString("KEY_UPLINK_5G_PASSPHRASE", "")));
            vector.add(new d20.d("encryption", cls, bVar.optString("KEY_UPLINK_5G_ENCRYPTION", "")));
            hVar.r("ConnectionInfo", new d20.c(vector));
            d20.f.a().b(new k0(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
        } catch (JSONException e11) {
            e11.printStackTrace();
            k(StatusType.ERROR, e11.getMessage());
        }
    }

    private void k(StatusType statusType, String str) {
        com.tplink.hellotp.util.r.a("DeviceManagerService", "emit " + this.f21828s.toString() + SSLClient.WHITE_SPACE + statusType.toString());
        ve0.c.b().i(new cn.i(this.f21828s, statusType, str));
    }

    public static void l(Context context, Intent intent) {
        AppJobIntentService.e(context, DeviceManagerService.class, f21826x, intent);
    }

    private String m() {
        return this.f21827r.b("KEY_PASSWORD", "admin");
    }

    private String n() {
        return SSLClient.HTTPS_PREFIX + this.f21827r.a("KEY_HOST") + ":10443/services/device_manager/";
    }

    private String o() {
        return this.f21827r.b("KEY_USERNAME", "admin");
    }

    private void s(int i11) {
        this.f21830w = "apply_changes";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        com.tplink.hellotp.util.r.e("DeviceManagerService", "apply config action code " + String.valueOf(i11));
        hVar.r("Code", String.valueOf(i11));
        d20.f.a().b(new g(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    private void t() {
        this.f21830w = "get_ap_list";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("Band", WirelessBand.BAND_2G.toString());
        d20.f.a().b(new h0(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    private void u() {
        this.f21830w = "get_ap_list";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("Band", WirelessBand.BAND_5G.toString());
        d20.f.a().b(new i0(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void A() {
        this.f21830w = "get_device_info";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        d20.f.a().b(new t(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void B() {
        this.f21830w = "get_device_name";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        d20.f.a().b(new o(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void C() {
        this.f21830w = "get_downlink_info";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        d20.f.a().b(new m(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void D() {
        this.f21830w = "get_uplink_info";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        d20.f.a().b(new l(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void J() {
        this.f21830w = "reset_downlink_setting";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("Band", this.f21829v);
        d20.f.a().b(new d0(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void K() {
        this.f21830w = "reset_uplink_setting";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("Band", this.f21829v);
        d20.f.a().b(new c0(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void L() {
        this.f21830w = "set_device_name";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("DeviceName", this.f21829v);
        d20.f.a().b(new p(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void P() {
        this.f21830w = "set_led";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("RouterLedStatus", EventConstants.Device.NAME_OFF);
        d20.f.a().b(new r(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void Q() {
        this.f21830w = "set_led";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("RouterLedStatus", EventConstants.Device.NAME_ON);
        d20.f.a().b(new q(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void S() {
        this.f21830w = "set_timezone";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("Timezone", this.f21829v);
        d20.f.a().b(new a0(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void a0() {
        this.f21830w = "start_uplink_scan";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("Band", this.f21829v);
        d20.f.a().b(new e0(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void b0() {
        this.f21830w = "access_control_unblock_mac_all";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        d20.f.a().b(new b0(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    @Override // com.tplink.hellotp.service.AppJobIntentService
    protected void h(@NonNull Intent intent) {
        com.tplink.hellotp.util.r.e("DeviceManagerService", "on handle intent");
        if (this.f21827r == null) {
            this.f21827r = new x7.k(getApplicationContext(), "STORE_DEVICEMANAGER");
        }
        this.f21828s = (DeviceServiceTask) intent.getSerializableExtra("KEY_TASK");
        this.f21829v = intent.getStringExtra("KEY_PARAMETER");
        com.tplink.hellotp.util.r.e("DeviceManagerService", "service " + this.f21828s.toString());
        switch (f0.f21842a[this.f21828s.ordinal()]) {
            case 1:
                com.tplink.hellotp.util.r.e("DeviceManagerService", o() + " : " + this.f21829v);
                H(o(), this.f21829v);
                break;
            case 2:
                I();
                break;
            case 3:
                R(o(), this.f21829v);
                break;
            case 4:
                t();
                break;
            case 5:
                u();
                break;
            case 6:
                X(this.f21829v);
                break;
            case 7:
                Z(this.f21829v);
                break;
            case 8:
                W(this.f21829v);
                break;
            case 9:
                Y(this.f21829v);
                break;
            case 10:
                T(this.f21829v);
                break;
            case 11:
                U(this.f21829v);
                break;
            case 12:
                M(this.f21829v);
                break;
            case 13:
                N(this.f21829v);
                break;
            case 14:
                V(this.f21829v);
                break;
            case 15:
                O(this.f21829v);
                break;
            case 16:
                s(intent.getExtras().getInt("KEY_ACTIONCODE"));
                break;
            case 17:
                E();
                break;
            case 18:
                F();
                break;
            case 19:
                G();
                break;
            case 20:
                D();
                break;
            case 21:
                C();
                break;
            case 22:
                z();
                break;
            case 23:
                B();
                break;
            case 24:
                L();
                break;
            case 25:
                Q();
                break;
            case 26:
                P();
                break;
            case 27:
                w();
                break;
            case 28:
                A();
                break;
            case 29:
                v();
                break;
            case 30:
                y();
                break;
            case 31:
                q((ClientInfo) intent.getExtras().getSerializable("KEY_CLIENTINFO"));
                break;
            case 32:
                r();
                break;
            case 33:
                x();
                break;
            case 34:
                S();
                break;
            case 35:
                b0();
                break;
            case 36:
                K();
                break;
            case 37:
                J();
                break;
            case 38:
                a0();
                break;
            default:
                com.tplink.hellotp.util.r.b("DeviceManagerService", "unhandled task " + this.f21828s);
                k(StatusType.ERROR, "unhandled task type");
                break;
        }
    }

    protected void p(d20.e eVar, String str) {
        String str2 = str + "Response";
        String str3 = str + "Result";
        String string = "";
        try {
            if (eVar.b() != null) {
                string = eVar.b().getJSONObject(str2).get(str3).toString();
            }
        } catch (JSONException e11) {
            com.tplink.hellotp.util.r.b("DeviceManagerService", e11.getMessage());
        }
        ConnectionStatusEnum connectionStatusEnum = ConnectionStatusEnum.AVAILABLE;
        if (eVar.c() == 200 && string.equals("OK")) {
            k(StatusType.SUCCESS, eVar.b().toString());
        } else if ((eVar.a() instanceof SocketTimeoutException) || (eVar.a() instanceof ConnectException)) {
            k(StatusType.FAILED_UNREACHABLE, eVar.d());
            connectionStatusEnum = ConnectionStatusEnum.UNAVAILABLE_SOAP;
        } else if (eVar.c() == 401) {
            k(StatusType.FAILED_AUTH, eVar.d());
            connectionStatusEnum = ConnectionStatusEnum.AUTHENTICATION_ERROR;
        } else if (string.length() > 0) {
            k(StatusType.SUCCESS, eVar.b().toString());
        } else {
            k(StatusType.FAILED, eVar.d());
        }
        ve0.c.b().i(new cn.e(connectionStatusEnum));
    }

    public void q(ClientInfo clientInfo) {
        this.f21830w = "access_control_block_mac";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("MacAddr", clientInfo.getMacAddress());
        hVar.r("Name", clientInfo.getHostName());
        d20.f.a().b(new x(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void r() {
        this.f21830w = "access_control_unblock_mac";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("MacAddr", this.f21829v);
        d20.f.a().b(new y(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void v() {
        this.f21830w = "set_access_control_setting";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        hVar.r("EnableAccessControl", "true");
        hVar.r("EnableBlackList", "true");
        d20.f.a().b(new u(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void w() {
        this.f21830w = "factory_restore";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        d20.f.a().b(new s(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void x() {
        this.f21830w = "get_access_control_list";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        d20.f.a().b(new z(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void y() {
        this.f21830w = "get_access_control_setting";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        d20.f.a().b(new w(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }

    public void z() {
        this.f21830w = "get_client_list";
        MobileDeviceInfo mobileDeviceInfo = new MobileDeviceInfo();
        org.ksoap2.serialization.h hVar = new org.ksoap2.serialization.h("http://iot.tpri.tp-link.com/", this.f21830w);
        hVar.r("MobileDeviceInfo", mobileDeviceInfo.a(getApplicationContext()));
        d20.f.a().b(new n(), n(), "http://iot.tpri.tp-link.com/" + this.f21830w, hVar, o(), m());
    }
}
