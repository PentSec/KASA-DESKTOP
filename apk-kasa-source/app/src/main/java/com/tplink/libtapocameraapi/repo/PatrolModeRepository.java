package com.tplink.libtapocameraapi.repo;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AllPatrolInfo;
import com.tplink.libtapocameranetwork.model.MarkPointInfo;
import com.tplink.libtapocameranetwork.model.PatrolAction;
import com.tplink.libtapocameranetwork.model.PatrolActionEnum;
import com.tplink.libtapocameranetwork.model.PatrolInfoResponseBean;
import com.tplink.libtapocameranetwork.model.PatrolMode;
import com.tplink.libtapocameranetwork.model.PatrolScheduleBean;
import com.tplink.libtapocameranetwork.model.Switch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PatrolModeRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f66116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f66117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<MarkPointInfo> f66118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PatrolScheduleBean f66119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PatrolMode f66120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f66121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f66122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PatrolAction f66123i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final MutableLiveData<Boolean> f66124j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MutableLiveData<Boolean> f66125k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final MutableLiveData<Boolean> f66126l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<MutableLiveData<x40.f<Pair<Bitmap, String>>>> f66127m;

    public PatrolModeRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66116b = "60000";
        this.f66117c = tPCameraDeviceContext.getDeviceIdMD5();
        this.f66118d = new ArrayList(8);
        this.f66119e = new PatrolScheduleBean("0000-2359,127", Switch.OFF.getValue());
        this.f66120f = PatrolMode.PRESET;
        this.f66121g = false;
        this.f66123i = new PatrolAction(PatrolActionEnum.IDLE.getValue());
        this.f66124j = new MutableLiveData<>();
        this.f66122h = false;
        Boolean bool = Boolean.FALSE;
        this.f66125k = new MutableLiveData<>(bool);
        this.f66126l = new MutableLiveData<>(bool);
        this.f66127m = new ArrayList();
        for (int i11 = 1; i11 <= 8; i11++) {
            this.f66118d.add(new MarkPointInfo(i11 + "", "0", "off", "", ""));
            MutableLiveData<x40.f<Pair<Bitmap, String>>> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.postValue(new x40.f<>(new Pair(null, r10.d.H0().p0(this.f66117c, i11))));
            this.f66127m.add(mutableLiveData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean W(Integer num, Long l11, PatrolInfoResponseBean patrolInfoResponseBean) throws Exception {
        MarkPointInfo markPointInfo = this.f66118d.get(num.intValue() - 1);
        if (markPointInfo == null) {
            return Boolean.FALSE;
        }
        markPointInfo.setName(patrolInfoResponseBean.getName());
        markPointInfo.setId(patrolInfoResponseBean.getId());
        markPointInfo.setEnabled(Switch.ON.getValue());
        markPointInfo.setWaitTime(l11 == null ? "60000" : String.valueOf(l11));
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(int i11, Boolean bool) throws Exception {
        MarkPointInfo markPointInfo = this.f66118d.get(i11 - 1);
        if (markPointInfo != null) {
            markPointInfo.setEnabled(Switch.OFF.getValue());
            markPointInfo.setId("0");
            markPointInfo.setName("");
            markPointInfo.setWaitTime("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean Y(int i11, String str, Long l11, PatrolInfoResponseBean patrolInfoResponseBean) throws Exception {
        MarkPointInfo markPointInfo = this.f66118d.get(i11 - 1);
        if (markPointInfo == null) {
            return Boolean.FALSE;
        }
        markPointInfo.setName(str);
        markPointInfo.setId(patrolInfoResponseBean.getId());
        markPointInfo.setWaitTime(l11 == null ? "60000" : String.valueOf(l11));
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean Z(List list) throws Exception {
        this.f66118d.clear();
        this.f66118d.addAll(list);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean a0(PatrolScheduleBean patrolScheduleBean) throws Exception {
        this.f66119e = patrolScheduleBean;
        if (Switch.ON.getValue().equals(this.f66119e.getEnabled())) {
            this.f66122h = true;
            this.f66125k.postValue(Boolean.TRUE);
        } else {
            this.f66122h = false;
            this.f66125k.postValue(Boolean.FALSE);
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(Boolean bool) throws Exception {
        this.f66121g = bool.booleanValue();
        this.f66124j.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0(PatrolScheduleBean patrolScheduleBean, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f66119e = patrolScheduleBean;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean d0(List list) throws Exception {
        this.f66118d.clear();
        this.f66118d.addAll(list);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0(boolean z11, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f66121g = z11;
            this.f66124j.postValue(Boolean.valueOf(z11));
            if (this.f66121g) {
                return;
            }
            this.f66126l.postValue(Boolean.FALSE);
        }
    }

    public ze0.q<Boolean> I(final Integer num, String str, final Long l11) {
        return t().R1(num.intValue(), str, l11).k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.sc
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66623a.W(num, l11, (PatrolInfoResponseBean) obj);
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> J(final int i11) {
        return t().j2(i11).k(t20.m.o()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.uc
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66661a.X(i11, (Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> K(final int i11, final String str, final Long l11) {
        return t().n2(i11, str, l11).k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.rc
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66601a.Y(i11, str, l11, (PatrolInfoResponseBean) obj);
            }
        }).o0(bf0.a.a());
    }

    public boolean L() {
        return this.f66121g;
    }

    public int M(int i11) {
        MarkPointInfo markPointInfo = this.f66118d.get(i11 - 1);
        if (markPointInfo == null || TextUtils.isEmpty(markPointInfo.getId())) {
            return 0;
        }
        return Integer.parseInt(markPointInfo.getId());
    }

    public List<MarkPointInfo> N() {
        return this.f66118d;
    }

    public MutableLiveData<Boolean> O() {
        return this.f66126l;
    }

    public ze0.q<Boolean> P() {
        return t().M3().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.wc
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66698a.Z((List) obj);
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> Q() {
        return t().N3().k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.qc
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66587a.a0((PatrolScheduleBean) obj);
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> R() {
        return t().O3().k(t20.m.i()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.vc
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66680a.b0((Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public PatrolScheduleBean S() {
        return this.f66119e;
    }

    public MutableLiveData<x40.f<Pair<Bitmap, String>>> T(int i11) {
        return this.f66127m.get(i11 - 1);
    }

    public boolean U() {
        int i11 = 0;
        for (int i12 = 1; i12 < this.f66118d.size(); i12++) {
            MarkPointInfo markPointInfo = this.f66118d.get(i12 - 1);
            if (markPointInfo != null && TextUtils.equals(markPointInfo.getEnabled(), Switch.ON.getValue())) {
                i11++;
            }
        }
        return i11 >= 2;
    }

    public boolean V() {
        return this.f66122h;
    }

    public ze0.q<Boolean> f0(final PatrolScheduleBean patrolScheduleBean) {
        return t().E8(patrolScheduleBean).k(t20.m.o()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.pc
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66567a.c0(patrolScheduleBean, (Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> g0(List<String> list) {
        AllPatrolInfo allPatrolInfo = new AllPatrolInfo();
        allPatrolInfo.setId(list);
        return t().F8(allPatrolInfo).k(t20.m.i()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.oc
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66553a.d0((List) obj);
            }
        }).o0(bf0.a.a());
    }

    public ze0.q<Boolean> h0(final boolean z11) {
        return t().G8(z11).k(t20.m.o()).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.tc
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66643a.e0(z11, (Boolean) obj);
            }
        }).o0(bf0.a.a());
    }

    public void i0(List<MarkPointInfo> list, boolean z11, PatrolAction patrolAction) {
        if (list != null) {
            this.f66118d.clear();
            this.f66118d.addAll(list);
        }
        this.f66121g = z11;
        this.f66124j.postValue(Boolean.valueOf(z11));
        if (patrolAction != null) {
            this.f66126l.postValue(Boolean.valueOf(PatrolActionEnum.PATROLLING.getValue().equals(patrolAction.getAction())));
        }
    }
}
