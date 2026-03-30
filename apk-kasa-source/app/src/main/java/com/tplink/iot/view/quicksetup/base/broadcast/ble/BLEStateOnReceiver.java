package com.tplink.iot.view.quicksetup.base.broadcast.ble;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import cx.a;

/* JADX INFO: loaded from: classes5.dex */
public class BLEStateOnReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f55535a;

    public static IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        return intentFilter;
    }

    public void b(a aVar) {
        this.f55535a = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
            switch (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE)) {
                case 10:
                    a aVar = this.f55535a;
                    if (aVar != null) {
                        aVar.c();
                    }
                    break;
                case 11:
                    a aVar2 = this.f55535a;
                    if (aVar2 != null) {
                        aVar2.a();
                    }
                    break;
                case 12:
                    a aVar3 = this.f55535a;
                    if (aVar3 != null) {
                        aVar3.b();
                    }
                    break;
            }
        }
    }
}
