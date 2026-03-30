package lq;

import androidx.annotation.DrawableRes;
import com.tplink.iot.Utils.iot.s;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AutoDiscoveryUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007\u001a\u0010\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u001a\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000¨\u0006\b"}, d2 = {"Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "c", "", Device.DEVICE_MODEL, "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final String a(BaseALIoTDevice baseALIoTDevice) {
        j.h(baseALIoTDevice, "baseALIoTDevice");
        return b(baseALIoTDevice.getDeviceModel());
    }

    public static final String b(String str) {
        if (str == null || str.length() == 0) {
            String string = AppContext.f64084c.getString(R.string.device);
            j.g(string, "instance.getString(R.string.device)");
            return string;
        }
        return "Tapo " + str;
    }

    @DrawableRes
    public static final int c(BaseALIoTDevice baseALIoTDevice) {
        j.h(baseALIoTDevice, "baseALIoTDevice");
        return s.a(baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getSpecs());
    }
}
