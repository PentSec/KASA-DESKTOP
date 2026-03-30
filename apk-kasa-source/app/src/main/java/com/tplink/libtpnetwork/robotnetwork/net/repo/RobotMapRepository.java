package com.tplink.libtpnetwork.robotnetwork.net.repo;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotMapBundle;
import com.tplink.libtpnetwork.robotnetwork.common.EnumRobotTransportType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecordData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.GetCleanRecordExtraInfoParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleRequest;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleResponse;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapDataParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapInfoList;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPathData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPathParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.SetRobotMapInfoParams;
import com.tplink.libtpnetwork.robotnetwork.datamodel.StartUpdateMapDataParam;
import com.tplink.libtpnetwork.robotnetwork.exception.RobotException;
import com.tplink.libtpnetwork.robotnetwork.thingcloud.bean.ThingMapData;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotMapRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 m2\u00020\u0001:\u0002noB\u000f\u0012\u0006\u0010j\u001a\u00020i¢\u0006\u0004\bk\u0010lJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J,\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000b\u001a\u00020\nH\u0002J,\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002J\u0016\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J5\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u0004H\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\u0012\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0018\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u001f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010#\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010!J\b\u0010$\u001a\u00020\u0004H\u0014J\u0006\u0010%\u001a\u00020\u0004J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\r2\b\b\u0002\u0010\u0003\u001a\u00020\u0002J\u000e\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0006J\b\u0010*\u001a\u0004\u0018\u00010\u0006J2\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nJ\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\r2\u0006\u0010,\u001a\u00020\nJ\u000e\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020\u0002J\u000e\u00102\u001a\u0002002\u0006\u0010\u0007\u001a\u00020\nJ\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00020\rJ\u0010\u00106\u001a\u00020\u00042\b\u00105\u001a\u0004\u0018\u000104R\u001b\u0010;\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R!\u0010?\u001a\b\u0012\u0004\u0012\u00020&0\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\b=\u0010>R \u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001d0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR&\u0010E\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u001f0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010BR\u0018\u0010H\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010QR!\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u00108\u001a\u0004\bZ\u0010[R!\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00020]8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b^\u00108\u001a\u0004\b_\u0010`R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00060X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00060]8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010`¨\u0006p"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapRepository;", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotRepository;", "", "bySerial", "Lpf0/j;", "U2", "", "mapId", "mapHash", "forbidPassThrough", "", "pathStartPos", "b3", "Lze0/q;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPathData;", "Z2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Request;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/MultipleRequest;", "M2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Response;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/MultipleResponse;", "responses", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotMapBundle;", "N2", "restart", "k3", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "T2", "R2", "Ljava/util/concurrent/atomic/AtomicBoolean;", "w3", "Lio/reactivex/subjects/c;", "q3", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapRepository$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "A3", "onCleared", "H3", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapInfoList;", "r3", "newUsingMapId", "x3", "u3", "y3", "recordId", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecordData;", "l3", CurrentSmartMode.AUTO_MODE, "Lze0/a;", "E3", "O2", "B3", "Lcom/tplink/libtpnetwork/robotnetwork/thingcloud/bean/ThingMapData;", "thingMapData", "I3", "o", "Lpf0/f;", "n3", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "mIsGettingMapInfoList", "p", "o3", "()Lio/reactivex/subjects/c;", "mMapInfoListSubject", "", "q", "Ljava/util/Map;", "mIsGettingMapBundles", "r", "mMapBundleSubjects", "s", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapRepository$b;", "mMqttMapDataUpdateListener", "Lio/reactivex/disposables/b;", "t", "Lio/reactivex/disposables/b;", "mStartRefreshMapTimerDisposable", "u", "Z", "mRefreshMapTimerEnable", "v", "Ljava/lang/String;", "mCurAutoRefreshMapId", "w", "Ljava/lang/Integer;", "mCurAutoRefreshMapPathStartPos", "x", "mCurAutoRefreshMapHash", "Landroidx/lifecycle/MutableLiveData;", "y", "p3", "()Landroidx/lifecycle/MutableLiveData;", "mRobotAutoChangeMapLiveData", "Landroidx/lifecycle/LiveData;", "z", "t3", "()Landroidx/lifecycle/LiveData;", "robotAutoChangeMapLiveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroidx/lifecycle/MutableLiveData;", "mUsingMapIdLiveData", "B", "Landroidx/lifecycle/LiveData;", "v3", "usingMapIdLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "deviceContext", "<init>", "(Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "C", "a", "b", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMapRepository extends RobotRepository {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final MutableLiveData<String> mUsingMapIdLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final LiveData<String> usingMapIdLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mIsGettingMapInfoList;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMapInfoListSubject;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Map<String, AtomicBoolean> mIsGettingMapBundles;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Map<String, io.reactivex.subjects.c<RobotMapBundle>> mMapBundleSubjects;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private b mMqttMapDataUpdateListener;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mStartRefreshMapTimerDisposable;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean mRefreshMapTimerEnable;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private String mCurAutoRefreshMapId;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private Integer mCurAutoRefreshMapPathStartPos;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private String mCurAutoRefreshMapHash;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRobotAutoChangeMapLiveData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f robotAutoChangeMapLiveData;

    /* JADX INFO: compiled from: RobotMapRepository.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\t"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotMapRepository$b;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapData;", "mapData", "Lpf0/j;", "b", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotPathData;", "pathData", "a", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(RobotPathData robotPathData);

        void b(RobotMapData robotMapData);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotMapRepository(TPRobotDeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.mIsGettingMapInfoList = kotlin.b.b(new yf0.a<AtomicBoolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$mIsGettingMapInfoList$2
            @Override // yf0.a
            public final AtomicBoolean invoke() {
                return new AtomicBoolean(false);
            }
        });
        this.mMapInfoListSubject = kotlin.b.b(new yf0.a<PublishSubject<RobotMapInfoList>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$mMapInfoListSubject$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final PublishSubject<RobotMapInfoList> invoke() {
                return PublishSubject.x1();
            }
        });
        this.mIsGettingMapBundles = new LinkedHashMap();
        this.mMapBundleSubjects = new LinkedHashMap();
        this.mRobotAutoChangeMapLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$mRobotAutoChangeMapLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.robotAutoChangeMapLiveData = kotlin.b.b(new yf0.a<MutableLiveData<Boolean>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$robotAutoChangeMapLiveData$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final MutableLiveData<Boolean> invoke() {
                return this.this$0.p3();
            }
        });
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.mUsingMapIdLiveData = mutableLiveData;
        this.usingMapIdLiveData = mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean C3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e F3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Request<MultipleRequest> M2(String mapId, String mapHash, int pathStartPos) {
        return new Request<>(Method.MULTIPLE_REQUEST, new MultipleRequest(kotlin.collections.r.n(new Request(Method.GET_MAP_DATA, new RobotMapDataParams(mapId != null ? kotlin.text.s.k(mapId) : null, mapHash)), new Request(Method.GET_PATH_DATA, new RobotPathParams(pathStartPos)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotMapBundle N2(Response<MultipleResponse> responses) {
        List<Response<?>> responses2;
        RobotPathData robotPathData;
        RobotMapBundle robotMapBundle = new RobotMapBundle(null, null, 3, null);
        MultipleResponse result = responses.getResult();
        if (result != null) {
            MultipleResponse multipleResponse = responses.isSuccess() ? result : null;
            if (multipleResponse != null && (responses2 = multipleResponse.getResponses()) != null) {
                Iterator<T> it = responses2.iterator();
                while (it.hasNext()) {
                    Response response = (Response) it.next();
                    String method = response.getMethod();
                    if (kotlin.jvm.internal.j.c(method, Method.GET_MAP_DATA.getValue())) {
                        RobotMapData robotMapData = (RobotMapData) e90.g.p(response.getResult(), RobotMapData.class);
                        if (robotMapData != null) {
                            robotMapBundle.setMapData(robotMapData);
                        }
                    } else if (kotlin.jvm.internal.j.c(method, Method.GET_PATH_DATA.getValue()) && (robotPathData = (RobotPathData) e90.g.p(response.getResult(), RobotPathData.class)) != null) {
                        robotMapBundle.setPathData(robotPathData);
                    }
                }
            }
        }
        return robotMapBundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e P2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void R2() {
        io.reactivex.disposables.b bVar = this.mStartRefreshMapTimerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        ze0.q<Long> qVarF1 = ze0.q.f1(5L, TimeUnit.SECONDS);
        final RobotMapRepository$createAutoRefreshMapTimer$1 robotMapRepository$createAutoRefreshMapTimer$1 = new RobotMapRepository$createAutoRefreshMapTimer$1(this);
        this.mStartRefreshMapTimerDisposable = qVarF1.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.o2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.S2(robotMapRepository$createAutoRefreshMapTimer$1, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T2() {
        qb0.a.d("RobotMapRepository", "disableAutoRefreshMapTimer() \n mStartRefreshMapTimerDisposable = " + this.mStartRefreshMapTimerDisposable);
        this.mRefreshMapTimerEnable = false;
        io.reactivex.disposables.b bVar = this.mStartRefreshMapTimerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U2(final boolean z11) {
        final Request request = new Request(Method.GET_MAP_INFO, (Object) null);
        ze0.q qVarR0 = ze0.q.h0(Boolean.TRUE).R0(jf0.a.c());
        final yf0.l<Boolean, Boolean> lVar = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$doGetMapInfoList$1
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(!this.this$0.n3().get());
            }
        };
        ze0.q qVarN = qVarR0.N(new df0.n() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.p2
            @Override // df0.n
            public final boolean test(Object obj) {
                return RobotMapRepository.V2(lVar, obj);
            }
        });
        final yf0.l<Boolean, ze0.t<? extends Response<RobotMapInfoList>>> lVar2 = new yf0.l<Boolean, ze0.t<? extends Response<RobotMapInfoList>>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$doGetMapInfoList$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Response<RobotMapInfoList>> invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.n3().set(true);
                return this.this$0.r0(request, RobotMapInfoList.class, null, z11);
            }
        };
        ze0.q qVarK = qVarN.P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.q2
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapRepository.W2(lVar2, obj);
            }
        }).k(e90.g.g());
        final yf0.l<RobotMapInfoList, pf0.j> lVar3 = new yf0.l<RobotMapInfoList, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$doGetMapInfoList$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotMapInfoList robotMapInfoList) {
                invoke2(robotMapInfoList);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotMapInfoList robotMapInfoList) {
                this.this$0.n3().set(false);
                this.this$0.o3().onNext(robotMapInfoList);
                this.this$0.mUsingMapIdLiveData.postValue(String.valueOf(robotMapInfoList.getUsingMapId()));
            }
        };
        ze0.q qVarG = qVarK.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.r2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.X2(lVar3, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar4 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$doGetMapInfoList$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) throws Throwable {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) throws Throwable {
                this.this$0.n3().set(false);
                qb0.a.g("RobotMapRepository", it, "doGetMapInfoList() failed", new Object[0]);
                kotlin.jvm.internal.j.g(it, "it");
                throw it;
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.s2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.Y2(lVar4, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t W2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y2(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<RobotPathData> Z2(final int pathStartPos) {
        ze0.q qVarK = q0(new Request(Method.GET_PATH_DATA, new RobotPathParams(pathStartPos)), RobotPathData.class, null).k(e90.g.g());
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$doGetPathData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotMapRepository", th2, "doGetPathData(" + pathStartPos + ") failed", new Object[0]);
            }
        };
        ze0.q<RobotPathData> qVarE = qVarK.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.c3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.a3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "pathStartPos: Int): Obse…s) failed\")\n            }");
        return qVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b3(final String str, final String str2, final boolean z11, final int i11) {
        final Request<MultipleRequest> requestM2 = M2(str, str2, i11);
        ze0.q qVarO0 = ze0.q.h0(Boolean.TRUE).R0(jf0.a.c()).o0(jf0.a.c());
        final yf0.l<Boolean, Boolean> lVar = new yf0.l<Boolean, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$doRequestRobotMapData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(!this.this$0.w3(str).get());
            }
        };
        ze0.q qVarN = qVarO0.N(new df0.n() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.t2
            @Override // df0.n
            public final boolean test(Object obj) {
                return RobotMapRepository.i3(lVar, obj);
            }
        });
        final yf0.l<Boolean, ze0.t<? extends Response<MultipleResponse>>> lVar2 = new yf0.l<Boolean, ze0.t<? extends Response<MultipleResponse>>>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$doRequestRobotMapData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Response<MultipleResponse>> invoke(Boolean it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.w3(str).set(true);
                return this.this$0.n0(requestM2, EnumRobotTransportType.LOCAL);
            }
        };
        ze0.q qVarK = qVarN.P(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.u2
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapRepository.j3(lVar2, obj);
            }
        }).q0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.v2
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapRepository.c3(this.f71054a, z11, requestM2, str, str2, i11, (Throwable) obj);
            }
        }).k(e90.g.i(requestM2));
        final yf0.l<Response<MultipleResponse>, pf0.j> lVar3 = new yf0.l<Response<MultipleResponse>, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$doRequestRobotMapData$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Response<MultipleResponse> response) {
                invoke2(response);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<MultipleResponse> responses) {
                io.reactivex.subjects.c cVarQ3 = this.this$0.q3(str);
                RobotMapRepository robotMapRepository = this.this$0;
                kotlin.jvm.internal.j.g(responses, "responses");
                cVarQ3.onNext(robotMapRepository.N2(responses));
                this.this$0.w3(str).set(false);
            }
        };
        ze0.q qVarB = qVarK.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.w2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.f3(lVar3, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.x2
            @Override // df0.a
            public final void run() {
                RobotMapRepository.g3(this.f71074a, str);
            }
        });
        final RobotMapRepository$doRequestRobotMapData$6 robotMapRepository$doRequestRobotMapData$6 = new RobotMapRepository$doRequestRobotMapData$6(this, str, i11);
        qVarB.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.y2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.h3(robotMapRepository$doRequestRobotMapData$6, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.q c3(final RobotMapRepository this$0, boolean z11, Request requests, final String str, final String str2, final int i11, Throwable throwable) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(requests, "$requests");
        kotlin.jvm.internal.j.h(throwable, "throwable");
        if (!this$0.tryRemote(throwable)) {
            return ze0.q.L(throwable);
        }
        this$0.O();
        if (z11) {
            this$0.k3(false, str, str2, Integer.valueOf(i11));
            return ze0.q.L(new RobotException(-4, "PASS THROUGH FORBID"));
        }
        ze0.q<Response<MultipleResponse>> qVarM0 = this$0.m0(requests);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$doRequestRobotMapData$3$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.T2();
            }
        };
        ze0.q<Response<MultipleResponse>> qVarH = qVarM0.H(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.a3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.d3(lVar, obj);
            }
        });
        final yf0.l<Response<MultipleResponse>, pf0.j> lVar2 = new yf0.l<Response<MultipleResponse>, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$doRequestRobotMapData$3$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                this.this$0.k3(true, str, str2, Integer.valueOf(i11));
            }
        };
        return qVarH.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.b3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.e3(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g3(RobotMapRepository this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.w3(str).set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t j3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k3(boolean restart, String mapId, String mapHash, Integer pathStartPos) {
        this.mRefreshMapTimerEnable = true;
        if (mapId != null) {
            this.mCurAutoRefreshMapId = mapId;
        }
        if (pathStartPos != null) {
            this.mCurAutoRefreshMapPathStartPos = Integer.valueOf(pathStartPos.intValue());
        }
        if (mapHash != null) {
            this.mCurAutoRefreshMapHash = mapHash;
        }
        if (!restart) {
            io.reactivex.disposables.b bVar = this.mStartRefreshMapTimerDisposable;
            if ((bVar == null || bVar.isDisposed()) ? false : true) {
                return;
            }
        }
        R2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AtomicBoolean n3() {
        return (AtomicBoolean) this.mIsGettingMapInfoList.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.reactivex.subjects.c<RobotMapInfoList> o3() {
        Object value = this.mMapInfoListSubject.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mMapInfoListSubject>(...)");
        return (io.reactivex.subjects.c) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Boolean> p3() {
        return (MutableLiveData) this.mRobotAutoChangeMapLiveData.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.reactivex.subjects.c<RobotMapBundle> q3(String mapId) {
        if (mapId == null) {
            mapId = "";
        }
        io.reactivex.subjects.c<RobotMapBundle> cVar = this.mMapBundleSubjects.get(mapId);
        if (cVar != null) {
            return cVar;
        }
        PublishSubject it = PublishSubject.x1();
        Map<String, io.reactivex.subjects.c<RobotMapBundle>> map = this.mMapBundleSubjects;
        kotlin.jvm.internal.j.g(it, "it");
        map.put(mapId, it);
        kotlin.jvm.internal.j.g(it, "run {\n            Publis…t\n            }\n        }");
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AtomicBoolean w3(String mapId) {
        if (mapId == null) {
            mapId = "";
        }
        AtomicBoolean atomicBoolean = this.mIsGettingMapBundles.get(mapId);
        if (atomicBoolean != null) {
            return atomicBoolean;
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        this.mIsGettingMapBundles.put(mapId, atomicBoolean2);
        return atomicBoolean2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z3(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void A3(b bVar) {
        this.mMqttMapDataUpdateListener = bVar;
    }

    public final ze0.q<Boolean> B3() {
        ze0.q qVarK = p0(new Request(Method.START_UPDATE_MAP_DATA, new StartUpdateMapDataParam(true)), Void.class).k(e90.g.j());
        final RobotMapRepository$startUpdateMapData$1 robotMapRepository$startUpdateMapData$1 = new yf0.l<Response<Void>, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$startUpdateMapData$1
            @Override // yf0.l
            public final Boolean invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.z2
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapRepository.C3(robotMapRepository$startUpdateMapData$1, obj);
            }
        });
        final RobotMapRepository$startUpdateMapData$2 robotMapRepository$startUpdateMapData$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$startUpdateMapData$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotMapRepository", th2, "startUpdateMapData() failed", new Object[0]);
            }
        };
        ze0.q<Boolean> qVarE = qVarI0.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.d3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.D3(robotMapRepository$startUpdateMapData$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "postSingle(request, Void…() failed\")\n            }");
        return qVarE;
    }

    public final ze0.a E3(final boolean auto) {
        ze0.q qVarK = p0(new Request(Method.SET_MAP_INFO, new SetRobotMapInfoParams(null, Boolean.valueOf(auto), null, 5, null)), Void.class).k(e90.g.j());
        final yf0.l<Response<Void>, ze0.e> lVar = new yf0.l<Response<Void>, ze0.e>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$switchAutoChangeRobotMap$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.p3().postValue(Boolean.valueOf(auto));
                return ze0.a.e();
            }
        };
        ze0.a aVarT = qVarK.T(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.e3
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapRepository.F3(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$switchAutoChangeRobotMap$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                Boolean value = this.this$0.t3().getValue();
                if (value != null) {
                    this.this$0.p3().postValue(value);
                }
                qb0.a.g("RobotMapRepository", th2, "switchAutoChangeRobotMap() failed", new Object[0]);
            }
        };
        ze0.a aVarM = aVarT.m(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.f3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.G3(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun switchAutoChangeRobo…led\")\n            }\n    }");
        return aVarM;
    }

    public final void H3() {
        v0();
        T2();
    }

    public final void I3(ThingMapData thingMapData) {
        com.google.gson.h data;
        String mapHash;
        String strValueOf;
        b bVar;
        qb0.a.d("mapTopic: onThingMapDownloadUpdate", xc0.b.i(thingMapData));
        if (thingMapData == null || (data = thingMapData.getData()) == null) {
            return;
        }
        int type = thingMapData.getType();
        if (type != 0) {
            if (type != 2) {
                return;
            }
            RobotPathData it = (RobotPathData) xc0.b.c(data, RobotPathData.class);
            if (it != null && (bVar = this.mMqttMapDataUpdateListener) != null) {
                kotlin.jvm.internal.j.g(it, "it");
                bVar.a(it);
            }
            if (this.mRefreshMapTimerEnable) {
                k3(true, null, null, null);
                return;
            }
            return;
        }
        RobotMapData it2 = (RobotMapData) xc0.b.c(data, RobotMapData.class);
        if (it2 != null) {
            b bVar2 = this.mMqttMapDataUpdateListener;
            if (bVar2 != null) {
                kotlin.jvm.internal.j.g(it2, "it");
                bVar2.b(it2);
            }
            strValueOf = String.valueOf(it2.getMapId());
            mapHash = it2.getMapHash();
        } else {
            mapHash = null;
            strValueOf = null;
        }
        if (this.mRefreshMapTimerEnable) {
            k3(true, strValueOf, mapHash, null);
        }
    }

    public final ze0.a O2(int mapId) {
        ze0.q qVarK = p0(new Request(Method.SET_MAP_INFO, new SetRobotMapInfoParams(Integer.valueOf(mapId), null, null, 6, null)), Void.class).k(e90.g.j());
        final RobotMapRepository$changeRobotMap$1 robotMapRepository$changeRobotMap$1 = new yf0.l<Response<Void>, ze0.e>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$changeRobotMap$1
            @Override // yf0.l
            public final ze0.e invoke(Response<Void> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return ze0.a.e();
            }
        };
        ze0.a aVarT = qVarK.T(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.j3
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotMapRepository.P2(robotMapRepository$changeRobotMap$1, obj);
            }
        });
        final RobotMapRepository$changeRobotMap$2 robotMapRepository$changeRobotMap$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$changeRobotMap$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotMapRepository", th2, "changeRobotMap() failed", new Object[0]);
            }
        };
        ze0.a aVarM = aVarT.m(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.k3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.Q2(robotMapRepository$changeRobotMap$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "postSingle(request, Void…() failed\")\n            }");
        return aVarM;
    }

    public final ze0.q<CleanRecordData> l3(int recordId) {
        ze0.q qVarK = p0(new Request(Method.GET_CLEAN_RECORD_EXTRA_INFO, new GetCleanRecordExtraInfoParams(recordId)), CleanRecordData.class).k(e90.g.g());
        final RobotMapRepository$getCleanRecordMapData$1 robotMapRepository$getCleanRecordMapData$1 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$getCleanRecordMapData$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.g("RobotMapRepository", th2, "getCleanRecordMapData() failed", new Object[0]);
            }
        };
        ze0.q<CleanRecordData> qVarE = qVarK.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.g3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.m3(robotMapRepository$getCleanRecordMapData$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "postSingle(request, Clea…() failed\")\n            }");
        return qVarE;
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.net.repo.RobotThingBaseRepository, com.tplink.libtpnetwork.robotnetwork.net.repo.RobotBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        super.onCleared();
        H3();
        this.mMapBundleSubjects.clear();
        this.mIsGettingMapBundles.clear();
    }

    public final ze0.q<RobotMapInfoList> r3(final boolean bySerial) {
        ze0.q<RobotMapInfoList> qVarO0 = o3().W0(1L).o0(jf0.a.c());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$getMapInfoList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.U2(bySerial);
            }
        };
        ze0.q<RobotMapInfoList> qVarH = qVarO0.H(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.h3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.s3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarH, "fun getMapInfoList(bySer…rial)\n            }\n    }");
        return qVarH;
    }

    public final LiveData<Boolean> t3() {
        return (LiveData) this.robotAutoChangeMapLiveData.getValue();
    }

    public final String u3() {
        return this.usingMapIdLiveData.getValue();
    }

    public final LiveData<String> v3() {
        return this.usingMapIdLiveData;
    }

    public final void x3(String newUsingMapId) {
        kotlin.jvm.internal.j.h(newUsingMapId, "newUsingMapId");
        this.mUsingMapIdLiveData.postValue(newUsingMapId);
    }

    public final ze0.q<RobotMapBundle> y3(final String mapId, final String mapHash, final boolean forbidPassThrough, final int pathStartPos) {
        ze0.q<RobotMapBundle> qVarO0 = q3(mapId).W0(1L).o0(jf0.a.c());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$requestRobotMapData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.b3(mapId, mapHash, forbidPassThrough, pathStartPos);
            }
        };
        ze0.q<RobotMapBundle> qVarH = qVarO0.H(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.i3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository.z3(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarH, "fun requestRobotMapData(…tPos)\n            }\n    }");
        return qVarH;
    }
}
