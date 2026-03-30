package ra0;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import com.tplink.librobotmapnetwork.TPRobotMapNetwork;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotMapBundle;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecordData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPathData;
import com.tplink.libtpnetwork.robotnetwork.exception.RobotException;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository;
import com.tplink.libtprobotmapcommon.enumclass.RobotIconState;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapAngle;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapEditOperation;
import com.tplink.libtprobotmapcommon.enumclass.RobotMapViewItem;
import com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean;
import com.tplink.libtprobotmapcommon.model.RobotMapThumbnail;
import com.tplink.libtprobotmapcommon.model.RobotMapViewLayoutParams;
import com.tplink.libtprobotmapcommon.model.RobotPathInfo;
import com.tplink.libtprobotmapcommon.model.RobotRoomInfo;
import com.tplink.libtprobotmapcommon.model.viewitem.RoomDrawableBean;
import com.tplink.libtprobotmaprender.TPRobotMapRender;
import com.tplink.libtprobotmapstore.TPRobotMapStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import sa0.RobotCleanRoomInfo;
import sa0.SplitRoomOperationInfo;
import za0.RobotMapDrawableStoreBean;

/* JADX INFO: compiled from: TPRobotMapUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class f0 implements RobotMapRepository.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TPRobotMapNetwork f87833a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.disposables.b f87836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.disposables.b f87837e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ua0.e f87842j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f87838f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private xa0.c f87839g = xa0.a.f92672a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f87840h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f87841i = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TPRobotMapRender f87834b = new TPRobotMapRender();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TPRobotMapStore f87835c = new TPRobotMapStore();

    public f0(@NonNull String str) {
        this.f87833a = new TPRobotMapNetwork(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e A0(ViewGroup viewGroup, RobotMapDrawableBean robotMapDrawableBean) throws Exception {
        this.f87834b.j(viewGroup, robotMapDrawableBean, null);
        return ze0.a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(int i11, RobotMapDrawableBean robotMapDrawableBean) throws Exception {
        this.f87835c.r(i11, robotMapDrawableBean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t C0(String str, RobotMapBundle robotMapBundle) throws Exception {
        RobotMapData mapData = robotMapBundle.getMapData();
        RobotPathData pathData = robotMapBundle.getPathData();
        RobotMapDrawableBean robotMapDrawableBeanE = this.f87835c.e(str);
        if (pathData != null) {
            this.f87835c.t(pathData.getPathId(), O0(pathData), pathData.getStartPos());
        }
        if (mapData == null) {
            return ze0.q.L(new Exception("RobotMapBundle.mapData is NULL!"));
        }
        RobotMapDrawableBean robotMapDrawableBeanM0 = M0(mapData, robotMapDrawableBeanE);
        if (robotMapDrawableBeanM0 != null) {
            N0(robotMapDrawableBeanM0, this.f87835c.o(), this.f87835c.p());
            p1(str, robotMapDrawableBeanM0, mapData.getMapHash());
        }
        return robotMapDrawableBeanM0 != null ? ze0.q.h0(robotMapDrawableBeanM0) : ze0.q.K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(Throwable th2) throws Exception {
        if ((th2 instanceof RobotException) && ((RobotException) th2).getErrorCode() == -3016) {
            this.f87835c.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean E0(Long l11) throws Exception {
        return !this.f87838f.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t F0(Long l11) throws Exception {
        this.f87838f.set(true);
        return this.f87835c.l(this.f87840h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G0(ze0.v vVar) {
        this.f87838f.set(false);
        vVar.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H0(ViewGroup viewGroup, ua0.d dVar, RobotMapDrawableStoreBean robotMapDrawableStoreBean) throws Exception {
        this.f87838f.set(false);
        L(viewGroup, robotMapDrawableStoreBean.getDrawableBean());
        dVar.x7(viewGroup, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0(Throwable th2) throws Exception {
        this.f87838f.set(false);
        va0.b.f91293a.e("TPRobotMapUtil", "startDrawRobotMap failed", th2);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0(Long l11) throws Exception {
        Q0().C();
    }

    @MainThread
    private void L(@NonNull ViewGroup viewGroup, @NonNull RobotMapDrawableBean robotMapDrawableBean) {
        M(viewGroup, robotMapDrawableBean, null, null);
    }

    private void L0(@Nullable RobotMapDrawableBean robotMapDrawableBean, boolean z11) {
        ua0.e eVar = this.f87842j;
        if (eVar != null) {
            if (robotMapDrawableBean != null) {
                eVar.v3(robotMapDrawableBean.y0(), robotMapDrawableBean.A0());
            } else if (z11) {
                eVar.v3(false, false);
            }
        }
    }

    @MainThread
    private void M(@NonNull ViewGroup viewGroup, @NonNull RobotMapDrawableBean robotMapDrawableBean, @Nullable List<RobotMapViewItem> list, @Nullable List<ua0.c> list2) {
        this.f87834b.o(viewGroup, robotMapDrawableBean, list);
        this.f87834b.a(viewGroup, list2);
    }

    private RobotMapDrawableBean M0(@NonNull RobotMapData robotMapData, @Nullable RobotMapDrawableBean robotMapDrawableBean) {
        return wa0.a.f92047a.j(robotMapData, this.f87839g, this.f87841i, robotMapDrawableBean);
    }

    private ze0.q<RobotMapDrawableBean> N(int i11) {
        RobotMapDrawableBean robotMapDrawableBeanG = this.f87835c.g(i11);
        return robotMapDrawableBeanG != null ? ze0.q.h0(robotMapDrawableBeanG) : S0(i11);
    }

    private void N0(@NonNull RobotMapDrawableBean robotMapDrawableBean, @Nullable String str, @Nullable List<RobotPathInfo> list) {
        wa0.a.f92047a.k(robotMapDrawableBean, str, list, this.f87839g, this.f87841i);
    }

    @Nullable
    private List<RobotCleanRoomInfo> O(@NonNull Context context, @Nullable RobotMapDrawableBean robotMapDrawableBean) {
        if (robotMapDrawableBean == null || robotMapDrawableBean.B() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (RoomDrawableBean roomDrawableBean : robotMapDrawableBean.B()) {
            if (roomDrawableBean.getMCleanConfig() != null) {
                arrayList.add(new RobotCleanRoomInfo(roomDrawableBean.getMRoomId(), roomDrawableBean.u(context), roomDrawableBean.getMCleanConfig()));
            }
        }
        return arrayList;
    }

    @Nullable
    private List<RobotPathInfo> O0(@Nullable RobotPathData robotPathData) {
        return wa0.a.f92047a.l(robotPathData, this.f87839g, this.f87841i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RobotMapDrawableBean P0(@NonNull CleanRecordData cleanRecordData) throws Exception {
        RobotMapDrawableBean robotMapDrawableBeanM = wa0.a.f92047a.m(cleanRecordData, this.f87839g, this.f87841i);
        if (robotMapDrawableBeanM != null) {
            return robotMapDrawableBeanM;
        }
        throw new Exception("parseRecordMapDataToDrawableBean return NULL!");
    }

    private ze0.a Q0() {
        return ze0.q.h0(Boolean.TRUE).H(new df0.g() { // from class: ra0.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87846a.w0((io.reactivex.disposables.b) obj);
            }
        }).P(new df0.l() { // from class: ra0.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f87847a.x0((Boolean) obj);
            }
        }).T(new df0.l() { // from class: ra0.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f87848a.y0((RobotMapDrawableBean) obj);
            }
        }).m(new df0.g() { // from class: ra0.k
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87849a.z0((Throwable) obj);
            }
        });
    }

    @Nullable
    private RobotMapDrawableBean R(@NonNull ViewGroup viewGroup) {
        return this.f87834b.d(viewGroup);
    }

    private ze0.q<RobotMapDrawableBean> S0(final int i11) {
        return this.f87833a.j(i11).R0(jf0.a.c()).i0(new df0.l() { // from class: ra0.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f87857a.P0((CleanRecordData) obj);
            }
        }).G(new df0.g() { // from class: ra0.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87858a.B0(i11, (RobotMapDrawableBean) obj);
            }
        });
    }

    private ze0.q<RobotMapDrawableBean> T0(@NonNull String str) {
        return U0(str, false);
    }

    private ze0.q<RobotMapDrawableBean> U0(@Nullable final String str, boolean z11) {
        int iN = this.f87835c.getMCurMapPathEndPos();
        return this.f87833a.s(str, this.f87835c.f(str), z11, iN).P(new df0.l() { // from class: ra0.r
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f87860a.C0(str, (RobotMapBundle) obj);
            }
        }).E(new df0.g() { // from class: ra0.s
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87862a.D0((Throwable) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private ze0.q<com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean> Z(@androidx.annotation.NonNull final java.lang.String r4, boolean r5, boolean r6) {
        /*
            r3 = this;
            ra0.t r0 = new ra0.t
            r0.<init>()
            ze0.q r0 = ze0.q.o(r0)
            ze0.w r1 = jf0.a.c()
            ze0.q r0 = r0.R0(r1)
            ze0.q r1 = r3.T0(r4)
            ze0.w r2 = jf0.a.c()
            ze0.q r1 = r1.R0(r2)
            if (r5 != 0) goto L20
            goto L38
        L20:
            if (r6 == 0) goto L2f
            ze0.q r5 = ze0.q.l(r0, r1)
            ze0.w r6 = jf0.a.c()
            ze0.q r0 = r5.R0(r6)
            goto L39
        L2f:
            com.tplink.libtprobotmapstore.TPRobotMapStore r5 = r3.f87835c
            com.tplink.libtprobotmapcommon.model.RobotMapDrawableBean r5 = r5.e(r4)
            if (r5 == 0) goto L38
            goto L39
        L38:
            r0 = r1
        L39:
            ra0.u r5 = new ra0.u
            r5.<init>()
            ze0.q r5 = r0.G(r5)
            ra0.v r6 = new ra0.v
            r6.<init>()
            ze0.q r4 = r5.E(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ra0.f0.Z(java.lang.String, boolean, boolean):ze0.q");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(String str) throws Exception {
        RobotMapDrawableBean robotMapDrawableBeanE = this.f87835c.e(str);
        if (robotMapDrawableBeanE != null) {
            this.f87835c.s(this.f87840h, robotMapDrawableBeanE, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e j0(ua0.e eVar, ViewGroup viewGroup, List list, ua0.h hVar, RobotMapDrawableBean robotMapDrawableBean) throws Exception {
        if (eVar != null) {
            eVar.v3(robotMapDrawableBean.y0(), robotMapDrawableBean.A0());
        }
        this.f87834b.o(viewGroup, robotMapDrawableBean, list);
        this.f87834b.A(viewGroup, hVar);
        return ze0.a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k0(Throwable th2) throws Exception {
        va0.b.f91293a.e("TPRobotMapUtil", "displayRobotCleanRecordMapView failed", th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e l0(ViewGroup viewGroup, List list, List list2, RobotMapDrawableBean robotMapDrawableBean) throws Exception {
        M(viewGroup, robotMapDrawableBean, list, list2);
        if (list2 != null && !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ua0.c cVar = (ua0.c) it.next();
                if (cVar instanceof ua0.e) {
                    ((ua0.e) cVar).v3(robotMapDrawableBean.y0(), robotMapDrawableBean.A0());
                }
            }
        }
        return ze0.a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List m0(Context context, RobotMapDrawableBean robotMapDrawableBean) throws Exception {
        List<RoomDrawableBean> listI0 = robotMapDrawableBean.i0();
        ArrayList arrayList = new ArrayList();
        if (listI0 != null && !listI0.isEmpty()) {
            for (RoomDrawableBean roomDrawableBean : listI0) {
                arrayList.add(new Pair(roomDrawableBean.getMRoomId(), roomDrawableBean.u(context)));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(String str, ze0.r rVar) throws Exception {
        RobotMapDrawableBean robotMapDrawableBeanE = this.f87835c.e(str);
        if (robotMapDrawableBeanE != null) {
            rVar.onNext(robotMapDrawableBeanE);
        }
        rVar.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(String str, RobotMapDrawableBean robotMapDrawableBean) throws Exception {
        if (this.f87840h.equals(str)) {
            L0(robotMapDrawableBean, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(String str, Throwable th2) throws Exception {
        va0.b.f91293a.e("TPRobotMapUtil", "getMapDrawableBean failed", th2);
        if (this.f87840h.equals(str)) {
            L0(this.f87835c.e(str), true);
        }
    }

    private void p1(@Nullable String str, @NonNull RobotMapDrawableBean robotMapDrawableBean, @Nullable String str2) {
        this.f87835c.s(robotMapDrawableBean.getMMapId(), robotMapDrawableBean, str2);
        if (this.f87840h.equals(str)) {
            this.f87835c.s(this.f87840h, robotMapDrawableBean, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t q0(RobotMapInfo robotMapInfo) throws Exception {
        return Z(Integer.toString(robotMapInfo.getMapId()), true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ RobotMapThumbnail r0(Context context, List list, RobotMapDrawableBean robotMapDrawableBean) throws Exception {
        return new RobotMapThumbnail(robotMapDrawableBean.getMMapId(), robotMapDrawableBean.getMMapName(), this.f87834b.h(context, robotMapDrawableBean, list, 5242880));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0(RobotMapData robotMapData, Boolean bool) throws Exception {
        va0.b.f91293a.c("TPRobotMapUtil", "MqttMapDataUpdate success: \n storeMapDrawableBean -> \n mapData map id = " + robotMapData.getMapId());
        RobotMapDrawableBean robotMapDrawableBeanM0 = M0(robotMapData, this.f87835c.e(this.f87840h));
        if (robotMapDrawableBeanM0 != null) {
            N0(robotMapDrawableBeanM0, this.f87835c.o(), this.f87835c.p());
            L0(robotMapDrawableBeanM0, true);
            p1(this.f87840h, robotMapDrawableBeanM0, robotMapData.getMapHash());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(Throwable th2) throws Exception {
        L0(this.f87835c.e(this.f87840h), true);
        va0.b.f91293a.e("TPRobotMapUtil", "MqttMapDataUpdate failed", th2);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(RobotPathData robotPathData, Boolean bool) throws Exception {
        va0.b.f91293a.c("TPRobotMapUtil", "MqttMapDataUpdate success: \n storeMapPathPointList -> \n pathData map id = " + robotPathData.getPathId());
        List<RobotPathInfo> listO0 = O0(robotPathData);
        this.f87835c.t(robotPathData.getPathId(), listO0, robotPathData.getStartPos());
        RobotMapDrawableBean robotMapDrawableBeanE = this.f87835c.e(this.f87840h);
        if (listO0 == null || robotMapDrawableBeanE == null) {
            return;
        }
        N0(robotMapDrawableBeanE, this.f87835c.o(), this.f87835c.p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v0(Throwable th2) throws Exception {
        va0.b.f91293a.e("TPRobotMapUtil", "MqttMapDataUpdate failed", th2);
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(io.reactivex.disposables.b bVar) throws Exception {
        L0(this.f87835c.e(this.f87840h), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t x0(Boolean bool) throws Exception {
        return U0(this.f87840h, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e y0(RobotMapDrawableBean robotMapDrawableBean) throws Exception {
        L0(robotMapDrawableBean, true);
        return ze0.a.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z0(Throwable th2) throws Exception {
        if (!(th2 instanceof RobotException) || ((RobotException) th2).getErrorCode() == -4) {
            va0.b.f91293a.e("TPRobotMapUtil", "produceMapDrawableBean failed", th2);
        } else {
            L0(this.f87835c.e(this.f87840h), true);
        }
    }

    public void F(@NonNull ViewGroup viewGroup, @Nullable List<ua0.c> list) {
        this.f87834b.a(viewGroup, list);
    }

    public void G(@NonNull ViewGroup viewGroup, @Nullable RobotMapViewItem robotMapViewItem) {
        this.f87834b.b(viewGroup, robotMapViewItem);
    }

    public ze0.a H(@Nullable final String str) {
        return this.f87833a.h(str).l(new df0.a() { // from class: ra0.w
            @Override // df0.a
            public final void run() throws Exception {
                this.f87869a.i0(str);
            }
        });
    }

    public void I() {
        this.f87833a.i();
        this.f87834b.c();
        this.f87835c.c();
        io.reactivex.disposables.b bVar = this.f87836d;
        if (bVar != null) {
            bVar.dispose();
            this.f87836d = null;
        }
        if (this.f87837e != null) {
            this.f87838f.set(false);
            this.f87837e.dispose();
            this.f87837e = null;
        }
    }

    public ze0.a J(@NonNull final ViewGroup viewGroup, int i11, @Nullable final List<RobotMapViewItem> list, @Nullable final ua0.h hVar, @Nullable final ua0.e eVar) {
        return N(i11).o0(bf0.a.a()).T(new df0.l() { // from class: ra0.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f87823a.j0(eVar, viewGroup, list, hVar, (RobotMapDrawableBean) obj);
            }
        }).m(new df0.g() { // from class: ra0.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                f0.k0((Throwable) obj);
            }
        });
    }

    public ze0.a K(@NonNull final ViewGroup viewGroup, @Nullable String str, @Nullable final List<RobotMapViewItem> list, boolean z11, @Nullable final List<ua0.c> list2) {
        if (str == null || TextUtils.isEmpty(str)) {
            str = this.f87840h;
        }
        return Z(str, true, z11).o0(bf0.a.a()).T(new df0.l() { // from class: ra0.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f87853a.l0(viewGroup, list, list2, (RobotMapDrawableBean) obj);
            }
        });
    }

    public void K0(@NonNull ViewGroup viewGroup) {
        this.f87834b.i(viewGroup);
    }

    @Nullable
    public RobotMapAngle P(@NonNull ViewGroup viewGroup) {
        RobotMapDrawableBean robotMapDrawableBeanD = this.f87834b.d(viewGroup);
        if (robotMapDrawableBeanD == null) {
            return null;
        }
        return robotMapDrawableBeanD.getMAngle();
    }

    @Nullable
    public List<RobotCleanRoomInfo> Q(@NonNull ViewGroup viewGroup) {
        return O(viewGroup.getContext(), R(viewGroup));
    }

    public ze0.a R0(@NonNull final ViewGroup viewGroup, @Nullable String str) {
        return str == null ? ze0.a.p(new Exception("refreshDisplayRobotMapView params mapId is NULL!")) : Z(str, false, true).o0(bf0.a.a()).T(new df0.l() { // from class: ra0.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f87851a.A0(viewGroup, (RobotMapDrawableBean) obj);
            }
        });
    }

    @Nullable
    public List<String> S(@NonNull ViewGroup viewGroup) {
        RobotMapDrawableBean robotMapDrawableBeanD = this.f87834b.d(viewGroup);
        if (robotMapDrawableBeanD != null) {
            return robotMapDrawableBeanD.l0();
        }
        va0.b.f91293a.c("TPRobotMapUtil", "getSelectedRoomIdList failed: \n Cannot find DrawableBean with container = " + viewGroup);
        return null;
    }

    @Nullable
    public List<Pair<String, String>> T(@NonNull ViewGroup viewGroup) {
        RobotMapDrawableBean robotMapDrawableBeanD = this.f87834b.d(viewGroup);
        if (robotMapDrawableBeanD != null) {
            return robotMapDrawableBeanD.m0(viewGroup.getContext());
        }
        va0.b.f91293a.c("TPRobotMapUtil", "getSelectedRoomIdList failed: \n Cannot find DrawableBean with container = " + viewGroup);
        return null;
    }

    public int U(@NonNull ViewGroup viewGroup, @Nullable RobotMapViewItem robotMapViewItem) {
        return this.f87834b.e(viewGroup, robotMapViewItem);
    }

    @Nullable
    public List<List<Point>> V(@NonNull ViewGroup viewGroup) {
        return wa0.a.f92047a.b(R(viewGroup), this.f87841i);
    }

    public void V0(@NonNull ViewGroup viewGroup, @NonNull RobotMapAngle robotMapAngle) {
        this.f87834b.p(viewGroup, robotMapAngle);
    }

    public List<List<Point>> W(@NonNull ViewGroup viewGroup) {
        return wa0.a.f92047a.c(this.f87834b.d(viewGroup), this.f87841i);
    }

    public void W0(@NonNull ViewGroup viewGroup, @Nullable RobotMapViewItem robotMapViewItem) {
        this.f87834b.q(viewGroup, robotMapViewItem);
    }

    public List<List<Point>> X(@NonNull ViewGroup viewGroup) {
        return wa0.a.f92047a.d(this.f87834b.d(viewGroup), this.f87841i);
    }

    public void X0(@NonNull ViewGroup viewGroup, boolean z11) {
        this.f87834b.r(viewGroup, z11);
    }

    @NonNull
    public ze0.q<List<Pair<String, String>>> Y(@NonNull final Context context, @NonNull String str) {
        return Z(str, true, false).i0(new df0.l() { // from class: ra0.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return f0.m0(context, (RobotMapDrawableBean) obj);
            }
        });
    }

    public void Y0(@NonNull ViewGroup viewGroup, boolean z11) {
        this.f87834b.s(viewGroup, z11);
    }

    public void Z0(@NonNull ViewGroup viewGroup, @NonNull RobotMapAngle robotMapAngle) {
        this.f87834b.z(viewGroup, robotMapAngle);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository.b
    public void a(final RobotPathData robotPathData) {
        ze0.q.h0(Boolean.TRUE).G(new df0.g() { // from class: ra0.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87820a.u0(robotPathData, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: ra0.n
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                f0.v0((Throwable) obj);
            }
        }).L0();
    }

    public ze0.q<List<RobotMapInfo>> a0(boolean z11) {
        return b0(z11, false);
    }

    public void a1(int i11) {
        this.f87834b.u(i11);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository.b
    public void b(final RobotMapData robotMapData) {
        ze0.q.h0(Boolean.TRUE).G(new df0.g() { // from class: ra0.y
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87872a.s0(robotMapData, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: ra0.z
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87874a.t0((Throwable) obj);
            }
        }).L0();
    }

    public ze0.q<List<RobotMapInfo>> b0(boolean z11, boolean z12) {
        return this.f87833a.m(z11, z12);
    }

    public void b1(boolean z11) {
        this.f87839g = z11 ? xa0.a.f92672a : xa0.b.f92673a;
    }

    @Nullable
    public RobotRoomInfo c0(@NonNull ViewGroup viewGroup, @Nullable String str, boolean z11) {
        RobotMapDrawableBean robotMapDrawableBeanD = this.f87834b.d(viewGroup);
        if (robotMapDrawableBeanD != null) {
            return robotMapDrawableBeanD.U(str, z11, viewGroup.getContext());
        }
        va0.b.f91293a.c("TPRobotMapUtil", "getMapRoomInfo failed: \n Cannot find DrawableBean with container = " + viewGroup);
        return null;
    }

    public void c1(@NonNull ViewGroup viewGroup, @Nullable List<RobotMapViewItem> list) {
        this.f87834b.t(viewGroup, list);
    }

    @Nullable
    public List<RobotRoomInfo> d0(@NonNull ViewGroup viewGroup, boolean z11) {
        RobotMapDrawableBean robotMapDrawableBeanD = this.f87834b.d(viewGroup);
        if (robotMapDrawableBeanD != null) {
            return robotMapDrawableBeanD.V(z11, viewGroup.getContext());
        }
        va0.b.f91293a.c("TPRobotMapUtil", "getMapRoomInfo failed: \n Cannot find DrawableBean with container = " + viewGroup);
        return null;
    }

    public void d1(@NonNull ViewGroup viewGroup, @NonNull RobotMapEditOperation robotMapEditOperation) {
        this.f87834b.v(viewGroup, robotMapEditOperation, false);
    }

    public ze0.q<RobotMapThumbnail> e0(@NonNull final Context context, @Nullable final List<RobotMapViewItem> list) {
        List<RobotMapInfo> listL = this.f87833a.l();
        return (listL != null ? ze0.q.h0(listL) : a0(true)).P(new z20.e()).P(new df0.l() { // from class: ra0.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f87832a.q0((RobotMapInfo) obj);
            }
        }).i0(new df0.l() { // from class: ra0.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f87843a.r0(context, list, (RobotMapDrawableBean) obj);
            }
        });
    }

    public void e1(@NonNull ViewGroup viewGroup, @NonNull RobotMapEditOperation robotMapEditOperation, boolean z11) {
        this.f87834b.v(viewGroup, robotMapEditOperation, z11);
    }

    @Nullable
    public SplitRoomOperationInfo f0(@NonNull ViewGroup viewGroup) {
        RobotMapDrawableBean robotMapDrawableBeanD = this.f87834b.d(viewGroup);
        if (robotMapDrawableBeanD != null) {
            return SplitRoomOperationInfo.INSTANCE.a(wa0.a.f92047a.f(robotMapDrawableBeanD, robotMapDrawableBeanD.K(), this.f87841i));
        }
        va0.b.f91293a.c("TPRobotMapUtil", "getSplitRoomOperationInfo failed: \n Cannot find DrawableBean with container = " + viewGroup);
        return null;
    }

    public void f1(@NonNull ViewGroup viewGroup, @NonNull RobotMapViewLayoutParams robotMapViewLayoutParams) {
        this.f87834b.w(viewGroup, robotMapViewLayoutParams);
    }

    @Nullable
    public String g0() {
        return this.f87833a.o();
    }

    public void g1(boolean z11) {
        this.f87841i = z11;
    }

    @NonNull
    public LiveData<String> h0() {
        return this.f87833a.p();
    }

    public void h1(@NonNull ViewGroup viewGroup, boolean z11) {
        this.f87834b.x(viewGroup, z11);
    }

    public void i1(@NonNull ViewGroup viewGroup, @NonNull RobotIconState robotIconState) {
        this.f87834b.y(viewGroup, robotIconState);
    }

    public void j1(@NonNull ViewGroup viewGroup, boolean z11) {
        this.f87834b.B(viewGroup, z11);
    }

    public void k1(@NonNull ViewGroup viewGroup) {
        this.f87834b.C(viewGroup);
    }

    public void l1(@NonNull final ViewGroup viewGroup, @NonNull final ua0.d dVar) {
        io.reactivex.disposables.b bVar = this.f87837e;
        if (bVar == null || bVar.isDisposed()) {
            n1();
            dVar.x7(viewGroup, false);
            va0.b.f91293a.c("TPRobotMapUtil", "startDrawRobotMap... \n container = " + viewGroup);
            this.f87837e = ze0.q.c0(0L, 1000L, TimeUnit.MILLISECONDS).N(new df0.n() { // from class: ra0.a0
                @Override // df0.n
                public final boolean test(Object obj) {
                    return this.f87818a.E0((Long) obj);
                }
            }).P(new df0.l() { // from class: ra0.b0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f87819a.F0((Long) obj);
                }
            }).r0(new ze0.t() { // from class: ra0.c0
                @Override // ze0.t
                public final void subscribe(ze0.v vVar) {
                    this.f87822a.G0(vVar);
                }
            }).o0(bf0.a.a()).G(new df0.g() { // from class: ra0.d0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87828a.H0(viewGroup, dVar, (RobotMapDrawableStoreBean) obj);
                }
            }).E(new df0.g() { // from class: ra0.e0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87831a.I0((Throwable) obj);
                }
            }).L0();
        }
    }

    public void m1(@Nullable ua0.e eVar) {
        va0.b bVar = va0.b.f91293a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("startGetMapDrawableBean: \n mGetMapDrawableBeanDisposable.isDisposed = ");
        io.reactivex.disposables.b bVar2 = this.f87836d;
        sb2.append(bVar2 == null ? "NULL" : Boolean.valueOf(bVar2.isDisposed()));
        bVar.c("TPRobotMapUtil", sb2.toString());
        this.f87842j = eVar;
        io.reactivex.disposables.b bVar3 = this.f87836d;
        if (bVar3 == null || bVar3.isDisposed()) {
            this.f87836d = ze0.q.c0(0L, 2000L, TimeUnit.MILLISECONDS).G(new df0.g() { // from class: ra0.x
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f87871a.J0((Long) obj);
                }
            }).L0();
            this.f87833a.u(this);
        }
        this.f87833a.v();
    }

    public void n1() {
        this.f87838f.set(false);
        if (this.f87837e != null) {
            this.f87838f.set(false);
            this.f87837e.dispose();
            this.f87837e = null;
        }
    }

    public void o1() {
        this.f87833a.w();
        io.reactivex.disposables.b bVar = this.f87836d;
        if (bVar != null) {
            bVar.dispose();
            this.f87836d = null;
        }
    }

    public void q1(@NonNull ViewGroup viewGroup, @Nullable List<List<Integer>> list) {
        RobotMapDrawableBean robotMapDrawableBeanD = this.f87834b.d(viewGroup);
        if (robotMapDrawableBeanD != null) {
            this.f87834b.D(viewGroup, wa0.a.f92047a.n(robotMapDrawableBeanD, list, this.f87841i));
        }
    }

    public void r1(@NonNull ViewGroup viewGroup, @Nullable List<Pair<String, RobotCleanConfig>> list) {
        this.f87834b.E(viewGroup, list);
    }

    public void s1(@NonNull ViewGroup viewGroup, @Nullable List<RobotRoomInfo> list) {
        if (this.f87834b.d(viewGroup) != null) {
            this.f87834b.F(viewGroup, list);
            return;
        }
        va0.b.f91293a.c("TPRobotMapUtil", "getMapRoomInfo failed: \n Cannot find DrawableBean with container = " + viewGroup);
    }

    public void t1(@NonNull ViewGroup viewGroup, @Nullable List<String> list) {
        this.f87834b.H(viewGroup, list);
    }

    public void u1(@NonNull ViewGroup viewGroup) {
        this.f87834b.I(viewGroup);
    }

    public void v1(@NonNull ViewGroup viewGroup, @NonNull String str, @NonNull RobotCleanConfig robotCleanConfig) {
        this.f87834b.J(viewGroup, str, robotCleanConfig);
    }
}
