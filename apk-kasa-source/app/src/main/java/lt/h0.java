package lt;

import android.content.Context;
import com.tplink.iot.model.firmware.IotSeriesBean;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IoTSeriesUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<i0> f82093a = new a();

    /* JADX INFO: compiled from: IoTSeriesUtil.java */
    class a implements Comparator<i0> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i0 i0Var, i0 i0Var2) {
            return com.tplink.iot.viewmodel.home.j.b(i0Var.e(), i0Var2.e());
        }
    }

    public static String a(Context context, IotSeriesBean iotSeriesBean, boolean z11) {
        i0 i0Var;
        int i11;
        int i12 = z11 ? R.string.smart_plug : R.string.smart_plugs;
        if (iotSeriesBean != null && !iotSeriesBean.getIoTDeviceStateList().isEmpty() && (i0Var = iotSeriesBean.getIoTDeviceStateList().get(0)) != null && i0Var.e() != null) {
            BaseALIoTDevice baseALIoTDeviceE = i0Var.e();
            if (baseALIoTDeviceE.isCamera()) {
                i11 = z11 ? R.string.smart_camera : R.string.firmware_smart_cameras;
            } else if (baseALIoTDeviceE.isBulb()) {
                i11 = (baseALIoTDeviceE.isTapoLightStrip() || baseALIoTDeviceE.isKasaLightStrip()) ? z11 ? R.string.smart_light_strip : R.string.smart_light_strips : z11 ? R.string.smart_bulb : R.string.firmware_smart_bulbs;
            } else if (baseALIoTDeviceE.isHub()) {
                i11 = z11 ? R.string.smart_hub : R.string.smart_hubs;
            } else if (baseALIoTDeviceE.isTapoSensor()) {
                i11 = com.tplink.iot.Utils.iot.a0.s(baseALIoTDeviceE) ? z11 ? R.string.smart_button : R.string.smart_buttons : z11 ? R.string.smart_sensor_tapo : R.string.smart_sensors_tapo;
            } else if (baseALIoTDeviceE.isTapoProtocolSwitch() || qz.a.f(baseALIoTDeviceE)) {
                i11 = z11 ? R.string.smart_switch : R.string.smart_switches;
            } else if (baseALIoTDeviceE.isTapoEnergy() || baseALIoTDeviceE.isTapoRemodelKasaEnergy()) {
                i11 = z11 ? R.string.smart_thermostat : R.string.smart_thermostats;
            } else if (baseALIoTDeviceE.isRobot()) {
                i11 = z11 ? R.string.robot_vacuum : R.string.iot_robot_vacuums;
            }
            i12 = i11;
        }
        return context.getString(i12);
    }

    public static String b(IotSeriesBean iotSeriesBean) {
        i0 i0Var;
        String deviceType = EnumDeviceType.TAPO_PLUG.getDeviceType();
        return (iotSeriesBean == null || iotSeriesBean.getIoTDeviceStateList().isEmpty() || (i0Var = iotSeriesBean.getIoTDeviceStateList().get(0)) == null || i0Var.e() == null) ? deviceType : i0Var.e().getDeviceType();
    }

    public static Map<DeviceContext, List<i0>> c(List<i0> list) {
        HashMap map = new HashMap();
        for (i0 i0Var : list) {
            if (i0Var.e() instanceof ALKasaDevice) {
                DeviceContextImpl deviceContext = ((ALKasaDevice) i0Var.e()).getDeviceContext();
                if (!DeviceFactory.isClassAChildDevice(deviceContext) || deviceContext.getParentDeviceContext() == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(i0Var);
                    map.put(deviceContext, arrayList);
                } else {
                    DeviceContext parentDeviceContext = deviceContext.getParentDeviceContext();
                    List list2 = (List) map.get(parentDeviceContext);
                    if (list2 == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(i0Var);
                        map.put(parentDeviceContext, arrayList2);
                    } else {
                        list2.add(i0Var);
                    }
                }
            }
        }
        return map;
    }

    public static Boolean d(IotSeriesBean iotSeriesBean) {
        i0 i0Var;
        return (iotSeriesBean == null || iotSeriesBean.getIoTDeviceStateList().isEmpty() || (i0Var = iotSeriesBean.getIoTDeviceStateList().get(0)) == null || i0Var.e() == null) ? Boolean.FALSE : Boolean.valueOf(i0Var.e().isTapoSensor());
    }

    public static void e(List<i0> list) {
        Collections.sort(list, f82093a);
    }
}
