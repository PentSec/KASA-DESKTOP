package com.tplink.iot.robot.detail.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.robot.detail.model.RobotErrorInfo;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotErrorStatus;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "Lcom/tplink/iot/robot/detail/model/RobotErrorInfo;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$mRobotDisplayErrorStatusListLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<List<? extends RobotErrorInfo>>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$mRobotDisplayErrorStatusListLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // yf0.a
    public final MediatorLiveData<List<? extends RobotErrorInfo>> invoke() {
        final MediatorLiveData<List<? extends RobotErrorInfo>> mediatorLiveData = new MediatorLiveData<>();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        LiveData liveDataN4 = robotDetailViewModel.N4();
        final yf0.l<RobotBaseDeviceInfo, pf0.j> lVar = new yf0.l<RobotBaseDeviceInfo, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$mRobotDisplayErrorStatusListLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                invoke2(robotBaseDeviceInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                List<RobotErrorStatus> errorStatusList;
                if (robotBaseDeviceInfo == null || (errorStatusList = robotBaseDeviceInfo.getErrorStatusList()) == null) {
                    return;
                }
                RobotDetailViewModel robotDetailViewModel2 = robotDetailViewModel;
                ArrayList arrayList = new ArrayList();
                for (RobotErrorStatus it : errorStatusList) {
                    RobotErrorInfo.Companion companion = RobotErrorInfo.INSTANCE;
                    Application application = robotDetailViewModel2.mApplication;
                    kotlin.jvm.internal.j.g(it, "it");
                    RobotErrorInfo robotErrorInfoA = companion.a(application, it);
                    if (robotErrorInfoA != null) {
                        arrayList.add(robotErrorInfoA);
                    }
                }
                RobotDetailViewModel robotDetailViewModel3 = robotDetailViewModel;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (robotDetailViewModel3.z6((RobotErrorInfo) obj)) {
                        arrayList2.add(obj);
                    }
                }
                mediatorLiveData.postValue(arrayList2);
            }
        };
        mediatorLiveData.addSource(liveDataN4, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.n3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$mRobotDisplayErrorStatusListLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
