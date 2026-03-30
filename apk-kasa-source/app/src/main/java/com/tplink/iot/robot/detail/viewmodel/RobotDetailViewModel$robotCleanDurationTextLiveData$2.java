package com.tplink.iot.robot.detail.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$robotCleanDurationTextLiveData$2 extends Lambda implements yf0.a<LiveData<String>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$robotCleanDurationTextLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(RobotDetailViewModel this$0, Integer num) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int iIntValue = num.intValue() / 60;
        int iIntValue2 = num.intValue() % 60;
        if (iIntValue > 0) {
            return iIntValue + ' ' + this$0.mApplication.getString(R.string.time_h) + "  " + iIntValue2 + ' ' + this$0.mApplication.getString(R.string.unit_minutes2);
        }
        if (iIntValue2 <= 0) {
            return "< 1 " + this$0.mApplication.getString(R.string.unit_minutes2);
        }
        return iIntValue2 + ' ' + this$0.mApplication.getString(R.string.unit_minutes2);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<String> invoke() {
        LiveData<Integer> liveDataR4 = this.this$0.R4();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        return Transformations.map(liveDataR4, new Function() { // from class: com.tplink.iot.robot.detail.viewmodel.h5
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotDetailViewModel$robotCleanDurationTextLiveData$2.b(robotDetailViewModel, (Integer) obj);
            }
        });
    }
}
