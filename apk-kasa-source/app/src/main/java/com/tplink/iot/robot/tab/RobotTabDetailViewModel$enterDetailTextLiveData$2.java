package com.tplink.iot.robot.tab;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabDetailViewModel$enterDetailTextLiveData$2 extends Lambda implements yf0.a<LiveData<String>> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$enterDetailTextLiveData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(0);
        this.this$0 = robotTabDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(RobotTabDetailViewModel this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Boolean value = this$0.E4().getValue();
        int i11 = R.string.robot_enter_the_robot;
        if (value == null) {
            return this$0.mApplication.getString(R.string.robot_enter_the_robot);
        }
        Application application = this$0.mApplication;
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            i11 = R.string.robot_start_build_map;
        }
        return application.getString(i11);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<String> invoke() {
        LiveData<Boolean> liveDataZ5 = this.this$0.z5();
        final RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
        return Transformations.map(liveDataZ5, new Function() { // from class: com.tplink.iot.robot.tab.f1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotTabDetailViewModel$enterDetailTextLiveData$2.b(robotTabDetailViewModel, (Boolean) obj);
            }
        });
    }
}
