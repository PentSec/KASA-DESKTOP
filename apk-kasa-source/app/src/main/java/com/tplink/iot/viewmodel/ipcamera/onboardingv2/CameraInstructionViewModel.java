package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import wc0.i;

/* JADX INFO: loaded from: classes5.dex */
public class CameraInstructionViewModel extends OnBoardingFragmentViewModel {
    public CameraInstructionViewModel(@NonNull Application application) {
        super(application);
    }

    public String o() {
        String strL = i.k().l();
        if (TextUtils.isEmpty(strL) || strL.length() <= 2) {
            return null;
        }
        String strSubstring = strL.substring(1, strL.length() - 1);
        if (CheckStatusViewModel.p(strSubstring) || CheckStatusViewModel.q(strSubstring)) {
            return strSubstring;
        }
        return null;
    }
}
