package g80;

import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.group.common.GroupThingsInfo;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.iot.context.DeviceContextImpl;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;

/* JADX INFO: compiled from: SmartActionUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\u001a\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000\u001a\u0010\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0000\u001a\f\u0010\u000b\u001a\u00020\u0004*\u0004\u0018\u00010\n\u001a\f\u0010\r\u001a\u00020\u0004*\u0004\u0018\u00010\f\"#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"", "triggerId", "Lcom/tplink/libtapocameranetwork/model/ComponentType;", "b", "", "f", "deviceIdMD5", "a", "deviceId", "d", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "c", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", "e", "", "Ljava/util/Map;", "getTAPO_CARE_EXCLUSIVE_TRIGGER_COMPONENT_TYPE_MAP", "()Ljava/util/Map;", "TAPO_CARE_EXCLUSIVE_TRIGGER_COMPONENT_TYPE_MAP", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, ComponentType> f76481a;

    static {
        ComponentType componentType = ComponentType.PACKAGE_DETECTION;
        f76481a = i0.i(pf0.h.a(NotificationMsgBean.MsgType.CRYING, ComponentType.BABY_CRYING_DETECTION), pf0.h.a(NotificationMsgBean.MsgType.PERSON_DETECTED, ComponentType.PERSON_DETECTION), pf0.h.a("PetDetected", ComponentType.PET_DETECTION), pf0.h.a("VehicleDetected", ComponentType.VEHICLE_DETECTION), pf0.h.a("deliverPackageDetected", componentType), pf0.h.a("pickUpPackageDetected", componentType), pf0.h.a("tapoMeowDetected", ComponentType.MEOW_DETECTION), pf0.h.a("tapoBarkDetected", ComponentType.BARK_DETECTION), pf0.h.a("tapoGlassBreakingDetected", ComponentType.GLASS_DETECTION), pf0.h.a("tapoSmokeAlarmDetected", ComponentType.ALARM_DETECTION));
    }

    public static final boolean a(String triggerId, String deviceIdMD5) {
        kotlin.jvm.internal.j.h(triggerId, "triggerId");
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        ComponentType componentTypeB = b(triggerId);
        if (componentTypeB == null || c.a(componentTypeB, deviceIdMD5)) {
            return true;
        }
        if (c.d(deviceIdMD5)) {
            return c.e(deviceIdMD5);
        }
        return false;
    }

    public static final ComponentType b(String triggerId) {
        kotlin.jvm.internal.j.h(triggerId, "triggerId");
        return f76481a.get(triggerId);
    }

    public static final boolean c(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return false;
        }
        if (!(baseALIoTDevice instanceof ALKasaDevice)) {
            return baseALIoTDevice.isOnline();
        }
        ALKasaDevice aLKasaDevice = (ALKasaDevice) baseALIoTDevice;
        DeviceContextImpl deviceContext = aLKasaDevice.getDeviceContext();
        if (!(deviceContext != null ? kotlin.jvm.internal.j.c(deviceContext.isLocal(), Boolean.TRUE) : false)) {
            DeviceContextImpl deviceContext2 = aLKasaDevice.getDeviceContext();
            if (!(deviceContext2 != null ? kotlin.jvm.internal.j.c(deviceContext2.isRemote(), Boolean.TRUE) : false)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean d(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(w.a(str));
        return baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isThingOnline();
    }

    public static final boolean e(GroupInfo groupInfo) {
        List<GroupThingsInfo> things = groupInfo != null ? groupInfo.getThings() : null;
        return things == null || things.isEmpty();
    }

    public static final boolean f(String triggerId) {
        kotlin.jvm.internal.j.h(triggerId, "triggerId");
        return f76481a.containsKey(triggerId);
    }
}
