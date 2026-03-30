package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.app.Application;
import android.net.wifi.ScanResult;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableInt;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CheckStatusViewModel extends OnBoardingFragmentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableInt f59037a;

    public CheckStatusViewModel(@NonNull Application application) {
        super(application);
        this.f59037a = new ObservableInt(0);
    }

    public static boolean p(String str) {
        return !TextUtils.isEmpty(str) && str.matches("Tapo_Cam_[A-Fa-f0-9]{4}");
    }

    public static boolean q(String str) {
        return !TextUtils.isEmpty(str) && str.matches("Tapo_Hub_[A-Fa-f0-9]{4}");
    }

    public List<ScanResult> o(List<ScanResult> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                ScanResult scanResult = list.get(i11);
                if (scanResult != null && (p(scanResult.SSID) || q(scanResult.SSID))) {
                    arrayList.add(scanResult);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (arrayList.size() > 0) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                if (!arrayList3.contains(((ScanResult) arrayList.get(i12)).SSID)) {
                    arrayList3.add(((ScanResult) arrayList.get(i12)).SSID);
                    arrayList2.add((ScanResult) arrayList.get(i12));
                }
            }
        }
        this.f59037a.set(arrayList2.size());
        return arrayList2;
    }
}
