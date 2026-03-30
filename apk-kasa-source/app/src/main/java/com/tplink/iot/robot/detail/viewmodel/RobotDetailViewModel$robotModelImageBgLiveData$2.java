package com.tplink.iot.robot.detail.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.kasa_android.R;
import com.tplink.libtprobotmapcommon.enumclass.RobotIconState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$robotModelImageBgLiveData$2 extends Lambda implements yf0.a<LiveData<Integer>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX INFO: compiled from: RobotDetailViewModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47241a;

        static {
            int[] iArr = new int[RobotIconState.values().length];
            try {
                iArr[RobotIconState.ROBOT_CHARGING_STATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotIconState.ROBOT_WORKING_STATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotIconState.ROBOT_ERROR_STATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f47241a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$robotModelImageBgLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer b(RobotIconState robotIconState) {
        int i11 = robotIconState == null ? -1 : a.f47241a[robotIconState.ordinal()];
        if (i11 == 1) {
            return Integer.valueOf(R.drawable.bg_robot_model_img_in_charge);
        }
        if (i11 == 2) {
            return Integer.valueOf(R.drawable.vac_working);
        }
        if (i11 != 3) {
            return null;
        }
        return Integer.valueOf(R.drawable.bg_robot_model_img_in_error);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<Integer> invoke() {
        return Transformations.map(this.this$0.l5(), new Function() { // from class: com.tplink.iot.robot.detail.viewmodel.q5
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotDetailViewModel$robotModelImageBgLiveData$2.b((RobotIconState) obj);
            }
        });
    }
}
