package com.tplink.iot.viewmodel.ipcamera.onboardingv2;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableField;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import java.util.Iterator;
import java.util.List;
import s7.b;
import u10.a;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSaveSettingViewModel extends OnBoardingFragmentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableField<String> f59009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TPIoTClientManager f59010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FamilyManagerRepository f59011c;

    public CameraSaveSettingViewModel(@NonNull Application application) {
        super(application);
        this.f59009a = new ObservableField<>("");
        this.f59010b = (TPIoTClientManager) b.a(a.g(), TPIoTClientManager.class);
        this.f59011c = (FamilyManagerRepository) b.a(a.g(), FamilyManagerRepository.class);
    }

    private List<RoomInfo> o() {
        if (this.f59010b.i1() == null) {
            return null;
        }
        return this.f59010b.i1().getRooms();
    }

    @SuppressLint({"CheckResult"})
    private void p(String str, String str2, String str3) {
        String id2;
        boolean z11;
        Iterator<RoomInfo> it = o().iterator();
        while (true) {
            if (!it.hasNext()) {
                id2 = null;
                z11 = true;
                break;
            } else {
                RoomInfo next = it.next();
                if (TextUtils.equals(next.getName(), str2)) {
                    id2 = next.getId();
                    z11 = false;
                    break;
                }
            }
        }
        this.f59011c.j1(str3, str, id2, str2, z11, true).C();
    }

    @SuppressLint({"CheckResult"})
    public void q(String str, String str2) {
        String id2 = this.f59010b.i1() != null ? this.f59010b.i1().getId() : null;
        if (TextUtils.isEmpty(id2) || TextUtils.isEmpty(str)) {
            qb0.a.e("setDeviceFamilyAndRoom2Cloud return");
        } else {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            qb0.a.e("setDeviceFamilyAndRoom2Cloud set room");
            p(id2, str, str2);
        }
    }
}
