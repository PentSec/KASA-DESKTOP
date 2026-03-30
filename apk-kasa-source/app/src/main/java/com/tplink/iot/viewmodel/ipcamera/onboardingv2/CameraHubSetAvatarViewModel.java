package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.app.Application;
import com.tplink.libtpnetwork.enumerate.EnumHubAvatarType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraHubSetAvatarViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\t"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/onboardingv2/CameraHubSetAvatarViewModel;", "Lcom/tplink/iot/viewmodel/ipcamera/onboardingv2/OnBoardingFragmentViewModel;", "", "", "o", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubSetAvatarViewModel extends OnBoardingFragmentViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraHubSetAvatarViewModel(Application application) {
        super(application);
        j.h(application, "application");
    }

    public final List<String> o() {
        List<String> cameraHubAvatarNames = EnumHubAvatarType.getCameraHubAvatarNames();
        j.g(cameraHubAvatarNames, "getCameraHubAvatarNames()");
        return cameraHubAvatarNames;
    }
}
