package j80;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import com.tplink.libutility.enumerate.EnumDeviceType;
import g80.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import lt.a0;

/* JADX INFO: compiled from: TapoPowerStripDataUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {
    public static void a(Map<String, BaseALIoTDevice> map) {
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Iterator<BaseALIoTDevice> it = map.values().iterator();
        while (true) {
            boolean z11 = false;
            if (!it.hasNext()) {
                break;
            }
            BaseALIoTDevice next = it.next();
            boolean z12 = next.isTapoPowerStrip() && !TextUtils.isEmpty(next.getOriginalDeviceId());
            if (next.isTapoSwitchStrip() && !TextUtils.isEmpty(next.getOriginalDeviceId())) {
                z11 = true;
            }
            if (z12) {
                List arrayList = (List) map2.get(next.getOriginalDeviceId());
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(next);
                map2.put(next.getOriginalDeviceId(), arrayList);
            } else if (z11) {
                List arrayList2 = (List) map3.get(next.getOriginalDeviceId());
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(next);
                map3.put(next.getOriginalDeviceId(), arrayList2);
            }
        }
        if (map2.isEmpty() && map3.isEmpty()) {
            return;
        }
        Iterator it2 = map2.entrySet().iterator();
        while (it2.hasNext()) {
            List list = (List) ((Map.Entry) it2.next()).getValue();
            if (list != null && !list.isEmpty() && list.get(0) != null && ((BaseALIoTDevice) list.get(0)).getThingDevice() != null) {
                ThingDevice thingDevice = ((BaseALIoTDevice) list.get(0)).getThingDevice();
                String originalThingName = thingDevice.getOriginalThingName();
                if (!TextUtils.isEmpty(originalThingName)) {
                    ThingInfo thingInfoE = e(thingDevice);
                    String strH = ac0.a.h(originalThingName);
                    BaseALIoTDevice baseALIoTDevice = map.get(strH);
                    if (baseALIoTDevice == null) {
                        map.put(strH, new ALIoTDevice(new ThingDevice(thingInfoE)));
                    } else if (baseALIoTDevice.getThingDevice() == null) {
                        baseALIoTDevice.setThingDevice(new ThingDevice(thingInfoE));
                    } else {
                        baseALIoTDevice.getThingDevice().setThingInfo(thingInfoE);
                    }
                    qb0.a.q("TapoPowerStripDataUtil", "generateParentPowerStripDevicesThingInfoWhenHomeFirstOnline:\noriginalThingName: " + originalThingName + "\nparentThingInfo: " + xc0.b.k(thingInfoE) + "\nchildDevices: " + l.l(list, new a0()));
                }
            }
        }
        Iterator it3 = map3.entrySet().iterator();
        while (it3.hasNext()) {
            List list2 = (List) ((Map.Entry) it3.next()).getValue();
            if (list2 != null && !list2.isEmpty() && list2.get(0) != null && ((BaseALIoTDevice) list2.get(0)).getThingDevice() != null) {
                ThingDevice thingDevice2 = ((BaseALIoTDevice) list2.get(0)).getThingDevice();
                String originalThingName2 = thingDevice2.getOriginalThingName();
                if (!TextUtils.isEmpty(originalThingName2)) {
                    ThingInfo thingInfoC = c(thingDevice2);
                    String strH2 = ac0.a.h(originalThingName2);
                    BaseALIoTDevice baseALIoTDevice2 = map.get(strH2);
                    if (baseALIoTDevice2 == null) {
                        map.put(strH2, new ALIoTDevice(new ThingDevice(thingInfoC)));
                    } else if (baseALIoTDevice2.getThingDevice() == null) {
                        baseALIoTDevice2.setThingDevice(new ThingDevice(thingInfoC));
                    } else {
                        baseALIoTDevice2.getThingDevice().setThingInfo(thingInfoC);
                    }
                    qb0.a.q("TapoPowerStripDataUtil", "generateParentPowerStripDevicesThingInfoWhenHomeFirstOnline:\noriginalThingName: " + originalThingName2 + "\nparentThingInfo: " + xc0.b.k(thingInfoC) + "\nchildDevices: " + l.l(list2, new a0()));
                }
            }
        }
    }

    @Nullable
    public static ThingDevice b(@Nullable ThingDevice thingDevice) {
        if (thingDevice == null || TextUtils.isEmpty(thingDevice.getOriginalThingName())) {
            return null;
        }
        return new ThingDevice(c(thingDevice));
    }

    private static ThingInfo c(@NonNull ThingDevice thingDevice) {
        ThingInfo thingInfo = new ThingInfo();
        thingInfo.setThingName(thingDevice.getOriginalThingName());
        thingInfo.setAppServerUrl(thingDevice.getThingUrl());
        thingInfo.setCloudGatewayUrl(thingDevice.getThingGatewayUrl());
        thingInfo.setCloudGatewayUrlV2(thingDevice.getThingGatewayUrlV2());
        thingInfo.setStatus(thingDevice.isThingOnline() ? 1 : 0);
        thingInfo.setThingModelId("");
        thingInfo.setRole(thingDevice.getRole());
        thingInfo.setFamilyId(thingDevice.getFamilyId());
        thingInfo.setRoomId(thingDevice.getRoomId());
        thingInfo.setCommonDevice(false);
        thingInfo.setNickname("");
        thingInfo.setAvatarUrl("");
        thingInfo.setOnboardingTime(thingDevice.getOnBoardingTime());
        thingInfo.setCategory(EnumIoTCategory.SWITCH.value());
        thingInfo.setModel(thingDevice.getModel());
        thingInfo.setDeviceType(EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.getDeviceType());
        thingInfo.setEdgeThingName(null);
        thingInfo.setRegion(thingDevice.getRegion());
        thingInfo.setMac(thingDevice.getMac());
        thingInfo.setSubThing(false);
        thingInfo.setOriginalThingName(null);
        thingInfo.setSlotNumber(thingDevice.getSlotNumber());
        return thingInfo;
    }

    @Nullable
    public static ThingDevice d(@Nullable ThingDevice thingDevice) {
        if (thingDevice == null || TextUtils.isEmpty(thingDevice.getOriginalThingName())) {
            return null;
        }
        return new ThingDevice(e(thingDevice));
    }

    private static ThingInfo e(@NonNull ThingDevice thingDevice) {
        ThingInfo thingInfo = new ThingInfo();
        thingInfo.setThingName(thingDevice.getOriginalThingName());
        thingInfo.setAppServerUrl(thingDevice.getThingUrl());
        thingInfo.setCloudGatewayUrl(thingDevice.getThingGatewayUrl());
        thingInfo.setCloudGatewayUrlV2(thingDevice.getThingGatewayUrlV2());
        thingInfo.setStatus(thingDevice.isThingOnline() ? 1 : 0);
        thingInfo.setThingModelId("");
        thingInfo.setRole(thingDevice.getRole());
        thingInfo.setFamilyId(thingDevice.getFamilyId());
        thingInfo.setRoomId(thingDevice.getRoomId());
        thingInfo.setCommonDevice(false);
        thingInfo.setNickname("");
        thingInfo.setAvatarUrl("");
        thingInfo.setOnboardingTime(thingDevice.getOnBoardingTime());
        thingInfo.setCategory(EnumIoTCategory.PLUG_POWER_STRIP.value());
        thingInfo.setModel(thingDevice.getModel());
        if (c.a()) {
            thingInfo.setDeviceType(EnumDeviceType.TAPO_REMODEL_KASA_PLUG.getDeviceType());
        } else {
            thingInfo.setDeviceType(EnumDeviceType.TAPO_PLUG.getDeviceType());
        }
        thingInfo.setEdgeThingName(null);
        thingInfo.setRegion(thingDevice.getRegion());
        thingInfo.setMac(thingDevice.getMac());
        thingInfo.setSubThing(false);
        thingInfo.setOriginalThingName(null);
        thingInfo.setSlotNumber(thingDevice.getSlotNumber());
        return thingInfo;
    }
}
