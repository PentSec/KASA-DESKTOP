package com.tplink.hellotp.features.device.devicelisttapo.item.thermostat;

import com.tplink.iot.cloud.bean.thing.result.DesiredStates;
import com.tplink.iot.cloud.bean.thing.result.Rule;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlin.text.t;

/* JADX INFO: compiled from: KasaTRVUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\"J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0018\u0010\n\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002J\u001a\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007J\u001a\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0010H\u0007J\u001a\u0010\u0019\u001a\u00020\u00042\u0010\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0016H\u0007J\u001a\u0010\u001b\u001a\u00020\u00042\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0016H\u0007J\u0012\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007J\u0010\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\r¨\u0006#"}, d2 = {"Lcom/tplink/hellotp/features/device/devicelisttapo/item/thermostat/a;", "", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "trvDevice", "", "k", "j", "", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "status", "i", "", "temp", "", "unit", "d", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "enumUnit", "c", "", "b", "a", "", "Lcom/tplink/iot/cloud/bean/thing/result/Rule;", "ruleList", "e", "heatingRules", "f", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "alIoTDevice", "g", Device.DEVICE_MODEL, "h", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15228a = new a();

    private a() {
    }

    public static final String a(float temp, EnumTemperatureUnit enumUnit) {
        j.h(enumUnit, "enumUnit");
        int i11 = (int) temp;
        if (((float) i11) == temp) {
            return i11 + enumUnit.getUnitText();
        }
        StringBuilder sb2 = new StringBuilder();
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(temp)}, 1));
        j.g(str, "format(this, *args)");
        sb2.append(str);
        sb2.append(enumUnit.getUnitText());
        return sb2.toString();
    }

    public static final String b(float temp, String unit) {
        return a(temp, EnumTemperatureUnit.INSTANCE.a(unit));
    }

    public static final String c(int temp, EnumTemperatureUnit enumUnit) {
        j.h(enumUnit, "enumUnit");
        return temp + enumUnit.getUnitText();
    }

    public static final String d(int temp, String unit) {
        return c(temp, EnumTemperatureUnit.INSTANCE.a(unit));
    }

    public static final boolean e(List<Rule> ruleList) {
        int iIntValue;
        List<Rule> list = ruleList;
        if (list == null || list.isEmpty()) {
            return false;
        }
        if (ruleList != null) {
            iIntValue = 0;
            for (Rule rule : ruleList) {
                if (rule != null) {
                    DesiredStates desiredStates = rule.getDesiredStates();
                    if (desiredStates != null ? j.c(desiredStates.getFrostProtectionOn(), Boolean.FALSE) : false) {
                        Integer startMin = rule.getStartMin();
                        int iIntValue2 = startMin != null ? startMin.intValue() : 0;
                        Integer endMin = rule.getEndMin();
                        iIntValue += ((endMin != null ? endMin.intValue() : 0) - iIntValue2) + 1;
                    }
                }
            }
        } else {
            iIntValue = 0;
        }
        return iIntValue >= 1440;
    }

    public static final boolean f(List<Rule> heatingRules) {
        Integer endMin;
        Integer endMin2;
        Integer startMin;
        Integer startMin2;
        Integer endMin3;
        Integer startMin3;
        DesiredStates desiredStates;
        List<Rule> list = heatingRules;
        if (list == null || list.isEmpty()) {
            return true;
        }
        if (heatingRules.size() == 1) {
            Rule rule = heatingRules.get(0);
            if ((rule == null || (desiredStates = rule.getDesiredStates()) == null) ? false : j.c(desiredStates.getFrostProtectionOn(), Boolean.TRUE)) {
                return true;
            }
            Rule rule2 = heatingRules.get(0);
            int iIntValue = (rule2 == null || (startMin3 = rule2.getStartMin()) == null) ? 0 : startMin3.intValue();
            Rule rule3 = heatingRules.get(0);
            return iIntValue >= 60 || 1439 - ((rule3 == null || (endMin3 = rule3.getEndMin()) == null) ? 0 : endMin3.intValue()) >= 60;
        }
        if (heatingRules.isEmpty()) {
            return true;
        }
        int i11 = 0;
        for (Object obj : heatingRules) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            Rule rule4 = (Rule) obj;
            if (i11 == 0) {
                Rule rule5 = heatingRules.get(0);
                if (((rule5 == null || (startMin2 = rule5.getStartMin()) == null) ? 0 : startMin2.intValue()) >= 60) {
                    return true;
                }
            } else {
                int iIntValue2 = (rule4 == null || (startMin = rule4.getStartMin()) == null) ? 0 : startMin.intValue();
                Rule rule6 = heatingRules.get(i11 - 1);
                if (iIntValue2 - ((rule6 == null || (endMin2 = rule6.getEndMin()) == null) ? 0 : endMin2.intValue()) > 60) {
                    return true;
                }
                if (i11 != heatingRules.size() - 1) {
                    continue;
                } else {
                    Rule rule7 = heatingRules.get(heatingRules.size() - 1);
                    if (1439 - ((rule7 == null || (endMin = rule7.getEndMin()) == null) ? 0 : endMin.intValue()) >= 60) {
                        return true;
                    }
                }
            }
            i11 = i12;
        }
        return false;
    }

    public static final boolean g(BaseALIoTDevice alIoTDevice) {
        return f15228a.h(alIoTDevice != null ? alIoTDevice.getDeviceModel() : null);
    }

    private final boolean i(List<? extends EnumTRVState> status) {
        int i11;
        if (status == null) {
            return false;
        }
        if (status.isEmpty()) {
            return true;
        }
        List<? extends EnumTRVState> list = status;
        if ((list instanceof Collection) && list.isEmpty()) {
            i11 = 0;
        } else {
            i11 = 0;
            for (EnumTRVState enumTRVState : list) {
                if ((enumTRVState == EnumTRVState.HEATING || enumTRVState == EnumTRVState.FROST_PROTECTION || enumTRVState == EnumTRVState.LOW_BATTERY || enumTRVState == EnumTRVState.WINDOW_OPEN || enumTRVState == EnumTRVState.HOLD_ON || enumTRVState == EnumTRVState.BOOST) && (i11 = i11 + 1) < 0) {
                    r.q();
                }
            }
        }
        return i11 == status.size();
    }

    public static final boolean j(IoTSubDevice trvDevice) {
        return trvDevice != null && trvDevice.isFrostProtectionOn() && f15228a.i(trvDevice.getTrvStates());
    }

    public static final boolean k(IoTSubDevice trvDevice) {
        return (trvDevice == null || trvDevice.isFrostProtectionOn() || !f15228a.i(trvDevice.getTrvStates())) ? false : true;
    }

    public final boolean h(String deviceModel) {
        if (deviceModel == null || deviceModel.length() == 0) {
            return false;
        }
        List listD = q.d(DeviceRegistry.Energy.KE110);
        if (!(listD instanceof Collection) || !listD.isEmpty()) {
            Iterator it = listD.iterator();
            while (it.hasNext()) {
                if (t.C(deviceModel, (String) it.next(), false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }
}
