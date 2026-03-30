package x7;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cn.m;
import com.tplink.hellotp.shared.NetworkStatusType;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplinkra.iot.devices.common.APInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* JADX INFO: compiled from: WifiNetworkManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static l f92563h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private NetworkRequest f92567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f92568e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Vector<f> f92564a = new Vector<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Vector<d> f92565b = new Vector<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Vector<e> f92566c = new Vector<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f92569f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f92570g = false;

    /* JADX INFO: compiled from: WifiNetworkManager.java */
    @TargetApi(22)
    class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f92571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f92572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Network f92573c;

        public a(Context context, boolean z11) {
            this.f92571a = context;
            this.f92572b = z11;
            l.this.f92570g = false;
            this.f92573c = null;
        }

        public Network a() {
            return this.f92573c;
        }

        public void b(boolean z11) {
            Network network;
            r.a("WifiNetworkManager", "setBindProcess: " + z11);
            this.f92572b = z11;
            if (!z11 || (network = this.f92573c) == null) {
                return;
            }
            l.this.h(this.f92571a, network);
            l.this.f92570g = true;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            this.f92573c = network;
            if (this.f92572b && !l.this.f92570g) {
                l.this.h(this.f92571a, network);
                l.this.f92570g = true;
            }
            ve0.c.b().i(new m(NetworkStatusType.AVAILABLE, network));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            super.onLinkPropertiesChanged(network, linkProperties);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLosing(Network network, int i11) {
            super.onLosing(network, i11);
            this.f92573c = network;
            l.this.f92570g = false;
            ve0.c.b().i(new m(NetworkStatusType.LOSING, network));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            this.f92573c = null;
            l.this.f92570g = false;
            ve0.c.b().i(new m(NetworkStatusType.LOST, network));
        }
    }

    private l() {
    }

    private boolean G(@NonNull Context context) {
        if (context == null) {
            r.a("WifiNetworkManager", "context is null");
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            r.a("WifiNetworkManager", "ConnectivityManager is null");
            return false;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.getState().equals(NetworkInfo.State.CONNECTED);
    }

    private void a0(WifiConfiguration wifiConfiguration, APInfo aPInfo) {
        r.a("WifiNetworkManager", "updateWifiConfiguration: " + aPInfo.getSSID() + SSLClient.WHITE_SPACE + aPInfo.getBSSID());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(aPInfo.getSSID());
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        wifiConfiguration.SSID = sb2.toString();
        wifiConfiguration.BSSID = aPInfo.getBSSID();
        wifiConfiguration.status = 2;
        if (aPInfo.isOpen()) {
            r.a("WifiNetworkManager", "ap is open network");
            wifiConfiguration.allowedKeyManagement.set(0);
            return;
        }
        if (aPInfo.isWEP()) {
            wifiConfiguration.wepKeys[0] = SSLClient.DOUBLE_QUOTATION + aPInfo.getPassphrase() + SSLClient.DOUBLE_QUOTATION;
            wifiConfiguration.wepTxKeyIndex = 0;
            wifiConfiguration.allowedKeyManagement.set(0);
            wifiConfiguration.allowedGroupCiphers.set(3);
            wifiConfiguration.allowedGroupCiphers.set(2);
            wifiConfiguration.allowedGroupCiphers.set(0);
            wifiConfiguration.allowedGroupCiphers.set(1);
            return;
        }
        wifiConfiguration.preSharedKey = SSLClient.DOUBLE_QUOTATION + aPInfo.getPassphrase() + SSLClient.DOUBLE_QUOTATION;
        wifiConfiguration.allowedGroupCiphers.set(2);
        wifiConfiguration.allowedGroupCiphers.set(3);
        wifiConfiguration.allowedKeyManagement.set(1);
        wifiConfiguration.allowedPairwiseCiphers.set(1);
        wifiConfiguration.allowedPairwiseCiphers.set(2);
        wifiConfiguration.allowedProtocols.set(1);
        wifiConfiguration.allowedProtocols.set(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(22)
    public void h(Context context, Network network) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return;
            }
            connectivityManager.bindProcessToNetwork(network);
        } catch (Exception e11) {
            r.b("WifiNetworkManager", Log.getStackTraceString(e11));
        }
    }

    public static int i(int i11, int i12) {
        if (i11 <= -90) {
            return 0;
        }
        if (i11 >= -40) {
            return i12 - 1;
        }
        return (int) (((i11 - (-90)) * (i12 - 1)) / 50.0f);
    }

    private String k(Context context, APInfo aPInfo) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
            return "Connection Failed";
        }
        String strW = w(context);
        String strV = v(context);
        if (!TextUtils.isEmpty(strW) && strW.equals(aPInfo.getSSID()) && !TextUtils.isEmpty(strV) && strV.equals(aPInfo.getBSSID())) {
            return "Success";
        }
        WifiConfiguration wifiConfigurationR = r(context, aPInfo);
        if (wifiConfigurationR == null) {
            wifiConfigurationR = o(context, aPInfo);
            wifiConfigurationR.networkId = wifiManager.addNetwork(wifiConfigurationR);
            r.a("WifiNetworkManager", "Add network returned: " + wifiConfigurationR.networkId);
            if (wifiConfigurationR.networkId == -1) {
                return "Connection Failed";
            }
        }
        return V(context, wifiConfigurationR) ? "Success" : "Connection Failed";
    }

    private String l(Context context, APInfo aPInfo) {
        if (aPInfo == null) {
            return "Connection Failed";
        }
        if (TextUtils.isEmpty(aPInfo.getPassphrase())) {
            wc0.i.k().d(aPInfo.getSSID(), null, null);
            return "Success";
        }
        wc0.i.k().d(aPInfo.getSSID(), aPInfo.getPassphrase(), null);
        return "Success";
    }

    private WifiConfiguration o(Context context, APInfo aPInfo) {
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        r.a("WifiNetworkManager", "createWifiConfiguration: " + aPInfo.getSSID() + SSLClient.WHITE_SPACE + aPInfo.getBSSID());
        a0(wifiConfiguration, aPInfo);
        return wifiConfiguration;
    }

    @Nullable
    private WifiConfiguration r(Context context, APInfo aPInfo) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
            return null;
        }
        List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
        if (configuredNetworks == null) {
            configuredNetworks = Collections.emptyList();
        }
        for (WifiConfiguration wifiConfiguration : configuredNetworks) {
            if (aPInfo != null && !TextUtils.isEmpty(aPInfo.getSSID()) && wifiConfiguration != null && !TextUtils.isEmpty(wifiConfiguration.SSID) && aPInfo.getSSID().equals(Y(wifiConfiguration.SSID))) {
                return wifiConfiguration;
            }
        }
        return null;
    }

    public static l x() {
        if (f92563h == null) {
            f92563h = new l();
        }
        return f92563h;
    }

    @Nullable
    public ScanResult A(Context context, String str) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
            return null;
        }
        List<ScanResult> scanResults = wifiManager.getScanResults();
        if (scanResults == null) {
            scanResults = Collections.emptyList();
        }
        for (ScanResult scanResult : scanResults) {
            if (Y(scanResult.SSID).equals(str)) {
                return scanResult;
            }
        }
        return null;
    }

    @Nullable
    public List<APInfo> B(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<ScanResult> scanResults = wifiManager.getScanResults();
        if (scanResults == null) {
            scanResults = Collections.emptyList();
        }
        Iterator<ScanResult> it = scanResults.iterator();
        while (it.hasNext()) {
            arrayList.add(s(it.next()));
        }
        return arrayList;
    }

    public String C(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? "Unknown" : "Enabled" : "Enabling" : "Disabled" : "Disabling";
    }

    @SuppressLint({"NewApi"})
    public boolean D(NetworkInfo.DetailedState detailedState) {
        return detailedState.equals(NetworkInfo.DetailedState.FAILED) || detailedState.equals(NetworkInfo.DetailedState.SUSPENDED) || detailedState.equals(NetworkInfo.DetailedState.BLOCKED);
    }

    public boolean E(int i11) {
        return i11 > 0 && i11 <= 14;
    }

    public boolean F(@NonNull Context context) {
        return G(context);
    }

    public boolean H(@NonNull Context context, @NonNull String str) {
        if (context == null) {
            r.a("WifiNetworkManager", "isConnectedToNetwork : context is null");
            return false;
        }
        for (NetworkInfo networkInfo : ((ConnectivityManager) context.getSystemService("connectivity")).getAllNetworkInfo()) {
            if (networkInfo.getTypeName().equalsIgnoreCase(str) && networkInfo.isAvailable()) {
                return true;
            }
        }
        return false;
    }

    public boolean I(@NonNull Context context, @NonNull String str) {
        if (context == null) {
            r.a("WifiNetworkManager", "isConnectedToNetwork : context is null");
            return false;
        }
        for (NetworkInfo networkInfo : ((ConnectivityManager) context.getSystemService("connectivity")).getAllNetworkInfo()) {
            if (networkInfo.getTypeName().equalsIgnoreCase(str)) {
                return networkInfo.isConnected();
            }
        }
        return false;
    }

    public boolean J(Context context, String str, String str2) {
        String strW = w(context);
        String strV = v(context);
        return !TextUtils.isEmpty(strW) && !TextUtils.isEmpty(strV) && strW.equals(str) && strV.equals(str2);
    }

    public boolean K(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager != null) {
            return wifiManager.isWifiEnabled();
        }
        r.a("WifiNetworkManager", "WifiManager is null");
        return false;
    }

    public void L(String str) {
        for (int i11 = 0; i11 < this.f92564a.size(); i11++) {
            this.f92564a.get(i11).Rf(str);
        }
    }

    public void M() {
        for (int i11 = 0; i11 < this.f92565b.size(); i11++) {
            this.f92565b.get(i11).b();
        }
    }

    public void N(String str, String str2) {
        for (int i11 = 0; i11 < this.f92566c.size(); i11++) {
            this.f92566c.get(i11).a(str, str2);
        }
    }

    public void O(String str) {
        for (int i11 = 0; i11 < this.f92564a.size(); i11++) {
            this.f92564a.get(i11).y3(str);
        }
    }

    public void P(Context context, String str, String str2) {
        String str3;
        String str4;
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
            return;
        }
        List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
        if (configuredNetworks == null) {
            return;
        }
        for (WifiConfiguration wifiConfiguration : configuredNetworks) {
            if ((str != null && (str4 = wifiConfiguration.SSID) != null && Y(str4).equals(str)) || (str2 != null && (str3 = wifiConfiguration.BSSID) != null && Y(str3).equals(str2))) {
                r.e("WifiNetworkManager", "remove wifi config found " + wifiConfiguration.SSID + SSLClient.WHITE_SPACE + wifiConfiguration.BSSID);
                if (!wifiManager.removeNetwork(wifiConfiguration.networkId)) {
                    r.b("WifiNetworkManager", "remove network result: false");
                }
                if (!wifiManager.saveConfiguration()) {
                    r.b("WifiNetworkManager", "save configuration result: false");
                }
            }
        }
    }

    public void Q(d dVar) {
        if (this.f92565b.contains(dVar)) {
            this.f92565b.remove(dVar);
        }
    }

    public void R(e eVar) {
        if (this.f92566c.contains(eVar)) {
            this.f92566c.remove(eVar);
        }
    }

    public void S(f fVar) {
        if (this.f92564a.contains(fVar)) {
            this.f92564a.remove(fVar);
        }
    }

    public void T(Context context) {
        r.a("WifiNetworkManager", "resetWifiInterface()");
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
        } else {
            wifiManager.setWifiEnabled(false);
            wifiManager.setWifiEnabled(true);
        }
    }

    public boolean U(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager != null) {
            return wifiManager.startScan();
        }
        r.a("WifiNetworkManager", "WifiManager is null");
        return false;
    }

    public boolean V(Context context, WifiConfiguration wifiConfiguration) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
            return false;
        }
        if (wifiConfiguration == null) {
            r.a("WifiNetworkManager", "wifi config is null");
            return false;
        }
        r.a("WifiNetworkManager", "selectNetwork: " + wifiConfiguration.SSID + ", " + wifiConfiguration.BSSID);
        wifiManager.disconnect();
        boolean zEnableNetwork = wifiManager.enableNetwork(wifiConfiguration.networkId, true);
        r.a("WifiNetworkManager", "enable network result: " + zEnableNetwork + SSLClient.WHITE_SPACE + Integer.toString(wifiConfiguration.networkId));
        Z(context, wifiConfiguration);
        return zEnableNetwork;
    }

    public boolean W(Context context, boolean z11) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager != null) {
            return wifiManager.setWifiEnabled(z11);
        }
        r.a("WifiNetworkManager", "WifiManager is null");
        return false;
    }

    @TargetApi(22)
    public void X(Context context, boolean z11) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            r.a("WifiNetworkManager", "ConnectivityManager is null, unable to start network request");
            return;
        }
        try {
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(13);
            builder.addTransportType(1);
            this.f92567d = builder.build();
            a aVar = new a(context, z11);
            this.f92568e = aVar;
            connectivityManager.requestNetwork(this.f92567d, aVar);
            connectivityManager.registerNetworkCallback(this.f92567d, this.f92568e);
            this.f92569f++;
        } catch (Exception e11) {
            r.b("WifiNetworkManager", Log.getStackTraceString(e11));
        }
    }

    public String Y(String str) {
        return (TextUtils.isEmpty(str) || str.charAt(0) != '\"') ? str : str.substring(1, str.length() - 1);
    }

    public void Z(Context context, WifiConfiguration wifiConfiguration) {
        r.a("WifiNetworkManager", "updateToHighestPriority()");
        r.a("WifiNetworkManager", "SSID: " + wifiConfiguration.SSID + "  BSSID: " + wifiConfiguration.BSSID + "  Network ID: " + wifiConfiguration.networkId);
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
            return;
        }
        List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
        if (configuredNetworks == null) {
            configuredNetworks = Collections.emptyList();
        }
        for (WifiConfiguration wifiConfiguration2 : configuredNetworks) {
            if (wifiConfiguration2.priority >= 99999) {
                wifiConfiguration2.priority = 99998;
                wifiManager.updateNetwork(wifiConfiguration2);
            }
        }
        wifiConfiguration.priority = 99999;
        r.a("WifiNetworkManager", "updateStatus: " + wifiManager.updateNetwork(wifiConfiguration));
    }

    public Boolean d(Context context, APInfo aPInfo) {
        r.a("WifiNetworkManager", "add wifi configuration - bssid: " + aPInfo.getBSSID() + ", ssid: " + aPInfo.getSSID());
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
            return Boolean.FALSE;
        }
        P(context, aPInfo.getSSID(), aPInfo.getBSSID());
        WifiConfiguration wifiConfigurationO = o(context, aPInfo);
        wifiConfigurationO.networkId = wifiManager.addNetwork(wifiConfigurationO);
        r.a("WifiNetworkManager", "Add network returned: " + wifiConfigurationO.networkId);
        return wifiConfigurationO.networkId == -1 ? Boolean.FALSE : Boolean.TRUE;
    }

    public void e(d dVar) {
        if (this.f92565b.contains(dVar)) {
            return;
        }
        this.f92565b.add(dVar);
    }

    public void f(e eVar) {
        if (this.f92566c.contains(eVar)) {
            return;
        }
        this.f92566c.add(eVar);
    }

    public void g(f fVar) {
        if (this.f92564a.contains(fVar)) {
            return;
        }
        this.f92564a.add(fVar);
    }

    public String j(Context context, APInfo aPInfo) {
        return Build.VERSION.SDK_INT >= 29 ? l(context, aPInfo) : k(context, aPInfo);
    }

    public int m(int i11) {
        if (i11 >= 2412 && i11 <= 2484) {
            return ((i11 - 2412) / 5) + 1;
        }
        if (i11 < 5170 || i11 > 5825) {
            return -1;
        }
        return ((i11 - 5170) / 5) + 34;
    }

    @SuppressLint({"NewApi"})
    public String n(NetworkInfo.DetailedState detailedState) {
        return detailedState.equals(NetworkInfo.DetailedState.AUTHENTICATING) ? "Authenticating" : detailedState.equals(NetworkInfo.DetailedState.CONNECTED) ? "Connected" : detailedState.equals(NetworkInfo.DetailedState.CONNECTING) ? "Connecting" : detailedState.equals(NetworkInfo.DetailedState.DISCONNECTED) ? "Disconnected" : detailedState.equals(NetworkInfo.DetailedState.DISCONNECTING) ? "Disconnecting" : detailedState.equals(NetworkInfo.DetailedState.FAILED) ? "Failed" : detailedState.equals(NetworkInfo.DetailedState.IDLE) ? "Idle" : detailedState.equals(NetworkInfo.DetailedState.OBTAINING_IPADDR) ? "Obtaining IP Address" : detailedState.equals(NetworkInfo.DetailedState.SCANNING) ? "Scanning" : detailedState.equals(NetworkInfo.DetailedState.SUSPENDED) ? "Suspended" : detailedState.equals(NetworkInfo.DetailedState.BLOCKED) ? "Blocked" : "Unknown";
    }

    public void p(Context context) {
        r.a("WifiNetworkManager", "enableAllWifiConfiguration()");
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
            return;
        }
        List<WifiConfiguration> configuredNetworks = wifiManager.getConfiguredNetworks();
        if (configuredNetworks == null) {
            return;
        }
        r.a("WifiNetworkManager", "Number of configured networks: " + configuredNetworks.size());
        for (WifiConfiguration wifiConfiguration : configuredNetworks) {
            if (wifiConfiguration.status == 1) {
                wifiConfiguration.status = 2;
                if (wifiManager.updateNetwork(wifiConfiguration) < 0) {
                    r.b("WifiNetworkManager", "update network result: -1");
                } else {
                    r.a("WifiNetworkManager", "Network updated. [BSSID: " + wifiConfiguration.BSSID + "] [Network ID: " + wifiConfiguration.networkId + "] [SSID: " + wifiConfiguration.SSID + "] [Status: " + wifiConfiguration.status + "]");
                }
            }
        }
        if (wifiManager.saveConfiguration()) {
            return;
        }
        r.b("WifiNetworkManager", "save configuration result: false");
    }

    public void q(boolean z11) {
        a aVar = this.f92568e;
        if (aVar != null) {
            aVar.b(z11);
        }
    }

    public APInfo s(ScanResult scanResult) {
        APInfo aPInfo = new APInfo();
        aPInfo.setBSSID(scanResult.BSSID);
        aPInfo.setSSID(scanResult.SSID);
        aPInfo.setChannel(m(scanResult.frequency));
        aPInfo.setRSSI(scanResult.level);
        aPInfo.setCapabilities(scanResult.capabilities);
        return aPInfo;
    }

    public APInfo t(WifiInfo wifiInfo) {
        APInfo aPInfo = new APInfo();
        aPInfo.setBSSID(Y(wifiInfo.getBSSID()));
        aPInfo.setSSID(Y(wifiInfo.getSSID()));
        aPInfo.setChannel(m(wifiInfo.getFrequency()));
        aPInfo.setRSSI(wifiInfo.getRssi());
        return aPInfo;
    }

    public Network u() {
        a aVar = this.f92568e;
        if (aVar != null) {
            return aVar.a();
        }
        r.a("WifiNetworkManager", "unable to get available network");
        return null;
    }

    public String v(Context context) {
        String bssid;
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
            return "";
        }
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        return (connectionInfo == null || (bssid = connectionInfo.getBSSID()) == null) ? "" : Y(bssid).toLowerCase();
    }

    public String w(@NonNull Context context) {
        if (context == null) {
            r.a("WifiNetworkManager", "context is null");
            return "";
        }
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
            return "";
        }
        WifiInfo connectionInfo = wifiManager.getConnectionInfo();
        if (connectionInfo == null) {
            return "";
        }
        String ssid = connectionInfo.getSSID();
        return TextUtils.isEmpty(ssid) ? "" : Y(ssid);
    }

    public int y(int i11, int i12) {
        return i(i11, i12);
    }

    @Nullable
    public ScanResult z(Context context, String str) {
        WifiManager wifiManager = (WifiManager) context.getSystemService(ResetParams.WIFI);
        if (wifiManager == null) {
            r.a("WifiNetworkManager", "WifiManager is null");
            return null;
        }
        List<ScanResult> scanResults = wifiManager.getScanResults();
        if (scanResults == null) {
            scanResults = Collections.emptyList();
        }
        for (ScanResult scanResult : scanResults) {
            if (scanResult.BSSID.equals(str)) {
                r.b("WifiNetworkManager", "scanresult SSID: " + scanResult.SSID + SSLClient.WHITE_SPACE + scanResult.BSSID + SSLClient.WHITE_SPACE + scanResult.capabilities);
                return scanResult;
            }
        }
        return null;
    }
}
