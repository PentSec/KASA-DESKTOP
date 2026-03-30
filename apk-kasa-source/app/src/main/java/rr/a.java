package rr;

import ag0.c;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplinkra.db.android.model.Device;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import kotlin.text.t;

/* JADX INFO: compiled from: THSUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0007J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\u0005\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007J\u0019\u0010\u0003\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, d2 = {"Lrr/a;", "", "", "c", "a", "f", "b", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "e", "d", "", Device.DEVICE_MODEL, "temp", "(Ljava/lang/Float;)Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f88435a = new a();

    private a() {
    }

    public static final float a(float c11) {
        return c.b(((c11 * 1.8f) + 32) * 10) / 10.0f;
    }

    public static final float b(float f11) {
        return c.b(((f11 - 32) / 1.8f) * 10) / 10.0f;
    }

    public static final String c(Float temp) {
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

    public static final boolean d(BaseALIoTDevice baseALIoTDevice) {
        String deviceModel;
        if (e(baseALIoTDevice)) {
            return baseALIoTDevice != null && (deviceModel = baseALIoTDevice.getDeviceModel()) != null && t.C(deviceModel, "T310", false, 2, null);
        }
        return false;
    }

    public static final boolean e(BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALIoTDevice)) {
            return false;
        }
        ALIoTDevice aLIoTDevice = (ALIoTDevice) baseALIoTDevice;
        return aLIoTDevice.isSupportTempAndHumidity() || f(aLIoTDevice.getDeviceModel());
    }

    public static final boolean f(String deviceModel) {
        return yc0.c.A(deviceModel);
    }
}
