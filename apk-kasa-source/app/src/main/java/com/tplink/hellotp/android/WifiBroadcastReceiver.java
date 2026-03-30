package com.tplink.hellotp.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.text.TextUtils;
import cn.q;
import com.tplink.common.g;
import com.tplink.hellotp.shared.ValueEnum;
import com.tplink.hellotp.util.r;
import k10.a;
import ve0.c;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class WifiBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f10609a = "WifiBroadcastReceiver";

    public static void a(Context context, WifiBroadcastReceiver wifiBroadcastReceiver) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.supplicant.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        intentFilter.addAction("android.net.wifi.RSSI_CHANGED");
        try {
            a.a(context, wifiBroadcastReceiver, intentFilter);
            r.a(f10609a, "registerBroadcastReceiver");
        } catch (IllegalArgumentException e11) {
            r.g(f10609a, r.d(e11));
        }
    }

    public static void b(Context context, WifiBroadcastReceiver wifiBroadcastReceiver) {
        if (wifiBroadcastReceiver == null) {
            return;
        }
        try {
            r.a(f10609a, "unregisterBroadcastReceiver");
            context.unregisterReceiver(wifiBroadcastReceiver);
        } catch (IllegalArgumentException e11) {
            r.g(f10609a, r.d(e11));
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.net.wifi.STATE_CHANGE".equals(intent.getAction())) {
            zd0.a.r().w0(g.b(context));
            NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            if (networkInfo == null) {
                return;
            }
            r.a(f10609a, "State: " + networkInfo.getDetailedState());
            if (networkInfo.getType() == 1) {
                String strN = l.x().n(networkInfo.getDetailedState());
                if (TextUtils.isEmpty(strN)) {
                    return;
                }
                l.x().O(strN);
                return;
            }
            return;
        }
        if (!"android.net.wifi.supplicant.STATE_CHANGE".equals(intent.getAction())) {
            if ("android.net.wifi.SCAN_RESULTS".equals(intent.getAction())) {
                r.a(f10609a, "Scan results are available");
                l.x().M();
                return;
            }
            if (!"android.net.wifi.WIFI_STATE_CHANGED".equals(intent.getAction())) {
                if ("android.net.wifi.RSSI_CHANGED".equals(intent.getAction())) {
                    c.b().i(new q(ValueEnum.RSSI_PHONE, String.valueOf(intent.getIntExtra("newRssi", 0))));
                    return;
                }
                return;
            }
            String strC = l.x().C(intent.getIntExtra("previous_wifi_state", -1));
            String strC2 = l.x().C(intent.getIntExtra("wifi_state", -1));
            String str = f10609a;
            r.a(str, "Wifi previous state: " + strC);
            r.a(str, "Wifi current state: " + strC2);
            l.x().N(strC, strC2);
            return;
        }
        SupplicantState supplicantState = (SupplicantState) intent.getParcelableExtra("newState");
        int intExtra = intent.getIntExtra("supplicantError", 0);
        String str2 = f10609a;
        r.a(str2, "state: " + supplicantState.name());
        r.a(str2, "supplicantError: " + intExtra);
        String strN2 = l.x().n(WifiInfo.getDetailedStateOf(supplicantState));
        l.x().O(strN2);
        if (l.x().D(WifiInfo.getDetailedStateOf(supplicantState))) {
            l.x().L("Connection " + strN2);
        }
        if (intExtra == 0 || intExtra != 1) {
            return;
        }
        l.x().L("Authentication Error");
    }
}
