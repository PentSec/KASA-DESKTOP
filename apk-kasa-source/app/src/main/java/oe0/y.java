package oe0;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;

/* JADX INFO: compiled from: BLEUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class y {
    private static BluetoothAdapter a(Context context) {
        BluetoothManager bluetoothManager;
        if (context == null || (bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth")) == null) {
            return null;
        }
        return bluetoothManager.getAdapter();
    }

    public static boolean b(Context context) {
        BluetoothAdapter bluetoothAdapterA = a(context);
        return bluetoothAdapterA != null && bluetoothAdapterA.isEnabled();
    }
}
