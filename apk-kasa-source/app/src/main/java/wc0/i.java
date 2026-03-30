package wc0;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.MacAddress;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkSpecifier;
import android.os.Build;
import android.text.TextUtils;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplink.libtpwifi.TPWifiCipherType;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: TPWifiManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static WifiManager f92059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile i f92060d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f92061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f92062b;

    /* JADX INFO: compiled from: TPWifiManager.java */
    class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f92063a;

        a(String str) {
            this.f92063a = str;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            i.this.t();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            super.onUnavailable();
            i.this.t();
            i.this.c("com.tplink.tpm5.wifi.le.ACTION_WIFI_CONNECT_FAIL", this.f92063a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, String str2) {
        Intent intent = new Intent(str);
        intent.putExtra("tp_wifi_extra_ssid", str2);
        this.f92061a.sendBroadcast(intent);
    }

    private void f(String str, String str2, String str3, TPWifiCipherType tPWifiCipherType) {
        WifiConfiguration wifiConfigurationP;
        WifiConfiguration wifiConfigurationI = i(str, str2, str3, tPWifiCipherType);
        int iAddNetwork = f92059c.addNetwork(wifiConfigurationI);
        if (iAddNetwork == -1 && (wifiConfigurationP = p(str)) != null) {
            iAddNetwork = wifiConfigurationP.networkId;
        }
        if (iAddNetwork == -1) {
            c("com.tplink.tpm5.wifi.le.ACTION_WIFI_CONNECT_FAIL", str);
            return;
        }
        f92059c.disconnect();
        boolean zEnableNetwork = f92059c.enableNetwork(iAddNetwork, true);
        u(wifiConfigurationI);
        if (zEnableNetwork) {
            return;
        }
        c("com.tplink.tpm5.wifi.le.ACTION_WIFI_CONNECT_FAIL", str);
    }

    @TargetApi(29)
    private void g(String str, String str2, String str3, TPWifiCipherType tPWifiCipherType) {
        t();
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f92061a.getSystemService("connectivity");
        this.f92062b = new a(str);
        connectivityManager.requestNetwork(h(str, str2, str3, tPWifiCipherType), this.f92062b);
    }

    @TargetApi(29)
    private NetworkRequest h(String str, String str2, String str3, TPWifiCipherType tPWifiCipherType) {
        WifiNetworkSpecifier.Builder ssid = new WifiNetworkSpecifier.Builder().setSsid(str);
        if (!TextUtils.isEmpty(str3)) {
            ssid.setBssid(MacAddress.fromString(str3));
        }
        if (!TextUtils.isEmpty(str2)) {
            if (tPWifiCipherType == TPWifiCipherType.WIFI_CIPHER_WPA3) {
                ssid.setWpa3Passphrase(str2);
            } else {
                ssid.setWpa2Passphrase(str2);
            }
        }
        return new NetworkRequest.Builder().addTransportType(1).removeCapability(12).setNetworkSpecifier(ssid.build()).build();
    }

    private WifiConfiguration i(String str, String str2, String str3, TPWifiCipherType tPWifiCipherType) {
        WifiConfiguration wifiConfiguration = new WifiConfiguration();
        wifiConfiguration.allowedAuthAlgorithms.clear();
        wifiConfiguration.allowedGroupCiphers.clear();
        wifiConfiguration.allowedKeyManagement.clear();
        wifiConfiguration.allowedPairwiseCiphers.clear();
        wifiConfiguration.allowedProtocols.clear();
        wifiConfiguration.SSID = SSLClient.DOUBLE_QUOTATION + str + SSLClient.DOUBLE_QUOTATION;
        if (str3 != null) {
            wifiConfiguration.BSSID = str3;
        }
        WifiConfiguration wifiConfigurationP = p(str);
        if (wifiConfigurationP != null) {
            f92059c.removeNetwork(wifiConfigurationP.networkId);
        }
        if (tPWifiCipherType == TPWifiCipherType.WIFICIPHER_NOPASS) {
            wifiConfiguration.hiddenSSID = true;
            wifiConfiguration.allowedKeyManagement.set(0);
        } else if (tPWifiCipherType == TPWifiCipherType.WIFICIPHER_WEP) {
            wifiConfiguration.hiddenSSID = true;
            wifiConfiguration.wepKeys[0] = SSLClient.DOUBLE_QUOTATION + str2 + SSLClient.DOUBLE_QUOTATION;
            wifiConfiguration.allowedAuthAlgorithms.set(1);
            wifiConfiguration.allowedGroupCiphers.set(3);
            wifiConfiguration.allowedGroupCiphers.set(2);
            wifiConfiguration.allowedGroupCiphers.set(0);
            wifiConfiguration.allowedGroupCiphers.set(1);
            wifiConfiguration.allowedKeyManagement.set(0);
            wifiConfiguration.wepTxKeyIndex = 0;
        } else if (tPWifiCipherType == TPWifiCipherType.WIFICIPHER_WPA) {
            wifiConfiguration.preSharedKey = SSLClient.DOUBLE_QUOTATION + str2 + SSLClient.DOUBLE_QUOTATION;
            wifiConfiguration.hiddenSSID = true;
            wifiConfiguration.allowedAuthAlgorithms.set(0);
            wifiConfiguration.allowedGroupCiphers.set(2);
            wifiConfiguration.allowedKeyManagement.set(1);
            wifiConfiguration.allowedPairwiseCiphers.set(1);
            wifiConfiguration.allowedGroupCiphers.set(3);
            wifiConfiguration.allowedPairwiseCiphers.set(2);
            wifiConfiguration.status = 2;
        } else if (tPWifiCipherType == TPWifiCipherType.WIFI_CIPHER_WPA2) {
            wifiConfiguration.preSharedKey = SSLClient.DOUBLE_QUOTATION + str2 + SSLClient.DOUBLE_QUOTATION;
            wifiConfiguration.hiddenSSID = true;
            wifiConfiguration.allowedAuthAlgorithms.set(0);
            wifiConfiguration.allowedGroupCiphers.set(2);
            wifiConfiguration.allowedKeyManagement.set(1);
            wifiConfiguration.allowedPairwiseCiphers.set(1);
            wifiConfiguration.allowedGroupCiphers.set(3);
            wifiConfiguration.allowedPairwiseCiphers.set(2);
            wifiConfiguration.status = 2;
        }
        return wifiConfiguration;
    }

    public static i k() {
        i iVar = f92060d;
        if (iVar == null) {
            synchronized (i.class) {
                iVar = f92060d;
                if (iVar == null) {
                    iVar = new i();
                    f92060d = iVar;
                }
            }
        }
        return iVar;
    }

    private WifiConfiguration p(String str) {
        String str2;
        List<WifiConfiguration> configuredNetworks = this.f92061a.checkSelfPermission("android.permission.ACCESS_WIFI_STATE") == 0 ? f92059c.getConfiguredNetworks() : null;
        if (configuredNetworks != null && configuredNetworks.size() > 0) {
            for (int i11 = 0; i11 < configuredNetworks.size(); i11++) {
                WifiConfiguration wifiConfiguration = configuredNetworks.get(i11);
                if (wifiConfiguration != null && (str2 = wifiConfiguration.SSID) != null) {
                    if (str2.equals(SSLClient.DOUBLE_QUOTATION + str + SSLClient.DOUBLE_QUOTATION)) {
                        return wifiConfiguration;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(29)
    public void t() {
        if (this.f92062b != null) {
            ((ConnectivityManager) this.f92061a.getSystemService("connectivity")).unregisterNetworkCallback(this.f92062b);
            this.f92062b = null;
        }
    }

    public void d(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            e(str, null, str3, TPWifiCipherType.WIFICIPHER_NOPASS);
        } else {
            e(str, str2, str3, TPWifiCipherType.WIFI_CIPHER_WPA2);
        }
    }

    public void e(String str, String str2, String str3, TPWifiCipherType tPWifiCipherType) {
        if (Build.VERSION.SDK_INT >= 29) {
            g(str, str2, str3, tPWifiCipherType);
        } else {
            f(str, str2, str3, tPWifiCipherType);
        }
    }

    public String j() {
        WifiInfo connectionInfo = f92059c.getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getBSSID() : "";
    }

    public String l() {
        WifiInfo connectionInfo = f92059c.getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getSSID() : "";
    }

    public WifiManager m() {
        return f92059c;
    }

    public void n(Activity activity) {
        if (activity != null) {
            activity.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        }
    }

    public void o(Application application) {
        this.f92061a = application;
        f92059c = (WifiManager) application.getSystemService(ResetParams.WIFI);
    }

    public boolean q(String str) {
        WifiInfo connectionInfo = f92059c.getConnectionInfo();
        if (connectionInfo != null && str != null) {
            if ((SSLClient.DOUBLE_QUOTATION + str + SSLClient.DOUBLE_QUOTATION).equals(connectionInfo.getSSID()) && !TextUtils.isEmpty(connectionInfo.getBSSID()) && !connectionInfo.getBSSID().equals("00:00:00:00:00:00")) {
                return true;
            }
        }
        return false;
    }

    public boolean r() {
        return f92059c.isWifiEnabled();
    }

    public void s() {
        f92059c.startScan();
    }

    public void u(WifiConfiguration wifiConfiguration) {
        if (wifiConfiguration == null) {
            return;
        }
        List<WifiConfiguration> configuredNetworks = this.f92061a.checkSelfPermission("android.permission.ACCESS_WIFI_STATE") == 0 ? f92059c.getConfiguredNetworks() : null;
        if (configuredNetworks == null) {
            configuredNetworks = Collections.emptyList();
        }
        for (WifiConfiguration wifiConfiguration2 : configuredNetworks) {
            if (wifiConfiguration2.priority >= 99999) {
                wifiConfiguration2.priority = 99998;
                f92059c.updateNetwork(wifiConfiguration2);
            }
        }
        wifiConfiguration.priority = 99999;
        f92059c.updateNetwork(wifiConfiguration);
    }
}
