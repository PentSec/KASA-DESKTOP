package j80;

import android.text.TextUtils;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: KasaDataUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static Map<String, BaseALIoTDevice> a(Map<String, BaseALIoTDevice> map) {
        ThingDevice thingDevice;
        ThingInfo thingInfo;
        HashMap map2 = new HashMap();
        for (BaseALIoTDevice baseALIoTDevice : map.values()) {
            if (baseALIoTDevice.isKasa() && (thingDevice = baseALIoTDevice.getThingDevice()) != null && (thingInfo = thingDevice.getThingInfo()) != null) {
                String originalThingName = thingInfo.getOriginalThingName();
                if (!TextUtils.isEmpty(originalThingName)) {
                    String strH = ac0.a.h(originalThingName);
                    if (!TextUtils.isEmpty(strH) && !map.containsKey(strH) && !map2.containsKey(strH)) {
                        ThingInfo thingInfo2 = new ThingInfo();
                        thingInfo2.setThingName(originalThingName);
                        thingInfo2.setAppServerUrl(thingInfo.getAppServerUrl());
                        thingInfo2.setPcAppServerUrl(thingInfo.getPcAppServerUrl());
                        thingInfo2.setRole(thingInfo.getRole());
                        thingInfo2.setCategory(thingInfo.getCategory());
                        thingInfo2.setModel(thingInfo.getModel());
                        thingInfo2.setDeviceType(thingInfo.getDeviceType());
                        thingInfo2.setHwId(thingInfo.getHwId());
                        thingInfo2.setHwVer(thingInfo.getHwVer());
                        thingInfo2.setFwId(thingInfo.getFwId());
                        thingInfo2.setFwVer(thingInfo.getFwVer());
                        thingInfo2.setMac(thingInfo.getMac());
                        thingInfo2.setStatus(thingInfo.getStatus());
                        map2.put(strH, new ALKasaDevice(new ThingDevice(thingInfo2)));
                    }
                }
            }
        }
        for (BaseALIoTDevice baseALIoTDevice2 : map2.values()) {
            map.put(baseALIoTDevice2.getDeviceIdMD5(), baseALIoTDevice2);
        }
        return map;
    }

    public static Map<String, ThingDevice> b(Map<String, ThingDevice> map) {
        ThingInfo thingInfo;
        HashMap map2 = new HashMap();
        for (ThingDevice thingDevice : map.values()) {
            if (thingDevice.isKasa() && (thingInfo = thingDevice.getThingInfo()) != null) {
                String originalThingName = thingInfo.getOriginalThingName();
                if (!TextUtils.isEmpty(originalThingName)) {
                    String strH = ac0.a.h(originalThingName);
                    if (!TextUtils.isEmpty(strH) && !map.containsKey(strH) && !map2.containsKey(strH)) {
                        ThingInfo thingInfo2 = new ThingInfo();
                        thingInfo2.setThingName(originalThingName);
                        thingInfo2.setAppServerUrl(thingInfo.getAppServerUrl());
                        thingInfo2.setPcAppServerUrl(thingInfo.getPcAppServerUrl());
                        thingInfo2.setRole(thingInfo.getRole());
                        thingInfo2.setCategory(thingInfo.getCategory());
                        thingInfo2.setModel(thingInfo.getModel());
                        thingInfo2.setDeviceType(thingInfo.getDeviceType());
                        thingInfo2.setHwId(thingInfo.getHwId());
                        thingInfo2.setHwVer(thingInfo.getHwVer());
                        thingInfo2.setFwId(thingInfo.getFwId());
                        thingInfo2.setFwVer(thingInfo.getFwVer());
                        thingInfo2.setMac(thingInfo.getMac());
                        thingInfo2.setStatus(thingInfo.getStatus());
                        map2.put(strH, new ThingDevice(thingInfo2));
                    }
                }
            }
        }
        for (ThingDevice thingDevice2 : map2.values()) {
            map.put(ac0.a.h(thingDevice2.getThingName()), thingDevice2);
        }
        return map;
    }
}
