package fv;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.view.iotcommon.IoTFirmwareUpdateActivity;
import com.tplink.iot.view.ipcamera.setting.firmware.FirmwareUpdateNewIpcActivity;
import com.tplink.iot.widget.ListContentLongDialog;
import com.tplink.kasa_android.R;
import java.util.List;

/* JADX INFO: compiled from: FirmwareSlideUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class p {
    public static ListContentLongDialog b(@NonNull final Activity activity, @Nullable final List<String> list, @NonNull List<String> list2, @NonNull final yf0.l<String, Boolean> lVar) {
        return new ListContentLongDialog.Builder(activity).setTitle(activity.getString(R.string.sensor_go_to_update_hub)).b(activity.getString(R.string.sensor_update_low_hub_version)).e(activity.getString(R.string.common_cancel)).g(activity.getString(R.string.sensor_go_to_update_hub)).f(new ListContentLongDialog.e() { // from class: fv.o
            @Override // com.tplink.iot.widget.ListContentLongDialog.e
            public final void dismiss() {
                p.c(list, lVar, activity);
            }
        }).d(list2).create();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(List list, yf0.l lVar, Activity activity) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String str = (String) list.get(0);
        if (((Boolean) lVar.invoke(str)).booleanValue()) {
            FirmwareUpdateNewIpcActivity.ih(activity, str, false);
        } else if (com.tplink.libbaseui.base.core.m.i()) {
            KasaIoTFirmwareUpdateActivity.Kh(activity, str, false);
        } else {
            IoTFirmwareUpdateActivity.Kh(activity, str, false);
        }
    }
}
