package ni;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import u7.p;

/* JADX INFO: compiled from: KasaBleUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {
    private static BluetoothAdapter a(Context context) {
        BluetoothManager bluetoothManager;
        if (context == null || (bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth")) == null) {
            return null;
        }
        return bluetoothManager.getAdapter();
    }

    private static boolean b(Activity activity) {
        BluetoothAdapter bluetoothAdapterA = a(activity);
        return bluetoothAdapterA != null && bluetoothAdapterA.isEnabled();
    }

    public static boolean c(Activity activity) {
        if (z70.b.d()) {
            return ContextCompat.checkSelfPermission(activity, "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(activity, "android.permission.BLUETOOTH_CONNECT") == 0;
        }
        return true;
    }

    public static boolean d(Activity activity) {
        if (c(activity)) {
            return b(activity);
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public static void e(Activity activity) {
        if (!z70.b.d() || ContextCompat.checkSelfPermission(activity, "android.permission.BLUETOOTH_CONNECT") == 0) {
            activity.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 102);
        }
    }

    public static void f(FragmentActivity fragmentActivity, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder cancelable = AlertStyleDialogFragment.Lc(fragmentActivity).setCancelable(false);
        int i11 = p.enable_bluetooth;
        AlertDialog.Builder title = cancelable.setTitle(i11);
        int i12 = p.enable_bluetooth_message;
        AlertStyleDialogFragment.gd(fragmentActivity.getString(i11), fragmentActivity.getString(i12), title.setMessage(i12).setPositiveButton(p.text_enable, onClickListener).setNegativeButton(p.button_cancel, (DialogInterface.OnClickListener) null)).sd(fragmentActivity, "EXTRA_ENABLE_BLE_DIALOG");
    }
}
