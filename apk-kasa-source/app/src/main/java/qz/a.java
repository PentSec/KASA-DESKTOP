package qz;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.i;

/* JADX INFO: compiled from: BaseALIoTDevice.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0016\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0016\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u001a\u000e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002\"\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\n\"\u0015\u0010\u0010\u001a\u00020\u0004*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u0015\u0010\u0012\u001a\u00020\u0004*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f\"\u0015\u0010\u0014\u001a\u00020\u0004*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/libutility/enumerate/EnumDeviceType;", "enumDeviceType", "", Device.DEVICE_MODEL, "", "e", "b", "a", "g", "", "Ljava/util/List;", "pureKasaSwitchModels", "pureKasaPlugModels", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "d", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)Z", "isKasaPlugSwitch", "f", "isKasaSwitchActual", "c", "isKasaPlugActual", "libbasenetwork_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<String> f87385a = r.l(DeviceRegistry.SmartPlug.HS200, DeviceRegistry.SmartPlug.HS210, DeviceRegistry.SmartPlug.HS220, DeviceRegistry.SmartPlug.KS230, DeviceRegistry.SmartPlug.KS200M, DeviceRegistry.SmartPlug.KS220M, DeviceRegistry.SmartPlug.ES20M, DeviceRegistry.SmartPlug.KS200, DeviceRegistry.SmartPlug.KS220);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f87386b = r.l(DeviceRegistry.SmartPlug.HS100, DeviceRegistry.SmartPlug.HS105, DeviceRegistry.SmartPlug.KP100, DeviceRegistry.SmartPlug.KP105, DeviceRegistry.SmartPlug.KP115, DeviceRegistry.SmartPlug.EP10, DeviceRegistry.SmartPlug.KP125, DeviceRegistry.SmartPlug.EP25, DeviceRegistry.SmartPlug.HS103, DeviceRegistry.SmartPlug.HS107, DeviceRegistry.SmartPlug.KP200, DeviceRegistry.SmartPlug.KP400, DeviceRegistry.SmartPlug.EP40, DeviceRegistry.SmartPlug.EP40A, DeviceRegistry.SmartPlug.KP405, DeviceRegistry.SmartPlug.KP401, DeviceRegistry.SmartPlug.HS110, DeviceRegistry.SmartPlug.HS300, DeviceRegistry.SmartPlug.KP303, DeviceRegistry.SmartPlug.KP300);

    public static final boolean a(String str) {
        if (str == null) {
            return false;
        }
        String strG = g(str);
        return j.c("KC300", strG) || j.c(DeviceRegistry.IPCamera.KC310, strG);
    }

    public static final boolean b(EnumDeviceType enumDeviceType, String deviceModel) {
        j.h(enumDeviceType, "enumDeviceType");
        j.h(deviceModel, "deviceModel");
        return enumDeviceType == EnumDeviceType.KASA_PLUG && f87386b.contains(g(deviceModel));
    }

    public static final boolean c(BaseALIoTDevice baseALIoTDevice) {
        j.h(baseALIoTDevice, "<this>");
        String deviceModel = baseALIoTDevice.getDeviceModel();
        j.g(deviceModel, "deviceModel");
        return baseALIoTDevice.getEnumDeviceType() == EnumDeviceType.KASA_PLUG && f87386b.contains(g(deviceModel));
    }

    public static final boolean d(BaseALIoTDevice baseALIoTDevice) {
        j.h(baseALIoTDevice, "<this>");
        return baseALIoTDevice.getEnumDeviceType() == EnumDeviceType.KASA_PLUG;
    }

    public static final boolean e(EnumDeviceType enumDeviceType, String deviceModel) {
        j.h(enumDeviceType, "enumDeviceType");
        j.h(deviceModel, "deviceModel");
        return enumDeviceType == EnumDeviceType.KASA_PLUG && f87385a.contains(g(deviceModel));
    }

    public static final boolean f(BaseALIoTDevice baseALIoTDevice) {
        j.h(baseALIoTDevice, "<this>");
        String deviceModel = baseALIoTDevice.getDeviceModel();
        j.g(deviceModel, "deviceModel");
        return baseALIoTDevice.getEnumDeviceType() == EnumDeviceType.KASA_PLUG && f87385a.contains(g(deviceModel));
    }

    public static final String g(String deviceModel) {
        List<String> listA;
        String str;
        j.h(deviceModel, "deviceModel");
        i iVarFind$default = Regex.find$default(new Regex("([a-zA-z0-9]+)\\(.*?\\)"), deviceModel, 0, 2, null);
        return (iVarFind$default == null || (listA = iVarFind$default.a()) == null || (str = (String) CollectionsKt___CollectionsKt.O(listA, 1)) == null) ? deviceModel : str;
    }
}
