package com.tplink.hellotp.service;

import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import cn.l;
import com.tplink.hellotp.discovery.j;
import com.tplink.hellotp.features.setup.OnboardingNetworkChecker;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.model.HostInfo;
import com.tplink.hellotp.model.OnboardingParser;
import com.tplink.hellotp.model.RangeExtender;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.shared.AppManagerNotification;
import com.tplink.hellotp.shared.AppServiceTask;
import com.tplink.hellotp.shared.ReachabilityEnum;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.WirelessSecurity;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AppManagerService extends AppJobIntentService implements x7.f, x7.d, x7.e {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f21820w = b.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AppServiceTask f21821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f21822s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private WifiManager.MulticastLock f21823v = null;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21825b;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f21825b = iArr;
            try {
                iArr[DeviceType.SMART_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21825b[DeviceType.RANGE_EXTENDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[AppServiceTask.values().length];
            f21824a = iArr2;
            try {
                iArr2[AppServiceTask.DISCOVER_WIFI_HOST.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21824a[AppServiceTask.DISCOVER_DIRECT_HOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21824a[AppServiceTask.DISCOVER_NEARBY_HOST.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21824a[AppServiceTask.DISCOVER_NEARBY_RE_HOST.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21824a[AppServiceTask.ONBOARDING_TEST.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21824a[AppServiceTask.CONNECT_TO_HOST.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21824a[AppServiceTask.CONNECT_TO_AP.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21824a[AppServiceTask.CONNECT_TO_ANY_NEW_DEVICE.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21824a[AppServiceTask.CONNECT_TO_HOST_RETRY.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21824a[AppServiceTask.WAIT_FOR_WIFI_RECONNECT.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21824a[AppServiceTask.ADD_WIFI_CONFIGURATION.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21824a[AppServiceTask.SLEEP.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21824a[AppServiceTask.ENABLE_ALL_WIFI_CONFIGURATION.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21824a[AppServiceTask.ENABLE_WIFI.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21824a[AppServiceTask.RESET_WIFI_INTERFACE.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private void A(StatusType statusType, String str) {
        r.a("AppManagerService", "emit " + this.f21821r.toString() + SSLClient.WHITE_SPACE + statusType.toString());
        ve0.c.b().i(new cn.d(this.f21821r, statusType, str));
    }

    public static void B(Context context, Intent intent) {
        AppJobIntentService.e(context, AppManagerService.class, f21820w, intent);
    }

    private Boolean C(org.json.a aVar) {
        try {
            InetAddress byName = InetAddress.getByName("tplinkrepeater.net");
            WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(ResetParams.WIFI);
            try {
                InetAddress byName2 = InetAddress.getByName(F(wifiManager.getConnectionInfo().getIpAddress()));
                try {
                    InetAddress byName3 = InetAddress.getByName(F(wifiManager.getDhcpInfo().netmask));
                    r.e("AppManagerService", "r: " + byName.toString() + " l: " + byName2.toString() + " m: " + byName3.toString());
                    if (!I(byName, byName2, byName3)) {
                        return Boolean.FALSE;
                    }
                    try {
                        org.json.b bVar = new org.json.b();
                        bVar.put("Direct Host", byName.getHostAddress());
                        aVar.r(bVar);
                        return Boolean.TRUE;
                    } catch (JSONException e11) {
                        r.b("AppManagerService", e11.getMessage());
                        return Boolean.FALSE;
                    }
                } catch (UnknownHostException e12) {
                    r.b("AppManagerService", e12.getMessage());
                    return Boolean.FALSE;
                }
            } catch (UnknownHostException e13) {
                r.b("AppManagerService", e13.getMessage());
                return Boolean.FALSE;
            }
        } catch (UnknownHostException e14) {
            r.e("AppManagerService", e14.getMessage());
            return Boolean.FALSE;
        }
    }

    private Boolean D(org.json.a aVar) {
        r.e("AppManagerService", "find nearby host over udp");
        WifiManager.MulticastLock multicastLockE = E();
        multicastLockE.acquire();
        byte[] bArr = new byte[1024];
        try {
            InetAddress byName = InetAddress.getByName("224.0.0.251");
            MulticastSocket multicastSocket = new MulticastSocket(5353);
            byte[] bArr2 = cn.f.f2112w;
            multicastSocket.send(new DatagramPacket(bArr2, bArr2.length, byName, 5353));
            System.currentTimeMillis();
            for (int i11 = 0; i11 < 2; i11++) {
                r.e("AppManagerService", "listening for udp response");
                try {
                    DatagramPacket datagramPacket = new DatagramPacket(bArr, 1024);
                    multicastSocket.setSoTimeout(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
                    multicastSocket.receive(datagramPacket);
                    String str = new String(datagramPacket.getData(), 0, datagramPacket.getLength());
                    r.e("AppManagerService", "from :" + datagramPacket.getAddress() + " msg length : " + str.length());
                    org.json.b bVar = new org.json.b(str);
                    bVar.put("IP Address", datagramPacket.getAddress().getHostAddress());
                    aVar.r(bVar);
                } catch (SocketTimeoutException unused) {
                    r.e("AppManagerService", "timeout waiting for udp response ");
                } catch (JSONException unused2) {
                    r.e("AppManagerService", "content not in valid json format");
                }
                try {
                    Thread.sleep(5000L);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
            try {
                multicastLockE.release();
            } catch (NullPointerException e12) {
                r.b("AppManagerService", "null pointer exception " + e12.getMessage());
            }
            return Boolean.TRUE;
        } catch (UnknownHostException e13) {
            r.b("AppManagerService", "unknown host " + e13.getMessage());
            return Boolean.FALSE;
        } catch (IOException e14) {
            r.e("AppManagerService", "io warning " + e14.getMessage());
            return Boolean.FALSE;
        }
    }

    private WifiManager.MulticastLock E() {
        if (this.f21823v == null) {
            r.e("AppManagerService", "creating multicast lock");
            WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(ResetParams.WIFI);
            if (wifiManager != null) {
                WifiManager.MulticastLock multicastLockCreateMulticastLock = wifiManager.createMulticastLock("MulticastLock");
                this.f21823v = multicastLockCreateMulticastLock;
                multicastLockCreateMulticastLock.setReferenceCounted(false);
            }
        }
        return this.f21823v;
    }

    private String F(int i11) {
        return String.format("%d.%d.%d.%d", Integer.valueOf(i11 & 255), Integer.valueOf((i11 >> 8) & 255), Integer.valueOf((i11 >> 16) & 255), Integer.valueOf((i11 >> 24) & 255));
    }

    private Boolean G(String str, String str2) {
        r.e("AppManagerService", "isHostAddressValid(" + str + ", " + str2 + ")");
        byte[] bArr = new byte[1024];
        try {
            InetAddress byName = InetAddress.getByName(str);
            DatagramSocket datagramSocket = new DatagramSocket();
            byte[] bArr2 = cn.f.f2112w;
            datagramSocket.send(new DatagramPacket(bArr2, bArr2.length, byName, 5353));
            System.currentTimeMillis();
            int i11 = 0;
            for (int i12 = 0; i12 < 2; i12++) {
                r.e("AppManagerService", "listening for udp response");
                try {
                    DatagramPacket datagramPacket = new DatagramPacket(bArr, 1024);
                    datagramSocket.setSoTimeout(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
                    datagramSocket.receive(datagramPacket);
                    String str3 = new String(datagramPacket.getData(), i11, datagramPacket.getLength());
                    r.e("AppManagerService", "from :" + datagramPacket.getAddress() + " msg : " + str3);
                    if (str3.toLowerCase().contains(str2)) {
                        return Boolean.TRUE;
                    }
                } catch (SocketTimeoutException unused) {
                    r.b("AppManagerService", "timeout waiting for udp response ");
                }
                try {
                    Thread.sleep(5000L);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
            return Boolean.FALSE;
        } catch (UnknownHostException e12) {
            r.b("AppManagerService", "unknown host " + e12.getMessage());
            return Boolean.FALSE;
        } catch (IOException e13) {
            r.e("AppManagerService", "io warning " + e13.getMessage());
            return Boolean.FALSE;
        }
    }

    private boolean H(String str) {
        return str.toLowerCase().startsWith("TP-LINK_Smart Plug_".toLowerCase()) && str.length() == 23;
    }

    private boolean I(InetAddress inetAddress, InetAddress inetAddress2, InetAddress inetAddress3) {
        if (inetAddress.isAnyLocalAddress() || inetAddress2.isAnyLocalAddress()) {
            return false;
        }
        byte[] address = inetAddress.getAddress();
        byte[] address2 = inetAddress2.getAddress();
        byte[] address3 = inetAddress3.getAddress();
        for (int i11 = 0; i11 < address.length; i11++) {
            byte b11 = address[i11];
            byte b12 = address3[i11];
            if ((b11 & b12) != (b12 & address2[i11])) {
                return false;
            }
        }
        return true;
    }

    private Boolean J(String str) {
        org.json.b bVarA = l.a(str);
        OnboardingParser onboardingParser = new OnboardingParser(this, bVarA.optString("ONBOARD_CONFIG_FILE"));
        List<String> listD = onboardingParser.d(bVarA, WirelessBand.getWirelessBand(bVarA.optString("ONBOARD_UPLINK_BAND")));
        WifiManager.MulticastLock multicastLockE = E();
        multicastLockE.acquire();
        try {
            MulticastSocket multicastSocket = new MulticastSocket(onboardingParser.getPort());
            for (String str2 : listD) {
                for (int i11 = 0; i11 < onboardingParser.getSendRepeat(); i11++) {
                    InetAddress byName = InetAddress.getByName(str2);
                    r.e("AppManagerService", "sending to ip: " + str2);
                    DatagramPacket datagramPacket = new DatagramPacket(new byte[0], 0, byName, onboardingParser.getPort());
                    multicastSocket.setSendBufferSize(1);
                    multicastSocket.send(datagramPacket);
                    try {
                        Thread.sleep((int) (onboardingParser.getSendDelay() * 1000.0d));
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
            }
            try {
                multicastLockE.release();
            } catch (NullPointerException e12) {
                r.b("AppManagerService", "null pointer exception " + e12.getMessage());
            }
            return Boolean.TRUE;
        } catch (UnknownHostException e13) {
            r.b("AppManagerService", "unknown host " + e13.getMessage());
            return Boolean.FALSE;
        } catch (IOException e14) {
            r.e("AppManagerService", "io warning " + e14.getMessage());
            return Boolean.FALSE;
        }
    }

    private void k(APInfo aPInfo) {
        r.e("AppManagerService", "do add wifi configuration");
        x7.l.x().d(getApplicationContext(), aPInfo);
        A(StatusType.SUCCESS, "");
    }

    private void l(APInfo aPInfo) {
        r.e("AppManagerService", "do connect to ap");
        Context applicationContext = getApplicationContext();
        if (!x7.l.x().K(this)) {
            A(StatusType.FAILED_WIFI_DISABLED, "Wi-Fi is disabled.");
            return;
        }
        x7.l.x().g(this);
        String strW = x7.l.x().w(applicationContext);
        String strV = x7.l.x().v(applicationContext);
        if (aPInfo.getSSID() != null && strW != null && aPInfo.getSSID().equals(strW) && strV != null && strV.equals(aPInfo.getBSSID())) {
            r.e("AppManagerService", "already connnected to AP of " + strW + ", bssid: " + strV);
            x7.l.x().S(this);
            A(StatusType.SUCCESS, strW);
            return;
        }
        OnboardingNetworkChecker onboardingNetworkChecker = new OnboardingNetworkChecker();
        if (Build.VERSION.SDK_INT >= 29 && !onboardingNetworkChecker.f(aPInfo.getSSID())) {
            StatusType statusType = StatusType.SUCCESS;
            A(statusType, strW);
            A(statusType, "Connected");
        } else {
            String strJ = x7.l.x().j(applicationContext, aPInfo);
            if (strJ.compareTo("Success") != 0) {
                A(StatusType.FAILED, strJ);
            }
        }
    }

    private void m(HostInfo hostInfo) {
        r.e("AppManagerService", "do connect to host");
        APInfo availableAP = hostInfo.getAvailableAP();
        Context applicationContext = getApplicationContext();
        if (!x7.l.x().K(this)) {
            A(StatusType.FAILED_WIFI_DISABLED, "Wi-Fi is disabled.");
            return;
        }
        x7.l.x().g(this);
        ReachabilityEnum reachability = hostInfo.getReachability();
        if (reachability == ReachabilityEnum.REACHABLE_IS_HOST || reachability == ReachabilityEnum.REACHABLE_SAME_NETWORK) {
            if (G(hostInfo.getIpAdress(), hostInfo.getAvailableAP().getBSSID()).booleanValue()) {
                r.e("AppManagerService", "already reachable via ip address " + hostInfo.getIpAdress());
                x7.l.x().S(this);
                A(StatusType.SUCCESS_WITH_IP, hostInfo.getIpAdress());
                return;
            }
            r.e("AppManagerService", "original reachable ip address have changed");
        }
        String strV = x7.l.x().v(applicationContext);
        if (availableAP.getBSSID() == null || strV == null || !availableAP.getBSSID().equals(strV)) {
            String strJ = x7.l.x().j(applicationContext, availableAP);
            if (strJ.compareTo("Success") != 0) {
                A(StatusType.FAILED, strJ);
                return;
            }
            return;
        }
        r.e("AppManagerService", "already connnected to AP of " + strV);
        x7.l.x().S(this);
        A(StatusType.SUCCESS, strV);
    }

    private void n(HostInfo hostInfo, int i11) {
        r.e("AppManagerService", "do connect to host retry");
        m(hostInfo);
    }

    private void o(DeviceType deviceType) {
        r.a("AppManagerService", "do connect to new device");
        String strW = x7.l.x().w(this);
        if (deviceType == DeviceType.SMART_PLUG && H(strW)) {
            A(StatusType.SUCCESS, "");
            return;
        }
        Iterator<APInfo> it = x7.l.x().B(this).iterator();
        APInfo aPInfo = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            APInfo next = it.next();
            if (a.f21825b[deviceType.ordinal()] == 1 && H(next.getSSID())) {
                if (next.getSecurity() == WirelessSecurity.NONE) {
                    r.e("AppManagerService", "new AP found " + next.getSSID() + SSLClient.WHITE_SPACE + next.getBSSID());
                    aPInfo = next;
                } else {
                    r.e("AppManagerService", next.getSSID() + " security mode is " + next.getSecurity().toString());
                }
            }
            if (aPInfo != null) {
                l(aPInfo);
                break;
            }
        }
        if (aPInfo == null) {
            r.b("AppManagerService", "no new device AP found");
            A(StatusType.FAILED, "");
        }
    }

    private void p(Boolean bool) {
        org.json.a aVar = new org.json.a();
        if ((bool.booleanValue() ? C(aVar) : D(aVar)).booleanValue()) {
            A(StatusType.SUCCESS, aVar.toString());
        } else {
            A(StatusType.FAILED, "");
        }
    }

    private void q() {
        r.a("AppManagerService", "do discover nearby host");
        com.tplink.hellotp.discovery.d discoveryManager = i.u().c().getDiscoveryManager();
        discoveryManager.l();
        discoveryManager.o();
        A(StatusType.SUCCESS, "");
    }

    private void r(String str) {
        int i11 = 0;
        loop0: while (true) {
            if (i11 >= 3) {
                break;
            }
            List<RangeExtender> listA = new j(zd0.c.i(), 5000, null, null).a();
            if (listA != null) {
                for (RangeExtender rangeExtender : listA) {
                    if ((!TextUtils.isEmpty(rangeExtender.bssid2G) && rangeExtender.bssid2G.equals(str)) || (!TextUtils.isEmpty(rangeExtender.bssid5G) && rangeExtender.bssid5G.equals(str))) {
                        if (!rangeExtender.getIp().equals("192.168.0.254")) {
                            z(AppManagerNotification.CONNECTED_HOST_IP_CHANGED, StatusType.SUCCESS, rangeExtender.getIp());
                            break loop0;
                        }
                    }
                }
            }
            try {
                Thread.sleep(cn.f.f2109t.intValue());
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            i11++;
        }
        A(StatusType.SUCCESS, "");
    }

    private void s() {
        r.e("AppManagerService", "do discover wifi host");
        if (!x7.l.x().K(this)) {
            A(StatusType.FAILED_WIFI_DISABLED, "Wi-Fi is disabled.");
            return;
        }
        x7.l.x().e(this);
        r.a("AppManagerService", "scanNetworks success: " + x7.l.x().U(getApplicationContext()));
    }

    private void t() {
        r.e("AppManagerService", "doEnableAllWifiConfiguration()");
        x7.l.x().p(getApplicationContext());
        A(StatusType.SUCCESS, "");
    }

    private void u() {
        r.e("AppManagerService", "doEnableWifi()");
        x7.l.x().f(this);
        x7.l.x().W(this, true);
    }

    private Boolean v(String str) {
        r.e("AppManagerService", "testing onboarding");
        boolean zBooleanValue = J(str).booleanValue();
        A(StatusType.SUCCESS, "");
        return Boolean.valueOf(zBooleanValue);
    }

    private void x(int i11) {
        r.e("AppManagerService", "do sleep");
        SystemClock.sleep(i11);
        A(StatusType.SUCCESS, "");
    }

    private void y() {
        x7.l.x().g(this);
    }

    private void z(AppManagerNotification appManagerNotification, StatusType statusType, String str) {
        r.a("AppManagerService", "emit " + appManagerNotification.toString() + SSLClient.WHITE_SPACE + statusType.toString());
        ve0.c.b().i(new cn.c(appManagerNotification, statusType, str));
    }

    @Override // x7.f
    public void Rf(String str) {
        r.e("AppManagerService", "on wifi connect error | " + str);
        x7.l.x().S(this);
        A(StatusType.ERROR, str);
    }

    @Override // x7.e
    public void a(String str, String str2) {
        r.e("AppManagerService", "onWifiStateChanged[ previousState = " + str + ", currentState = " + str2 + " ]");
        if (str2.equals("Enabled")) {
            A(StatusType.SUCCESS, "");
            x7.l.x().R(this);
        } else if (str2.equals("Disabled")) {
            A(StatusType.FAILED, "");
            x7.l.x().R(this);
        }
    }

    @Override // x7.d
    public void b() {
        r.e("AppManagerService", "on scan results available");
        x7.l.x().Q(this);
        A(StatusType.SUCCESS, "");
    }

    @Override // com.tplink.hellotp.service.AppJobIntentService
    protected void h(@NonNull Intent intent) {
        r.e("AppManagerService", "on handle intent");
        this.f21821r = (AppServiceTask) intent.getSerializableExtra("KEY_TASK");
        this.f21822s = intent.getStringExtra("KEY_PARAMETER");
        if (this.f21821r != null) {
            r.a("AppManagerService", "service " + this.f21821r.toString() + SSLClient.WHITE_SPACE + this.f21822s);
        }
        switch (a.f21824a[this.f21821r.ordinal()]) {
            case 1:
                s();
                break;
            case 2:
                p(Boolean.valueOf(Boolean.parseBoolean(this.f21822s)));
                break;
            case 3:
                q();
                break;
            case 4:
                r(this.f21822s);
                break;
            case 5:
                v(this.f21822s);
                break;
            case 6:
                m((HostInfo) intent.getExtras().getSerializable("KEY_HOST_INFO"));
                break;
            case 7:
                l((APInfo) intent.getExtras().getSerializable("KEY_AP_INFO"));
                break;
            case 8:
                o(DeviceType.SMART_PLUG);
                break;
            case 9:
                n((HostInfo) intent.getExtras().getSerializable("KEY_HOST_INFO"), Integer.parseInt(this.f21822s));
                break;
            case 10:
                y();
                break;
            case 11:
                k((APInfo) intent.getExtras().getSerializable("KEY_AP_INFO"));
                break;
            case 12:
                x(Integer.parseInt(this.f21822s));
                break;
            case 13:
                t();
                break;
            case 14:
                u();
                break;
            case 15:
                w();
                break;
            default:
                r.b("AppManagerService", "unhandled task " + this.f21821r);
                A(StatusType.ERROR, "unhandled task type");
                break;
        }
    }

    public void w() {
        r.e("AppManagerService", "doResetWifiInterface()");
        x7.l.x().T(getApplicationContext());
        A(StatusType.SUCCESS, "");
    }

    @Override // x7.f
    public void y3(String str) {
        r.e("AppManagerService", "on wifi status changed | " + str);
        if (str.equals("Connected")) {
            x7.l.x().S(this);
            A(StatusType.SUCCESS, str);
        } else if (str.equals("Failed") || str.equals("Blocked") || str.equals("Suspended")) {
            x7.l.x().S(this);
            A(StatusType.FAILED, str);
        } else {
            if (str.equals("Unknown")) {
                return;
            }
            A(StatusType.PENDING, str);
        }
    }
}
