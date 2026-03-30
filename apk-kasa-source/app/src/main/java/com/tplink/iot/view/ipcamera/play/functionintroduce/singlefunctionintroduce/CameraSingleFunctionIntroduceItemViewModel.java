package com.tplink.iot.view.ipcamera.play.functionintroduce.singlefunctionintroduce;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.v;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSingleFunctionIntroduceItemViewModel extends AndroidViewModel {
    public CameraSingleFunctionIntroduceItemViewModel(@NonNull Application application) {
        super(application);
    }

    public int o(String str, String str2) {
        str.hashCode();
        switch (str) {
            case "PAGE_NIGHT_MODE":
                return R.drawable.introduce_night_mode;
            case "PAGE_AUTO_MODE":
                return R.drawable.introduce_auto_mode;
            case "PAGE_SWITCH_DAY_NIGHT_MODE":
                return R.drawable.introduce_switch_day_night_mode;
            case "PAGE_DAY_MODE":
                return R.drawable.introduce_day_mode;
            default:
                return 0;
        }
    }

    public String p(String str, String str2) {
        str.hashCode();
        switch (str) {
            case "PAGE_NIGHT_MODE":
                return getApplication().getString(R.string.c420_night_mode_intro_content);
            case "PAGE_AUTO_MODE":
                return getApplication().getString(R.string.c420_auto_mode_intro_content);
            case "PAGE_SWITCH_DAY_NIGHT_MODE":
                return getApplication().getString(R.string.c420_day_night_mode_intro_content);
            case "PAGE_DAY_MODE":
                return getApplication().getString(R.string.c420_day_mode_intro_content);
            default:
                return "";
        }
    }

    public String q(String str, String str2) {
        str.hashCode();
        switch (str) {
            case "PAGE_NIGHT_MODE":
                return getApplication().getString(R.string.video_play_mode_night);
            case "PAGE_AUTO_MODE":
                return getApplication().getString(R.string.video_play_mode_auto);
            case "PAGE_SWITCH_DAY_NIGHT_MODE":
                return getApplication().getString(R.string.c420_day_night_mode_intro_title);
            case "PAGE_DAY_MODE":
                return getApplication().getString(R.string.video_play_mode_day);
            default:
                return "";
        }
    }

    public void r(Activity activity) {
        BillingActivity.fh(activity, v.D());
    }
}
