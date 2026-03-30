package com.tplink.iot.robot.mapmanage.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotMapManageViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/MediatorLiveData;", "", "Lcu/e;", "invoke", "()Landroidx/lifecycle/MediatorLiveData;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotMapManageViewModel$mMapListLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<List<? extends cu.e>>> {
    final /* synthetic */ RobotMapManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotMapManageViewModel$mMapListLiveData$2(RobotMapManageViewModel robotMapManageViewModel) {
        super(0);
        this.this$0 = robotMapManageViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // yf0.a
    public final MediatorLiveData<List<? extends cu.e>> invoke() {
        final MediatorLiveData<List<? extends cu.e>> mediatorLiveData = new MediatorLiveData<>();
        final RobotMapManageViewModel robotMapManageViewModel = this.this$0;
        LiveData liveDataV3 = robotMapManageViewModel.r1().v3();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.RobotMapManageViewModel$mMapListLiveData$2$1$1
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
                Object next;
                List<cu.e> list = robotMapManageViewModel.mMapShortcutList;
                if (list != null) {
                    MediatorLiveData<List<cu.e>> mediatorLiveData2 = mediatorLiveData;
                    List<cu.e> list2 = list;
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (kotlin.jvm.internal.j.c(((cu.e) next).getMapId(), str)) {
                                break;
                            }
                        }
                    }
                    cu.e eVar = (cu.e) next;
                    if (eVar != null) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            ((cu.e) it2.next()).h(false);
                        }
                        eVar.h(true);
                    }
                    mediatorLiveData2.postValue(list);
                }
            }
        };
        mediatorLiveData.addSource(liveDataV3, new Observer() { // from class: com.tplink.iot.robot.mapmanage.viewmodel.t0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotMapManageViewModel$mMapListLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
