package com.tplink.iot.view.ipcamera.setting.tapocaretrialintroduce;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.v;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import vv.c;

/* JADX INFO: loaded from: classes5.dex */
public class TapoCareTrialIntroduceItemViewModel extends AndroidViewModel {
    public TapoCareTrialIntroduceItemViewModel(@NonNull Application application) {
        super(application);
    }

    public int o(String str, DeviceModel deviceModel) {
        str.hashCode();
        switch (str) {
            case "Person Detection":
                return R.mipmap.introduce_person_detection;
            case "Full Color Sight At Night":
                return R.mipmap.introduce_full_color_sight_at_night;
            case "Activity Zones":
                return (c.J(deviceModel) || c.K(deviceModel) || !c.M(deviceModel)) ? R.mipmap.introduce_activity_zones : R.mipmap.introduce_activity_zones_c310;
            case "Look Around":
                if (c.J(deviceModel)) {
                    return R.mipmap.introduce_look_around_c210;
                }
                c.K(deviceModel);
                return R.mipmap.introduce_look_around_c210;
            case "Tapo Care":
                return R.mipmap.introduce_tapo_care;
            case "Realtime Call":
                if (c.J(deviceModel)) {
                    return R.mipmap.introduce_realtime_call_c110;
                }
                c.K(deviceModel);
                return R.mipmap.introduce_realtime_call_c210;
            case "Event Alerts":
                return R.mipmap.introduce_event_alerts;
            case "Smart Night Vision Mode":
                return R.mipmap.introduce_smart_night_vision_mode;
            case "Intruders Beware":
                return R.mipmap.introduce_intruders_beware;
            default:
                return 0;
        }
    }

    public String p(String str) {
        return getApplication().getString(R.string.wss_function_learn_more);
    }

    public String q(String str, DeviceModel deviceModel) {
        str.hashCode();
        switch (str) {
            case "Person Detection":
                return getApplication().getString(R.string.camera_introduce_person_detection_V2);
            case "Full Color Sight At Night":
                return getApplication().getString(R.string.camera_introduce_full_color_sight_at_night);
            case "Activity Zones":
                return getApplication().getString(R.string.camera_introduce_activity_zones);
            case "Look Around":
                return getApplication().getString(R.string.camera_introduce_look_around_v2);
            case "Tapo Care":
                return getApplication().getString(R.string.tapo_care_cloud_storage_services_content_new, "30");
            case "Realtime Call":
                return getApplication().getString(R.string.camera_introduce_realtime_call);
            case "Event Alerts":
                return getApplication().getString(R.string.camera_introduce_event_alerts);
            case "Smart Night Vision Mode":
                return getApplication().getString(R.string.camera_introduce_smart_night_vision_mode);
            case "Intruders Beware":
                return getApplication().getString(R.string.camera_introduce_intruders_beware);
            default:
                return "";
        }
    }

    public String r(String str) {
        str.hashCode();
        switch (str) {
            case "Person Detection":
                return getApplication().getString(R.string.camera_introduce_person_detection_title);
            case "Full Color Sight At Night":
                return getApplication().getString(R.string.camera_introduce_full_color_sight_at_night_title);
            case "Activity Zones":
                return getApplication().getString(R.string.setting_set_areas);
            case "Look Around":
                return getApplication().getString(R.string.camera_introduce_look_around_title);
            case "Tapo Care":
                return getApplication().getString(R.string.camera_introduce_tapo_care_title);
            case "Realtime Call":
                return getApplication().getString(R.string.camera_introduce_realtime_call_title);
            case "Event Alerts":
                return getApplication().getString(R.string.camera_introduce_event_alerts_title);
            case "Smart Night Vision Mode":
                return getApplication().getString(R.string.camera_introduce_smart_night_vision_mode_title);
            case "Intruders Beware":
                return getApplication().getString(R.string.camera_introduce_intruders_beware_title);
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
