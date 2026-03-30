package com.tplink.hellotp.model;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import cn.f;
import cn.h;
import cn.o;
import cn.p;
import com.tplink.hellotp.shared.AppManagerNotification;
import com.tplink.hellotp.shared.DeviceManagerNotification;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.shared.TaskEnum;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.TimeZone;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class TaskManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f21734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f21735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedList<o> f21736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LinkedList<SubTaskEnum> f21737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Thread f21738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f21740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Runnable f21741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TaskEnum f21742i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SubTaskEnum f21743j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Object f21744k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private StatusType f21745l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f21746m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Boolean f21747n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LinkedList<StatusType> f21748o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private HostInfo f21749p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f21750q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f21751r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f21752s;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (TaskManager.this.f21738e) {
                r.e("TaskManager", "task " + TaskManager.this.f21743j + " timed out.");
                TaskManager.this.f21747n = Boolean.TRUE;
                TaskManager.this.m(StatusType.FAILED_TIMED_OUT, TaskManager.this.f21743j + " timed out.");
                TaskManager.this.f21738e.notify();
            }
        }
    }

    class b extends Thread {
        b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (TaskManager.this.f21739f) {
                TaskManager.this.A(TaskManager.this.q());
            }
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21756b;

        static {
            int[] iArr = new int[AppManagerNotification.values().length];
            f21756b = iArr;
            try {
                iArr[AppManagerNotification.CONNECT_TO_HOST_ACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21756b[AppManagerNotification.CONNECT_TO_HOST_RETRY_ACTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[SubTaskEnum.values().length];
            f21755a = iArr2;
            try {
                iArr2[SubTaskEnum.CONNECT_TO_HOST.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21755a[SubTaskEnum.CONNECT_TO_ANY_NEW_DEVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21755a[SubTaskEnum.CONNECT_TO_HOST_AFTER_CONFIG.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21755a[SubTaskEnum.CONNECT_TO_AP.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21755a[SubTaskEnum.WAIT_FOR_WIFI_RECONNECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21755a[SubTaskEnum.ADD_WIFI_CONFIGURATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21755a[SubTaskEnum.DISCOVER_DIRECT_HOST.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21755a[SubTaskEnum.DISCOVER_NEARBY_HOST.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21755a[SubTaskEnum.DISCOVER_NEARBY_RE_HOST.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21755a[SubTaskEnum.DISCOVER_APP_WIFI_HOST.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21755a[SubTaskEnum.DISCOVER_WIFI_2G_HOSTS.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21755a[SubTaskEnum.DISCOVER_WIFI_5G_HOSTS.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21755a[SubTaskEnum.ENABLE_ALL_WIFI_CONFIGURATION.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21755a[SubTaskEnum.ENABLE_WIFI.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21755a[SubTaskEnum.RESET_WIFI_INTERFACE.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f21755a[SubTaskEnum.SET_2G_UPLINK.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f21755a[SubTaskEnum.SET_5G_UPLINK.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f21755a[SubTaskEnum.SET_2G_DOWNLINK.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f21755a[SubTaskEnum.SET_5G_DOWNLINK.ordinal()] = 19;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f21755a[SubTaskEnum.SET_2G_UPLINK_WEP.ordinal()] = 20;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f21755a[SubTaskEnum.SET_5G_UPLINK_WEP.ordinal()] = 21;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f21755a[SubTaskEnum.SET_2G_DOWNLINK_WEP.ordinal()] = 22;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f21755a[SubTaskEnum.SET_5G_DOWNLINK_WEP.ordinal()] = 23;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f21755a[SubTaskEnum.SET_2G_UPLINK_ONOFF.ordinal()] = 24;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f21755a[SubTaskEnum.SET_5G_UPLINK_ONOFF.ordinal()] = 25;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f21755a[SubTaskEnum.SET_2G_DOWNLINK_ONOFF.ordinal()] = 26;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f21755a[SubTaskEnum.SET_5G_DOWNLINK_ONOFF.ordinal()] = 27;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f21755a[SubTaskEnum.APPLY_CONFIG.ordinal()] = 28;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f21755a[SubTaskEnum.GET_UPLINK_INFO.ordinal()] = 29;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f21755a[SubTaskEnum.GET_UPLINK_RSSI_ALL.ordinal()] = 30;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f21755a[SubTaskEnum.GET_DOWNLINK_INFO.ordinal()] = 31;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f21755a[SubTaskEnum.GET_CLIENT_LIST.ordinal()] = 32;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f21755a[SubTaskEnum.GET_DEVICE_NAME.ordinal()] = 33;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f21755a[SubTaskEnum.GET_DEVICE_INFO.ordinal()] = 34;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f21755a[SubTaskEnum.SLEEP.ordinal()] = 35;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f21755a[SubTaskEnum.ENABLE_ACCESS_CONTROL.ordinal()] = 36;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f21755a[SubTaskEnum.GET_ACCESS_CONTROL_SETTING.ordinal()] = 37;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f21755a[SubTaskEnum.GET_ACCESS_CONTROL_LIST.ordinal()] = 38;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f21755a[SubTaskEnum.SET_DEVICE_NAME.ordinal()] = 39;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f21755a[SubTaskEnum.SET_ADMIN_PASSWORD.ordinal()] = 40;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f21755a[SubTaskEnum.SET_CREDENTIAL.ordinal()] = 41;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f21755a[SubTaskEnum.BLOCK_CLIENT.ordinal()] = 42;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f21755a[SubTaskEnum.UNBLOCK_CLIENT.ordinal()] = 43;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f21755a[SubTaskEnum.SET_LED_ON.ordinal()] = 44;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f21755a[SubTaskEnum.SET_LED_OFF.ordinal()] = 45;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f21755a[SubTaskEnum.FACTORY_RESTORE.ordinal()] = 46;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f21755a[SubTaskEnum.SET_TIMEZONE.ordinal()] = 47;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f21755a[SubTaskEnum.UNBLOCK_ALL_CLIENTS.ordinal()] = 48;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f21755a[SubTaskEnum.RESET_UPLINK_SETTING.ordinal()] = 49;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f21755a[SubTaskEnum.RESET_DOWNLINK_SETTING.ordinal()] = 50;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f21755a[SubTaskEnum.START_UPLINK_SCAN.ordinal()] = 51;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f21755a[SubTaskEnum.SET_APPLY_CONFIG_TIMESTAMP.ordinal()] = 52;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f21755a[SubTaskEnum.TASK_DONE.ordinal()] = 53;
            } catch (NoSuchFieldError unused55) {
            }
        }
    }

    public TaskManager(i iVar, Context context) {
        this.f21734a = iVar;
        this.f21735b = context;
        ve0.c.b().n(this);
        this.f21747n = Boolean.TRUE;
        this.f21736c = new LinkedList<>();
        this.f21737d = new LinkedList<>();
        this.f21748o = new LinkedList<>();
        this.f21750q = 0L;
        this.f21751r = 0L;
        this.f21752s = 0L;
        this.f21740g = new Handler();
        this.f21741h = new a();
        D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0533  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(cn.o r6) {
        /*
            Method dump skipped, instruction units count: 1504
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.model.TaskManager.A(cn.o):void");
    }

    private void E() {
        b bVar = new b();
        this.f21738e = bVar;
        bVar.setDaemon(true);
        this.f21739f = true;
        this.f21738e.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(StatusType statusType, String str) {
        r.e("TaskManager", "emit " + this.f21742i.toString() + SSLClient.WHITE_SPACE + this.f21743j.toString() + SSLClient.WHITE_SPACE + statusType.toString());
        ve0.c.b().i(new p(this.f21742i, this.f21743j, statusType, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public o q() {
        o oVarRemoveLast;
        r.e("TaskManager", "get next subtask");
        synchronized (this.f21736c) {
            if (this.f21736c.isEmpty()) {
                try {
                    this.f21736c.wait();
                } catch (InterruptedException e11) {
                    r.b("TaskManager", e11.getMessage());
                    G();
                }
                oVarRemoveLast = this.f21736c.removeLast();
            } else {
                oVarRemoveLast = this.f21736c.removeLast();
            }
        }
        return oVarRemoveLast;
    }

    private boolean t(String str) {
        String strOptString = this.f21734a.l().f21718s.optString(str, "");
        return (TextUtils.isEmpty(strOptString) || strOptString.equals(this.f21734a.l().f21717r.optString(str, ""))) ? false : true;
    }

    private void v() {
        r.e("TaskManager", "on task done");
        this.f21747n = Boolean.TRUE;
        StatusType statusType = StatusType.SUCCESS;
        while (true) {
            if (this.f21748o.size() <= 0) {
                break;
            }
            StatusType statusTypeRemove = this.f21748o.remove();
            if (statusTypeRemove != StatusType.SUCCESS) {
                statusType = statusTypeRemove;
                break;
            }
        }
        this.f21740g.removeCallbacks(this.f21741h);
        this.f21748o.clear();
        m(statusType, "");
    }

    public void B(WirelessBand wirelessBand) {
        r.e("TaskManager", "discover wifi host");
        if (wirelessBand == WirelessBand.BAND_5G) {
            i(TaskEnum.GET_AVAILABLE_WIFI_HOST, SubTaskEnum.DISCOVER_WIFI_5G_HOSTS, "");
        } else {
            i(TaskEnum.GET_AVAILABLE_WIFI_HOST, SubTaskEnum.DISCOVER_WIFI_2G_HOSTS, "");
        }
        i(TaskEnum.GET_AVAILABLE_WIFI_HOST, SubTaskEnum.TASK_DONE, "");
    }

    public void C(String str, String str2) {
        r.e("TaskManager", "set credential");
        List listAsList = Arrays.asList(str, str2);
        TaskEnum taskEnum = TaskEnum.SET_CREDENTIAL;
        i(taskEnum, SubTaskEnum.SET_CREDENTIAL, listAsList);
        i(taskEnum, SubTaskEnum.SLEEP, f.f2106q);
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
    }

    public void D() {
        r.e("TaskManager", "start");
        if (this.f21739f) {
            return;
        }
        this.f21739f = true;
        E();
    }

    public void F(WirelessBand wirelessBand) {
        r.e("TaskManager", "start wifi scan");
        WirelessBand wirelessBand2 = WirelessBand.BAND_5G;
        if (wirelessBand == wirelessBand2) {
            i(TaskEnum.GET_AVAILABLE_WIFI_HOST, SubTaskEnum.START_UPLINK_SCAN, wirelessBand2.toString());
        } else {
            i(TaskEnum.GET_AVAILABLE_WIFI_HOST, SubTaskEnum.START_UPLINK_SCAN, WirelessBand.BAND_2G.toString());
        }
    }

    public void G() {
        this.f21739f = false;
    }

    public void H(Boolean bool) {
        r.e("TaskManager", "turn led on off");
        if (bool.booleanValue()) {
            h(TaskEnum.TURN_LED_ONOFF, SubTaskEnum.SET_LED_ON, "");
        } else {
            h(TaskEnum.TURN_LED_ONOFF, SubTaskEnum.SET_LED_OFF, "");
        }
        TaskEnum taskEnum = TaskEnum.TURN_LED_ONOFF;
        i(taskEnum, SubTaskEnum.GET_DEVICE_INFO, "");
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
    }

    public void I(String str) {
        r.e("TaskManager", "block client");
        TaskEnum taskEnum = TaskEnum.UNBLOCK_CLIENT;
        i(taskEnum, SubTaskEnum.UNBLOCK_CLIENT, str);
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
    }

    public void getAccessControlInfo() {
        r.e("TaskManager", "get access control info");
        TaskEnum taskEnum = TaskEnum.GET_ACCESS_CONTROL_INFO;
        i(taskEnum, SubTaskEnum.GET_ACCESS_CONTROL_SETTING, "");
        i(taskEnum, SubTaskEnum.GET_CLIENT_LIST, "");
        i(taskEnum, SubTaskEnum.GET_ACCESS_CONTROL_LIST, "");
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
    }

    public void getSettingsInfo() {
        TaskEnum taskEnum = TaskEnum.SETTINGS;
        i(taskEnum, SubTaskEnum.GET_DEVICE_NAME, "");
        i(taskEnum, SubTaskEnum.GET_DEVICE_INFO, "");
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
    }

    public void h(TaskEnum taskEnum, SubTaskEnum subTaskEnum, Object obj) {
        r.e("TaskManager", "add priority subtask " + taskEnum + SSLClient.WHITE_SPACE + subTaskEnum + SSLClient.WHITE_SPACE + obj);
        synchronized (this.f21736c) {
            this.f21736c.addLast(new o(taskEnum, subTaskEnum, obj));
            this.f21736c.notify();
        }
    }

    public void i(TaskEnum taskEnum, SubTaskEnum subTaskEnum, Object obj) {
        r.e("TaskManager", "add subtask " + taskEnum + SSLClient.WHITE_SPACE + subTaskEnum);
        synchronized (this.f21736c) {
            this.f21736c.addFirst(new o(taskEnum, subTaskEnum, obj));
            this.f21736c.notify();
        }
    }

    public void j(ClientInfo clientInfo) {
        r.e("TaskManager", "block client");
        TaskEnum taskEnum = TaskEnum.BLOCK_CLIENT;
        i(taskEnum, SubTaskEnum.BLOCK_CLIENT, clientInfo);
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
    }

    public void k(String str) {
        r.e("TaskManager", "change device name");
        TaskEnum taskEnum = TaskEnum.CHANGE_DEVICE_NAME;
        h(taskEnum, SubTaskEnum.SET_DEVICE_NAME, str);
        i(taskEnum, SubTaskEnum.GET_DEVICE_NAME, "");
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
    }

    public void l(APInfo aPInfo) {
        r.a("TaskManager", "connect to new host");
        TaskEnum taskEnum = TaskEnum.CONNECT_TO_NEW_HOST;
        i(taskEnum, SubTaskEnum.CONNECT_TO_AP, aPInfo);
        i(taskEnum, SubTaskEnum.ENABLE_ALL_WIFI_CONFIGURATION, "");
        i(taskEnum, SubTaskEnum.SLEEP, f.f2096g);
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
    }

    public void n() {
        r.e("TaskManager", "enable wifi");
        h(TaskEnum.TURN_ON_WIFI, SubTaskEnum.ENABLE_WIFI, "");
    }

    public void o(APInfo aPInfo, Integer num) {
        r.e("TaskManager", "finishSPQuickSetup");
        TaskEnum taskEnum = TaskEnum.FINISH_QUICK_SETUP_SP;
        i(taskEnum, SubTaskEnum.CONNECT_TO_AP, aPInfo);
        i(taskEnum, SubTaskEnum.ENABLE_ALL_WIFI_CONFIGURATION, "");
        i(taskEnum, SubTaskEnum.SLEEP, num);
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
    }

    public void onEvent(cn.c cVar) {
        StatusType statusType;
        synchronized (this.f21738e) {
            if (this.f21747n.booleanValue()) {
                return;
            }
            r.e("TaskManager", "on event");
            AppManagerNotification appManagerNotification = cVar.f2081a;
            this.f21746m = cVar.f2083c;
            this.f21745l = cVar.f2082b;
            if (appManagerNotification.toString().endsWith("CHANGED")) {
                r.e("TaskManager", "tracking action only. ignore changed events");
                return;
            }
            r.e("TaskManager", "task status of " + this.f21745l.toString());
            m(this.f21745l, this.f21746m);
            int i11 = c.f21756b[appManagerNotification.ordinal()];
            if ((i11 == 1 || i11 == 2) && ((statusType = this.f21745l) == StatusType.FAILED || statusType == StatusType.ERROR)) {
                r.b("TaskManager", "connection error. clearing remaining tasks");
                this.f21736c.clear();
            }
            if (this.f21745l.isDone().booleanValue()) {
                r.e("TaskManager", "notifying task is done");
                this.f21748o.add(this.f21745l);
                this.f21747n = Boolean.TRUE;
                this.f21738e.notify();
            }
        }
    }

    public void p(int i11) {
        r.e("TaskManager", "get device rssi " + Integer.toString(i11) + " times");
        i(TaskEnum.GET_DEVICE_RSSI, SubTaskEnum.GET_UPLINK_RSSI_ALL, "");
        for (int i12 = 0; i12 < i11; i12++) {
            i(TaskEnum.GET_DEVICE_RSSI, SubTaskEnum.GET_UPLINK_RSSI_ALL, "");
        }
        i(TaskEnum.GET_DEVICE_RSSI, SubTaskEnum.TASK_DONE, "");
    }

    public boolean r() {
        return this.f21747n.booleanValue();
    }

    public boolean s() {
        return (TextUtils.isEmpty(this.f21734a.l().f21717r.optString("KEY_DOWNLINK_2G_BSSID", "")) && TextUtils.isEmpty(this.f21734a.l().f21717r.optString("KEY_DOWNLINK_5G_BSSID", ""))) || this.f21734a.l().getConnectedClients() == null || this.f21734a.l().getConnectedClients().size() <= 0;
    }

    public void setDownlinkOnOffRangeExtender(Boolean bool) {
        String strOptString = this.f21734a.l().f21717r.optString("KEY_DOWNLINK_2G_SSID", "");
        String strOptString2 = this.f21734a.l().f21717r.optString("KEY_DOWNLINK_5G_SSID", "");
        if (!strOptString.equals("TP-LINK_2G_EXT") && !strOptString.equals("")) {
            h(TaskEnum.TURN_DOWNLINK_ONOFF, SubTaskEnum.SET_2G_DOWNLINK_ONOFF, bool);
        }
        if (!strOptString2.equals("TP-LINK_5G_EXT") && !strOptString2.equals("")) {
            h(TaskEnum.TURN_DOWNLINK_ONOFF, SubTaskEnum.SET_5G_DOWNLINK_ONOFF, bool);
        }
        TaskEnum taskEnum = TaskEnum.TURN_DOWNLINK_ONOFF;
        i(taskEnum, SubTaskEnum.SET_APPLY_CONFIG_TIMESTAMP, "");
        i(taskEnum, SubTaskEnum.APPLY_CONFIG, "");
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
    }

    public void setTimeZone(String str) {
        r.e("TaskManager", "set time zone");
        TaskEnum taskEnum = TaskEnum.SET_TIME_ZONE;
        h(taskEnum, SubTaskEnum.SET_TIMEZONE, str);
        i(taskEnum, SubTaskEnum.GET_DEVICE_INFO, "");
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
    }

    public void u(String str, String str2) {
        r.e("TaskManager", "login");
        this.f21734a.l().Z0(str, str2);
        h(TaskEnum.LOGIN, SubTaskEnum.GET_DEVICE_NAME, "");
    }

    public void w(org.json.b bVar, WirelessBand wirelessBand, Boolean bool, int i11) {
        r.e("TaskManager", "quick setup band");
        Boolean boolValueOf = Boolean.valueOf(bVar.has("KEY_DOWNLINK_2G_SSID"));
        Boolean boolValueOf2 = Boolean.valueOf(bVar.has("KEY_DOWNLINK_5G_SSID"));
        if (wirelessBand == WirelessBand.BAND_2G) {
            if (bool.booleanValue()) {
                i(TaskEnum.QUICK_SETUP_RE, SubTaskEnum.SET_5G_DOWNLINK_ONOFF, Boolean.FALSE);
            }
            if (boolValueOf.booleanValue()) {
                TaskEnum taskEnum = TaskEnum.QUICK_SETUP_RE;
                SubTaskEnum subTaskEnum = SubTaskEnum.SET_2G_UPLINK_ONOFF;
                Boolean bool2 = Boolean.TRUE;
                i(taskEnum, subTaskEnum, bool2);
                i(taskEnum, SubTaskEnum.SET_2G_UPLINK, "");
                i(taskEnum, SubTaskEnum.SET_2G_UPLINK_WEP, "");
                i(taskEnum, SubTaskEnum.SET_2G_DOWNLINK_ONOFF, bool2);
                i(taskEnum, SubTaskEnum.SET_2G_DOWNLINK, "");
                i(taskEnum, SubTaskEnum.SET_2G_DOWNLINK_WEP, "");
            }
        } else {
            if (bool.booleanValue()) {
                i(TaskEnum.QUICK_SETUP_RE, SubTaskEnum.SET_2G_DOWNLINK_ONOFF, Boolean.FALSE);
            }
            if (boolValueOf2.booleanValue()) {
                TaskEnum taskEnum2 = TaskEnum.QUICK_SETUP_RE;
                SubTaskEnum subTaskEnum2 = SubTaskEnum.SET_5G_UPLINK_ONOFF;
                Boolean bool3 = Boolean.TRUE;
                i(taskEnum2, subTaskEnum2, bool3);
                i(taskEnum2, SubTaskEnum.SET_5G_UPLINK, "");
                i(taskEnum2, SubTaskEnum.SET_5G_UPLINK_WEP, "");
                i(taskEnum2, SubTaskEnum.SET_5G_DOWNLINK_ONOFF, bool3);
                i(taskEnum2, SubTaskEnum.SET_5G_DOWNLINK, "");
                i(taskEnum2, SubTaskEnum.SET_5G_DOWNLINK_WEP, "");
            }
        }
        TaskEnum taskEnum3 = TaskEnum.QUICK_SETUP_RE;
        i(taskEnum3, SubTaskEnum.SET_APPLY_CONFIG_TIMESTAMP, "");
        i(taskEnum3, SubTaskEnum.APPLY_CONFIG, "");
        if (i11 > 0) {
            i(taskEnum3, SubTaskEnum.SLEEP, Integer.valueOf(i11));
        }
        String strOptString = bVar.optString("KEY_DOWNLINK_2G_BSSID", "");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = bVar.optString("KEY_DOWNLINK_5G_BSSID", "");
        }
        i(taskEnum3, SubTaskEnum.DISCOVER_NEARBY_RE_HOST, strOptString);
        i(taskEnum3, SubTaskEnum.TASK_DONE, "");
    }

    public void x() {
        r.e("TaskManager", "quick setup base information");
        this.f21734a.l().Z0("admin", "admin");
        String timezoneId = this.f21734a.d().getTimezoneId();
        TimeZone timeZoneResolveFromStandardId = !TextUtils.isEmpty(timezoneId) ? TimeZone.resolveFromStandardId(timezoneId) : null;
        if (timeZoneResolveFromStandardId != null) {
            i(TaskEnum.QUICK_SETUP_RE_BASE, SubTaskEnum.SET_TIMEZONE, timeZoneResolveFromStandardId.getValue());
        } else {
            i(TaskEnum.QUICK_SETUP_RE_BASE, SubTaskEnum.SET_TIMEZONE, new TimeZoneInfo(this.f21735b).getLocalTimezoneStr());
            AccountManager.getInstance().c(timezoneId);
        }
        TaskEnum taskEnum = TaskEnum.QUICK_SETUP_RE_BASE;
        i(taskEnum, SubTaskEnum.UNBLOCK_ALL_CLIENTS, "");
        i(taskEnum, SubTaskEnum.ENABLE_ACCESS_CONTROL, "");
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
    }

    public void y() {
        r.e("TaskManager", "refresh network info");
        if (System.currentTimeMillis() <= this.f21752s + ((long) f.f2098i.intValue()) && !s()) {
            r.e("TaskManager", "skip refresh network info");
            return;
        }
        TaskEnum taskEnum = TaskEnum.GET_NETWORK_DETAILS_INFO;
        i(taskEnum, SubTaskEnum.GET_UPLINK_INFO, "");
        i(taskEnum, SubTaskEnum.GET_DOWNLINK_INFO, "");
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
        this.f21752s = System.currentTimeMillis();
    }

    public void z() {
        r.e("TaskManager", "refresh range extender info");
        if (System.currentTimeMillis() <= this.f21751r + ((long) f.f2097h.intValue()) && !s()) {
            r.e("TaskManager", "skip refresh range extender info");
            return;
        }
        TaskEnum taskEnum = TaskEnum.GET_RE_INFO;
        i(taskEnum, SubTaskEnum.GET_UPLINK_INFO, "");
        i(taskEnum, SubTaskEnum.GET_DOWNLINK_INFO, "");
        i(taskEnum, SubTaskEnum.GET_CLIENT_LIST, "");
        i(taskEnum, SubTaskEnum.GET_DEVICE_NAME, "");
        i(taskEnum, SubTaskEnum.GET_UPLINK_RSSI_ALL, "");
        i(taskEnum, SubTaskEnum.GET_DEVICE_INFO, "");
        i(taskEnum, SubTaskEnum.TASK_DONE, "");
        this.f21751r = System.currentTimeMillis();
        this.f21752s = System.currentTimeMillis();
    }

    public void onEvent(h hVar) {
        synchronized (this.f21738e) {
            if (this.f21747n.booleanValue()) {
                return;
            }
            r.e("TaskManager", "on event");
            DeviceManagerNotification deviceManagerNotification = hVar.f2116a;
            this.f21746m = hVar.f2118c;
            this.f21745l = hVar.f2117b;
            if (deviceManagerNotification.toString().endsWith("CHANGED")) {
                r.e("TaskManager", "tracking action only. ignore changed events");
                return;
            }
            r.e("TaskManager", "task status of " + this.f21745l.toString());
            m(this.f21745l, this.f21746m);
            if (this.f21745l.isDone().booleanValue()) {
                r.e("TaskManager", "notifying task is done");
                this.f21748o.add(this.f21745l);
                this.f21747n = Boolean.TRUE;
                this.f21738e.notify();
            }
        }
    }
}
