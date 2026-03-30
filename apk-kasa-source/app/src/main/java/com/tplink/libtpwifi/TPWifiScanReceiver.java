package com.tplink.libtpwifi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import java.util.ArrayList;
import java.util.List;
import wc0.i;

/* JADX INFO: loaded from: classes6.dex */
public class TPWifiScanReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71409a = TPWifiScanReceiver.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ScanResult> f71410b = new ArrayList();

    public static IntentFilter b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        return intentFilter;
    }

    public List<ScanResult> a() {
        return this.f71410b;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null || !action.equals("android.net.wifi.SCAN_RESULTS")) {
            return;
        }
        WifiManager wifiManagerM = i.k().m();
        this.f71410b.clear();
        try {
            List<ScanResult> scanResults = wifiManagerM.getScanResults();
            if (scanResults == null || scanResults.size() <= 0) {
                return;
            }
            this.f71410b.addAll(scanResults);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
