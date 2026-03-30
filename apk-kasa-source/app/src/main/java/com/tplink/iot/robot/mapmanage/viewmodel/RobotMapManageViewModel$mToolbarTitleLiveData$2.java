package com.tplink.iot.robot.mapmanage.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotMapManageViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotMapManageViewModel$mToolbarTitleLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<String>> {
    final /* synthetic */ RobotMapManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotMapManageViewModel$mToolbarTitleLiveData$2(RobotMapManageViewModel robotMapManageViewModel) {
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
    public final MediatorLiveData<String> invoke() {
        final MediatorLiveData<String> mediatorLiveData = new MediatorLiveData<>();
        final RobotMapManageViewModel robotMapManageViewModel = this.this$0;
        LiveData liveDataX0 = robotMapManageViewModel.X0();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mToolbarTitleLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                if (!kotlin.jvm.internal.j.c(robotMapManageViewModel.B1().getValue(), Boolean.TRUE)) {
                    str = robotMapManageViewModel.mApplication.getString(R.string.common_maps);
                }
                mediatorLiveData.postValue(str);
            }
        };
        mediatorLiveData.addSource(liveDataX0, new Observer() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.w0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageViewModel$mToolbarTitleLiveData$2.c(lVar, obj);
            }
        });
        MutableLiveData mutableLiveDataB1 = robotMapManageViewModel.B1();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mToolbarTitleLiveData$2$1$2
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
            public final void invoke2(Boolean show) {
                kotlin.jvm.internal.j.g(show, "show");
                String value = show.booleanValue() ? robotMapManageViewModel.X0().getValue() : robotMapManageViewModel.mApplication.getString(R.string.common_maps);
                if (value != null) {
                    mediatorLiveData.postValue(value);
                }
            }
        };
        mediatorLiveData.addSource(mutableLiveDataB1, new Observer() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.x0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageViewModel$mToolbarTitleLiveData$2.d(lVar2, obj);
            }
        });
        return mediatorLiveData;
    }
}
