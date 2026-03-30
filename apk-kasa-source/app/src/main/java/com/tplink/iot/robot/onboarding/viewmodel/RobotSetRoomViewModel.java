package com.tplink.iot.robot.onboarding.viewmodel;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseViewModel;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotSetRoomViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0003J\u0010\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002J\u001c\u0010\u000b\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0007R\u001c\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0014\u001a\n \r*\u0004\u0018\u00010\u00110\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetRoomViewModel;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseViewModel;", "", "familyId", "roomName", "deviceId", "Lpf0/j;", "p", "", "Lcom/tplink/iot/cloud/bean/family/common/RoomInfo;", "o", "q", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "kotlin.jvm.PlatformType", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;", "b", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/FamilyManagerRepository;", "mFamilyManagerRepository", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSetRoomViewModel extends RobotSetupBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager mTPIoTClientManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final FamilyManagerRepository mFamilyManagerRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotSetRoomViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        this.mTPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        this.mFamilyManagerRepository = (FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class);
    }

    private final List<RoomInfo> o() {
        FamilyInfo familyInfoI1 = this.mTPIoTClientManager.i1();
        if (familyInfoI1 != null) {
            return familyInfoI1.getRooms();
        }
        return null;
    }

    @SuppressLint({"CheckResult"})
    private final void p(String str, String str2, String str3) {
        String id2;
        boolean z11;
        List<RoomInfo> listO = o();
        kotlin.jvm.internal.j.e(listO);
        Iterator<RoomInfo> it = listO.iterator();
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
        this.mFamilyManagerRepository.j1(str3, str, id2, str2, z11, true).C();
    }

    @SuppressLint({"CheckResult"})
    public final void q(String str, String str2) {
        String id2 = this.mTPIoTClientManager.i1() != null ? this.mTPIoTClientManager.i1().getId() : null;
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
