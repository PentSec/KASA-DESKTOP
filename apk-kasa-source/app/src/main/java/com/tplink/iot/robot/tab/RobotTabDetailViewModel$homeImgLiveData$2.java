package com.tplink.iot.robot.tab;

import android.graphics.drawable.Drawable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate.RobotState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "Landroid/graphics/drawable/Drawable;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabDetailViewModel$homeImgLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<Drawable>> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$homeImgLiveData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(0);
        this.this$0 = robotTabDetailViewModel;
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
        final MediatorLiveData<Drawable> mediatorLiveData = new MediatorLiveData<>();
        final RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
        LiveData liveDataB5 = robotTabDetailViewModel.B5();
        final yf0.l<RobotState, pf0.j> lVar = new yf0.l<RobotState, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$homeImgLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotState robotState) {
                invoke2(robotState);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotState it) {
                MediatorLiveData<Drawable> mediatorLiveData2 = mediatorLiveData;
                RobotTabDetailViewModel robotTabDetailViewModel2 = robotTabDetailViewModel;
                kotlin.jvm.internal.j.g(it, "it");
                mediatorLiveData2.postValue(robotTabDetailViewModel2.o9(it, kotlin.jvm.internal.j.c(robotTabDetailViewModel.E6().getValue(), Boolean.TRUE)));
            }
        };
        mediatorLiveData.addSource(liveDataB5, new Observer() { // from class: com.tplink.iot.robot.tab.i1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabDetailViewModel$homeImgLiveData$2.c(lVar, obj);
            }
        });
        LiveData liveDataE6 = robotTabDetailViewModel.E6();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$homeImgLiveData$2$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                RobotState value = robotTabDetailViewModel.B5().getValue();
                if (value != null) {
                    MediatorLiveData<Drawable> mediatorLiveData2 = mediatorLiveData;
                    RobotTabDetailViewModel robotTabDetailViewModel2 = robotTabDetailViewModel;
                    kotlin.jvm.internal.j.g(it, "it");
                    mediatorLiveData2.postValue(robotTabDetailViewModel2.o9(value, it.booleanValue()));
                }
            }
        };
        mediatorLiveData.addSource(liveDataE6, new Observer() { // from class: com.tplink.iot.robot.tab.j1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabDetailViewModel$homeImgLiveData$2.d(lVar2, obj);
            }
        });
        return mediatorLiveData;
    }
}
