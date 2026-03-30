package com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug;

import android.content.res.Resources;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import u7.h;
import u7.j;
import u7.p;

/* JADX INFO: compiled from: SmartPlugTwoOutletSettingsOverviewUIResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    static String a(DeviceContext deviceContext) {
        return (deviceContext == null || DeviceRegistry.SmartPlug.HS107.equals(deviceContext.getModel())) ? "svg/devicesetting/childdevicesetname/hs107/setting_overview.svg" : DeviceRegistry.SmartPlug.KP200.equals(deviceContext.getModel()) ? "svg/devicesetting/childdevicesetname/kp200/setting_overview.svg" : (DeviceRegistry.SmartPlug.KP400.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40.equals(deviceContext.getModel())) ? "svg/devicesetting/childdevicesetname/kp400/setting_overview.svg" : DeviceRegistry.SmartPlug.EP40A.equals(deviceContext.getModel()) ? "svg/devicesetting/childdevicesetname/ep40a/setting_overview.svg" : "svg/devicesetting/childdevicesetname/hs107/setting_overview.svg";
    }

    static int b(DeviceContext deviceContext) {
        if (deviceContext != null) {
            if (DeviceRegistry.SmartPlug.HS107.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KP400.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40A.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40.equals(deviceContext.getModel())) {
                return j.fragment_setting_overview;
            }
            if (DeviceRegistry.SmartPlug.KP200.equals(deviceContext.getModel())) {
                return j.fragment_smart_outlet_setting_overview;
            }
        }
        return j.fragment_setting_overview;
    }

    static int c(DeviceContext deviceContext) {
        return deviceContext != null ? p.plug_hs107_add_plug_n : h.ic_default_plug_1_picture;
    }

    static int d(DeviceContext deviceContext, int i11) {
        if (deviceContext != null) {
            if (DeviceRegistry.SmartPlug.HS107.equals(deviceContext.getModel())) {
                return i11 != 0 ? i11 != 1 ? h.ic_default_plug_1_picture : h.ic_default_plug_2_picture : h.ic_default_plug_1_picture;
            }
            if (DeviceRegistry.SmartPlug.KP200.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KP400.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40A.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40.equals(deviceContext.getModel())) {
                return h.ic_default_kp200_plug_picture;
            }
        }
        return h.ic_default_plug_1_picture;
    }

    static String e(DeviceContext deviceContext, Resources resources, int i11) {
        if (deviceContext != null) {
            if (DeviceRegistry.SmartPlug.HS107.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KP400.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40A.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40.equals(deviceContext.getModel())) {
                if (i11 == 0) {
                    return resources.getString(p.plug_hs107_name_your_plugs_message1);
                }
                if (i11 == 1) {
                    return resources.getString(p.plug_hs107_name_your_plugs_message2);
                }
                if (i11 == 2) {
                    return resources.getString(p.plug_hs107_name_your_plugs_message3);
                }
            } else if (DeviceRegistry.SmartPlug.KP200.equals(deviceContext.getModel())) {
                if (i11 == 0) {
                    return resources.getString(p.plug_kp200_name_your_plugs_message1);
                }
                if (i11 == 1) {
                    return resources.getString(p.plug_hs107_name_your_plugs_message2);
                }
                if (i11 == 2) {
                    return resources.getString(p.plug_hs107_name_your_plugs_message3);
                }
            }
        }
        return resources.getString(p.plug_hs107_name_your_plugs_message1);
    }
}
