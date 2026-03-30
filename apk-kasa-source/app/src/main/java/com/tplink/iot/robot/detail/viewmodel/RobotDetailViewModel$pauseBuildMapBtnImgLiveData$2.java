package com.tplink.iot.robot.detail.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.arch.core.util.Function;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.BuildMapState;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "Landroid/graphics/drawable/Drawable;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$pauseBuildMapBtnImgLiveData$2 extends Lambda implements yf0.a<LiveData<Drawable>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$pauseBuildMapBtnImgLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Drawable b(RobotDetailViewModel this$0, RobotState robotState) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return robotState instanceof BuildMapState ? ContextCompat.getDrawable(this$0.mApplication, R.mipmap.robot_pause_build_map) : ContextCompat.getDrawable(this$0.mApplication, R.mipmap.robot_continue_build_map);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<Drawable> invoke() {
        LiveData<RobotState> liveDataB5 = this.this$0.B5();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        return Transformations.map(liveDataB5, new Function() { // from class: com.tplink.iot.robot.detail.viewmodel.y4
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotDetailViewModel$pauseBuildMapBtnImgLiveData$2.b(robotDetailViewModel, (RobotState) obj);
            }
        });
    }
}
