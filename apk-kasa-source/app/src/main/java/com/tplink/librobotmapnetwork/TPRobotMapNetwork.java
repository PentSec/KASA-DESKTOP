package com.tplink.librobotmapnetwork;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotMapBundle;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecordData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapInfoList;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPathData;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository;
import df0.g;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import kotlin.text.s;
import yf0.l;
import ze0.q;
import ze0.r;
import ze0.t;

/* JADX INFO: compiled from: TPRobotMapNetwork.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 82\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010&\u001a\u00020\u0012¢\u0006\u0004\b6\u00107J\u001e\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0006\u0010\u0011\u001a\u00020\tJ\u0010\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J&\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0002J2\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001e\u001a\u00020\tJ\u0006\u0010\u001f\u001a\u00020\tJ\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00042\u0006\u0010 \u001a\u00020\u001aJ\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\b\u0010$\u001a\u0004\u0018\u00010\u0012R\u0014\u0010&\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010%R\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010'R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00069"}, d2 = {"Lcom/tplink/librobotmapnetwork/TPRobotMapNetwork;", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapRepository$b;", "", "bySerial", "Lze0/q;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapInfo;", "q", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "u", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapData;", "mapData", "b", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPathData;", "pathData", "a", "i", "", "mapId", "Lze0/a;", "h", "useCache", "m", "mapHash", "forbidPassThrough", "", "pathStartPos", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotMapBundle;", "s", "v", "w", "recordId", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecordData;", "j", "l", "o", "Ljava/lang/String;", "mDeviceIdMD5", "Ljava/util/List;", "mMapInfoList", "Landroidx/lifecycle/LiveData;", "c", "Landroidx/lifecycle/LiveData;", "p", "()Landroidx/lifecycle/LiveData;", "usingMapIdLiveData", "d", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapRepository$b;", "mMqttMapDataUpdateListener", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapRepository;", "k", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapRepository;", "mRobotMapRepository", "<init>", "(Ljava/lang/String;)V", "e", "libtprobotmapnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TPRobotMapNetwork implements RobotMapRepository.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<RobotMapInfo> mMapInfoList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LiveData<String> usingMapIdLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private RobotMapRepository.b mMqttMapDataUpdateListener;

    public TPRobotMapNetwork(String mDeviceIdMD5) {
        j.h(mDeviceIdMD5, "mDeviceIdMD5");
        this.mDeviceIdMD5 = mDeviceIdMD5;
        this.usingMapIdLiveData = k().v3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotMapRepository k() {
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarD = d.d(TPIoTClientManager.I1(this.mDeviceIdMD5), RobotMapRepository.class);
        RobotMapRepository robotMapRepository = (RobotMapRepository) bVarD;
        robotMapRepository.A3(this);
        j.g(bVarD, "create(\n            TPIo…obotMapNetwork)\n        }");
        return robotMapRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(TPRobotMapNetwork this$0, r emitter) {
        j.h(this$0, "this$0");
        j.h(emitter, "emitter");
        List<RobotMapInfo> list = this$0.mMapInfoList;
        if (list != null) {
            emitter.onNext(CollectionsKt___CollectionsKt.o0(list));
        }
        emitter.onComplete();
    }

    private final q<List<RobotMapInfo>> q(boolean bySerial) {
        q<RobotMapInfoList> qVarR3 = k().r3(bySerial);
        final l<RobotMapInfoList, t<? extends List<? extends RobotMapInfo>>> lVar = new l<RobotMapInfoList, t<? extends List<? extends RobotMapInfo>>>() { // from class: com.tplink.librobotmapnetwork.TPRobotMapNetwork$requestMapListInfo$1

            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            public static final class a<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t11, T t12) {
                    Long mapTimestamp = ((RobotMapInfo) t12).getMapTimestamp();
                    Long lValueOf = Long.valueOf(mapTimestamp != null ? mapTimestamp.longValue() : 0L);
                    Long mapTimestamp2 = ((RobotMapInfo) t11).getMapTimestamp();
                    return rf0.b.a(lValueOf, Long.valueOf(mapTimestamp2 != null ? mapTimestamp2.longValue() : 0L));
                }
            }

            {
                super(1);
            }

            @Override // yf0.l
            public final t<? extends List<RobotMapInfo>> invoke(RobotMapInfoList result) {
                List listI0;
                j.h(result, "result");
                List<RobotMapInfo> mapInfoList = result.getMapInfoList();
                if (mapInfoList != null && (listI0 = CollectionsKt___CollectionsKt.i0(mapInfoList, new a())) != null) {
                    this.this$0.mMapInfoList = listI0;
                    q qVarH0 = q.h0(listI0);
                    if (qVarH0 != null) {
                        return qVarH0;
                    }
                }
                return q.L(new Exception("RobotMapInfoList.mapInfoList is NULL!"));
            }
        };
        q qVarP = qVarR3.P(new df0.l() { // from class: com.tplink.librobotmapnetwork.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return TPRobotMapNetwork.r(lVar, obj);
            }
        });
        j.g(qVarP, "private fun requestMapLi…    }\n            }\n    }");
        return qVarP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t r(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository.b
    public void a(RobotPathData pathData) {
        j.h(pathData, "pathData");
        RobotMapRepository.b bVar = this.mMqttMapDataUpdateListener;
        if (bVar != null) {
            bVar.a(pathData);
        }
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository.b
    public void b(RobotMapData mapData) {
        j.h(mapData, "mapData");
        String strU3 = k().u3();
        if (strU3 != null) {
            String strValueOf = String.valueOf(mapData.getMapId());
            if (!j.c(strU3, strValueOf)) {
                k().x3(strValueOf);
            }
        }
        RobotMapRepository.b bVar = this.mMqttMapDataUpdateListener;
        if (bVar != null) {
            bVar.b(mapData);
        }
    }

    public final ze0.a h(String mapId) {
        Integer numK;
        if (mapId != null && (numK = s.k(mapId)) != null) {
            ze0.a aVarO2 = k().O2(numK.intValue());
            if (aVarO2 != null) {
                return aVarO2;
            }
        }
        ze0.a aVarP = ze0.a.p(new Exception("Params mapId " + mapId + " is invalid!"));
        j.g(aVarP, "error(Exception(\"Params …pId $mapId is invalid!\"))");
        return aVarP;
    }

    public final void i() {
        this.mMapInfoList = null;
        TPRobotDeviceContext tPRobotDeviceContextI1 = TPIoTClientManager.I1(this.mDeviceIdMD5);
        if (tPRobotDeviceContextI1 != null) {
            d.i(tPRobotDeviceContextI1);
        }
    }

    public final q<CleanRecordData> j(int recordId) {
        return k().l3(recordId);
    }

    public final List<RobotMapInfo> l() {
        return this.mMapInfoList;
    }

    public final q<List<RobotMapInfo>> m(boolean useCache, boolean bySerial) {
        q qVarR0 = q.o(new ze0.s() { // from class: com.tplink.librobotmapnetwork.a
            @Override // ze0.s
            public final void subscribe(r rVar) {
                TPRobotMapNetwork.n(this.f65853a, rVar);
            }
        }).R0(jf0.a.c());
        if (!useCache) {
            return q(bySerial);
        }
        q<List<RobotMapInfo>> qVarL = q.l(qVarR0, q(bySerial));
        j.g(qVarL, "{\n            Observable…Info(bySerial))\n        }");
        return qVarL;
    }

    public final String o() {
        return k().u3();
    }

    public final LiveData<String> p() {
        return this.usingMapIdLiveData;
    }

    public final q<RobotMapBundle> s(final String mapId, String mapHash, boolean forbidPassThrough, int pathStartPos) {
        q<RobotMapBundle> qVarY3 = k().y3(mapId, mapHash, forbidPassThrough, pathStartPos);
        final l<RobotMapBundle, pf0.j> lVar = new l<RobotMapBundle, pf0.j>() { // from class: com.tplink.librobotmapnetwork.TPRobotMapNetwork$requestRobotMapData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotMapBundle robotMapBundle) {
                invoke2(robotMapBundle);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotMapBundle robotMapBundle) {
                RobotMapData mapData = robotMapBundle.getMapData();
                if (mapData != null) {
                    TPRobotMapNetwork tPRobotMapNetwork = this.this$0;
                    String str = mapId;
                    va0.b.f91293a.c("TPRobotMapNetwork", "requestRobotMapData done: \n Old using map id = " + tPRobotMapNetwork.k().u3() + " \n New using map id = " + mapData.getMapId());
                    String strU3 = tPRobotMapNetwork.k().u3();
                    if (strU3 != null) {
                        String strValueOf = String.valueOf(mapData.getMapId());
                        if (str != null || j.c(strU3, strValueOf)) {
                            return;
                        }
                        tPRobotMapNetwork.k().x3(strValueOf);
                    }
                }
            }
        };
        q<RobotMapBundle> qVarG = qVarY3.G(new g() { // from class: com.tplink.librobotmapnetwork.c
            @Override // df0.g
            public final void accept(Object obj) {
                TPRobotMapNetwork.t(lVar, obj);
            }
        });
        j.g(qVarG, "fun requestRobotMapData(…        }\n        }\n    }");
        return qVarG;
    }

    public final void u(RobotMapRepository.b bVar) {
        this.mMqttMapDataUpdateListener = bVar;
    }

    public final void v() {
        k().B3().L0();
    }

    public final void w() {
        g80.j.j();
        k().H3();
    }
}
