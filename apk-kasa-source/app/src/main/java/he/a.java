package he;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import td0.b;
import u7.p;
import u7.q;

/* JADX INFO: compiled from: DeviceOverheatHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Integer f77239a = -46;

    /* JADX INFO: renamed from: he.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceOverheatHelper.java */
    class DialogInterfaceOnClickListenerC0513a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DialogInterface.OnClickListener f77240a;

        DialogInterfaceOnClickListenerC0513a(DialogInterface.OnClickListener onClickListener) {
            this.f77240a = onClickListener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            DialogInterface.OnClickListener onClickListener = this.f77240a;
            if (onClickListener != null) {
                onClickListener.onClick(dialogInterface, i11);
            } else {
                dialogInterface.dismiss();
            }
        }
    }

    @Nullable
    public static DialogFragment a(DeviceContext deviceContext, Context context) {
        return b(deviceContext, context, null);
    }

    @Nullable
    public static DialogFragment b(DeviceContext deviceContext, Context context, DialogInterface.OnClickListener onClickListener) {
        if (deviceContext == null || context == null) {
            return null;
        }
        Resources resources = context.getResources();
        String string = resources.getString(p.device_overheat_dialog_title, deviceContext.getDeviceAlias());
        String string2 = resources.getString(p.device_overheat_dialog_text, deviceContext.getDeviceAlias());
        AlertDialog.Builder builder = new AlertDialog.Builder(context, q.AppAlertDialog);
        builder.setPositiveButton(p.button_ok_uppercase, new DialogInterfaceOnClickListenerC0513a(onClickListener));
        return AlertStyleDialogFragment.gd(string, string2, builder);
    }

    public static String c() {
        return "DeviceOverheatDialogFragment";
    }

    public static boolean d(DeviceContext deviceContext) {
        SmartPlugDeviceState smartPlugDeviceState;
        return (deviceContext == null || (smartPlugDeviceState = (SmartPlugDeviceState) b.e(deviceContext, SmartPlugDeviceState.class)) == null || Integer.valueOf(Utils.J(smartPlugDeviceState.getOverheatState(), -1)).intValue() != 1) ? false : true;
    }

    public static boolean e(IOTResponse iOTResponse) {
        return iOTResponse != null && Utils.J(iOTResponse.getErrorCode(), 0) == f77239a.intValue();
    }
}
