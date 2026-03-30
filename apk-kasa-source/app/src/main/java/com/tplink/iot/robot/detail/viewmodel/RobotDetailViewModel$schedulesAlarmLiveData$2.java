package com.tplink.iot.robot.detail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DoNotDisturb;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ScheduleRule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$schedulesAlarmLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<List<? extends ScheduleRule>>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$schedulesAlarmLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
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

    @Override // yf0.a
    public final MediatorLiveData<List<? extends ScheduleRule>> invoke() {
        final MediatorLiveData<List<? extends ScheduleRule>> mediatorLiveData = new MediatorLiveData<>();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        LiveData liveDataP2 = robotDetailViewModel.d4().P2();
        final yf0.l<List<? extends ScheduleRule>, pf0.j> lVar = new yf0.l<List<? extends ScheduleRule>, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$schedulesAlarmLiveData$2$1$1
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
                DoNotDisturb value = robotDetailViewModel.W3().D3().getValue();
                boolean doNotDisturb = value != null ? value.getDoNotDisturb() : false;
                ArrayList arrayList = new ArrayList();
                Iterator<ScheduleRule> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ScheduleRule next = it.next();
                    if (value != null && doNotDisturb) {
                        if (value.getStartMin() < value.getEndMin()) {
                            int startMin = value.getStartMin();
                            int endMin = value.getEndMin();
                            int sMin = next.getSMin();
                            if (startMin <= sMin && sMin <= endMin) {
                                continue;
                            }
                        } else if (next.getSMin() <= value.getEndMin() || next.getSMin() >= value.getStartMin()) {
                        }
                    }
                    int iA = uv.a.a();
                    if (next.getEnable() && !kotlin.jvm.internal.j.c(next.getCancel(), Boolean.TRUE) && next.getAlarmMin() > 0 && iA < next.getSMin() && iA >= next.getSMin() - next.getAlarmMin() && zz.a.e(next.getWeekDay())) {
                        arrayList.add(next);
                        break;
                    }
                }
                mediatorLiveData.postValue(arrayList);
            }
        };
        mediatorLiveData.addSource(liveDataP2, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.y5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$schedulesAlarmLiveData$2.c(lVar, obj);
            }
        });
        LiveData liveDataD3 = robotDetailViewModel.W3().D3();
        final yf0.l<DoNotDisturb, pf0.j> lVar2 = new yf0.l<DoNotDisturb, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$schedulesAlarmLiveData$2$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DoNotDisturb doNotDisturb) {
                invoke2(doNotDisturb);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DoNotDisturb doNotDisturb) {
                List<ScheduleRule> value;
                if (!doNotDisturb.getDoNotDisturb() || (value = mediatorLiveData.getValue()) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (ScheduleRule scheduleRule : value) {
                    if (doNotDisturb.getStartMin() < doNotDisturb.getEndMin()) {
                        int startMin = doNotDisturb.getStartMin();
                        int endMin = doNotDisturb.getEndMin();
                        int sMin = scheduleRule.getSMin();
                        boolean z11 = false;
                        if (startMin <= sMin && sMin <= endMin) {
                            z11 = true;
                        }
                        if (!z11) {
                            arrayList.add(scheduleRule);
                        }
                    } else if (scheduleRule.getSMin() > doNotDisturb.getEndMin() && scheduleRule.getSMin() < doNotDisturb.getStartMin()) {
                        arrayList.add(scheduleRule);
                    }
                }
                mediatorLiveData.postValue(arrayList);
            }
        };
        mediatorLiveData.addSource(liveDataD3, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.z5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$schedulesAlarmLiveData$2.d(lVar2, obj);
            }
        });
        return mediatorLiveData;
    }
}
