package aa;

import android.content.Context;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.DeviceCategory;
import u7.p;

/* JADX INFO: compiled from: DummyDeviceContextResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: aa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DummyDeviceContextResolver.java */
    static /* synthetic */ class C0006a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f181a;

        static {
            int[] iArr = new int[DeviceCategory.values().length];
            f181a = iArr;
            try {
                iArr[DeviceCategory.DEVICE_LOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f181a[DeviceCategory.DEVICE_DOOR_LOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f181a[DeviceCategory.DEVICE_CAMERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f181a[DeviceCategory.DEVICE_MOTION_SENSOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f181a[DeviceCategory.DEVICE_CONTACT_SENSOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static DeviceContext a(DeviceCategory deviceCategory, Context context) {
        int i11 = C0006a.f181a[deviceCategory.ordinal()];
        if (i11 == 1 || i11 == 2) {
            DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
            deviceContextImpl.setDeviceId(null);
            deviceContextImpl.setDeviceAlias(context.getString(p.notification_any_lock));
            deviceContextImpl.setDeviceType(DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK);
            deviceContextImpl.setDeviceCategory(DeviceCategory.DEVICE_LOCK);
            Boolean bool = Boolean.TRUE;
            deviceContextImpl.setIsLocal(bool);
            deviceContextImpl.setIsRemote(bool);
            return deviceContextImpl;
        }
        if (i11 == 3) {
            DeviceContextImpl deviceContextImpl2 = new DeviceContextImpl();
            deviceContextImpl2.setDeviceId(null);
            deviceContextImpl2.setDeviceAlias(context.getString(p.notification_any_camera));
            deviceContextImpl2.setDeviceType(DeviceRegistry.IOT_CAMERA);
            deviceContextImpl2.setDeviceCategory(DeviceCategory.DEVICE_CAMERA);
            Boolean bool2 = Boolean.TRUE;
            deviceContextImpl2.setIsLocal(bool2);
            deviceContextImpl2.setIsRemote(bool2);
            return deviceContextImpl2;
        }
        if (i11 == 4) {
            DeviceContextImpl deviceContextImpl3 = new DeviceContextImpl();
            deviceContextImpl3.setDeviceId(null);
            deviceContextImpl3.setDeviceAlias(context.getString(p.notification_any_motion));
            deviceContextImpl3.setDeviceType(DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR);
            deviceContextImpl3.setDeviceCategory(DeviceCategory.DEVICE_MOTION_SENSOR);
            Boolean bool3 = Boolean.TRUE;
            deviceContextImpl3.setIsLocal(bool3);
            deviceContextImpl3.setIsRemote(bool3);
            return deviceContextImpl3;
        }
        if (i11 != 5) {
            return null;
        }
        DeviceContextImpl deviceContextImpl4 = new DeviceContextImpl();
        deviceContextImpl4.setDeviceId(null);
        deviceContextImpl4.setDeviceAlias(context.getString(p.notification_any_contact));
        deviceContextImpl4.setDeviceType(DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR);
        deviceContextImpl4.setDeviceCategory(DeviceCategory.DEVICE_CONTACT_SENSOR);
        Boolean bool4 = Boolean.TRUE;
        deviceContextImpl4.setIsLocal(bool4);
        deviceContextImpl4.setIsRemote(bool4);
        return deviceContextImpl4;
    }
}
