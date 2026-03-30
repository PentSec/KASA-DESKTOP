package com.tplink.iot.robot.detail.viewmodel;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$robotMaintenanceTextLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<String>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$robotMaintenanceTextLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<String> invoke() {
        final MediatorLiveData<String> mediatorLiveData = new MediatorLiveData<>();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        MediatorLiveData mediatorLiveDataA3 = robotDetailViewModel.A3();
        final yf0.l<int[], pf0.j> lVar = new yf0.l<int[], pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$robotMaintenanceTextLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(int[] iArr) {
                invoke2(iArr);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(int[] iArr) {
                if (iArr.length < 4) {
                    return;
                }
                int i11 = iArr[0];
                boolean z11 = i11 / 60 >= 400 || iArr[1] / 60 >= 200 || iArr[2] / 60 >= 200;
                boolean z12 = i11 / 60 >= 360 || iArr[1] / 60 >= 180 || iArr[2] / 60 >= 180;
                mediatorLiveData.postValue(z11 ? robotDetailViewModel.mApplication.getString(R.string.robot_maintenance_need_to_be_replaced) : iArr[3] / 60 >= 30 ? robotDetailViewModel.mApplication.getString(R.string.robot_maintenance_cleaning_is_needed) : z12 ? robotDetailViewModel.mApplication.getString(R.string.robot_maintenance_lack) : "");
            }
        };
        mediatorLiveData.addSource(mediatorLiveDataA3, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.p5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$robotMaintenanceTextLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
