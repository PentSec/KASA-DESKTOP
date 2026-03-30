package com.tplink.iot.robot.setting.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecord;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecords;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotReportViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecords;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotReportViewModel$cleanRecordsLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<CleanRecords>> {
    final /* synthetic */ RobotReportViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotReportViewModel$cleanRecordsLiveData$2(RobotReportViewModel robotReportViewModel) {
        super(0);
        this.this$0 = robotReportViewModel;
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
    public final MediatorLiveData<CleanRecords> invoke() {
        final MediatorLiveData<CleanRecords> mediatorLiveData = new MediatorLiveData<>();
        final RobotReportViewModel robotReportViewModel = this.this$0;
        LiveData liveDataU3 = robotReportViewModel.w0().u3();
        final yf0.l<CleanRecords, pf0.j> lVar = new yf0.l<CleanRecords, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotReportViewModel$cleanRecordsLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CleanRecords cleanRecords) {
                invoke2(cleanRecords);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CleanRecords cleanRecords) {
                List<CleanRecord> recordList;
                if (robotReportViewModel.currentAreaUnit != -1) {
                    if (cleanRecords != null) {
                        cleanRecords.setAreaUnit(robotReportViewModel.currentAreaUnit);
                    }
                    if (cleanRecords != null && (recordList = cleanRecords.getRecordList()) != null) {
                        RobotReportViewModel robotReportViewModel2 = robotReportViewModel;
                        Iterator<T> it = recordList.iterator();
                        while (it.hasNext()) {
                            ((CleanRecord) it.next()).setAreaUnit(robotReportViewModel2.currentAreaUnit);
                        }
                    }
                }
                mediatorLiveData.postValue(cleanRecords);
            }
        };
        mediatorLiveData.addSource(liveDataU3, new Observer() { // from class: com.tplink.iot.robot.setting.viewmodel.e3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotReportViewModel$cleanRecordsLiveData$2.c(lVar, obj);
            }
        });
        LiveData liveDataS2 = robotReportViewModel.I1().S2();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotReportViewModel$cleanRecordsLiveData$2$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer areaUnit) {
                int i11 = robotReportViewModel.currentAreaUnit;
                if (areaUnit != null && i11 == areaUnit.intValue()) {
                    return;
                }
                RobotReportViewModel robotReportViewModel2 = robotReportViewModel;
                kotlin.jvm.internal.j.g(areaUnit, "areaUnit");
                robotReportViewModel2.currentAreaUnit = areaUnit.intValue();
                CleanRecords value = mediatorLiveData.getValue();
                if (value == null) {
                    return;
                }
                if (value.getAreaUnit() != areaUnit.intValue()) {
                    List<CleanRecord> recordList = value.getRecordList();
                    if (recordList != null) {
                        RobotReportViewModel robotReportViewModel3 = robotReportViewModel;
                        Iterator<T> it = recordList.iterator();
                        while (it.hasNext()) {
                            ((CleanRecord) it.next()).setAreaUnit(robotReportViewModel3.currentAreaUnit);
                        }
                    }
                    value.setAreaUnit(areaUnit.intValue());
                }
                mediatorLiveData.postValue(value);
            }
        };
        mediatorLiveData.addSource(liveDataS2, new Observer() { // from class: com.tplink.iot.robot.setting.viewmodel.f3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotReportViewModel$cleanRecordsLiveData$2.d(lVar2, obj);
            }
        });
        return mediatorLiveData;
    }
}
