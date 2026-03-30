package com.tplink.iot.robot.mapmanage.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.arch.core.util.Function;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotMapManageViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "Landroid/graphics/drawable/Drawable;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotMapManageViewModel$displayPathSwitchImgLiveData$2 extends Lambda implements yf0.a<LiveData<Drawable>> {
    final /* synthetic */ RobotMapManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotMapManageViewModel$displayPathSwitchImgLiveData$2(RobotMapManageViewModel robotMapManageViewModel) {
        super(0);
        this.this$0 = robotMapManageViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Drawable b(RobotMapManageViewModel this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Drawable drawable = ContextCompat.getDrawable(this$0.mApplication, R.drawable.ic_robot_path);
        if (drawable == null) {
            return null;
        }
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            drawable.setTint(ContextCompat.getColor(this$0.mApplication, R.color.black));
            return drawable;
        }
        drawable.setTint(ContextCompat.getColor(this$0.mApplication, R.color.black_28));
        return drawable;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<Drawable> invoke() {
        LiveData<Boolean> liveDataU0 = this.this$0.U0();
        final RobotMapManageViewModel robotMapManageViewModel = this.this$0;
        return Transformations.map(liveDataU0, new Function() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.m0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotMapManageViewModel$displayPathSwitchImgLiveData$2.b(robotMapManageViewModel, (Boolean) obj);
            }
        });
    }
}
