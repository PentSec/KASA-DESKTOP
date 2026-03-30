package com.tplink.iot.robot.detail.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$robotCleanOperationTipsLiveData$2 extends Lambda implements yf0.a<LiveData<String>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$robotCleanOperationTipsLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(RobotDetailViewModel this$0, RobotCleanModeType robotCleanModeType) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (kotlin.jvm.internal.j.c(robotCleanModeType, RobotCleanModeType.RoomType.INSTANCE)) {
            return this$0.mApplication.getString(R.string.robot_select_clean_rooms_tips);
        }
        if (kotlin.jvm.internal.j.c(robotCleanModeType, RobotCleanModeType.AreaType.INSTANCE)) {
            return this$0.mApplication.getString(R.string.robot_adjust_clean_area_tips);
        }
        if (!(robotCleanModeType instanceof RobotCleanModeType.CustomType) || ((RobotCleanModeType.CustomType) robotCleanModeType).getMCustomRuleId() == 0) {
            return "";
        }
        String string = this$0.mApplication.getString(R.string.robot_start_custom_clean_tips);
        kotlin.jvm.internal.j.g(string, "{\n                      …ps)\n                    }");
        return string;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<String> invoke() {
        LiveData<RobotCleanModeType> liveDataV4 = this.this$0.V4();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        return Transformations.map(liveDataV4, new Function() { // from class: com.tplink.iot.robot.detail.viewmodel.l5
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotDetailViewModel$robotCleanOperationTipsLiveData$2.b(robotDetailViewModel, (RobotCleanModeType) obj);
            }
        });
    }
}
