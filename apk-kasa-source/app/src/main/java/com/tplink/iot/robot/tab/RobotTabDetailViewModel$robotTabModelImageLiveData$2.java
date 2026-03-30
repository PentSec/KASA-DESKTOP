package com.tplink.iot.robot.tab;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabDetailViewModel$robotTabModelImageLiveData$2 extends Lambda implements yf0.a<LiveData<Integer>> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$robotTabModelImageLiveData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(0);
        this.this$0 = robotTabDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer b(RobotBaseDeviceInfo robotBaseDeviceInfo) {
        String model = robotBaseDeviceInfo != null ? robotBaseDeviceInfo.getModel() : null;
        if (model == null) {
            model = "";
        }
        boolean zF = StringsKt__StringsKt.F(model, "RV30", false, 2, null);
        int i11 = R.drawable.vac_rv30_big;
        if (zF && StringsKt__StringsKt.F(model, "Plus", false, 2, null)) {
            i11 = R.mipmap.model_robot_rv30_plus;
        }
        return Integer.valueOf(i11);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<Integer> invoke() {
        return Transformations.map(this.this$0.N4(), new Function() { // from class: com.tplink.iot.robot.tab.v1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotTabDetailViewModel$robotTabModelImageLiveData$2.b((RobotBaseDeviceInfo) obj);
            }
        });
    }
}
