package com.tplink.hellotp.model;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.f;
import cn.h;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.service.DeviceManagerService;
import com.tplink.hellotp.shared.AppManagerNotification;
import com.tplink.hellotp.shared.DeviceManagerNotification;
import com.tplink.hellotp.shared.DeviceServiceTask;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.util.p;
import com.tplink.hellotp.util.r;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.db.android.model.Location;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.EncryptionCrypto;
import com.tplinkra.iot.devices.common.WirelessSecurity;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.json.JSONException;
import org.json.b;
import ve0.c;
import x7.i;
import x7.k;

/* JADX INFO: loaded from: classes3.dex */
public class RangeExtenderManager {
    private static final String[] E = {"#ffffaa90", "#ffeff3c2", "#ffb3b3b3", "#ffb6e0cc", "#ffced7db", "#ff7fd7ff", "#ffd0c3e8", "#ff7fdde9", "#ff7fcac3", "#ffc4e0a4", "#ffb29cda", "#fff38eb0", "#ffa0c1f9"};
    private int B;
    private long C;
    private boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f21700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f21701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f21702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<APInfo> f21703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<APInfo> f21704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<ClientInfo> f21705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<ClientInfo> f21706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f21707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<AccessCtlInfo> f21708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<AccessCtlInfo> f21709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceInfo f21710k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f21711l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f21712m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f21713n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f21714o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f21715p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f21716q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f21717r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public b f21718s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Random f21719t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f21720u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LocationAssistantManager f21721v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int[] f21722w = new int[5];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f21723x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f21724y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f21725z = -65;
    private int A = -40;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21727b;

