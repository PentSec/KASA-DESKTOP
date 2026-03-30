package com.tplink.iot.view.quicksetup.base.ble;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes5.dex */
class BlePrepareManager$1 implements BleLifecycleObserver {
    @Override // com.tplink.iot.view.quicksetup.base.ble.BleLifecycleObserver
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        c.b(null);
    }

    @Override // com.tplink.iot.view.quicksetup.base.ble.BleLifecycleObserver
    public void onResume(@NonNull LifecycleOwner lifecycleOwner) {
        c.a(null);
    }
}
