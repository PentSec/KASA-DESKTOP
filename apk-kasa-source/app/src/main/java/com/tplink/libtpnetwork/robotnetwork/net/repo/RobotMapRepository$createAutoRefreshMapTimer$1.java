package com.tplink.libtpnetwork.robotnetwork.net.repo;

import com.tplink.libtpnetwork.robotnetwork.bean.RobotMapBundle;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleRequest;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleResponse;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPathData;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotMapRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Long;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotMapRepository$createAutoRefreshMapTimer$1 extends Lambda implements yf0.l<Long, pf0.j> {
    final /* synthetic */ RobotMapRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotMapRepository$createAutoRefreshMapTimer$1(RobotMapRepository robotMapRepository) {
        super(1);
        this.this$0 = robotMapRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
        invoke2(l11);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Long l11) {
        Integer num;
        qb0.a.d("RobotMapRepository", "createAutoRefreshMapTimer() -> doOnNext \n mStartRefreshMapTimerDisposable = " + this.this$0.mStartRefreshMapTimerDisposable);
        String str = this.this$0.mCurAutoRefreshMapId;
        if (str == null || (num = this.this$0.mCurAutoRefreshMapPathStartPos) == null) {
            return;
        }
        int iIntValue = num.intValue();
        RobotMapRepository robotMapRepository = this.this$0;
        Request<MultipleRequest> requestM2 = robotMapRepository.M2(str, robotMapRepository.mCurAutoRefreshMapHash, iIntValue);
        ze0.q<R> qVarK = this.this$0.m0(requestM2).k(e90.g.i(requestM2));
        final RobotMapRepository robotMapRepository2 = this.this$0;
        final yf0.l<Response<MultipleResponse>, pf0.j> lVar = new yf0.l<Response<MultipleResponse>, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$createAutoRefreshMapTimer$1.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Response<MultipleResponse> response) {
                invoke2(response);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<MultipleResponse> response) {
                RobotMapRepository robotMapRepository3 = robotMapRepository2;
                kotlin.jvm.internal.j.g(response, "response");
                RobotMapBundle robotMapBundleN2 = robotMapRepository3.N2(response);
                RobotMapRepository.b bVar = robotMapRepository2.mMqttMapDataUpdateListener;
                if (bVar != null) {
                    RobotMapData mapData = robotMapBundleN2.getMapData();
                    if (mapData != null) {
                        bVar.b(mapData);
                    }
                    RobotPathData pathData = robotMapBundleN2.getPathData();
                    if (pathData != null) {
                        bVar.a(pathData);
                    }
                }
            }
        };
        qVarK.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.l3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository$createAutoRefreshMapTimer$1.b(lVar, obj);
            }
        }).L0();
    }
}
