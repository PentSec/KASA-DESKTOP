package com.tplink.iot.view.about;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes5.dex */
public class PrivacySettingFragment_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PrivacySettingFragment f49291b;

    @UiThread
    public PrivacySettingFragment_ViewBinding(PrivacySettingFragment privacySettingFragment, View view) {
        this.f49291b = privacySettingFragment;
        privacySettingFragment.mJoinUserExperienceSwitch = (TPSwitchCompat) b.c.d(view, R.id.switch_join_user_experience, "field 'mJoinUserExperienceSwitch'", TPSwitchCompat.class);
        privacySettingFragment.mJoinUserExperienceDescTv = (TextView) b.c.d(view, R.id.tv_join_user_experience_desc, "field 'mJoinUserExperienceDescTv'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        PrivacySettingFragment privacySettingFragment = this.f49291b;
        if (privacySettingFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f49291b = null;
        privacySettingFragment.mJoinUserExperienceSwitch = null;
        privacySettingFragment.mJoinUserExperienceDescTv = null;
    }
}
