package com.tplink.iot.devicefeature.functionintroduce.viewmodel;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.iot.view.tapocare.BillingActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.v;

/* JADX INFO: loaded from: classes4.dex */
public class FunctionIntroduceItemViewModel extends AndroidViewModel {
    public FunctionIntroduceItemViewModel(@NonNull Application application) {
        super(application);
    }

    public int o(String str, String str2) {
        str.hashCode();
        if (str.equals("EASY_AND_REMOTE_CONTROL")) {
            return R.drawable.introduce_easy_and_remote_control;
        }
        if (str.equals("PAIRED_DIMMER_BUTTON")) {
            return R.drawable.introduce_paired_dimmer_button;
        }
        return 0;
    }

    public String p(String str, String str2) {
        str.hashCode();
        if (str.equals("EASY_AND_REMOTE_CONTROL")) {
            return getApplication().getString(R.string.p135_function_intro_content_1) + "\n*" + getApplication().getString(R.string.p135_function_intro_content_1_tip);
        }
        if (!str.equals("PAIRED_DIMMER_BUTTON")) {
            return "";
        }
        return getApplication().getString(R.string.p135_function_intro_content_2) + "\n*" + getApplication().getString(R.string.p135_function_intro_content_2_tip);
    }

    public String q(String str, String str2) {
        str.hashCode();
        return !str.equals("EASY_AND_REMOTE_CONTROL") ? !str.equals("PAIRED_DIMMER_BUTTON") ? "" : getApplication().getString(R.string.p135_function_intro_title_2) : getApplication().getString(R.string.p135_function_intro_title_1);
    }

    public void r(Activity activity) {
        BillingActivity.fh(activity, v.D());
    }
}
