package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.firmware.DoorbellRingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.CommonSchedule;
import com.tplink.libtapocameranetwork.model.CommonSoundConfig;
import com.tplink.libtapocameranetwork.model.HubRingPlan;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.RingStatus;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class DoorBellRingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f60000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DoorbellRingRepository f60001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<ArrayList<String>> f60006g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<RingStatus> f60007i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60008k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<CommonSoundConfig> f60009o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<CommonSoundConfig> f60010p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData<ArrayList<String>> f60011q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MutableLiveData<RingStatus> f60012r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final MutableLiveData<CommonSchedule> f60013s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public io.reactivex.disposables.b f60014v;

    class a implements df0.g<Boolean> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            RingStatus ringStatusY = DoorBellRingViewModel.this.f60001b.Y();
            if (ringStatusY == null || ringStatusY.getStatus() == null || !OptionSwitch.isOn(ringStatusY.getStatus())) {
                DoorBellRingViewModel.this.L1();
            } else {
                DoorBellRingViewModel.this.J1(false);
            }
        }
    }

    class b implements df0.l<RingStatus, ze0.t<Boolean>> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(RingStatus ringStatus) throws Exception {
            if (!TextUtils.equals(ringStatus.getStatus(), OptionSwitch.ON.getRaw())) {
                return ze0.q.h0(Boolean.TRUE);
            }
            return DoorBellRingViewModel.this.f60001b.r0(new RingStatus(OptionSwitch.OFF.getRaw(), DoorBellRingViewModel.this.f60001b.Q().getRingType()));
        }
    }

    class c implements df0.l<Boolean, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommonSoundConfig f60017a;

        c(CommonSoundConfig commonSoundConfig) {
            this.f60017a = commonSoundConfig;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                DoorBellRingViewModel.this.K1();
            }
            return DoorBellRingViewModel.this.f60001b.s0(this.f60017a);
        }
    }

    class d implements df0.l<RingStatus, ze0.t<Boolean>> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(RingStatus ringStatus) throws Exception {
            if (!TextUtils.equals(ringStatus.getStatus(), OptionSwitch.ON.getRaw())) {
                return ze0.q.h0(Boolean.FALSE);
            }
            return DoorBellRingViewModel.this.f60001b.r0(new RingStatus(OptionSwitch.OFF.getRaw(), ringStatus.getRingType()));
        }
    }

    class e implements df0.g<Boolean> {
        e() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            DoorBellRingViewModel.this.C1();
            if (TextUtils.equals(DoorBellRingViewModel.this.f60001b.S().getStatus(), OptionSwitch.ON.getRaw())) {
                DoorBellRingViewModel.this.G1();
            } else {
                DoorBellRingViewModel.this.K1();
            }
        }
    }

    class f implements df0.l<Boolean, ze0.t<Boolean>> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            MutableLiveData<Boolean> mutableLiveData = DoorBellRingViewModel.this.f60003d;
            Boolean bool2 = Boolean.FALSE;
            mutableLiveData.postValue(bool2);
            if (bool.booleanValue()) {
                if (!TextUtils.equals(DoorBellRingViewModel.this.f60001b.S().getStatus(), OptionSwitch.OFF.getRaw())) {
                    Integer remainingTime = DoorBellRingViewModel.this.f60001b.S().getRemainingTime();
                    if (remainingTime == null) {
                        remainingTime = 0;
                    }
                    DoorBellRingViewModel.this.E0(remainingTime.intValue() / 2);
                    return ze0.q.h0(Boolean.TRUE);
                }
                DoorBellRingViewModel.this.K1();
            }
            return ze0.q.h0(bool2);
        }
    }

    class g implements df0.l<RingStatus, ze0.t<Boolean>> {
        g() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(RingStatus ringStatus) throws Exception {
            String status = ringStatus.getStatus();
            OptionSwitch optionSwitch = OptionSwitch.ON;
            if (TextUtils.equals(status, optionSwitch.getRaw())) {
                ringStatus.setStatus(OptionSwitch.OFF.getRaw());
            } else {
                ringStatus.setStatus(optionSwitch.getRaw());
            }
            return DoorBellRingViewModel.this.f60001b.r0(ringStatus);
        }
    }

    class h implements df0.l<Boolean, RingStatus> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60023a;

        h(String str) {
            this.f60023a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RingStatus apply(Boolean bool) throws Exception {
            return new RingStatus(DoorBellRingViewModel.this.f60001b.S().getStatus(), this.f60023a);
        }
    }

    class i implements df0.l<RingStatus, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60025a;

        i(String str) {
            this.f60025a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(RingStatus ringStatus) throws Exception {
            if (TextUtils.equals(ringStatus.getRingType(), this.f60025a) || !TextUtils.equals(ringStatus.getStatus(), OptionSwitch.ON.getRaw())) {
                return ze0.q.h0(Boolean.TRUE);
            }
            return DoorBellRingViewModel.this.f60001b.r0(new RingStatus(OptionSwitch.OFF.getRaw(), ringStatus.getRingType()));
        }
    }

    class j implements df0.g<Boolean> {
        j() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            RingStatus ringStatusS = DoorBellRingViewModel.this.f60001b.S();
            if (ringStatusS == null || ringStatusS.getStatus() == null || !OptionSwitch.isOn(ringStatusS.getStatus())) {
                DoorBellRingViewModel.this.K1();
            } else {
                DoorBellRingViewModel.this.H1(false);
            }
        }
    }

    class k implements df0.l<Boolean, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommonSoundConfig f60028a;

        k(CommonSoundConfig commonSoundConfig) {
            this.f60028a = commonSoundConfig;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                DoorBellRingViewModel.this.L1();
            }
            return DoorBellRingViewModel.this.f60001b.u0(this.f60028a);
        }
    }

    class l implements df0.l<RingStatus, ze0.t<Boolean>> {
        l() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(RingStatus ringStatus) throws Exception {
            if (!TextUtils.equals(ringStatus.getStatus(), OptionSwitch.ON.getRaw())) {
                return ze0.q.h0(Boolean.FALSE);
            }
            return DoorBellRingViewModel.this.f60001b.t0(new RingStatus(OptionSwitch.OFF.getRaw(), ringStatus.getRingType()));
        }
    }

    class m implements df0.g<Boolean> {
        m() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            HubRingPlan hubRingPlanX = DoorBellRingViewModel.this.f60001b.X();
            if (hubRingPlanX != null && hubRingPlanX.getEnabled() != null && OptionSwitch.isOn(hubRingPlanX.getEnabled())) {
                r10.d.H0().K1(DoorBellRingViewModel.this.f60000a, DoorBellRingViewModel.this.f60001b.X().getRingPlan());
            }
            DoorBellRingViewModel.this.C1();
        }
    }

    class n implements df0.g<Boolean> {
        n() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            DoorBellRingViewModel.this.C1();
            if (TextUtils.equals(DoorBellRingViewModel.this.f60001b.Y().getStatus(), OptionSwitch.ON.getRaw())) {
                DoorBellRingViewModel.this.I1();
            } else {
                DoorBellRingViewModel.this.L1();
            }
        }
    }

    class o implements df0.l<RingStatus, ze0.t<Boolean>> {
        o() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(RingStatus ringStatus) throws Exception {
            if (!TextUtils.equals(ringStatus.getStatus(), OptionSwitch.ON.getRaw())) {
                return ze0.q.h0(Boolean.TRUE);
            }
            return DoorBellRingViewModel.this.f60001b.t0(new RingStatus(OptionSwitch.OFF.getRaw(), ringStatus.getRingType()));
        }
    }

    class p implements df0.l<Boolean, ze0.t<Boolean>> {
        p() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            MutableLiveData<Boolean> mutableLiveData = DoorBellRingViewModel.this.f60003d;
            Boolean bool2 = Boolean.FALSE;
            mutableLiveData.postValue(bool2);
            if (bool.booleanValue()) {
                if (!TextUtils.equals(DoorBellRingViewModel.this.f60001b.Y().getStatus(), OptionSwitch.OFF.getRaw())) {
                    Integer remainingTime = DoorBellRingViewModel.this.f60001b.Y().getRemainingTime();
                    if (remainingTime == null) {
                        remainingTime = 0;
                    }
                    DoorBellRingViewModel.this.G0(remainingTime.intValue() / 2);
                    return ze0.q.h0(Boolean.TRUE);
                }
                DoorBellRingViewModel.this.L1();
            }
            return ze0.q.h0(bool2);
        }
    }

    class q implements df0.l<RingStatus, ze0.t<Boolean>> {
        q() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(RingStatus ringStatus) throws Exception {
            String status = ringStatus.getStatus();
            OptionSwitch optionSwitch = OptionSwitch.ON;
            if (TextUtils.equals(status, optionSwitch.getRaw())) {
                ringStatus.setStatus(OptionSwitch.OFF.getRaw());
            } else {
                ringStatus.setStatus(optionSwitch.getRaw());
            }
            return DoorBellRingViewModel.this.f60001b.t0(ringStatus);
        }
    }

    class r implements df0.l<Boolean, RingStatus> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60036a;

        r(String str) {
            this.f60036a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RingStatus apply(Boolean bool) throws Exception {
            return new RingStatus(DoorBellRingViewModel.this.f60001b.Y().getStatus(), this.f60036a);
        }
    }

    class s implements df0.l<RingStatus, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60038a;

        s(String str) {
            this.f60038a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(RingStatus ringStatus) throws Exception {
            if (TextUtils.equals(ringStatus.getRingType(), this.f60038a) || !TextUtils.equals(ringStatus.getStatus(), OptionSwitch.ON.getRaw())) {
                return ze0.q.h0(Boolean.FALSE);
            }
            return DoorBellRingViewModel.this.f60001b.t0(new RingStatus(OptionSwitch.OFF.getRaw(), ringStatus.getRingType()));
        }
    }

    public DoorBellRingViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        Boolean bool = Boolean.FALSE;
        this.f60002c = new MutableLiveData<>(bool);
        this.f60003d = new MutableLiveData<>(bool);
        this.f60004e = new MutableLiveData<>();
        this.f60005f = new MutableLiveData<>();
        this.f60006g = new MutableLiveData<>();
        this.f60007i = new MutableLiveData<>();
        this.f60008k = new MutableLiveData<>();
        this.f60009o = new MutableLiveData<>();
        this.f60010p = new MutableLiveData<>();
        this.f60011q = new MutableLiveData<>();
        this.f60012r = new MutableLiveData<>();
        this.f60013s = new MutableLiveData<>();
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60000a = deviceIdMD5;
        this.f60001b = (DoorbellRingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, DoorbellRingRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A1(Integer num) throws Exception {
        K1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B1(Integer num) throws Exception {
        L1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0(int i11) {
        ze0.q.h0(1).q(i11, TimeUnit.SECONDS).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.d8
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f60891a.y1((Integer) obj);
            }
        }).G(new j()).L0();
    }

    private String F1(int i11) {
        StringBuilder sb2;
        String str;
        int i12 = (i11 / 60) % 24;
        int i13 = i11 % 60;
        if (i12 < 10) {
            sb2 = new StringBuilder();
            sb2.append("0");
        } else {
            sb2 = new StringBuilder();
            sb2.append("");
        }
        sb2.append(i12);
        String string = sb2.toString();
        if (i13 < 10) {
            str = "0" + i13;
        } else {
            str = "" + i13;
        }
        return string + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0(int i11) {
        ze0.q.h0(1).q(i11, TimeUnit.SECONDS).P(new df0.l() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.e8
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f60960a.z1((Integer) obj);
            }
        }).G(new a()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G1() {
        H1(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H1(boolean z11) {
        io.reactivex.disposables.b bVar = this.f60014v;
        if (bVar != null && !bVar.isDisposed()) {
            this.f60014v.dispose();
        }
        RingStatus ringStatusS = this.f60001b.S();
        Integer remainingTime = ringStatusS.getRemainingTime();
        if (remainingTime == null || ringStatusS.getStatus() == null) {
            return;
        }
        if (z11) {
            this.f60012r.postValue(ringStatusS);
        }
        if (OptionSwitch.isOff(ringStatusS.getStatus())) {
            remainingTime = 0;
        }
        this.f60014v = ze0.q.h0(1).q(remainingTime.intValue(), TimeUnit.SECONDS).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.c8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60869a.A1((Integer) obj);
            }
        }).L0();
    }

    private boolean I0(CommonSoundConfig commonSoundConfig, CommonSoundConfig commonSoundConfig2) {
        return (TextUtils.equals(commonSoundConfig.getRingType(), commonSoundConfig2.getRingType()) && TextUtils.equals(commonSoundConfig.getVolume(), commonSoundConfig2.getVolume())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I1() {
        J1(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60003d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J1(boolean z11) {
        io.reactivex.disposables.b bVar = this.f60014v;
        if (bVar != null && !bVar.isDisposed()) {
            this.f60014v.dispose();
        }
        RingStatus ringStatusY = this.f60001b.Y();
        Integer remainingTime = ringStatusY.getRemainingTime();
        if (remainingTime == null || ringStatusY.getStatus() == null) {
            return;
        }
        if (z11) {
            this.f60007i.postValue(ringStatusY);
        }
        if (OptionSwitch.isOff(ringStatusY.getStatus())) {
            remainingTime = 0;
        }
        this.f60014v = ze0.q.h0(1).q(remainingTime.intValue(), TimeUnit.SECONDS).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.w7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61622a.B1((Integer) obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60010p.postValue(this.f60001b.Q());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K1() {
        io.reactivex.disposables.b bVar = this.f60014v;
        if (bVar != null && !bVar.isDisposed()) {
            this.f60014v.dispose();
        }
        RingStatus ringStatusS = this.f60001b.S();
        ringStatusS.setStatus(OptionSwitch.OFF.getRaw());
        this.f60012r.postValue(ringStatusS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(Throwable th2) throws Exception {
        this.f60002c.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L1() {
        io.reactivex.disposables.b bVar = this.f60014v;
        if (bVar != null && !bVar.isDisposed()) {
            this.f60014v.dispose();
        }
        RingStatus ringStatusY = this.f60001b.Y();
        ringStatusY.setStatus(OptionSwitch.OFF.getRaw());
        this.f60007i.postValue(ringStatusY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0() throws Exception {
        this.f60003d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60003d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O0(boolean z11, Boolean bool) throws Exception {
        if (org.apache.commons.lang.b.d(bool)) {
            if (z11) {
                this.f60013s.postValue(CommonSchedule.CUSTOM);
            } else {
                this.f60013s.postValue(CommonSchedule.ALWAYS);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P0(Throwable th2) throws Exception {
        this.f60002c.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q0() throws Exception {
        this.f60003d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60003d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S0(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            G1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0(Throwable th2) throws Exception {
        this.f60002c.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0() throws Exception {
        this.f60003d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60003d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W0(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60008k.postValue(Boolean.valueOf(this.f60001b.R()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X0(Throwable th2) throws Exception {
        this.f60002c.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y0() throws Exception {
        this.f60003d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60003d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a1(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60009o.postValue(this.f60001b.V());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b1(Throwable th2) throws Exception {
        this.f60002c.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c1() throws Exception {
        this.f60003d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60003d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e1(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            I1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f1(Throwable th2) throws Exception {
        this.f60002c.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g1() throws Exception {
        this.f60003d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60003d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i1(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            this.f60005f.postValue(Boolean.valueOf(this.f60001b.W()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j1(Throwable th2) throws Exception {
        this.f60002c.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k1() throws Exception {
        this.f60003d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60003d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m1() throws Exception {
        C1();
        this.f60003d.postValue(Boolean.FALSE);
        this.f60004e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60003d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o1() throws Exception {
        C1();
        this.f60003d.postValue(Boolean.FALSE);
        this.f60004e.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60003d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q1(Throwable th2) throws Exception {
        this.f60002c.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r1() throws Exception {
        this.f60003d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60003d.postValue(Boolean.TRUE);
    }

    private void t0(final boolean z11, String str) {
        this.f60001b.q0(new HubRingPlan(z11, str)).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.h7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61152a.N0((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.i7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61172a.O0(z11, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.j7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61192a.P0((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.k7
            @Override // df0.a
            public final void run() throws Exception {
                this.f61219a.Q0();
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t1(Throwable th2) throws Exception {
        this.f60002c.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u1() throws Exception {
        this.f60003d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60003d.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w1(Throwable th2) throws Exception {
        this.f60002c.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x1() throws Exception {
        this.f60003d.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t y1(Integer num) throws Exception {
        return this.f60001b.T();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t z1(Integer num) throws Exception {
        return this.f60001b.Z();
    }

    public void A0() {
        ze0.q.h0(this.f60001b.Y()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.l7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61241a.n1((io.reactivex.disposables.b) obj);
            }
        }).P(new o()).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.m7
            @Override // df0.a
            public final void run() throws Exception {
                this.f61259a.o1();
            }
        }).L0();
    }

    public void B0() {
        this.f60001b.N().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.y6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61657a.p1((io.reactivex.disposables.b) obj);
            }
        }).G(new e()).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.z6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61670a.q1((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.a7
            @Override // df0.a
            public final void run() throws Exception {
                this.f60376a.r1();
            }
        }).L0();
    }

    public void C0() {
        this.f60001b.O().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.b7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60725a.s1((io.reactivex.disposables.b) obj);
            }
        }).G(new m()).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.c7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60868a.t1((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.e7
            @Override // df0.a
            public final void run() throws Exception {
                this.f60959a.u1();
            }
        }).L0();
    }

    public void C1() {
        this.f60005f.postValue(Boolean.valueOf(this.f60001b.W()));
        this.f60008k.postValue(Boolean.valueOf(this.f60001b.R()));
        this.f60006g.postValue(this.f60001b.b0());
        this.f60011q.postValue(this.f60001b.U());
        this.f60009o.postValue(this.f60001b.V());
        this.f60010p.postValue(this.f60001b.Q());
        RingStatus ringStatusY = this.f60001b.Y();
        if (!TextUtils.isEmpty(ringStatusY.getRingType())) {
            this.f60007i.postValue(ringStatusY);
        }
        RingStatus ringStatusS = this.f60001b.S();
        if (!TextUtils.isEmpty(ringStatusS.getRingType())) {
            this.f60012r.postValue(ringStatusS);
        }
        HubRingPlan hubRingPlanX = this.f60001b.X();
        if (hubRingPlanX.getEnabled() == null || !OptionSwitch.isOn(hubRingPlanX.getEnabled())) {
            this.f60013s.postValue(CommonSchedule.ALWAYS);
        } else {
            this.f60013s.postValue(CommonSchedule.CUSTOM);
        }
    }

    public void D0() {
        this.f60001b.P().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.s6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61478a.v1((io.reactivex.disposables.b) obj);
            }
        }).G(new n()).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.d7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60890a.w1((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.o7
            @Override // df0.a
            public final void run() throws Exception {
                this.f61301a.x1();
            }
        }).L0();
    }

    public void D1() {
        t0(false, "0000-0000,127");
    }

    public void E1() {
        t0(true, r10.d.H0().e0(this.f60000a));
    }

    public int F0(String str) {
        ArrayList<String> arrayListU = this.f60001b.U();
        if (arrayListU == null || arrayListU.isEmpty()) {
            return -1;
        }
        for (int i11 = 0; i11 < arrayListU.size(); i11++) {
            if (TextUtils.equals(arrayListU.get(i11), str)) {
                return i11;
            }
        }
        return -1;
    }

    public int H0(String str) {
        ArrayList<String> arrayListB0 = this.f60001b.b0();
        if (arrayListB0 == null || arrayListB0.isEmpty()) {
            return -1;
        }
        for (int i11 = 0; i11 < arrayListB0.size(); i11++) {
            if (TextUtils.equals(arrayListB0.get(i11), str)) {
                return i11;
            }
        }
        return -1;
    }

    public void M1(int i11, int i12, int i13) {
        String str = F1(i11) + "-" + F1(i12) + SSLClient.COMMA + i13;
        r10.d.H0().K1(this.f60000a, str);
        t0(true, str);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        io.reactivex.disposables.b bVar = this.f60014v;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f60014v.dispose();
    }

    public void s0(CommonSoundConfig commonSoundConfig) {
        if (I0(this.f60001b.Q(), commonSoundConfig)) {
            ze0.q.h0(this.f60001b.S()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.i8
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61174a.J0((io.reactivex.disposables.b) obj);
                }
            }).P(new d()).P(new c(commonSoundConfig)).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.j8
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61193a.K0((Boolean) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.k8
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61220a.L0((Throwable) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.t6
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61499a.M0();
                }
            }).L0();
        }
    }

    public void u0(String str) {
        ze0.q.h0(this.f60001b.S()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.s7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61479a.R0((io.reactivex.disposables.b) obj);
            }
        }).P(new i(str)).i0(new h(str)).P(new g()).P(new f()).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.t7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61500a.S0((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.u7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61542a.T0((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.v7
            @Override // df0.a
            public final void run() throws Exception {
                this.f61559a.U0();
            }
        }).L0();
    }

    public void v0() {
        this.f60001b.L().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.z7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61671a.V0((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.f8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60979a.W0((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.g8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61135a.X0((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.h8
            @Override // df0.a
            public final void run() throws Exception {
                this.f61153a.Y0();
            }
        }).L0();
    }

    public void w0(CommonSoundConfig commonSoundConfig) {
        if (I0(this.f60001b.V(), commonSoundConfig)) {
            ze0.q.h0(this.f60001b.Y()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.n7
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61281a.Z0((io.reactivex.disposables.b) obj);
                }
            }).P(new l()).P(new k(commonSoundConfig)).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.p7
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61321a.a1((Boolean) obj);
                }
            }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.q7
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61439a.b1((Throwable) obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.r7
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61460a.c1();
                }
            }).L0();
        }
    }

    public void x0(String str) {
        ze0.q.h0(this.f60001b.Y()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.x7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61640a.d1((io.reactivex.disposables.b) obj);
            }
        }).P(new s(str)).i0(new r(str)).P(new q()).P(new p()).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.y7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61658a.e1((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.a8
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60377a.f1((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.b8
            @Override // df0.a
            public final void run() throws Exception {
                this.f60726a.g1();
            }
        }).L0();
    }

    public void y0() {
        this.f60001b.M().H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.u6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61541a.h1((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.v6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61558a.i1((Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.w6
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f61621a.j1((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.x6
            @Override // df0.a
            public final void run() throws Exception {
                this.f61639a.k1();
            }
        }).L0();
    }

    public void z0() {
        ze0.q.h0(this.f60001b.S()).H(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.f7
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60978a.l1((io.reactivex.disposables.b) obj);
            }
        }).P(new b()).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.g7
            @Override // df0.a
            public final void run() throws Exception {
                this.f61134a.m1();
            }
        }).L0();
    }
}
