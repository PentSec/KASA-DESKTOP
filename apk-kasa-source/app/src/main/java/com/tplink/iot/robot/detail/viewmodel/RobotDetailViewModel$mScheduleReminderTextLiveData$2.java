package com.tplink.iot.robot.detail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$mScheduleReminderTextLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<String>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$mScheduleReminderTextLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<String> invoke() {
        final MediatorLiveData<String> mediatorLiveData = new MediatorLiveData<>();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        LiveData liveDataH5 = robotDetailViewModel.H5();
        final yf0.l<List<? extends ScheduleRule>, pf0.j> lVar = new yf0.l<List<? extends ScheduleRule>, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$mScheduleReminderTextLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ScheduleRule> list) {
                invoke2((List<ScheduleRule>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<ScheduleRule> list) {
                List<ScheduleRule> list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                String strA = com.tplink.libbaseui.base.utils.y.a(robotDetailViewModel.mApplication.getApplicationContext(), list.get(0).getSMin());
                String string = robotDetailViewModel.mApplication.getString(R.string.robot_schedule_alarm_msg);
                kotlin.jvm.internal.j.g(string, "mApplication.getString(R…robot_schedule_alarm_msg)");
                MediatorLiveData<String> mediatorLiveData2 = mediatorLiveData;
                kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                String str = String.format(string, Arrays.copyOf(new Object[]{strA}, 1));
                kotlin.jvm.internal.j.g(str, "format(format, *args)");
                mediatorLiveData2.postValue(str);
            }
        };
        mediatorLiveData.addSource(liveDataH5, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.s3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$mScheduleReminderTextLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