        static {
            int[] iArr = new int[AppManagerNotification.values().length];
            f21727b = iArr;
            try {
                iArr[AppManagerNotification.CONNECTED_HOST_IP_CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[DeviceServiceTask.values().length];
            f21726a = iArr2;
            try {
                iArr2[DeviceServiceTask.LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21726a[DeviceServiceTask.LOGOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21726a[DeviceServiceTask.SET_LOGIN_CREDENTIALS.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21726a[DeviceServiceTask.DISCOVER_WIFI_2G_HOST.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21726a[DeviceServiceTask.DISCOVER_WIFI_5G_HOST.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21726a[DeviceServiceTask.SET_WIFI_2G_UPLINK.ordinal()] = 6;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21726a[DeviceServiceTask.SET_WIFI_5G_UPLINK.ordinal()] = 7;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21726a[DeviceServiceTask.SET_WIFI_2G_DOWNLINK.ordinal()] = 8;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21726a[DeviceServiceTask.SET_WIFI_5G_DOWNLINK.ordinal()] = 9;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21726a[DeviceServiceTask.SET_UPLINK_2G_WEP.ordinal()] = 10;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21726a[DeviceServiceTask.SET_UPLINK_5G_WEP.ordinal()] = 11;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21726a[DeviceServiceTask.SET_DOWNLINK_2G_WEP.ordinal()] = 12;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21726a[DeviceServiceTask.SET_DOWNLINK_5G_WEP.ordinal()] = 13;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21726a[DeviceServiceTask.SET_UPLINK_ONOFF.ordinal()] = 14;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21726a[DeviceServiceTask.SET_DOWNLINK_ONOFF.ordinal()] = 15;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21726a[DeviceServiceTask.APPLY_CONFIG.ordinal()] = 16;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f21726a[DeviceServiceTask.GET_UPLINK_RSSI_2G.ordinal()] = 17;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f21726a[DeviceServiceTask.GET_UPLINK_RSSI_5G.ordinal()] = 18;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f21726a[DeviceServiceTask.GET_UPLINK_RSSI_ALL.ordinal()] = 19;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f21726a[DeviceServiceTask.GET_UPLINK_INFO.ordinal()] = 20;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f21726a[DeviceServiceTask.GET_DOWNLINK_INFO.ordinal()] = 21;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f21726a[DeviceServiceTask.GET_CLIENT_LIST.ordinal()] = 22;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f21726a[DeviceServiceTask.GET_DEVICE_NAME.ordinal()] = 23;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f21726a[DeviceServiceTask.SET_DEVICE_NAME.ordinal()] = 24;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f21726a[DeviceServiceTask.SET_LED_ON.ordinal()] = 25;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f21726a[DeviceServiceTask.SET_LED_OFF.ordinal()] = 26;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f21726a[DeviceServiceTask.FACTORY_RESTORE.ordinal()] = 27;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f21726a[DeviceServiceTask.GET_DEVICE_INFO.ordinal()] = 28;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f21726a[DeviceServiceTask.ENABLE_ACCESS_CONTROL.ordinal()] = 29;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f21726a[DeviceServiceTask.GET_ACCESS_CONTROL_SETTING.ordinal()] = 30;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f21726a[DeviceServiceTask.ACCESS_CONTROL_BLOCK.ordinal()] = 31;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f21726a[DeviceServiceTask.ACCESS_CONTROL_UNBLOCK.ordinal()] = 32;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f21726a[DeviceServiceTask.GET_ACCESS_CONTROL_LIST.ordinal()] = 33;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f21726a[DeviceServiceTask.SET_TIMEZONE.ordinal()] = 34;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f21726a[DeviceServiceTask.UNBLOCK_ALL_CLIENTS.ordinal()] = 35;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f21726a[DeviceServiceTask.RESET_UPLINK_SETTING.ordinal()] = 36;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f21726a[DeviceServiceTask.RESET_DOWNLINK_SETTING.ordinal()] = 37;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f21726a[DeviceServiceTask.START_UPLINK_SCAN.ordinal()] = 38;
            } catch (NoSuchFieldError unused39) {
            }
        }
    }

    public RangeExtenderManager(i iVar, Context context) {
        r.e("DeviceManager", "object created");
        this.f21700a = iVar;
        this.f21701b = context;
        T();
        c.b().n(this);
    }

    private void A0(StatusType statusType, String str) {
        N(DeviceManagerNotification.SET_LED_ACTION, statusType, str);
    }

    private void B0(StatusType statusType, String str) {
        N(DeviceManagerNotification.SET_LED_ACTION, statusType, str);
    }

    private void C0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            String strOptString = this.f21718s.optString("KEY_DEVICE_PASSWORD", "");
            this.f21702c.c("KEY_PASSWORD", strOptString);
            b currentDevice = getCurrentDevice();
            if (currentDevice != null) {
                try {
                    currentDevice.put("KEY_RE_PASSWORD", strOptString);
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
                this.f21700a.c().h0(currentDevice, DeviceType.RANGE_EXTENDER, false);
            }
        }
        N(DeviceManagerNotification.SET_LOGIN_CREDENTIALS_ACTION, statusType, str);
    }

    private void D0(StatusType statusType, String str) {
        N(DeviceManagerNotification.SET_TIMEZONE_ACTION, statusType, str);
    }

    private void E0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("set_uplink_onoffResponse").getJSONObject("ActionStatus");
                if (jSONObject != null) {
                    b1(Integer.parseInt(jSONObject.get("code").toString()));
                    r.e("DeviceManager", "action code returned to be " + Integer.toString(getActionCode()));
                }
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.SET_UPLINK_ONOFF_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.SET_UPLINK_ONOFF_ACTION, statusType, str);
    }

    private void F0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("set_ssid_uplink_wepResponse").getJSONObject("ActionStatus");
                if (jSONObject != null) {
                    b1(Integer.parseInt(jSONObject.get("code").toString()));
                    r.e("DeviceManager", "action code returned to be " + Integer.toString(getActionCode()));
                }
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.SET_WIFI_UPLINK_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.SET_WIFI_UPLINK_ACTION, statusType, str);
    }

    private void G0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("set_ssid_downlinkResponse").getJSONObject("ActionStatus");
                if (jSONObject != null) {
                    b1(Integer.parseInt(jSONObject.get("code").toString()));
                    r.e("DeviceManager", "action code returned to be " + Integer.toString(getActionCode()));
                }
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.SET_WIFI_DOWNLINK_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.SET_WIFI_DOWNLINK_ACTION, statusType, str);
    }

    private void H0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("set_ssid_uplinkResponse").getJSONObject("ActionStatus");
                if (jSONObject != null) {
                    b1(Integer.parseInt(jSONObject.get("code").toString()));
                    r.e("DeviceManager", "action code returned to be " + Integer.toString(getActionCode()));
                }
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.SET_WIFI_UPLINK_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.SET_WIFI_UPLINK_ACTION, statusType, str);
    }

    private void I0(StatusType statusType, String str) {
        N(DeviceManagerNotification.START_UPLINK_SCAN_ACTION, statusType, str);
    }

    private void J0(StatusType statusType, String str) {
        N(DeviceManagerNotification.UNBLOCK_ALL_CLIENTS_ACTION, statusType, str);
    }

    private APInfo K0(b bVar) {
        APInfo aPInfo = new APInfo();
        try {
            aPInfo.setSSID(bVar.get("ssid").toString());
            aPInfo.setBSSID(bVar.get("bssid").toString());
            aPInfo.setChannel(Integer.parseInt(bVar.get("channel").toString()));
            aPInfo.setRSSI(Integer.parseInt(bVar.get("rssi").toString()));
            aPInfo.setSecurity(WirelessSecurity.getWirelessSecurity(bVar.get("wpa_mode").toString()));
            aPInfo.setEncryption(EncryptionCrypto.getEncryptionCrypto(bVar.get("encryption").toString()));
            aPInfo.setIsSecured(Boolean.valueOf(bVar.get("secured").toString()).booleanValue());
        } catch (JSONException e11) {
            r.b("DeviceManager", e11.getMessage());
        }
        return aPInfo;
    }

    private void L(DeviceServiceTask deviceServiceTask, String str, int i11) {
        r.e("DeviceManager", "emit " + deviceServiceTask.toString() + SSLClient.WHITE_SPACE + str);
        Intent intent = new Intent(this.f21701b, (Class<?>) DeviceManagerService.class);
        Bundle bundle = new Bundle();
        intent.putExtra("KEY_TASK", deviceServiceTask);
        intent.putExtra("KEY_PARAMETER", str);
        bundle.putInt("KEY_ACTIONCODE", i11);
        intent.putExtras(bundle);
        DeviceManagerService.l(this.f21701b, intent);
    }

    private AccessCtlInfo L0(b bVar) {
        AccessCtlInfo accessCtlInfo = new AccessCtlInfo();
        try {
            accessCtlInfo.setName(bVar.get(AppMeasurementSdk.ConditionalUserProperty.NAME).toString());
            accessCtlInfo.setMacAddr(bVar.get("mac_address").toString());
        } catch (JSONException e11) {
            r.b("DeviceManager", e11.getMessage());
        }
        return accessCtlInfo;
    }

    private void M(DeviceServiceTask deviceServiceTask, String str, ClientInfo clientInfo) {
        r.e("DeviceManager", "emit " + deviceServiceTask.toString() + SSLClient.WHITE_SPACE + str);
        Intent intent = new Intent(this.f21701b, (Class<?>) DeviceManagerService.class);
        Bundle bundle = new Bundle();
        intent.putExtra("KEY_TASK", deviceServiceTask);
        intent.putExtra("KEY_PARAMETER", str);
        bundle.putSerializable("KEY_CLIENTINFO", clientInfo);
        intent.putExtras(bundle);
        DeviceManagerService.l(this.f21701b, intent);
    }

    private List<AccessCtlInfo> M0(String str) {
        b jSONObject;
        ArrayList arrayList = new ArrayList();
        try {
            jSONObject = new b(str).getJSONObject("get_access_control_listResponse");
        } catch (JSONException e11) {
            r.b("DeviceManager", e11.getMessage());
        }
        if (!jSONObject.has("Blacklist")) {
            return arrayList;
        }
        Object obj = jSONObject.getJSONObject("Blacklist").get("AccessCtlInfo");
        if (obj instanceof b) {
            arrayList.add(L0((b) obj));
        } else if (obj instanceof org.json.a) {
            org.json.a aVar = (org.json.a) obj;
            for (int i11 = 0; i11 < aVar.g(); i11++) {
                arrayList.add(L0(aVar.c(i11)));
            }
        }
        return arrayList;
    }

    private void N(DeviceManagerNotification deviceManagerNotification, StatusType statusType, String str) {
        r.e("DeviceManager", "emit " + deviceManagerNotification.toString() + SSLClient.WHITE_SPACE + statusType.toString());
        c.b().i(new h(deviceManagerNotification, statusType, str));
    }

    private List<AccessCtlInfo> N0(String str) {
        b jSONObject;
        ArrayList arrayList = new ArrayList();
        try {
            jSONObject = new b(str).getJSONObject("get_access_control_listResponse");
        } catch (JSONException e11) {
            r.b("DeviceManager", e11.getMessage());
        }
        if (!jSONObject.has("Whitelist")) {
            return arrayList;
        }
        Object obj = jSONObject.getJSONObject("Whitelist").get("AccessCtlInfo");
        if (obj instanceof b) {
            arrayList.add(L0((b) obj));
        } else if (obj instanceof org.json.a) {
            org.json.a aVar = (org.json.a) obj;
            for (int i11 = 0; i11 < aVar.g(); i11++) {
                arrayList.add(L0(aVar.c(i11)));
            }
        }
        return arrayList;
    }

    private void O(DeviceServiceTask deviceServiceTask, String str) {
        r.e("DeviceManager", "emit " + deviceServiceTask.toString());
        Intent intent = new Intent(this.f21701b, (Class<?>) DeviceManagerService.class);
        intent.putExtra("KEY_TASK", deviceServiceTask);
        intent.putExtra("KEY_PARAMETER", str);
        DeviceManagerService.l(this.f21701b, intent);
    }

    private ClientInfo O0(b bVar) {
        ClientInfo clientInfo = new ClientInfo();
        try {
            clientInfo.setNetworkType(NetworkType.getNetworkType(bVar.get("network_type").toString()));
            clientInfo.setIpAddress(bVar.get("ip_address").toString());
            clientInfo.setMacAddress(bVar.get("mac_address").toString());
            clientInfo.setHostName(bVar.get("hostname").toString());
            clientInfo.setConnTime(bVar.get("conn_time").toString());
            clientInfo.setLinkSpeed(Integer.parseInt(bVar.get("link_speed").toString()));
        } catch (JSONException e11) {
            r.b("DeviceManager", e11.getMessage());
        }
        return clientInfo;
    }

    private ClientInfo P(String str) {
        for (ClientInfo clientInfo : this.f21706g) {
            if (clientInfo.getMacAddress().toUpperCase().equals(str.toUpperCase())) {
                return clientInfo;
            }
        }
        return null;
    }

    private List<ClientInfo> P0(String str) {
        b jSONObject;
        ArrayList arrayList = new ArrayList();
        try {
            jSONObject = new b(str).getJSONObject("get_client_listResponse");
        } catch (JSONException e11) {
            r.b("DeviceManager", e11.getMessage());
        }
        if (!jSONObject.has("ClientList")) {
            return arrayList;
        }
        Object obj = jSONObject.getJSONObject("ClientList").get("ClientInfo");
        if (obj instanceof b) {
            arrayList.add(O0((b) obj));
        } else if (obj instanceof org.json.a) {
            org.json.a aVar = (org.json.a) obj;
            for (int i11 = 0; i11 < aVar.g(); i11++) {
                arrayList.add(O0(aVar.c(i11)));
            }
        }
        return arrayList;
    }

    private String Q() {
        return this.f21702c.b("KEY_USERNAME", "admin");
    }

    private void Q0(b bVar) {
        WirelessBand wirelessBand;
        b currentDevice;
        String string;
        WirelessBand wirelessBand2;
        String str;
        String str2;
        String str3;
        String str4 = "DeviceManager";
        try {
            wirelessBand = WirelessBand.getWirelessBand(bVar.get("band").toString());
            currentDevice = this.f21700a.l().getCurrentDevice();
            string = bVar.get("bssid").toString();
            wirelessBand2 = WirelessBand.BAND_2G;
        } catch (JSONException e11) {
            e = e11;
        }
        try {
            if (wirelessBand.equals(wirelessBand2)) {
                str2 = "bssid";
                this.f21717r.put("KEY_DOWNLINK_2G_SSID", bVar.get("ssid").toString());
                this.f21717r.put("KEY_DOWNLINK_2G_BSSID", string);
                this.f21717r.put("KEY_DOWNLINK_2G_SECURITY", bVar.get("wpa_mode").toString());
                this.f21717r.put("KEY_DOWNLINK_2G_ENCRYPTION", bVar.get("encryption").toString());
                this.f21717r.put("KEY_DOWNLINK_2G_PASSPHRASE", bVar.get("passphrase").toString());
                this.f21717r.put("KEY_DOWNLINK_2G_CHANNEL", bVar.get("channel").toString());
                this.f21717r.put("KEY_DOWNLINK_2G_CHANNEL_STATUS", bVar.get("channel_status").toString());
                this.f21717r.put("KEY_DOWNLINK_2G_ENABLED", bVar.get(PreviewAudio.AUDIO_ENABLE).toString());
                if (currentDevice == null) {
                    b bVar2 = new b();
                    bVar2.put("KEY_DEVICE_DATE_ADDED", new Date().getTime());
                    currentDevice = bVar2;
                }
                if (string.compareTo("00:00:00:00:00:00") != 0) {
                    currentDevice.put("KEY_DEVICE_BSSID_2G", string);
                    currentDevice.put("KEY_RE_SSID_2G", bVar.get("ssid").toString());
                    currentDevice.put("KEY_RE_PASSPHRASE_2G", bVar.get("passphrase").toString());
                } else {
                    currentDevice.put("KEY_DEVICE_BSSID_2G", "");
                    currentDevice.put("KEY_RE_SSID_2G", "");
                    currentDevice.put("KEY_RE_PASSPHRASE_2G", "");
                }
                str = "KEY_DOWNLINK_2G_BSSID";
                str3 = "KEY_DOWNLINK_5G_BSSID";
            } else {
                str = "KEY_DOWNLINK_2G_BSSID";
                this.f21717r.put("KEY_DOWNLINK_5G_SSID", bVar.get("ssid").toString());
                str2 = "bssid";
                str3 = "KEY_DOWNLINK_5G_BSSID";
                this.f21717r.put(str3, bVar.get("bssid").toString());
                this.f21717r.put("KEY_DOWNLINK_5G_SECURITY", bVar.get("wpa_mode").toString());
                this.f21717r.put("KEY_DOWNLINK_5G_ENCRYPTION", bVar.get("encryption").toString());
                this.f21717r.put("KEY_DOWNLINK_5G_PASSPHRASE", bVar.get("passphrase").toString());
                this.f21717r.put("KEY_DOWNLINK_5G_CHANNEL", bVar.get("channel").toString());
                this.f21717r.put("KEY_DOWNLINK_5G_CHANNEL_STATUS", bVar.get("channel_status").toString());
                this.f21717r.put("KEY_DOWNLINK_5G_ENABLED", bVar.get(PreviewAudio.AUDIO_ENABLE).toString());
                if (string.compareTo("00:00:00:00:00:00") != 0) {
                    currentDevice.put("KEY_DEVICE_BSSID_5G", string);
                    currentDevice.put("KEY_RE_SSID_5G", bVar.get("ssid").toString());
                    currentDevice.put("KEY_RE_PASSPHRASE_5G", bVar.get("passphrase").toString());
                } else {
                    currentDevice.put("KEY_DEVICE_BSSID_5G", "");
                    currentDevice.put("KEY_RE_SSID_5G", "");
                    currentDevice.put("KEY_RE_PASSPHRASE_5G", "");
                }
            }
            str4 = "DeviceManager";
            r.b(str4, "saving device with ssid and passphrase info");
            this.f21700a.c().h0(currentDevice, DeviceType.RANGE_EXTENDER, false);
            if (wirelessBand.equals(wirelessBand2)) {
                r.e(str4, "set KEY_DOWNLINK_2G_BSSID");
                this.f21720u.put(str, bVar.get(str2).toString());
            } else {
                r.e(str4, "set KEY_DOWNLINK_5G_BSSID");
                this.f21720u.put(str3, bVar.get(str2).toString());
            }
        } catch (JSONException e12) {
            e = e12;
            str4 = "DeviceManager";
            r.b(str4, e.getMessage());
        }
    }

    private void R0(String str) {
        try {
            b jSONObject = new b(str).getJSONObject("get_downlink_infoResponse");
            if (jSONObject.has("DownlinkList")) {
                Object obj = jSONObject.getJSONObject("DownlinkList").get("DownlinkInfo");
                if (obj instanceof b) {
                    Q0((b) obj);
                    return;
                }
                if (obj instanceof org.json.a) {
                    org.json.a aVar = (org.json.a) obj;
                    for (int i11 = 0; i11 < aVar.g(); i11++) {
                        Q0(aVar.c(i11));
                    }
                }
            }
        } catch (JSONException e11) {
            r.b("DeviceManager", e11.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.tplink.hellotp.model.WirelessBand, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    private void S0(b bVar) {
        ?? r32;
        String str;
        String str2;
        try {
            ?? wirelessBand = WirelessBand.getWirelessBand(bVar.get("band").toString());
            WirelessBand wirelessBand2 = WirelessBand.BAND_2G;
            try {
                if (wirelessBand.equals(wirelessBand2)) {
                    this.f21717r.put("KEY_UPLINK_2G_SSID", bVar.get("ssid").toString());
                    this.f21717r.put("KEY_UPLINK_2G_IS_CONNECTED", bVar.get("connected").toString());
                    this.f21717r.put("KEY_UPLINK_2G_SECURITY", bVar.get("wpa_mode").toString());
                    this.f21717r.put("KEY_UPLINK_2G_ENCRYPTION", bVar.get("encryption").toString());
                    this.f21717r.put("KEY_UPLINK_2G_PASSPHRASE", bVar.get("passphrase").toString());
                    this.f21717r.put("KEY_UPLINK_2G_MAC_ADDRESS", bVar.get("mac_address").toString());
                    this.f21717r.put("KEY_UPLINK_2G_BSSID", bVar.get("bssid").toString());
                    this.f21717r.put("KEY_UPLINK_2G_CHANNEL", bVar.get("channel").toString());
                    this.f21717r.put("KEY_UPLINK_2G_CHANNEL_STATUS", bVar.get("channel_status").toString());
                    this.f21717r.put("KEY_UPLINK_2G_RSSI", bVar.get("rssi").toString());
                    this.f21717r.put("KEY_UPLINK_2G_ENABLED", bVar.get(PreviewAudio.AUDIO_ENABLE).toString());
                    this.f21717r.put("KEY_UPLINK_2G_CONN_SPEED", bVar.get("uplink_speed").toString());
                    str = "KEY_UPLINK_2G_BSSID";
                    str2 = "KEY_UPLINK_5G_BSSID";
                } else {
                    str = "KEY_UPLINK_2G_BSSID";
                    this.f21717r.put("KEY_UPLINK_5G_SSID", bVar.get("ssid").toString());
                    this.f21717r.put("KEY_UPLINK_5G_IS_CONNECTED", bVar.get("connected").toString());
                    this.f21717r.put("KEY_UPLINK_5G_SECURITY", bVar.get("wpa_mode").toString());
                    this.f21717r.put("KEY_UPLINK_5G_ENCRYPTION", bVar.get("encryption").toString());
                    this.f21717r.put("KEY_UPLINK_5G_PASSPHRASE", bVar.get("passphrase").toString());
                    this.f21717r.put("KEY_UPLINK_5G_MAC_ADDRESS", bVar.get("mac_address").toString());
                    str2 = "KEY_UPLINK_5G_BSSID";
                    this.f21717r.put(str2, bVar.get("bssid").toString());
                    this.f21717r.put("KEY_UPLINK_5G_CHANNEL", bVar.get("channel").toString());
                    this.f21717r.put("KEY_UPLINK_5G_CHANNEL_STATUS", bVar.get("channel_status").toString());
                    this.f21717r.put("KEY_UPLINK_5G_RSSI", bVar.get("rssi").toString());
                    this.f21717r.put("KEY_UPLINK_5G_ENABLED", bVar.get(PreviewAudio.AUDIO_ENABLE).toString());
                    this.f21717r.put("KEY_UPLINK_5G_CONN_SPEED", bVar.get("uplink_speed").toString());
                }
                r32 = wirelessBand2;
            } catch (JSONException e11) {
                e = e11;
                r32 = "DeviceManager";
            }
            try {
                if (wirelessBand.equals(r32)) {
                    String str3 = "DeviceManager";
                    r.e(str3, "set KEY_UPLINK_2G_BSSID");
                    this.f21720u.put(str, bVar.get("bssid").toString());
                    r32 = str3;
                } else {
                    String str4 = "DeviceManager";
                    r.e(str4, "set KEY_UPLINK_5G_BSSID");
                    this.f21720u.put(str2, bVar.get("bssid").toString());
                    r32 = str4;
                }
            } catch (JSONException e12) {
                e = e12;
                r.b(r32, e.getMessage());
            }
        } catch (JSONException e13) {
            e = e13;
            r32 = "DeviceManager";
        }
    }

    private void T0(String str) {
        try {
            b jSONObject = new b(str).getJSONObject("get_uplink_infoResponse");
            if (jSONObject.has("UplinkList")) {
                Object obj = jSONObject.getJSONObject("UplinkList").get("UplinkInfo");
                if (obj instanceof b) {
                    S0((b) obj);
                    return;
                }
                if (obj instanceof org.json.a) {
                    org.json.a aVar = (org.json.a) obj;
                    for (int i11 = 0; i11 < aVar.g(); i11++) {
                        S0(aVar.c(i11));
                    }
                }
            }
        } catch (JSONException e11) {
            r.b("DeviceManager", e11.getMessage());
        }
    }

    private List<APInfo> U0(String str) {
        b jSONObject;
        ArrayList arrayList = new ArrayList();
        try {
            jSONObject = new b(str).getJSONObject("get_ap_listResponse");
        } catch (JSONException e11) {
            r.b("DeviceManager", e11.getMessage());
        }
        if (!jSONObject.has("ApList")) {
            return arrayList;
        }
        Object obj = jSONObject.getJSONObject("ApList").get("ApInfo");
        if (obj instanceof b) {
            arrayList.add(K0((b) obj));
        } else if (obj instanceof org.json.a) {
            org.json.a aVar = (org.json.a) obj;
            for (int i11 = 0; i11 < aVar.g(); i11++) {
                arrayList.add(K0(aVar.c(i11)));
            }
        }
        return arrayList;
    }

    private void V0() {
        this.f21702c.c("KEY_ACTION_CODE", "0");
    }

    private void a1() {
        for (AccessCtlInfo accessCtlInfo : this.f21708i) {
            ClientInfo clientInfoP = P(accessCtlInfo.getMacAddr());
            if (clientInfoP == null) {
                accessCtlInfo.setIdColor("#C1C1C1");
            } else {
                accessCtlInfo.setIdColor(clientInfoP.getIdColor());
            }
        }
    }

    private void b0(StatusType statusType, String str) {
        N(DeviceManagerNotification.ACCESS_CONTROL_BLOCK_ACTION, statusType, str);
    }

    private void b1(int i11) {
        if (i11 > Integer.parseInt(this.f21702c.a("KEY_ACTION_CODE"))) {
            this.f21702c.c("KEY_ACTION_CODE", String.valueOf(i11));
        }
    }

    private void c0(StatusType statusType, String str) {
        N(DeviceManagerNotification.ACCESS_CONTROL_UNBLOCK_ACTION, statusType, str);
    }

    private void c1() throws Throwable {
        if (this.f21705f == null) {
            return;
        }
        a0();
        if (this.f21706g == null) {
            this.f21706g = new ArrayList();
        }
        Iterator<ClientInfo> it = this.f21706g.iterator();
        while (it.hasNext()) {
            it.next().setIsConnected(false);
        }
        for (ClientInfo clientInfo : this.f21705f) {
            int iIndexOf = this.f21706g.indexOf(clientInfo);
            r.e("DeviceManager", "index: " + iIndexOf);
            r.e("DeviceManager", "client: " + clientInfo.getMacAddress());
            clientInfo.setIsConnected(true);
            if (iIndexOf == -1) {
                String[] strArr = E;
                String str = strArr[this.f21719t.nextInt(strArr.length)];
                r.e("DeviceManager", "adding client: " + clientInfo.getMacAddress() + ", color: " + str);
                clientInfo.setIdColor(str);
                this.f21706g.add(clientInfo);
            } else {
                ClientInfo clientInfo2 = this.f21706g.get(iIndexOf);
                r.e("DeviceManager", "updating client: " + clientInfo2.getMacAddress() + ", color: " + clientInfo2.getIdColor());
                clientInfo.setIdColor(clientInfo2.getIdColor());
                this.f21706g.set(iIndexOf, clientInfo);
            }
        }
        X0();
    }

    private void d0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            V0();
        }
        N(DeviceManagerNotification.APPLY_CONFIG_ACTION, statusType, str);
    }

    private void e0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            this.f21703d = U0(str);
        }
        N(DeviceManagerNotification.DISCOVER_WIFI_2G_HOST_ACTION, statusType, str);
    }

    private void f0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            this.f21704e = U0(str);
        }
        N(DeviceManagerNotification.DISCOVER_WIFI_5G_HOST_ACTION, statusType, str);
    }

    private void g0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("set_access_control_settingResponse").getJSONObject("ActionStatus");
                if (jSONObject != null) {
                    b1(Integer.parseInt(jSONObject.get("code").toString()));
                    r.e("DeviceManager", "action code returned to be " + Integer.toString(getActionCode()));
                }
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.ENABLE_ACCESS_CONTROL_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.ENABLE_ACCESS_CONTROL_ACTION, statusType, str);
    }

    private void h0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            this.f21702c.c("KEY_USERNAME", "");
            this.f21702c.c("KEY_PASSWORD", "");
            this.f21700a.c().e0(getDeviceIndex());
            this.f21700a.c().g0();
            setDeviceIndex(null);
            this.f21700a.l().f21718s = new b();
            this.f21700a.l().f21717r = new b();
        }
        N(DeviceManagerNotification.FACTORY_RESTORE_ACTION, statusType, str);
    }

    private void i0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            this.f21708i = M0(str);
            this.f21709j = N0(str);
            a1();
        }
        N(DeviceManagerNotification.GET_ACCESS_CONTROL_LIST_ACTION, statusType, str);
    }

    private void j0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("get_access_control_settingResponse");
                this.f21714o = Boolean.parseBoolean(jSONObject.get("EnableAccessControl").toString());
                this.f21715p = Boolean.parseBoolean(jSONObject.get("EnableBlackList").toString());
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.GET_ACCESS_CONTROL_SETTING_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.GET_ACCESS_CONTROL_SETTING_ACTION, statusType, str);
    }

    private void k0(StatusType statusType, String str) throws Throwable {
        if (statusType == StatusType.SUCCESS) {
            this.f21707h = System.currentTimeMillis();
            this.f21705f = P0(str);
            c1();
        } else {
            if (System.currentTimeMillis() > this.f21707h + 3600000) {
                this.f21705f = null;
                this.f21706g = null;
            }
        }
        N(DeviceManagerNotification.GET_CLIENT_LIST_ACTION, statusType, str);
    }

    private void l0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("get_device_infoResponse");
                b jSONObject2 = jSONObject.getJSONObject("RouterDeviceInfo");
                if (jSONObject2 != null) {
                    DeviceInfo deviceInfo = new DeviceInfo();
                    this.f21710k = deviceInfo;
                    deviceInfo.setModel(jSONObject2.get("model").toString());
                    this.f21710k.setFirmwareVer(jSONObject2.get("firmware_ver").toString());
                    this.f21710k.setHardwareVer(jSONObject2.get("hardware_ver").toString());
                    this.f21710k.setRegion(jSONObject2.get(AuthenticationConstants.FACET_REGION).toString());
                    this.f21710k.setTimezone(jSONObject2.get(Location.TIMEZONE).toString());
                    this.f21710k.setSysUptime(jSONObject2.get("sys_uptime").toString());
                    this.f21710k.setSysTime(jSONObject2.get("sys_time").toString());
                    this.f21710k.setEthMacAddr(jSONObject2.get("eth_macaddr").toString());
                    this.f21710k.setW2gMacAddr(jSONObject2.get("w2g_macaddr").toString());
                    this.f21710k.setW5gMacAddr(jSONObject2.get("w5g_macaddr").toString());
                    this.f21710k.setW2gUplinkTime(jSONObject2.get("w2g_uplink_time").toString());
                    this.f21710k.setW5gUplinkTime(jSONObject2.get("w5g_uplink_time").toString());
                    this.f21710k.setW2gUplinkConnected(Boolean.parseBoolean(jSONObject2.get("w2g_uplink_connected").toString()));
                    this.f21710k.setW5gUplinkConnected(Boolean.parseBoolean(jSONObject2.get("w5g_uplink_connected").toString()));
                    this.f21710k.setDeviceType(jSONObject2.get("device_type").toString());
                    this.f21710k.setRouterLedStatus(jSONObject.get("RouterLedStatus").toString());
                }
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.SET_WIFI_UPLINK_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.GET_DEVICE_INFO_ACTION, statusType, str);
    }

    private void m0(StatusType statusType, String str) {
        b currentDevice;
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("get_device_nameResponse");
                this.f21717r.put("KEY_DEVICE_NAME", jSONObject.get("DeviceName").toString());
                if (!TextUtils.isEmpty(this.f21700a.l().getDeviceIndex()) && (currentDevice = this.f21700a.l().getCurrentDevice()) != null) {
                    currentDevice.put("KEY_DEVICE_NAME", jSONObject.get("DeviceName").toString());
                    this.f21700a.c().h0(currentDevice, DeviceType.RANGE_EXTENDER, false);
                }
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.GET_DEVICE_NAME_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.GET_DEVICE_NAME_ACTION, statusType, str);
    }

    private void n0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            R0(str);
        }
        N(DeviceManagerNotification.GET_DOWNLINK_INFO_ACTION, statusType, str);
    }

    private void o0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            T0(str);
        }
        N(DeviceManagerNotification.GET_UPLINK_INFO_ACTION, statusType, str);
    }

    private void p0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("get_uplink_rssiResponse");
                if (jSONObject.has("Rssi")) {
                    String string = jSONObject.get("Rssi").toString();
                    if (!TextUtils.isEmpty(string)) {
                        this.f21711l = Integer.parseInt(string);
                    }
                }
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.GET_UPLINK_RSSI_2G_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.GET_UPLINK_RSSI_2G_ACTION, statusType, str);
    }

    private void q0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("get_uplink_rssiResponse");
                if (jSONObject.has("Rssi")) {
                    String string = jSONObject.get("Rssi").toString();
                    if (!TextUtils.isEmpty(string)) {
                        this.f21712m = Integer.parseInt(string);
                    }
                }
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.GET_UPLINK_RSSI_5G_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.GET_UPLINK_RSSI_5G_ACTION, statusType, str);
    }

    private void r0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("get_uplink_rssi_allResponse");
                if (jSONObject.has("Rssi2G")) {
                    String string = jSONObject.get("Rssi2G").toString();
                    if (!TextUtils.isEmpty(string)) {
                        this.f21711l = Integer.parseInt(string);
                    }
                }
                if (jSONObject.has("Rssi5G")) {
                    String string2 = jSONObject.get("Rssi5G").toString();
                    if (!TextUtils.isEmpty(string2)) {
                        this.f21712m = Integer.parseInt(string2);
                    }
                }
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.GET_UPLINK_RSSI_ALL_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.GET_UPLINK_RSSI_ALL_ACTION, statusType, str);
    }

    private void s0(StatusType statusType, String str) {
        r.e("DeviceManager", "onHostIPChanged: " + str);
        if (statusType == StatusType.SUCCESS) {
            this.f21702c.c("KEY_HOST", str);
            try {
                this.f21717r.put("KEY_HOST", str);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    private void t0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b currentDevice = getCurrentDevice();
                if (currentDevice == null) {
                    currentDevice = new b();
                    currentDevice.put("KEY_DEVICE_DATE_ADDED", new Date().getTime());
                }
                b jSONObject = new b(str).getJSONObject("loginResponse").getJSONObject("RouterDeviceInfo");
                currentDevice.put("KEY_RE_MODEL", jSONObject.optString("model", ""));
                currentDevice.put("KEY_RE_FIRMWARE", jSONObject.optString("firmware_ver", ""));
                currentDevice.put("KEY_RE_USERNAME", Q());
                currentDevice.put("KEY_RE_PASSWORD", getPassword());
                r.e("DeviceManager", "logged into " + currentDevice.toString());
                this.f21700a.c().h0(currentDevice, DeviceType.RANGE_EXTENDER, false);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        N(DeviceManagerNotification.LOGIN_ACTION, statusType, str);
    }

    private void u0(StatusType statusType, String str) {
        c();
        N(DeviceManagerNotification.LOGOUT_ACTION, statusType, str);
    }

    private void v0(StatusType statusType, String str) {
        N(DeviceManagerNotification.RESET_DOWNLINK_SETTING_ACTION, statusType, str);
    }

    private void w0(StatusType statusType, String str) {
        N(DeviceManagerNotification.RESET_UPLINK_SETTING_ACTION, statusType, str);
    }

    private void x0(StatusType statusType, String str) {
        N(DeviceManagerNotification.SET_DEVICE_NAME_ACTION, statusType, str);
    }

    private void y0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("set_downlink_onoffResponse").getJSONObject("ActionStatus");
                if (jSONObject != null) {
                    b1(Integer.parseInt(jSONObject.get("code").toString()));
                    r.e("DeviceManager", "action code returned to be " + Integer.toString(getActionCode()));
                }
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.SET_DOWNLINK_ONOFF_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.SET_DOWNLINK_ONOFF_ACTION, statusType, str);
    }

    private void z0(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            try {
                b jSONObject = new b(str).getJSONObject("set_ssid_downlink_wepResponse").getJSONObject("ActionStatus");
                if (jSONObject != null) {
                    b1(Integer.parseInt(jSONObject.get("code").toString()));
                    r.e("DeviceManager", "action code returned to be " + Integer.toString(getActionCode()));
                }
            } catch (JSONException e11) {
                r.b("DeviceManager", e11.getMessage());
                N(DeviceManagerNotification.SET_WIFI_DOWNLINK_ACTION, StatusType.ERROR, e11.getMessage());
                return;
            }
        }
        N(DeviceManagerNotification.SET_WIFI_DOWNLINK_ACTION, statusType, str);
    }

    public void A(String str, String str2) {
        r.e("DeviceManager", "do set login credentials");
        try {
            this.f21718s.put("KEY_DEVICE_PASSWORD", str2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        O(DeviceServiceTask.SET_LOGIN_CREDENTIALS, str2);
    }

    public void B(String str) {
        r.e("DeviceManager", "do set timezone");
        O(DeviceServiceTask.SET_TIMEZONE, str);
    }

    public void C(String str) {
        r.e("DeviceManager", "do set uplink wep 3g");
        O(DeviceServiceTask.SET_UPLINK_2G_WEP, str);
    }

    public void D(String str) {
        r.e("DeviceManager", "do set uplink wep 5g");
        O(DeviceServiceTask.SET_UPLINK_5G_WEP, str);
    }

    public void E(WirelessBand wirelessBand, Boolean bool) {
        r.e("DeviceManager", "do set uplink on off");
        b bVar = new b();
        try {
            bVar.put("Band", wirelessBand.toString());
            bVar.put("Enable", bool.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        O(DeviceServiceTask.SET_UPLINK_ONOFF, bVar.toString());
    }

    public void F(b bVar) {
        r.e("DeviceManager", "do set wifi downlink 2g");
        try {
            this.f21717r.put("KEY_DOWNLINK_2G_SSID", bVar.optString("KEY_DOWNLINK_2G_SSID", ""));
            this.f21717r.put("KEY_DOWNLINK_2G_PASSPHRASE", bVar.optString("KEY_DOWNLINK_2G_PASSPHRASE", ""));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        O(DeviceServiceTask.SET_WIFI_2G_DOWNLINK, bVar.toString());
    }

    public void G(String str) {
        r.e("DeviceManager", "do set wifi uplink 2g");
        O(DeviceServiceTask.SET_WIFI_2G_UPLINK, str);
    }

    public void H(b bVar) {
        r.e("DeviceManager", "do set wifi downlink 5g");
        try {
            this.f21717r.put("KEY_DOWNLINK_5G_SSID", this.f21718s.optString("KEY_DOWNLINK_5G_SSID", ""));
            this.f21717r.put("KEY_DOWNLINK_5G_PASSPHRASE", this.f21718s.optString("KEY_DOWNLINK_5G_PASSPHRASE", ""));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        O(DeviceServiceTask.SET_WIFI_5G_DOWNLINK, bVar.toString());
    }

    public void I(String str) {
        r.e("DeviceManager", "do set wifi uplink 5g");
        O(DeviceServiceTask.SET_WIFI_5G_UPLINK, str);
    }

    public void J(String str) {
        r.e("DeviceManager", "do start uplink scan");
        O(DeviceServiceTask.START_UPLINK_SCAN, str);
    }

    public void K() {
        r.e("DeviceManager", "do unblock all clients");
        O(DeviceServiceTask.UNBLOCK_ALL_CLIENTS, "");
    }

    public boolean R() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("hasMaxConnectionUnavailableCount: ");
        sb2.append(this.B >= 3 ? "true" : "false");
        r.a("DeviceManager", sb2.toString());
        return this.B >= 3;
    }

    public boolean S() {
        return this.D;
    }

    public void T() {
        b currentDevice;
        this.f21702c = new k(this.f21701b, "STORE_DEVICEMANAGER");
        this.f21703d = null;
        this.f21704e = null;
        this.f21705f = null;
        this.f21706g = null;
        this.f21708i = null;
        this.f21707h = 0L;
        this.f21709j = null;
        this.f21710k = null;
        this.f21711l = 0;
        this.f21712m = 0;
        this.f21714o = false;
        this.f21715p = false;
        this.f21720u = new b();
        this.f21717r = new b();
        this.f21718s = new b();
        this.f21721v = new LocationAssistantManager(this.f21700a);
        this.f21719t = new Random();
        this.B = 0;
        this.C = 0L;
        this.D = false;
        this.f21716q = false;
        if (getCurrentDevice() != null && (currentDevice = getCurrentDevice()) != null) {
            String strOptString = currentDevice.optString("KEY_RE_USERNAME");
            if (!TextUtils.isEmpty(strOptString)) {
                this.f21702c.c("KEY_USERNAME", strOptString);
            }
            String strOptString2 = currentDevice.optString("KEY_RE_PASSWORD");
            if (!TextUtils.isEmpty(strOptString2)) {
                this.f21702c.c("KEY_PASSWORD", strOptString2);
            }
        }
        this.f21702c.c("KEY_ACTION_CODE", "0");
    }

    public boolean U() {
        return this.f21714o;
    }

    public boolean V() {
        return this.f21715p;
    }

    public boolean W() {
        DeviceState deviceState = this.f21700a.c().z(this.f21700a.l().getDeviceIndex()).getDeviceState();
        if (deviceState != null && (deviceState instanceof RangeExtenderDeviceState)) {
            if (System.currentTimeMillis() > ((RangeExtenderDeviceState) deviceState).getApplyConfigTime().longValue() + ((long) f.f2093d.intValue())) {
                return true;
            }
        }
        return false;
    }

    public void W0() {
        r.a("DeviceManager", "resetConnectionUnavailableCount");
        this.B = 0;
    }

    public boolean X() {
        return this.f21716q;
    }

    public void X0() throws Throwable {
        r.f("DeviceManager", "saving client list to disk");
        new p(this.f21701b, "clients.json", ClientList.class).b(new ClientList(this.f21706g));
    }

    public boolean Y() {
        return this.f21717r.optBoolean("KEY_UPLINK_2G_ENABLED") && !com.tplink.common.i.j(this.f21717r.optString("KEY_UPLINK_2G_SSID"));
    }

    public void Y0() {
        if (this.f21700a.c().getSavedDevices().size() <= 0 || TextUtils.isEmpty(getDeviceIndex())) {
            return;
        }
        DeviceState deviceState = this.f21700a.c().z(this.f21700a.l().getDeviceIndex()).getDeviceState();
        if (deviceState == null) {
            deviceState = new RangeExtenderDeviceState();
        }
        if (deviceState instanceof RangeExtenderDeviceState) {
            ((RangeExtenderDeviceState) deviceState).setApplyConfigTime(Long.valueOf(System.currentTimeMillis()));
        }
    }

    public boolean Z() {
        return this.f21717r.optBoolean("KEY_UPLINK_5G_ENABLED") && !com.tplink.common.i.j(this.f21717r.optString("KEY_UPLINK_5G_SSID"));
    }

    public void Z0(String str, String str2) {
        this.f21702c.c("KEY_USERNAME", str);
        this.f21702c.c("KEY_PASSWORD", str2);
    }

    public void a() {
        if (System.currentTimeMillis() > this.C + 2000 && !S()) {
            this.B++;
            this.C = System.currentTimeMillis();
        }
        r.a("DeviceManager", "connectionUnavailableCount: " + this.B);
    }

    public void a0() {
        r.f("DeviceManager", "loading client list from disk");
        p pVar = new p(this.f21701b, "clients.json", ClientList.class);
        if (((ClientList) pVar.a()) != null) {
            this.f21706g = ((ClientList) pVar.a()).getClients();
        }
    }

    public void b() {
        this.f21718s = new b();
    }

    public void c() {
        this.f21702c.c("KEY_USERNAME", "");
        this.f21702c.c("KEY_PASSWORD", "");
        setDeviceIndex(null);
        this.f21718s = new b();
        this.f21717r = new b();
    }

    public void d(ClientInfo clientInfo) {
        r.e("DeviceManager", "do access control block: " + clientInfo.getMacAddress());
        M(DeviceServiceTask.ACCESS_CONTROL_BLOCK, "", clientInfo);
    }

    public void e(String str) {
        r.e("DeviceManager", "do access control unblock: " + str);
        O(DeviceServiceTask.ACCESS_CONTROL_UNBLOCK, str);
    }

    public void f() {
        r.e("DeviceManager", "do apply config with action code: " + getActionCode());
        r.e("DeviceManager", "apply config action code " + getActionCode());
        L(DeviceServiceTask.APPLY_CONFIG, "", getActionCode());
    }

    public void g() {
        r.e("DeviceManager", "do discover wifi 2g host");
        O(DeviceServiceTask.DISCOVER_WIFI_2G_HOST, "");
    }

    public int getActionCode() {
        return Integer.parseInt(this.f21702c.a("KEY_ACTION_CODE"));
    }

    public List<AccessCtlInfo> getBlockedList() {
        return this.f21708i;
    }

    public List<ClientInfo> getConnectedClients() {
        ArrayList arrayList = new ArrayList();
        List<ClientInfo> list = this.f21706g;
        if (list == null) {
            return null;
        }
        for (ClientInfo clientInfo : list) {
            if (clientInfo.isConnected()) {
                arrayList.add(clientInfo);
            }
        }
        return arrayList;
    }

    public b getCurrentDevice() {
        return this.f21700a.c().y(getDeviceIndex());
    }

    public String getDeviceIndex() {
        return this.f21702c.b("KEY_CURRENT_DEVICE_INDEX", "");
    }

    public DeviceInfo getDeviceInfo() {
        return this.f21710k;
    }

    public String getLastLocationState() {
        return this.f21702c.b("KEY_DASH_LAST_LOCATION_STATE", "");
    }

    public LocationAssistantManager getLocationManager() {
        return this.f21721v;
    }

    public String getPassword() {
        return this.f21702c.b("KEY_PASSWORD", "admin");
    }

    public HostInfo getPendingDownlinkHostInfo() {
        HostInfo hostInfo = new HostInfo();
        hostInfo.setUsername(Q());
        hostInfo.setPassword(getPassword());
        if (!TextUtils.isEmpty(this.f21718s.optString("KEY_DOWNLINK_2G_SSID", ""))) {
            APInfo aPInfo = new APInfo();
            aPInfo.setSSID(this.f21718s.optString("KEY_DOWNLINK_2G_SSID", ""));
            aPInfo.setBSSID(this.f21718s.optString("KEY_DOWNLINK_2G_BSSID", ""));
            aPInfo.setPassphrase(this.f21718s.optString("KEY_DOWNLINK_2G_PASSPHRASE", ""));
            aPInfo.setSecurity(WirelessSecurity.getWirelessSecurity(this.f21718s.optString("KEY_DOWNLINK_2G_SECURITY", "")));
            aPInfo.setEncryption(EncryptionCrypto.getEncryptionCrypto(this.f21718s.optString("KEY_DOWNLINK_2G_ENCRYPTION", "")));
            hostInfo.setWireless24(aPInfo);
        }
        if (!TextUtils.isEmpty(this.f21718s.optString("KEY_DOWNLINK_5G_SSID", ""))) {
            APInfo aPInfo2 = new APInfo();
            aPInfo2.setSSID(this.f21718s.optString("KEY_DOWNLINK_5G_SSID", ""));
            aPInfo2.setBSSID(this.f21718s.optString("KEY_DOWNLINK_5G_BSSID", ""));
            aPInfo2.setPassphrase(this.f21718s.optString("KEY_DOWNLINK_5G_PASSPHRASE", ""));
            aPInfo2.setSecurity(WirelessSecurity.getWirelessSecurity(this.f21718s.optString("KEY_DOWNLINK_5G_SECURITY", "")));
            aPInfo2.setEncryption(EncryptionCrypto.getEncryptionCrypto(this.f21718s.optString("KEY_DOWNLINK_5G_ENCRYPTION", "")));
            hostInfo.setWireless5(aPInfo2);
        }
        return hostInfo;
    }

    public int getRawUpLinkRssi() {
        return this.f21713n;
    }

    public int getUplinkRssi2G() {
        return this.f21711l;
    }

    public int getUplinkRssi5G() {
        return this.f21712m;
    }

    public List<AccessCtlInfo> getWhiteList() {
        return this.f21709j;
    }

    public List<APInfo> getWifi2GList() {
        return this.f21703d;
    }

    public List<APInfo> getWifi5GList() {
        return this.f21704e;
    }

    public void h() {
        r.e("DeviceManager", "do discover wifi 5g host");
        O(DeviceServiceTask.DISCOVER_WIFI_5G_HOST, "");
    }

    public void i() {
        r.e("DeviceManager", "do enable access control");
        O(DeviceServiceTask.ENABLE_ACCESS_CONTROL, "");
    }

    public void j() {
        r.e("DeviceManager", "do factory restore");
        O(DeviceServiceTask.FACTORY_RESTORE, "");
    }

    public void k() {
        r.e("DeviceManager", "do get access control list");
        O(DeviceServiceTask.GET_ACCESS_CONTROL_LIST, "");
    }

    public void l() {
        r.e("DeviceManager", "do get access control setting");
        O(DeviceServiceTask.GET_ACCESS_CONTROL_SETTING, "");
    }

    public void m() {
        r.e("DeviceManager", "do get client list");
        O(DeviceServiceTask.GET_CLIENT_LIST, "");
    }

    public void n() {
        r.e("DeviceManager", "do get device info");
        O(DeviceServiceTask.GET_DEVICE_INFO, "");
    }

    public void o() {
        r.e("DeviceManager", "do get device name");
        O(DeviceServiceTask.GET_DEVICE_NAME, "");
    }

    public void onEventBackgroundThread(cn.i iVar) throws Throwable {
        r.e("DeviceManager", "on event");
        DeviceServiceTask deviceServiceTask = iVar.f2119a;
        StatusType statusType = iVar.f2120b;
        String str = iVar.f2121c;
        switch (a.f21726a[deviceServiceTask.ordinal()]) {
            case 1:
                t0(statusType, str);
                break;
            case 2:
                u0(statusType, str);
                break;
            case 3:
                C0(statusType, str);
                break;
            case 4:
                e0(statusType, str);
                break;
            case 5:
                f0(statusType, str);
                break;
            case 6:
            case 7:
                H0(statusType, str);
                break;
            case 8:
            case 9:
                G0(statusType, str);
                break;
            case 10:
            case 11:
                F0(statusType, str);
                break;
            case 12:
            case 13:
                z0(statusType, str);
                break;
            case 14:
                E0(statusType, str);
                break;
            case 15:
                y0(statusType, str);
                break;
            case 16:
                d0(statusType, str);
                break;
            case 17:
                p0(statusType, str);
                break;
            case 18:
                q0(statusType, str);
                break;
            case 19:
                r0(statusType, str);
                break;
            case 20:
                o0(statusType, str);
                break;
            case 21:
                n0(statusType, str);
                break;
            case 22:
                k0(statusType, str);
                break;
            case 23:
                m0(statusType, str);
                break;
            case 24:
                x0(statusType, str);
                break;
            case 25:
                B0(statusType, str);
                break;
            case 26:
                A0(statusType, str);
                break;
            case 27:
                h0(statusType, str);
                break;
            case 28:
                l0(statusType, str);
                break;
            case 29:
                g0(statusType, str);
                break;
            case 30:
                j0(statusType, str);
                break;
            case 31:
                b0(statusType, str);
                break;
            case 32:
                c0(statusType, str);
                break;
            case 33:
                i0(statusType, str);
                break;
            case 34:
                D0(statusType, str);
                break;
            case 35:
                J0(statusType, str);
                break;
            case 36:
                w0(statusType, str);
                break;
            case 37:
                v0(statusType, str);
                break;
            case 38:
                I0(statusType, str);
                break;
            default:
                r.b("DeviceManager", "unhandled task " + deviceServiceTask);
                break;
        }
    }

    public void p() {
        r.e("DeviceManager", "do get downlink info");
        O(DeviceServiceTask.GET_DOWNLINK_INFO, "");
    }

    public void q() {
        r.e("DeviceManager", "do get uplink info");
        O(DeviceServiceTask.GET_UPLINK_INFO, "");
    }

    public void r() {
        r.e("DeviceManager", "do get uplink rssi all");
        O(DeviceServiceTask.GET_UPLINK_RSSI_ALL, "");
    }

    public void s(String str) {
        r.e("DeviceManager", "do reset downlink setting");
        O(DeviceServiceTask.RESET_DOWNLINK_SETTING, str);
    }

    public void setConfigDownlink2G(APInfo aPInfo) {
        try {
            this.f21717r.put("KEY_DOWNLINK_2G_SSID", aPInfo.getSSID());
            this.f21717r.put("KEY_DOWNLINK_2G_PASSPHRASE", aPInfo.getPassphrase());
            this.f21717r.put("KEY_DOWNLINK_2G_CHANNEL", aPInfo.getChannel());
            this.f21717r.put("KEY_DOWNLINK_2G_SECURITY", aPInfo.getSecurity());
            this.f21717r.put("KEY_DOWNLINK_2G_ENCRYPTION", aPInfo.getEncryption());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setConfigDownlink5G(APInfo aPInfo) {
        try {
            this.f21717r.put("KEY_DOWNLINK_5G_SSID", aPInfo.getSSID());
            this.f21717r.put("KEY_DOWNLINK_5G_PASSPHRASE", aPInfo.getPassphrase());
            this.f21717r.put("KEY_DOWNLINK_5G_CHANNEL", aPInfo.getChannel());
            this.f21717r.put("KEY_DOWNLINK_5G_SECURITY", aPInfo.getSecurity());
            this.f21717r.put("KEY_DOWNLINK_5G_ENCRYPTION", aPInfo.getEncryption());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setConfigUplink2G(APInfo aPInfo) {
        try {
            this.f21717r.put("KEY_UPLINK_2G_BSSID", aPInfo.getBSSID());
            this.f21717r.put("KEY_UPLINK_2G_SSID", aPInfo.getSSID());
            this.f21717r.put("KEY_UPLINK_2G_PASSPHRASE", aPInfo.getPassphrase());
            this.f21717r.put("KEY_UPLINK_2G_CHANNEL", aPInfo.getChannel());
            this.f21717r.put("KEY_UPLINK_2G_SECURITY", aPInfo.getSecurity());
            this.f21717r.put("KEY_UPLINK_2G_ENCRYPTION", aPInfo.getEncryption());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setConfigUplink5G(APInfo aPInfo) {
        try {
            this.f21717r.put("KEY_UPLINK_5G_BSSID", aPInfo.getBSSID());
            this.f21717r.put("KEY_UPLINK_5G_SSID", aPInfo.getSSID());
            this.f21717r.put("KEY_UPLINK_5G_PASSPHRASE", aPInfo.getPassphrase());
            this.f21717r.put("KEY_UPLINK_5G_CHANNEL", aPInfo.getChannel());
            this.f21717r.put("KEY_UPLINK_5G_SECURITY", aPInfo.getSecurity());
            this.f21717r.put("KEY_UPLINK_5G_ENCRYPTION", aPInfo.getEncryption());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setDevice(b bVar) {
        setDeviceIndex(this.f21700a.c().h0(bVar, DeviceType.RANGE_EXTENDER, true));
        this.f21700a.c().g0();
    }

    public void setDeviceIndex(String str) {
        this.f21702c.c("KEY_CURRENT_DEVICE_INDEX", str);
    }

    public void setHost(String str) {
        this.f21702c.c("KEY_HOST", str);
        try {
            this.f21717r.put("KEY_HOST", str);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setIgnoreConnectionUnavailableTracking(boolean z11) {
        if (z11) {
            W0();
        }
        this.D = z11;
    }

    public void setInBadSignal(boolean z11) {
        this.f21716q = z11;
    }

    public void setLastLocationState(String str) {
        this.f21702c.c("KEY_DASH_LAST_LOCATION_STATE", str);
    }

    public void setPendingDownlink2G(APInfo aPInfo) {
        try {
            this.f21718s.put("KEY_DOWNLINK_2G_SSID", aPInfo.getSSID() + "_EXT");
            this.f21718s.put("KEY_DOWNLINK_2G_PASSPHRASE", aPInfo.getPassphrase());
            this.f21718s.put("KEY_DOWNLINK_2G_CHANNEL", aPInfo.getChannel());
            this.f21718s.put("KEY_DOWNLINK_2G_SECURITY", aPInfo.getSecurity());
            this.f21718s.put("KEY_DOWNLINK_2G_ENCRYPTION", aPInfo.getEncryption());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setPendingDownlink2GWepIndex(int i11) {
        try {
            this.f21718s.put("KEY_DOWNLINK_2G_WEP_INDEX", i11);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setPendingDownlink5G(APInfo aPInfo) {
        try {
            this.f21718s.put("KEY_DOWNLINK_5G_SSID", aPInfo.getSSID() + "_EXT");
            this.f21718s.put("KEY_DOWNLINK_5G_PASSPHRASE", aPInfo.getPassphrase());
            this.f21718s.put("KEY_DOWNLINK_5G_CHANNEL", aPInfo.getChannel());
            this.f21718s.put("KEY_DOWNLINK_5G_SECURITY", aPInfo.getSecurity());
            this.f21718s.put("KEY_DOWNLINK_5G_ENCRYPTION", aPInfo.getEncryption());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setPendingDownlink5GWepIndex(int i11) {
        try {
            this.f21718s.put("KEY_DOWNLINK_5G_WEP_INDEX", i11);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setPendingUplink2G(APInfo aPInfo) {
        try {
            this.f21718s.put("KEY_UPLINK_2G_BSSID", aPInfo.getBSSID());
            this.f21718s.put("KEY_UPLINK_2G_SSID", aPInfo.getSSID());
            this.f21718s.put("KEY_UPLINK_2G_PASSPHRASE", aPInfo.getPassphrase());
            this.f21718s.put("KEY_UPLINK_2G_CHANNEL", aPInfo.getChannel());
            this.f21718s.put("KEY_UPLINK_2G_SECURITY", aPInfo.getSecurity());
            this.f21718s.put("KEY_UPLINK_2G_ENCRYPTION", aPInfo.getEncryption());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setPendingUplink2GWepIndex(int i11) {
        try {
            this.f21718s.put("KEY_UPLINK_2G_WEP_INDEX", i11);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setPendingUplink5G(APInfo aPInfo) {
        try {
            this.f21718s.put("KEY_UPLINK_5G_BSSID", aPInfo.getBSSID());
            this.f21718s.put("KEY_UPLINK_5G_SSID", aPInfo.getSSID());
            this.f21718s.put("KEY_UPLINK_5G_PASSPHRASE", aPInfo.getPassphrase());
            this.f21718s.put("KEY_UPLINK_5G_CHANNEL", aPInfo.getChannel());
            this.f21718s.put("KEY_UPLINK_5G_SECURITY", aPInfo.getSecurity());
            this.f21718s.put("KEY_UPLINK_5G_ENCRYPTION", aPInfo.getEncryption());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setPendingUplink5GWepIndex(int i11) {
        try {
            this.f21718s.put("KEY_UPLINK_5G_WEP_INDEX", i11);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public void setRawUpLinkRssi(int i11) {
        this.f21713n = i11;
    }

    public void t(String str) {
        r.e("DeviceManager", "do reset uplink setting");
        O(DeviceServiceTask.RESET_UPLINK_SETTING, str);
    }

    public void u(String str) {
        r.e("DeviceManager", "do set device name");
        O(DeviceServiceTask.SET_DEVICE_NAME, str);
    }

    public void v(String str) {
        r.e("DeviceManager", "do set downlink wep 2g");
        O(DeviceServiceTask.SET_DOWNLINK_2G_WEP, str);
    }

    public void w(String str) {
        r.e("DeviceManager", "do set downlink wep 5g");
        O(DeviceServiceTask.SET_DOWNLINK_5G_WEP, str);
    }

    public void x(WirelessBand wirelessBand, Boolean bool) {
        r.e("DeviceManager", "do set downlink on off");
        b bVar = new b();
        try {
            bVar.put("Band", wirelessBand.toString());
            bVar.put("Enable", bool.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        O(DeviceServiceTask.SET_DOWNLINK_ONOFF, bVar.toString());
    }

    public void y() {
        r.e("DeviceManager", "do set led off");
        O(DeviceServiceTask.SET_LED_OFF, "");
    }

    public void z() {
        r.e("DeviceManager", "do set led on");
        O(DeviceServiceTask.SET_LED_ON, "");
    }

    public void onEventBackgroundThread(cn.c cVar) {
        r.e("DeviceManager", "on event");
        AppManagerNotification appManagerNotification = cVar.f2081a;
        StatusType statusType = cVar.f2082b;
        String str = cVar.f2083c;
        if (a.f21727b[appManagerNotification.ordinal()] != 1) {
            return;
        }
        s0(statusType, str);
    }
}
