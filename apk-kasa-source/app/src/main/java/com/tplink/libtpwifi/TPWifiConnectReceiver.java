package com.tplink.libtpwifi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import wc0.a;
import wc0.i;

/* JADX INFO: loaded from: classes6.dex */
public class TPWifiConnectReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f71408a;

    public static IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.supplicant.STATE_CHANGE");
        intentFilter.addAction("com.tplink.tpm5.wifi.le.ACTION_WIFI_CONNECT_FAIL");
        return intentFilter;
    }

    public void b(a aVar) {
        this.f71408a = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra;
        a aVar;
        String action = intent.getAction();
        if (!"android.net.wifi.STATE_CHANGE".equals(action)) {
            if ("com.tplink.tpm5.wifi.le.ACTION_WIFI_CONNECT_FAIL".equals(action)) {
                String stringExtra2 = intent.getStringExtra("tp_wifi_extra_ssid");
                a aVar2 = this.f71408a;
                if (aVar2 != null) {
                    aVar2.b(stringExtra2);
                    return;
                }
                return;
            }
            return;
        }
        NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
        if (networkInfo == null || !networkInfo.getState().equals(NetworkInfo.State.CONNECTED)) {
            if (networkInfo == null || !networkInfo.getState().equals(NetworkInfo.State.DISCONNECTED) || (stringExtra = intent.getStringExtra("bssid")) == null || (aVar = this.f71408a) == null) {
                return;
            }
            aVar.c(stringExtra);
            return;
        }
        WifiInfo connectionInfo = i.k().m().getConnectionInfo();
        if (connectionInfo != null) {
            String ssid = connectionInfo.getSSID();
            String bssid = connectionInfo.getBSSID();
            a aVar3 = this.f71408a;
            if (aVar3 != null) {
                aVar3.a(ssid, bssid);
            }
        }
    }
}
