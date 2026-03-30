package com.tplink.iot.view.ipcamera.play.functionintroduce;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.h;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import vv.c;

/* JADX INFO: loaded from: classes5.dex */
public class CameraIntroduceItemViewModel extends AndroidViewModel {
    public CameraIntroduceItemViewModel(@NonNull Application application) {
        super(application);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02bb A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int o(java.lang.String r4, com.tplink.libtapocameranetwork.bean.DeviceModel r5) {
        /*
            Method dump skipped, instruction units count: 914
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.play.functionintroduce.CameraIntroduceItemViewModel.o(java.lang.String, com.tplink.libtapocameranetwork.bean.DeviceModel):int");
    }

    public String p(String str) {
        return getApplication().getString(R.string.wss_function_learn_more);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public String q(String str, DeviceModel deviceModel) {
        str.hashCode();
        byte b11 = -1;
        switch (str.hashCode()) {
            case -2039937490:
                if (str.equals("Ultra Bright")) {
                    b11 = 0;
                }
                break;
            case -1936095366:
                if (str.equals("Person Detection")) {
                    b11 = 1;
                }
                break;
            case -1839303969:
                if (str.equals("Visual Coverage with Motion Tracking")) {
                    b11 = 2;
                }
                break;
            case -1286313596:
                if (str.equals("Smart AI Detection")) {
                    b11 = 3;
                }
                break;
            case -1264972310:
                if (str.equals("High Resolution")) {
                    b11 = 4;
                }
                break;
            case -978993028:
                if (str.equals("Full Color Sight At Night")) {
                    b11 = 5;
                }
                break;
            case -936486572:
                if (str.equals("Quick Response")) {
                    b11 = 6;
                }
                break;
            case -836448500:
                if (str.equals("Spotlights at Night")) {
                    b11 = 7;
                }
                break;
            case -736255453:
                if (str.equals("Maximize Battery Life")) {
                    b11 = 8;
                }
                break;
            case -723919427:
                if (str.equals("Do not disturb")) {
                    b11 = 9;
                }
                break;
            case -590254602:
                if (str.equals("Activity Zones")) {
                    b11 = 10;
                }
                break;
            case -424404370:
                if (str.equals("Look Around")) {
                    b11 = 11;
                }
                break;
            case -422763131:
                if (str.equals("Tapo Care")) {
                    b11 = 12;
                }
                break;
            case -413987853:
                if (str.equals("Realtime Call")) {
                    b11 = 13;
                }
                break;
            case -413290191:
                if (str.equals("Customizable AI Detection")) {
                    b11 = 14;
                }
                break;
            case -302323054:
                if (str.equals("Full Color")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -292972771:
                if (str.equals("Event Alerts")) {
                    b11 = 16;
                }
                break;
            case -115217367:
                if (str.equals("Customizable Sound And Light Alarm")) {
                    b11 = 17;
                }
                break;
            case 593148874:
                if (str.equals("Scare Away")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 713308156:
                if (str.equals("Smart Night Vision Mode")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 1188672590:
                if (str.equals("Power Saving Mode")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 1342629676:
                if (str.equals("Intruders Beware")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 1482319335:
                if (str.equals("Motion Activated")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 2071566186:
                if (str.equals("Smart Motion Tracking")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
        }
        switch (b11) {
            case 0:
                return getApplication().getString(R.string.camera_introduce_flood_light_ultra_bright_tips);
            case 1:
                return getApplication().getString(R.string.camera_introduce_person_detection_V2);
            case 2:
                return getApplication().getString(R.string.camera_introduce_360_motion_tracking);
            case 3:
                return getApplication().getString(R.string.camera_introduce_flood_light_SMART_AI_tips);
            case 4:
                return c.S(deviceModel) ? getApplication().getString(R.string.camera_introduce_2k_high_resolution) : c.O(deviceModel) ? getApplication().getString(R.string.camera_introduce_hi_resolution_c400) : getApplication().getString(R.string.camera_introduce_hi_resolution);
            case 5:
                return getApplication().getString(R.string.camera_introduce_full_color_sight_at_night);
            case 6:
                return getApplication().getString(R.string.camera_introduce_quick_response);
            case 7:
                return getApplication().getString(R.string.camera_introduce_spotlights_at_night);
            case 8:
                return getApplication().getString(R.string.camera_introduce_maximize_battery_life);
            case 9:
                return getApplication().getString(R.string.camera_introduce_not_disturb);
            case 10:
                return getApplication().getString(R.string.camera_introduce_activity_zones);
            case 11:
                return getApplication().getString(R.string.camera_introduce_look_around_v2);
            case 12:
                return getApplication().getString(R.string.tapo_care_cloud_storage_services_content_new, "30");
            case 13:
                return getApplication().getString(R.string.camera_introduce_realtime_call);
            case 14:
                return getApplication().getString(R.string.camera_introduce_customizable_ai_detection);
            case 15:
                return getApplication().getString(R.string.camera_introduce_flood_light_full_color_tips);
            case 16:
                return getApplication().getString(R.string.camera_introduce_event_alerts);
            case 17:
                return getApplication().getString(R.string.camera_introduce_customizable_sound_and_light_alarm);
            case 18:
                return getApplication().getString(R.string.camera_introduce_scare_away);
            case 19:
                return (c.P(deviceModel) || c.O(deviceModel) || c.S(deviceModel)) ? getApplication().getString(R.string.camera_introduce_smart_night_vision_mode_c420) : getApplication().getString(R.string.camera_introduce_smart_night_vision_mode);
            case 20:
                return getApplication().getString(R.string.camera_introduce_power_saving_mode);
            case 21:
                return getApplication().getString(R.string.camera_introduce_intruders_beware);
            case 22:
                return getApplication().getString(R.string.camera_introduce_flood_light_motion_active_tips);
            case 23:
                return getApplication().getString(R.string.camera_introduce_smart_motion_tracking);
            default:
                return "";
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public String r(String str, DeviceModel deviceModel) {
        str.hashCode();
        byte b11 = -1;
        switch (str.hashCode()) {
            case -2039937490:
                if (str.equals("Ultra Bright")) {
                    b11 = 0;
                }
                break;
            case -1936095366:
                if (str.equals("Person Detection")) {
                    b11 = 1;
                }
                break;
            case -1839303969:
                if (str.equals("Visual Coverage with Motion Tracking")) {
                    b11 = 2;
                }
                break;
            case -1286313596:
                if (str.equals("Smart AI Detection")) {
                    b11 = 3;
                }
                break;
            case -1264972310:
                if (str.equals("High Resolution")) {
                    b11 = 4;
                }
                break;
            case -978993028:
                if (str.equals("Full Color Sight At Night")) {
                    b11 = 5;
                }
                break;
            case -936486572:
                if (str.equals("Quick Response")) {
                    b11 = 6;
                }
                break;
            case -836448500:
                if (str.equals("Spotlights at Night")) {
                    b11 = 7;
                }
                break;
            case -736255453:
                if (str.equals("Maximize Battery Life")) {
                    b11 = 8;
                }
                break;
            case -723919427:
                if (str.equals("Do not disturb")) {
                    b11 = 9;
                }
                break;
            case -590254602:
                if (str.equals("Activity Zones")) {
                    b11 = 10;
                }
                break;
            case -424404370:
                if (str.equals("Look Around")) {
                    b11 = 11;
                }
                break;
            case -422763131:
                if (str.equals("Tapo Care")) {
                    b11 = 12;
                }
                break;
            case -413987853:
                if (str.equals("Realtime Call")) {
                    b11 = 13;
                }
                break;
            case -413290191:
                if (str.equals("Customizable AI Detection")) {
                    b11 = 14;
                }
                break;
            case -302323054:
                if (str.equals("Full Color")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -292972771:
                if (str.equals("Event Alerts")) {
                    b11 = 16;
                }
                break;
            case -115217367:
                if (str.equals("Customizable Sound And Light Alarm")) {
                    b11 = 17;
                }
                break;
            case 593148874:
                if (str.equals("Scare Away")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 713308156:
                if (str.equals("Smart Night Vision Mode")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 1188672590:
                if (str.equals("Power Saving Mode")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 1342629676:
                if (str.equals("Intruders Beware")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 1482319335:
                if (str.equals("Motion Activated")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 2071566186:
                if (str.equals("Smart Motion Tracking")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
        }
        switch (b11) {
            case 0:
                return getApplication().getString(R.string.camera_introduce_flood_light_ultra_bright_title);
            case 1:
                return getApplication().getString(R.string.camera_introduce_person_detection_title);
            case 2:
                return getApplication().getString(R.string.camera_introduce_360_motion_tracking_title);
            case 3:
                return getApplication().getString(R.string.camera_introduce_flood_light_SMART_AI_title);
            case 4:
                return c.O(deviceModel) ? getApplication().getString(R.string.camera_introduce_hi_resolution_c400_title) : getApplication().getString(R.string.camera_introduce_hi_resolution_title);
            case 5:
                return getApplication().getString(R.string.camera_introduce_full_color_sight_at_night_title);
            case 6:
                return getApplication().getString(R.string.camera_introduce_quick_response_title);
            case 7:
                return getApplication().getString(R.string.camera_introduce_spotlights_at_night_title);
            case 8:
                return getApplication().getString(R.string.camera_introduce_max_battery_life_title);
            case 9:
                return getApplication().getString(R.string.camera_introduce_do_not_disturb_title);
            case 10:
                return getApplication().getString(R.string.setting_set_areas);
            case 11:
                return getApplication().getString(R.string.camera_introduce_look_around_title);
            case 12:
                return getApplication().getString(R.string.camera_introduce_tapo_care_title);
            case 13:
                return getApplication().getString(R.string.camera_introduce_realtime_call_title);
            case 14:
                return getApplication().getString(R.string.camera_introduce_customizable_ai_detection_title);
            case 15:
                return getApplication().getString(R.string.camera_introduce_flood_light_full_color_title);
            case 16:
                return getApplication().getString(R.string.camera_introduce_event_alerts_title);
            case 17:
                return getApplication().getString(R.string.camera_introduce_customizable_sound_and_light_alarm_title);
            case 18:
                return getApplication().getString(R.string.camera_introduce_scare_away_title);
            case 19:
                return (c.P(deviceModel) || c.O(deviceModel) || c.S(deviceModel)) ? getApplication().getString(R.string.camera_introduce_smart_night_vision_mode_title_c420) : getApplication().getString(R.string.camera_introduce_smart_night_vision_mode_title);
            case 20:
                return getApplication().getString(R.string.camera_introduce_power_saving_mode_title);
            case 21:
                return (h.f(deviceModel) || h.g(deviceModel)) ? getApplication().getString(R.string.camera_introduce_kasa_intruders_beware_title) : getApplication().getString(R.string.camera_introduce_intruders_beware_title);
            case 22:
                return getApplication().getString(R.string.camera_introduce_flood_light_motion_active_title);
            case 23:
                return getApplication().getString(R.string.camera_introduce_smart_motion_tracking_title);
            default:
                return "";
        }
    }

    public void s(Activity activity) {
        BillingActivity.fh(activity, v.D());
    }

    public boolean t(String str) {
        return "Tapo Care".equals(str);
    }
}
