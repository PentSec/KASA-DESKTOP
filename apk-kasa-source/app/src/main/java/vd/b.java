package vd;

import com.google.android.material.timepicker.TimeModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplinkra.db.android.model.Device;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import yc0.c;

/* JADX INFO: compiled from: THSUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lvd/b;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "b", "", Device.DEVICE_MODEL, "c", "", "temp", "a", "(Ljava/lang/Float;)Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f91377a = new b();

    private b() {
    }

    public static final String a(Float temp) {
        if (temp == null) {
            return "";
        }
        temp.floatValue();
        if (((int) (temp.floatValue() * 10)) % 10 == 0) {
            p pVar = p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf((int) temp.floatValue())}, 1));
            j.g(str, "format(format, *args)");
            return str;
        }
        p pVar2 = p.f81172a;
        String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{temp}, 1));
        j.g(str2, "format(format, *args)");
        return str2;
    }

    public static final boolean b(BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALIoTDevice)) {
            return false;
        }
        ALIoTDevice aLIoTDevice = (ALIoTDevice) baseALIoTDevice;
        return aLIoTDevice.isSupportTempAndHumidity() || c(aLIoTDevice.getDeviceModel());
    }

    public static final boolean c(String deviceModel) {
        return c.A(deviceModel);
    }
}
