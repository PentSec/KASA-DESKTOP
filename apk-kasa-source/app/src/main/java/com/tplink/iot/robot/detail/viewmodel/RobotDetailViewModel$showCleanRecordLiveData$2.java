package com.tplink.iot.robot.detail.viewmodel;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LiveData;", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$showCleanRecordLiveData$2 extends Lambda implements yf0.a<LiveData<Boolean>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$showCleanRecordLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean b(RobotDetailViewModel this$0, Boolean show) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(show, "show");
        if (show.booleanValue()) {
            this$0.mShowingCleanRecord = true;
            CleanRecord value = this$0.G4().getValue();
            if (value != null) {
                this$0.P6(value);
            }
        }
        return show;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final LiveData<Boolean> invoke() {
        MediatorLiveData mediatorLiveDataJ4 = this.this$0.j4();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        return Transformations.map(mediatorLiveDataJ4, new Function() { // from class: com.tplink.iot.robot.detail.viewmodel.c6
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return RobotDetailViewModel$showCleanRecordLiveData$2.b(robotDetailViewModel, (Boolean) obj);
            }
        });
    }
}
