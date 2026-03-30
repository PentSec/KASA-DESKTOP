package com.tplink.hellotp.model;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.text.TextUtils;
import androidx.recyclerview.widget.ItemTouchHelper;
import cn.f;
import cn.l;
import com.tplink.hellotp.discovery.j;
import com.tplink.hellotp.shared.AppManagerNotification;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.v;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.EncryptionCrypto;
import com.tplinkra.iot.devices.common.WirelessSecurity;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.List;
import org.json.JSONException;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class OnboardingManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f21662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f21663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HostInfo f21664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WirelessBand f21665d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private org.json.b f21669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f21670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Runnable f21671j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f21666e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f21667f = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WifiManager.MulticastLock f21672k = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private j f21668g = new j(zd0.c.i(), 5000, null, null);

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OnboardingManager.this.f21666e != null) {
                OnboardingManager.this.f21666e.b();
            }
            if (OnboardingManager.this.f21667f != null) {
                OnboardingManager.this.f21667f.a();
            }
        }
    }

    private class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f21675b = true;

        public b(String str) {
            this.f21674a = str;
        }

        public void a() {
            this.f21675b = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f21675b) {
                OnboardingManager.this.j(this.f21674a);
            }
            r.a("OnboardingManager", "stop running");
        }
    }

    private class c extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f21677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f21678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f21679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f21680d = true;

        public c(int i11, String str, boolean z11) {
            this.f21677a = i11;
            this.f21678b = str;
            this.f21679c = z11;
        }

        public void b() {
            this.f21680d = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            OnboardingManager.this.n(this.f21677a, this.f21678b, this.f21679c);
        }
    }

    public OnboardingManager(i iVar, Context context) {
        this.f21663b = iVar;
        this.f21662a = context;
    }

    private void e() {
        r.e("OnboardingManager", "cancelDiscoveryResponseRetrieval");
        c cVar = this.f21666e;
        if (cVar != null) {
            cVar.b();
            this.f21666e = null;
        }
    }

    private void h(AppManagerNotification appManagerNotification, StatusType statusType, String str) {
        r.a("OnboardingManager", "emit " + appManagerNotification.toString() + SSLClient.WHITE_SPACE + statusType.toString());
        ve0.c.b().i(new cn.c(appManagerNotification, statusType, str));
    }

    private WifiManager.MulticastLock i() {
        if (this.f21672k == null) {
            r.e("OnboardingManager", "creating multicast lock");
            WifiManager wifiManager = (WifiManager) this.f21662a.getSystemService(ResetParams.WIFI);
            if (wifiManager != null) {
                WifiManager.MulticastLock multicastLockCreateMulticastLock = wifiManager.createMulticastLock("MulticastLock");
                this.f21672k = multicastLockCreateMulticastLock;
                multicastLockCreateMulticastLock.setReferenceCounted(false);
            }
        }
        return this.f21672k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean j(String str) {
        org.json.b bVarA = l.a(str);
        OnboardingParser onboardingParser = new OnboardingParser(this.f21662a, bVarA.optString("ONBOARD_CONFIG_FILE"));
        List<String> listD = onboardingParser.d(bVarA, WirelessBand.getWirelessBand(bVarA.optString("ONBOARD_UPLINK_BAND")));
        WifiManager.MulticastLock multicastLockI = i();
        multicastLockI.acquire();
        try {
            MulticastSocket multicastSocket = new MulticastSocket(onboardingParser.getPort());
            for (String str2 : listD) {
                for (int i11 = 0; i11 < onboardingParser.getSendRepeat(); i11++) {
                    DatagramPacket datagramPacket = new DatagramPacket(new byte[0], 0, InetAddress.getByName(str2), onboardingParser.getPort());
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
                multicastLockI.release();
            } catch (NullPointerException e12) {
                r.b("OnboardingManager", "null pointer exception " + e12.getMessage());
            }
            return Boolean.TRUE;
        } catch (UnknownHostException e13) {
            r.b("OnboardingManager", "unknown host " + e13.getMessage());
            return Boolean.FALSE;
        } catch (IOException e14) {
            r.e("OnboardingManager", "io warning " + e14.getMessage());
            return Boolean.FALSE;
        }
    }

    private void k(int i11, String str, boolean z11) {
        e();
        c cVar = new c(i11, str, z11);
        this.f21666e = cVar;
        cVar.start();
    }

    private void l(String str) {
        b bVar = this.f21667f;
        if (bVar != null) {
            bVar.a();
            this.f21667f = null;
        }
        b bVar2 = new b(str);
        this.f21667f = bVar2;
        bVar2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(int i11, String str, boolean z11) {
        MulticastSocket multicastSocket;
        WifiManager.MulticastLock multicastLockI = i();
        multicastLockI.acquire();
        org.json.a aVar = new org.json.a();
        byte[] bArr = new byte[1024];
        try {
            multicastSocket = new MulticastSocket(i11);
        } catch (UnknownHostException e11) {
            r.b("OnboardingManager", "unknown host " + e11.getMessage());
        } catch (IOException e12) {
            r.e("OnboardingManager", "io warning " + e12.getMessage());
        }
        while (true) {
            c cVar = this.f21666e;
            if (cVar != null && cVar.f21680d) {
                try {
                    DatagramPacket datagramPacket = new DatagramPacket(bArr, 1024);
                    multicastSocket.setSoTimeout(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
                    multicastSocket.receive(datagramPacket);
                    String str2 = new String(datagramPacket.getData(), 0, datagramPacket.getLength());
                    r.e("OnboardingManager", "received data: " + str2);
                    if (str2.length() > 0) {
                        try {
                            org.json.b bVar = new org.json.b(str2);
                            if (bVar.optString("Response Type").equals(str)) {
                                aVar.r(bVar);
                                r.a("OnboardingManager", "found onboarding data!");
                                if (!z11) {
                                }
                            } else {
                                continue;
                            }
                        } catch (JSONException e13) {
                            e13.printStackTrace();
                        }
                    } else {
                        continue;
                    }
                } catch (SocketTimeoutException unused) {
                }
            }
            try {
                multicastLockI.release();
            } catch (NullPointerException e14) {
                r.b("OnboardingManager", "null pointer exception " + e14.getMessage());
            }
            c cVar2 = this.f21666e;
            if (cVar2 != null && cVar2.f21680d) {
                if (aVar.g() <= 0) {
                    o(StatusType.FAILED, "");
                    return;
                }
                try {
                    org.json.b bVarC = aVar.c(0);
                    String strOptString = bVarC.optString("IP Address");
                    this.f21664c.setIpAddress(strOptString);
                    if (!strOptString.equals("0.0.0.0") && !strOptString.equals("192.168.0.254")) {
                        h(AppManagerNotification.CONNECTED_HOST_IP_CHANGED, StatusType.SUCCESS, strOptString);
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException e15) {
                            e15.printStackTrace();
                        }
                        o(StatusType.SUCCESS, bVarC.toString());
                        return;
                    }
                    if (TextUtils.isEmpty(bVarC.optString("W2.4G Mac", ""))) {
                        return;
                    }
                    this.f21669h = bVarC;
                    q(bVarC);
                    return;
                } catch (JSONException e16) {
                    e16.printStackTrace();
                }
            }
            o(StatusType.FAILED_TIMED_OUT, "");
            return;
        }
    }

    private void p() {
        r.e("OnboardingManager", "tryToDiscoverDevice");
        for (int i11 = 0; i11 < 3; i11++) {
            List listA = this.f21668g.a();
            if (listA != null && listA.size() > 0) {
                RangeExtender rangeExtender = (RangeExtender) listA.get(0);
                if (listA.size() > 1) {
                    int smallestUplinkTime = rangeExtender.getSmallestUplinkTime();
                    for (int i12 = 1; i12 < listA.size(); i12++) {
                        int smallestUplinkTime2 = ((RangeExtender) listA.get(i12)).getSmallestUplinkTime();
                        if (smallestUplinkTime2 < smallestUplinkTime) {
                            rangeExtender = (RangeExtender) listA.get(i11);
                            smallestUplinkTime = smallestUplinkTime2;
                        }
                    }
                }
                r.e("OnboardingManager", "device discovered after onboarding timeout: " + rangeExtender.bssid2G + ", minSystemTime: " + rangeExtender.getSmallestUplinkTime());
                if (rangeExtender.getSmallestUplinkTime() <= 120) {
                    AppManagerNotification appManagerNotification = AppManagerNotification.CONNECTED_HOST_IP_CHANGED;
                    StatusType statusType = StatusType.SUCCESS;
                    h(appManagerNotification, statusType, rangeExtender.getIp());
                    o(statusType, v.a(rangeExtender).toString());
                    return;
                }
                return;
            }
            try {
                Thread.sleep(f.f2109t.intValue());
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        o(StatusType.FAILED, "");
    }

    private void q(org.json.b bVar) {
        r.e("OnboardingManager", "tryToDiscoverDevice: " + bVar.toString());
        for (int i11 = 0; i11 < 3; i11++) {
            List<RangeExtender> listA = this.f21668g.a();
            String strOptString = bVar.optString("W2.4G Mac", "");
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = bVar.optString("W5G Mac", "");
            }
            if (listA != null) {
                for (RangeExtender rangeExtender : listA) {
                    if ((!TextUtils.isEmpty(rangeExtender.bssid2G) && rangeExtender.bssid2G.equals(strOptString)) || (!TextUtils.isEmpty(rangeExtender.bssid5G) && rangeExtender.bssid5G.equals(strOptString))) {
                        AppManagerNotification appManagerNotification = AppManagerNotification.CONNECTED_HOST_IP_CHANGED;
                        StatusType statusType = StatusType.SUCCESS;
                        h(appManagerNotification, statusType, rangeExtender.getIp());
                        o(statusType, bVar.toString());
                        return;
                    }
                }
            }
            try {
                Thread.sleep(f.f2109t.intValue());
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        o(StatusType.FAILED, "");
    }

    public void f() {
        r.e("OnboardingManager", "doOnboardingCancel");
        b bVar = this.f21667f;
        if (bVar != null) {
            bVar.a();
            this.f21667f = null;
        }
        e();
        r.a("OnboardingManager", "disable bind process");
        x7.l.x().q(false);
    }

    public void g(String str) {
        r.e("OnboardingManager", "onboarding req: " + str);
        try {
            org.json.b bVar = new org.json.b(str);
            this.f21664c = new HostInfo();
            WirelessBand wirelessBand = WirelessBand.getWirelessBand(bVar.getString("ONBOARD_UPLINK_BAND"));
            APInfo aPInfo = new APInfo();
            aPInfo.setSSID(bVar.optString("ssid"));
            aPInfo.setBSSID(bVar.optString("bssid"));
            aPInfo.setPassphrase(bVar.optString("passphrase"));
            aPInfo.setSecurity(WirelessSecurity.getOBWirelessSecurity(bVar.getString("security")));
            aPInfo.setEncryption(EncryptionCrypto.getEncryptionCrypto(bVar.getString("encryption")));
            aPInfo.setChannel(bVar.optInt("channel", 0));
            WirelessBand wirelessBand2 = WirelessBand.BAND_5G;
            if (wirelessBand == wirelessBand2) {
                this.f21664c.setWireless5(aPInfo);
                this.f21665d = wirelessBand2;
            } else {
                this.f21664c.setWireless24(aPInfo);
                this.f21665d = WirelessBand.BAND_2G;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        r.a("OnboardingManager", "enable bind process");
        x7.l.x().q(true);
        k(9658, "on-boarding", true);
        l(str);
    }

    public HostInfo getOBHostInfo() {
        return this.f21664c;
    }

    public WirelessBand getObBand() {
        return this.f21665d;
    }

    public void m(int i11) {
        r.e("OnboardingManager", "startOnboardingCountdown " + String.valueOf(i11));
        this.f21670i = new Handler();
        a aVar = new a();
        this.f21671j = aVar;
        this.f21670i.postDelayed(aVar, f.f2102m.intValue());
    }

    public void o(StatusType statusType, String str) {
        Handler handler = this.f21670i;
        if (handler != null) {
            handler.removeCallbacks(this.f21671j);
        }
        c cVar = this.f21666e;
        if (cVar != null) {
            cVar.b();
        }
        b bVar = this.f21667f;
        if (bVar != null) {
            bVar.a();
        }
        if (statusType == StatusType.FAILED_TIMED_OUT) {
            p();
            return;
        }
        h(AppManagerNotification.ONBOARDING_REQ_ACTION, statusType, str);
        r.a("OnboardingManager", "disable bind process");
        x7.l.x().q(false);
    }
}
