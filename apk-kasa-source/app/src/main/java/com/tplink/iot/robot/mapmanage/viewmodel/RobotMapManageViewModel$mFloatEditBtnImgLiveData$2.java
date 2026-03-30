package com.tplink.iot.robot.mapmanage.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotMapManageViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "Landroid/graphics/drawable/Drawable;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotMapManageViewModel$mFloatEditBtnImgLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<Drawable>> {
    final /* synthetic */ RobotMapManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotMapManageViewModel$mFloatEditBtnImgLiveData$2(RobotMapManageViewModel robotMapManageViewModel) {
        super(0);
        this.this$0 = robotMapManageViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<Drawable> invoke() {
        MediatorLiveData<Drawable> mediatorLiveData = new MediatorLiveData<>();
        final RobotMapManageViewModel robotMapManageViewModel = this.this$0;
        LiveData liveDataE1 = robotMapManageViewModel.E1();
        final yf0.l<RobotMapEditOperation, pf0.j> lVar = new yf0.l<RobotMapEditOperation, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mFloatEditBtnImgLiveData$2$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotMapEditOperation robotMapEditOperation) {
                invoke2(robotMapEditOperation);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotMapEditOperation robotMapEditOperation) {
                robotMapManageViewModel.r2();
            }
        };
        mediatorLiveData.addSource(liveDataE1, new Observer() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.r0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageViewModel$mFloatEditBtnImgLiveData$2.c(lVar, obj);
            }
        });
        LiveData liveDataB1 = robotMapManageViewModel.b1();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mFloatEditBtnImgLiveData$2$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                robotMapManageViewModel.r2();
            }
        };
        mediatorLiveData.addSource(liveDataB1, new Observer() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageViewModel$mFloatEditBtnImgLiveData$2.d(lVar2, obj);
            }
        });
        return mediatorLiveData;
    }
}
