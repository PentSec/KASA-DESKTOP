package com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.BatteryCamAlarmSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtapocameranetwork.model.BatCamAlarmConfig;
import com.tplink.libtapocameranetwork.model.BatCamAlarmPlan;
import com.tplink.libtapocameranetwork.model.BatteryCamAlarmMultiInfo;
import com.tplink.libtapocameranetwork.model.BitwiseWeekDay;
import com.tplink.libtapocameranetwork.model.BitwiseWeekDayUtils;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.CommonSchedule;
import com.tplink.libtapocameranetwork.model.CommonStatus;
import com.tplink.libtapocameranetwork.model.HubAlarmSoundConfig;
import com.tplink.libtapocameranetwork.model.HubSirenPlayStatus;
import com.tplink.libtapocameranetwork.model.LightTypeList;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.Schedule;
import com.tplink.libtapocameranetwork.model.ScheduleParser;
import com.tplink.libtapocameranetwork.model.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.SirenStatusResult;
import com.tplink.libtapocameranetwork.model.SirenTypeList;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class BatteryCamAlarmSettingsViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static int f60756i1 = 0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static int f60757p1 = 30;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private static int f60758v1 = 60;
    public ObservableBoolean A;
    public int B;
    public int H;
    public ObservableField<String> I;
    public ObservableField<String> L;
    public ObservableField<String> M;
    public ObservableField<String> P;
    public ObservableInt Q;
    public ObservableBoolean W;
    public n20.b X;
    public ObservableBoolean Y;
    private BatCamAlarmConfig Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f60759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceModel f60760b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private io.reactivex.disposables.a f60761b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BatteryCamAlarmSettingRepository f60762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f60763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f60764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableBoolean f60765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f60766g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f60767i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MutableLiveData<String> f60768k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public MutableLiveData<Boolean> f60769o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<CommonSchedule> f60770p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private CameraComponent f60771p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60772q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60773r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60774s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final MutableLiveData<ArrayList<String>> f60775v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final MutableLiveData<HubAlarmSoundConfig> f60776w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60777x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final MutableLiveData<HubSirenPlayStatus> f60778y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public io.reactivex.disposables.b f60779z;

    class a implements df0.a {
        a() {
        }

        @Override // df0.a
        public void run() throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(false);
        }
    }

    class a0 implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60781a;

        a0(int i11) {
            this.f60781a = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.w0().postValue(Integer.valueOf(this.f60781a));
            BatteryCamAlarmSettingsViewModel.this.f60768k.postValue(BatteryCamAlarmSettingsViewModel.this.getApplication().getString(R.string.general_failed));
        }
    }

    class b implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60783a;

        b(int i11) {
            this.f60783a = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.G0().postValue(Integer.valueOf(this.f60783a));
            BatteryCamAlarmSettingsViewModel.this.f60768k.postValue(BatteryCamAlarmSettingsViewModel.this.getApplication().getString(R.string.general_failed));
        }
    }

    class b0 implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60785a;

        b0(int i11) {
            this.f60785a = i11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(true);
            BatteryCamAlarmSettingsViewModel.this.w0().postValue(Integer.valueOf(this.f60785a));
        }
    }

    class c implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60787a;

        c(String str) {
            this.f60787a = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(true);
            BatteryCamAlarmSettingsViewModel.this.G0().postValue(Integer.valueOf(BatteryCamAlarmSettingsViewModel.this.t0(this.f60787a)));
        }
    }

    class d implements df0.a {
        d() {
        }

        @Override // df0.a
        public void run() throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(false);
        }
    }

    class e implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60790a;

        e(String str) {
            this.f60790a = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.F0().postValue(this.f60790a);
            BatteryCamAlarmSettingsViewModel.this.f60768k.postValue(BatteryCamAlarmSettingsViewModel.this.getApplication().getString(R.string.general_failed));
        }
    }

    class f implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60792a;

        f(String str) {
            this.f60792a = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(true);
            BatteryCamAlarmSettingsViewModel.this.F0().postValue(this.f60792a);
        }
    }

    class g implements df0.a {
        g() {
        }

        @Override // df0.a
        public void run() throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(false);
        }
    }

    class h implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SirenStatusResult f60795a;

        h(SirenStatusResult sirenStatusResult) {
            this.f60795a = sirenStatusResult;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60768k.postValue(BatteryCamAlarmSettingsViewModel.this.getApplication().getString(R.string.general_failed));
            BatteryCamAlarmSettingsViewModel.this.D0().postValue(this.f60795a);
        }
    }

    class i implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SirenStatusParams f60797a;

        i(SirenStatusParams sirenStatusParams) {
            this.f60797a = sirenStatusParams;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(true);
            BatteryCamAlarmSettingsViewModel.this.D0().postValue(new SirenStatusResult(this.f60797a.getStatus(), 0));
        }
    }

    class j implements df0.a {
        j() {
        }

        @Override // df0.a
        public void run() throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(false);
        }
    }

    class k implements df0.g<BatteryCamAlarmMultiInfo> {
        k() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(BatteryCamAlarmMultiInfo batteryCamAlarmMultiInfo) throws Exception {
            if (batteryCamAlarmMultiInfo != null) {
                BatteryCamAlarmSettingsViewModel.this.H0(batteryCamAlarmMultiInfo.getBatCamAlarmConfig());
                BatteryCamAlarmSettingsViewModel.this.I0(batteryCamAlarmMultiInfo.getBatCamAlarmPlan());
                BatteryCamAlarmSettingsViewModel.this.L0(batteryCamAlarmMultiInfo.getSirenTypeList());
                BatteryCamAlarmSettingsViewModel.this.J0(batteryCamAlarmMultiInfo.getLightTypeList());
                BatteryCamAlarmSettingsViewModel.this.K0(batteryCamAlarmMultiInfo.getSirenStatusResult());
                if (BatteryCamAlarmSettingsViewModel.this.f60771p0.isSupportBatCamAlarmConnectHub()) {
                    if (batteryCamAlarmMultiInfo.getHubSirenEnable() != null) {
                        BatteryCamAlarmSettingsViewModel.this.f60762c.F0(batteryCamAlarmMultiInfo.getHubSirenEnable());
                    }
                    if (batteryCamAlarmMultiInfo.getHubAlarmSoundConfig() != null) {
                        BatteryCamAlarmSettingsViewModel.this.f60762c.E0(batteryCamAlarmMultiInfo.getHubAlarmSoundConfig());
                    }
                    if (batteryCamAlarmMultiInfo.getHubSirenTypeList() != null) {
                        BatteryCamAlarmSettingsViewModel.this.f60762c.I0(batteryCamAlarmMultiInfo.getHubSirenTypeList().getSirenTypeList());
                    }
                }
            }
        }
    }

    class l implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f60801a;

        l(List list) {
            this.f60801a = list;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60768k.postValue(BatteryCamAlarmSettingsViewModel.this.getApplication().getString(R.string.general_failed));
            BatteryCamAlarmSettingsViewModel.this.s0().postValue(this.f60801a);
        }
    }

    class m implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f60803a;

        m(ArrayList arrayList) {
            this.f60803a = arrayList;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(true);
            BatteryCamAlarmSettingsViewModel.this.s0().postValue(this.f60803a);
        }
    }

    class n implements df0.l<Boolean, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HubAlarmSoundConfig f60805a;

        n(HubAlarmSoundConfig hubAlarmSoundConfig) {
            this.f60805a = hubAlarmSoundConfig;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                BatteryCamAlarmSettingsViewModel.this.W1();
            }
            return BatteryCamAlarmSettingsViewModel.this.f60762c.C0(this.f60805a);
        }
    }

    class o implements df0.l<HubSirenPlayStatus, ze0.t<Boolean>> {
        o() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(HubSirenPlayStatus hubSirenPlayStatus) throws Exception {
            if (!TextUtils.equals(hubSirenPlayStatus.getStatus(), OptionSwitch.ON.getRaw())) {
                return ze0.q.h0(Boolean.FALSE);
            }
            return BatteryCamAlarmSettingsViewModel.this.f60762c.G0(new HubSirenPlayStatus(OptionSwitch.OFF.getRaw(), hubSirenPlayStatus.getSirenType()));
        }
    }

    class p implements df0.l<HubSirenPlayStatus, ze0.t<Boolean>> {
        p() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(HubSirenPlayStatus hubSirenPlayStatus) throws Exception {
            if (!TextUtils.equals(hubSirenPlayStatus.getStatus(), OptionSwitch.ON.getRaw())) {
                return ze0.q.h0(Boolean.TRUE);
            }
            hubSirenPlayStatus.setStatus(OptionSwitch.OFF.getRaw());
            return BatteryCamAlarmSettingsViewModel.this.f60762c.G0(hubSirenPlayStatus);
        }
    }

    class q implements df0.l<Boolean, ze0.t<Boolean>> {
        q() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                if (!TextUtils.equals(BatteryCamAlarmSettingsViewModel.this.f60762c.h0().getStatus(), OptionSwitch.OFF.getRaw())) {
                    return BatteryCamAlarmSettingsViewModel.this.f60762c.g0();
                }
                BatteryCamAlarmSettingsViewModel.this.W1();
            }
            return ze0.q.h0(Boolean.FALSE);
        }
    }

    class r implements df0.l<HubSirenPlayStatus, ze0.t<Boolean>> {
        r() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(HubSirenPlayStatus hubSirenPlayStatus) throws Exception {
            String status = hubSirenPlayStatus.getStatus();
            OptionSwitch optionSwitch = OptionSwitch.ON;
            if (TextUtils.equals(status, optionSwitch.getRaw())) {
                hubSirenPlayStatus.setStatus(OptionSwitch.OFF.getRaw());
            } else {
                hubSirenPlayStatus.setStatus(optionSwitch.getRaw());
            }
            return BatteryCamAlarmSettingsViewModel.this.f60762c.G0(hubSirenPlayStatus);
        }
    }

    class s implements df0.l<Boolean, HubSirenPlayStatus> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60811a;

        s(String str) {
            this.f60811a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HubSirenPlayStatus apply(Boolean bool) throws Exception {
            return new HubSirenPlayStatus(BatteryCamAlarmSettingsViewModel.this.f60762c.h0().getStatus(), this.f60811a);
        }
    }

    class t implements df0.l<HubSirenPlayStatus, ze0.t<Boolean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f60813a;

        t(String str) {
            this.f60813a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ze0.t<Boolean> apply(HubSirenPlayStatus hubSirenPlayStatus) throws Exception {
            if (TextUtils.equals(hubSirenPlayStatus.getSirenType(), this.f60813a) || !TextUtils.equals(hubSirenPlayStatus.getStatus(), OptionSwitch.ON.getRaw())) {
                return ze0.q.h0(Boolean.TRUE);
            }
            return BatteryCamAlarmSettingsViewModel.this.f60762c.G0(new HubSirenPlayStatus(OptionSwitch.OFF.getRaw(), hubSirenPlayStatus.getSirenType()));
        }
    }

    class u implements df0.g<Throwable> {
        u() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(false);
            BatteryCamAlarmSettingsViewModel.this.f60768k.postValue(BatteryCamAlarmSettingsViewModel.this.getApplication().getString(R.string.general_failed));
        }
    }

    class v implements df0.a {
        v() {
        }

        @Override // df0.a
        public void run() throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(false);
        }
    }

    class w implements df0.a {
        w() {
        }

        @Override // df0.a
        public void run() throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(false);
        }
    }

    class x implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f60818a;

        x(boolean z11) {
            this.f60818a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.F1(this.f60818a);
            BatteryCamAlarmSettingsViewModel.this.f60768k.postValue(BatteryCamAlarmSettingsViewModel.this.getApplication().getString(R.string.general_failed));
        }
    }

    class y implements df0.g<io.reactivex.disposables.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f60820a;

        y(boolean z11) {
            this.f60820a = z11;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.b bVar) throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(true);
            BatteryCamAlarmSettingsViewModel.this.F1(this.f60820a);
        }
    }

    class z implements df0.a {
        z() {
        }

        @Override // df0.a
        public void run() throws Exception {
            BatteryCamAlarmSettingsViewModel.this.f60765f.set(false);
        }
    }

    public BatteryCamAlarmSettingsViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60765f = new ObservableBoolean(false);
        this.f60766g = new ObservableBoolean(false);
        this.f60767i = new ObservableBoolean(false);
        this.f60768k = new MutableLiveData<>();
        this.f60769o = new MutableLiveData<>();
        this.f60770p = new MutableLiveData<>(CommonSchedule.ALWAYS);
        this.f60772q = new MediatorLiveData();
        Boolean bool = Boolean.FALSE;
        this.f60773r = new MutableLiveData<>(bool);
        this.f60774s = new MutableLiveData<>(bool);
        this.f60775v = new MutableLiveData<>();
        this.f60776w = new MutableLiveData<>();
        this.f60777x = new MutableLiveData<>();
        this.f60778y = new MutableLiveData<>();
        this.A = new ObservableBoolean(true);
        this.B = 0;
        this.H = 1439;
        this.I = new ObservableField<>("00:00");
        this.L = new ObservableField<>("23:59");
        this.M = new ObservableField<>();
        this.P = new ObservableField<>();
        this.Q = new ObservableInt(BR.liveTagVisible);
        this.W = new ObservableBoolean(false);
        this.Y = new ObservableBoolean(false);
        this.f60761b1 = new io.reactivex.disposables.a();
        this.f60759a = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60760b = tPCameraDeviceContext.getCameraDevice() == null ? DeviceModel.CAMERA_C200 : DeviceModel.fromValue(tPCameraDeviceContext.getCameraDevice().getModel());
        this.f60762c = (BatteryCamAlarmSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60759a, BatteryCamAlarmSettingRepository.class);
        this.M.set(getApplication().getResources().getString(R.string.patrol_schedule_time, p0(480), p0(1200)));
        this.P.set(getApplication().getResources().getString(R.string.patrol_schedule_time, p0(1200), p0(480)));
        this.I.set(p0(this.B));
        this.L.set(p0(this.H));
        if (tPCameraDeviceContext.getCameraDevice() == null || tPCameraDeviceContext.getCameraDevice().getCameraComponent() == null) {
            return;
        }
        CameraComponent cameraComponent = tPCameraDeviceContext.getCameraDevice().getCameraComponent();
        this.f60771p0 = cameraComponent;
        if (!cameraComponent.isSupportWhitelampStatusV3()) {
            this.A.set(false);
        }
        this.f60766g.set(this.f60771p0.isSupportBatCamAlarmConnectHub());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A1(n20.b bVar, Throwable th2) throws Exception {
        this.f60768k.postValue(getApplication().getString(R.string.general_failed));
        Schedule scheduleB = bVar.b();
        Y1(scheduleB);
        this.W.set(scheduleB.getIsCrossTwoDays());
        this.Q.set(scheduleB.getType());
        this.X = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B1(boolean z11, Schedule schedule, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.m1(z11);
        eVar.z0(schedule.getStartHour());
        eVar.A0(schedule.getStartMinute());
        eVar.r0(schedule.getEndHour());
        eVar.s0(schedule.getEndMinute());
        eVar.m0(schedule.getType());
    }

    private int C0(int i11, int i12) {
        return (i11 * 60) + i12;
    }

    private void C1() {
        z70.o.s(this.f60759a, this.f60764e, new h80.b() { // from class: ty.b0
            @Override // h80.b
            public final void a(Object obj) {
                this.f90260a.Z0((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private void G1(final boolean z11, final Schedule schedule) {
        z70.o.H(this.f60759a, this.f60764e, new h80.b() { // from class: ty.a0
            @Override // h80.b
            public final void a(Object obj) {
                BatteryCamAlarmSettingsViewModel.a1(z11, schedule, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0(BatCamAlarmConfig batCamAlarmConfig) {
        if (batCamAlarmConfig == null) {
            F1(false);
            return;
        }
        this.Z = batCamAlarmConfig;
        F1(batCamAlarmConfig.getEnabled() != null && batCamAlarmConfig.getEnabled().equals("on"));
        s0().postValue(batCamAlarmConfig.getModes() != null ? batCamAlarmConfig.getModes() : null);
        F0().postValue(batCamAlarmConfig.getSirenType() != null ? batCamAlarmConfig.getSirenType() : null);
        A0().postValue(batCamAlarmConfig.getLightType() != null ? batCamAlarmConfig.getLightType() : null);
        if (batCamAlarmConfig.getSirenVolume() != null) {
            String sirenVolume = batCamAlarmConfig.getSirenVolume();
            sirenVolume.hashCode();
            switch (sirenVolume) {
                case "normal":
                    G0().postValue(1);
                    break;
                case "low":
                    G0().postValue(0);
                    break;
                case "high":
                    G0().postValue(2);
                    break;
            }
        }
        w0().postValue(batCamAlarmConfig.getSirenDuration() != null ? batCamAlarmConfig.getSirenDuration() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0(BatCamAlarmPlan batCamAlarmPlan) {
        if (batCamAlarmPlan == null || batCamAlarmPlan.getAlarmPlan() == null) {
            return;
        }
        if (OptionSwitch.OFF.getRaw().equals(batCamAlarmPlan.getEnabled())) {
            this.f60770p.postValue(CommonSchedule.ALWAYS);
            return;
        }
        Schedule schedule = ScheduleParser.parseSchedule(batCamAlarmPlan.getAlarmPlan());
        if (schedule != null) {
            this.f60770p.postValue(u0(OptionSwitch.ON.getRaw().equals(batCamAlarmPlan.getEnabled()), schedule.getStartHour(), schedule.getStartMinute(), schedule.getEndHour(), schedule.getEndMinute(), schedule.getType()));
            this.Q.set(schedule.getType());
            this.W.set(schedule.getIsCrossTwoDays());
            Y1(schedule);
            this.f60762c.E().p(new n20.b(schedule));
            this.X = new n20.b(schedule);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0(LightTypeList lightTypeList) {
        if (lightTypeList == null) {
            return;
        }
        B0().postValue(lightTypeList.getLightTypeList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0(SirenStatusResult sirenStatusResult) {
        if (sirenStatusResult == null) {
            return;
        }
        D0().postValue(sirenStatusResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0(SirenTypeList sirenTypeList) {
        if (sirenTypeList == null) {
            return;
        }
        E0().postValue(sirenTypeList.getSirenTypeList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60774s.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O0(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            V1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P0(Throwable th2) throws Exception {
        this.f60773r.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q0() throws Exception {
        this.f60774s.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60774s.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S0(Boolean bool) throws Exception {
        HubAlarmSoundConfig hubAlarmSoundConfigE0 = this.f60762c.e0();
        HubSirenPlayStatus hubSirenPlayStatusH0 = this.f60762c.h0();
        this.f60776w.postValue(hubAlarmSoundConfigE0);
        if (org.apache.commons.lang.b.d(bool) && hubSirenPlayStatusH0 != null && TextUtils.isEmpty(hubSirenPlayStatusH0.getSirenType())) {
            hubSirenPlayStatusH0.setSirenType(hubAlarmSoundConfigE0.getSirenType());
            if (TextUtils.equals(hubSirenPlayStatusH0.getStatus(), OptionSwitch.ON.getRaw())) {
                V1();
            } else {
                W1();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0(Throwable th2) throws Exception {
        this.f60773r.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0() throws Exception {
        this.f60774s.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V0(io.reactivex.disposables.b bVar) throws Exception {
        this.f60765f.set(true);
    }

    private void V1() {
        io.reactivex.disposables.b bVar = this.f60779z;
        if (bVar != null && !bVar.isDisposed()) {
            this.f60779z.dispose();
        }
        HubSirenPlayStatus hubSirenPlayStatusH0 = this.f60762c.h0();
        if (hubSirenPlayStatusH0.getTimeLeft() != null) {
            this.f60778y.postValue(hubSirenPlayStatusH0);
            this.f60779z = ze0.q.h0(1).q(hubSirenPlayStatusH0.getTimeLeft().intValue(), TimeUnit.SECONDS).G(new df0.g() { // from class: ty.g0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f90271a.w1((Integer) obj);
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W0(BatteryCamAlarmMultiInfo batteryCamAlarmMultiInfo) throws Exception {
        if (batteryCamAlarmMultiInfo != null) {
            L0(batteryCamAlarmMultiInfo.getSirenTypeList());
            J0(batteryCamAlarmMultiInfo.getLightTypeList());
            K0(batteryCamAlarmMultiInfo.getSirenStatusResult());
            C1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W1() {
        io.reactivex.disposables.b bVar = this.f60779z;
        if (bVar != null && !bVar.isDisposed()) {
            this.f60779z.dispose();
        }
        HubSirenPlayStatus hubSirenPlayStatusH0 = this.f60762c.h0();
        hubSirenPlayStatusH0.setStatus(OptionSwitch.OFF.getRaw());
        this.f60778y.postValue(hubSirenPlayStatusH0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X0(Throwable th2) throws Exception {
        this.f60768k.postValue(getApplication().getString(R.string.general_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y0() throws Exception {
        this.f60765f.set(false);
    }

    private void Y1(Schedule schedule) {
        this.B = C0(schedule.getStartHour(), schedule.getStartMinute());
        this.H = C0(schedule.getEndHour(), schedule.getEndMinute());
        this.I.set(p0(this.B));
        this.L.set(p0(this.H));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z0(com.tplink.libtpmediaother.database.model.e eVar) {
        ArrayList arrayList = new ArrayList();
        if (eVar.l()) {
            arrayList.add(AbstractSiren.MODULE);
        }
        if (eVar.i()) {
            arrayList.add("light");
        }
        H0(new BatCamAlarmConfig(OptionSwitch.fromBoolean(eVar.f()).getRaw(), arrayList, eVar.m(), eVar.j(), eVar.n(), Integer.valueOf(eVar.k())));
        if (!eVar.c0()) {
            this.f60770p.postValue(CommonSchedule.ALWAYS);
            return;
        }
        this.f60770p.postValue(u0(eVar.f(), eVar.o(), eVar.p(), eVar.g(), eVar.h(), eVar.b()));
        int iO = eVar.o();
        int iP = eVar.p();
        int iG = eVar.g();
        int iH = eVar.h();
        this.W.set((iO * 60) + iP >= (iG * 60) + iH);
        this.Q.set(eVar.b());
        n20.b bVar = new n20.b(iO, iP, iG, iH, BitwiseWeekDayUtils.daysFromRawSet(eVar.b()));
        this.X = bVar;
        Y1(bVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a1(boolean z11, Schedule schedule, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.m1(z11);
        eVar.z0(schedule.getStartHour());
        eVar.A0(schedule.getStartMinute());
        eVar.r0(schedule.getEndHour());
        eVar.s0(schedule.getEndMinute());
        eVar.m0(schedule.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60765f.set(true);
        this.f60770p.postValue(CommonSchedule.ALWAYS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c1() throws Exception {
        this.f60765f.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d1(BatCamAlarmPlan batCamAlarmPlan, io.reactivex.disposables.b bVar) throws Exception {
        this.f60765f.set(true);
        I0(batCamAlarmPlan);
        this.f60770p.postValue(CommonSchedule.CUSTOM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e1() throws Exception {
        this.f60765f.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f1(int i11, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.v0(i11);
        w0().postValue(Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g1(boolean z11, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.q0(z11);
        F1(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h1(ArrayList arrayList, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.w0(arrayList.contains(AbstractSiren.MODULE));
        eVar.t0(arrayList.contains("light"));
        s0().postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i1(String str, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.y0(str);
        G0().postValue(Integer.valueOf(t0(str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60774s.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k1(Boolean bool) throws Exception {
        HubAlarmSoundConfig hubAlarmSoundConfigE0 = this.f60762c.e0();
        if (!org.apache.commons.lang.b.d(bool) || hubAlarmSoundConfigE0 == null) {
            return;
        }
        this.f60776w.postValue(hubAlarmSoundConfigE0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l1(Throwable th2) throws Exception {
        this.f60773r.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m1() throws Exception {
        this.f60774s.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60774s.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o1(Boolean bool) throws Exception {
        CommonStatus commonStatusF0 = this.f60762c.f0();
        if (!org.apache.commons.lang.b.d(bool) || commonStatusF0 == null) {
            return;
        }
        this.f60777x.postValue(Boolean.valueOf(OptionSwitch.isOn(commonStatusF0.getEnabled())));
    }

    private String p0(int i11) {
        return com.tplink.libbaseui.base.utils.y.a(getApplication().getApplicationContext(), i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p1(Throwable th2) throws Exception {
        this.f60773r.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q1() throws Exception {
        this.f60774s.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60765f.set(true);
        this.f60770p.postValue(CommonSchedule.DAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s1() throws Exception {
        this.f60765f.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60765f.set(true);
        this.f60770p.postValue(CommonSchedule.NIGHT);
    }

    private CommonSchedule u0(boolean z11, int i11, int i12, int i13, int i14, int i15) {
        return !z11 ? CommonSchedule.ALWAYS : (i11 == 8 && i12 == 0 && i13 == 20 && i14 == 0 && i15 == 127) ? CommonSchedule.DAY : (i11 == 20 && i12 == 0 && i13 == 8 && i14 == 0 && i15 == 127) ? CommonSchedule.NIGHT : CommonSchedule.CUSTOM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u1() throws Exception {
        this.f60765f.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v1(String str, com.tplink.libtpmediaother.database.model.e eVar) {
        eVar.x0(str);
        F0().postValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w1(Integer num) throws Exception {
        W1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x1(io.reactivex.disposables.b bVar) throws Exception {
        this.f60774s.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y1() throws Exception {
        this.f60774s.postValue(Boolean.FALSE);
        this.f60772q.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z1(n20.b bVar) throws Exception {
        r10.d.H0().z1(this.f60759a, xc0.b.g(bVar.b()));
    }

    public MutableLiveData<String> A0() {
        return this.f60762c.f65913n;
    }

    public MutableLiveData<List> B0() {
        return this.f60762c.f65910k;
    }

    public MutableLiveData<SirenStatusResult> D0() {
        return this.f60762c.f65917r;
    }

    public void D1() {
        this.f60775v.postValue(this.f60762c.i0());
        this.f60777x.postValue(Boolean.valueOf(OptionSwitch.isOn(this.f60762c.f0().getEnabled())));
        this.f60776w.postValue(this.f60762c.e0());
        HubSirenPlayStatus hubSirenPlayStatusH0 = this.f60762c.h0();
        if (TextUtils.isEmpty(hubSirenPlayStatusH0.getSirenType())) {
            return;
        }
        this.f60778y.postValue(hubSirenPlayStatusH0);
    }

    public MutableLiveData<List> E0() {
        return this.f60762c.f65909j;
    }

    public boolean[] E1(int i11) {
        List<BitwiseWeekDay> allDays = BitwiseWeekDayUtils.getAllDays();
        List<BitwiseWeekDay> listDaysFromRawSet = BitwiseWeekDayUtils.daysFromRawSet(i11);
        boolean[] zArr = new boolean[allDays.size()];
        for (int i12 = 0; i12 < allDays.size(); i12++) {
            zArr[i12] = listDaysFromRawSet.contains(allDays.get(i12));
        }
        return zArr;
    }

    public MutableLiveData<String> F0() {
        return this.f60762c.f65912m;
    }

    public void F1(boolean z11) {
        this.Y.set(z11);
        q0().postValue(Boolean.valueOf(z11));
    }

    public MutableLiveData<Integer> G0() {
        return this.f60762c.f65911l;
    }

    public int H1(int i11) {
        if (i11 < 0 || i11 > 15) {
            return ((i11 < 16 || i11 > 45) && i11 >= 46 && i11 <= 60) ? 2 : 1;
        }
        return 0;
    }

    public void I1() {
        Schedule schedule = new Schedule(0, 0, 0, 0, BR.liveTagVisible);
        if (this.f60763d == 3) {
            this.f60762c.B0(new BatCamAlarmPlan(OptionSwitch.OFF.getRaw(), ScheduleParser.formatAlarmSchedule(schedule))).o(new df0.g() { // from class: ty.a
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f90256a.b1((io.reactivex.disposables.b) obj);
                }
            }).k(new df0.a() { // from class: ty.l
                @Override // df0.a
                public final void run() throws Exception {
                    this.f90284a.c1();
                }
            }).C();
        } else {
            this.f60770p.postValue(CommonSchedule.ALWAYS);
            G1(false, schedule);
        }
        this.X = new n20.b(schedule);
    }

    public void J1() {
        Schedule schedule;
        if (this.f60763d == 3) {
            String strR = r10.d.H0().R(this.f60759a);
            schedule = TextUtils.isEmpty(strR) ? null : (Schedule) xc0.b.f(strR, Schedule.class);
            if (schedule == null) {
                schedule = new Schedule(9, 0, 17, 0, 62);
            }
            final BatCamAlarmPlan batCamAlarmPlan = new BatCamAlarmPlan(OptionSwitch.ON.getRaw(), ScheduleParser.formatAlarmSchedule(schedule));
            this.f60762c.B0(batCamAlarmPlan).o(new df0.g() { // from class: ty.c
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f90261a.d1(batCamAlarmPlan, (io.reactivex.disposables.b) obj);
                }
            }).k(new df0.a() { // from class: ty.d
                @Override // df0.a
                public final void run() throws Exception {
                    this.f90264a.e1();
                }
            }).C();
        } else {
            String strC0 = this.f60764e ? r10.d.H0().c0(this.f60759a) : r10.d.H0().J(this.f60759a);
            schedule = TextUtils.isEmpty(strC0) ? null : (Schedule) xc0.b.f(strC0, Schedule.class);
            if (schedule == null) {
                schedule = new Schedule(9, 0, 17, 0, 62);
            }
            I0(new BatCamAlarmPlan("on", ScheduleParser.formatAlarmSchedule(schedule)));
            G1(true, schedule);
        }
        this.X = new n20.b(schedule);
    }

    public void K1(final int i11) {
        if (this.f60763d != 3) {
            z70.o.H(this.f60759a, this.f60764e, new h80.b() { // from class: ty.m0
                @Override // h80.b
                public final void a(Object obj) {
                    this.f90289a.f1(i11, (com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
            return;
        }
        BatCamAlarmConfig batCamAlarmConfigB0 = this.f60762c.b0();
        int iIntValue = w0().getValue() == null ? 5 : w0().getValue().intValue();
        batCamAlarmConfigB0.setSirenDuration(Integer.valueOf(i11));
        this.f60762c.z0(batCamAlarmConfigB0).o(new b0(i11)).m(new a0(iIntValue)).k(new z()).C();
    }

    public void L1(final boolean z11) {
        if (this.f60763d != 3) {
            z70.o.H(this.f60759a, this.f60764e, new h80.b() { // from class: ty.i0
                @Override // h80.b
                public final void a(Object obj) {
                    this.f90276a.g1(z11, (com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
            return;
        }
        BatCamAlarmConfig batCamAlarmConfigB0 = this.f60762c.b0();
        batCamAlarmConfigB0.setEnabled(OptionSwitch.fromBoolean(z11).getRaw());
        this.f60762c.z0(batCamAlarmConfigB0).o(new y(z11)).m(new x(q0().getValue() == null ? !z11 : q0().getValue().booleanValue())).k(new w()).C();
    }

    @SuppressLint({"CheckResult"})
    public void M0(int i11) {
        this.f60763d = i11;
        this.f60764e = i11 == 1;
        if (i11 == 3) {
            this.f60765f.set(true);
            this.f60761b1.c(this.f60762c.c0(this.f60771p0).B(new v()).E(new u()).M0(new k()));
        } else {
            this.f60767i.set(true);
            this.f60761b1.c(this.f60762c.c0(this.f60771p0).H(new df0.g() { // from class: ty.n
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f90291a.V0((io.reactivex.disposables.b) obj);
                }
            }).G(new df0.g() { // from class: ty.o
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f90294a.W0((BatteryCamAlarmMultiInfo) obj);
                }
            }).E(new df0.g() { // from class: ty.p
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f90296a.X0((Throwable) obj);
                }
            }).A(new df0.a() { // from class: ty.q
                @Override // df0.a
                public final void run() throws Exception {
                    this.f90297a.Y0();
                }
            }).L0());
        }
    }

    public void M1(final ArrayList<String> arrayList) {
        if (this.f60763d != 3) {
            z70.o.H(this.f60759a, this.f60764e, new h80.b() { // from class: ty.n0
                @Override // h80.b
                public final void a(Object obj) {
                    this.f90292a.h1(arrayList, (com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
            return;
        }
        BatCamAlarmConfig batCamAlarmConfigB0 = this.f60762c.b0();
        batCamAlarmConfigB0.setModes(arrayList);
        List arrayList2 = new ArrayList();
        arrayList2.add(AbstractSiren.MODULE);
        if (s0().getValue() != null) {
            arrayList2 = s0().getValue();
        }
        this.f60762c.z0(batCamAlarmConfigB0).o(new m(arrayList)).m(new l(arrayList2)).k(new j()).C();
    }

    public void N1(final String str) {
        if (this.f60763d != 3) {
            z70.o.H(this.f60759a, this.f60764e, new h80.b() { // from class: ty.i
                @Override // h80.b
                public final void a(Object obj) {
                    this.f90274a.i1(str, (com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
            return;
        }
        BatCamAlarmConfig batCamAlarmConfigB0 = this.f60762c.b0();
        int iIntValue = G0().getValue() == null ? 1 : G0().getValue().intValue();
        batCamAlarmConfigB0.setSirenVolume(str);
        this.f60762c.z0(batCamAlarmConfigB0).o(new c(str)).m(new b(iIntValue)).k(new a()).C();
    }

    public void O1(int i11) {
        this.f60763d = i11;
        this.f60764e = i11 == 1;
    }

    public void P1(HubAlarmSoundConfig hubAlarmSoundConfig) {
        ze0.q.h0(this.f60762c.h0()).P(new o()).P(new n(hubAlarmSoundConfig)).H(new df0.g() { // from class: ty.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90266a.j1((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: ty.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90268a.k1((Boolean) obj);
            }
        }).E(new df0.g() { // from class: ty.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90270a.l1((Throwable) obj);
            }
        }).A(new df0.a() { // from class: ty.h
            @Override // df0.a
            public final void run() throws Exception {
                this.f90272a.m1();
            }
        }).L0();
    }

    public void Q1(CommonStatus commonStatus) {
        this.f60762c.D0(commonStatus).H(new df0.g() { // from class: ty.w
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90303a.n1((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: ty.h0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90273a.o1((Boolean) obj);
            }
        }).E(new df0.g() { // from class: ty.j0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90280a.p1((Throwable) obj);
            }
        }).A(new df0.a() { // from class: ty.k0
            @Override // df0.a
            public final void run() throws Exception {
                this.f90283a.q1();
            }
        }).L0();
    }

    public void R1() {
        Schedule schedule = new Schedule(8, 0, 20, 0, BR.liveTagVisible);
        if (this.f60763d == 3) {
            this.f60762c.B0(new BatCamAlarmPlan(OptionSwitch.ON.getRaw(), ScheduleParser.formatAlarmSchedule(schedule))).o(new df0.g() { // from class: ty.r
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f90298a.r1((io.reactivex.disposables.b) obj);
                }
            }).k(new df0.a() { // from class: ty.s
                @Override // df0.a
                public final void run() throws Exception {
                    this.f90299a.s1();
                }
            }).C();
        } else {
            this.f60770p.postValue(CommonSchedule.DAY);
            G1(true, schedule);
        }
        this.X = new n20.b(schedule);
    }

    public void S1() {
        Schedule schedule = new Schedule(20, 0, 8, 0, BR.liveTagVisible);
        if (this.f60763d == 3) {
            this.f60762c.B0(new BatCamAlarmPlan(OptionSwitch.ON.getRaw(), ScheduleParser.formatAlarmSchedule(schedule))).o(new df0.g() { // from class: ty.t
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f90300a.t1((io.reactivex.disposables.b) obj);
                }
            }).k(new df0.a() { // from class: ty.u
                @Override // df0.a
                public final void run() throws Exception {
                    this.f90301a.u1();
                }
            }).C();
        } else {
            this.f60770p.postValue(CommonSchedule.NIGHT);
            G1(true, schedule);
        }
        this.X = new n20.b(schedule);
    }

    public void T1(String str, boolean z11) {
        this.f60769o.postValue(Boolean.valueOf(!z11));
        SirenStatusParams sirenStatusParams = new SirenStatusParams(OptionSwitch.fromBoolean(!z11).getRaw(), str, null, null);
        this.f60762c.H0(sirenStatusParams).o(new i(sirenStatusParams)).m(new h(D0().getValue() == null ? new SirenStatusResult("off", 0) : D0().getValue())).k(new g()).C();
    }

    public void U1(final String str) {
        if (this.f60763d != 3) {
            z70.o.H(this.f60759a, this.f60764e, new h80.b() { // from class: ty.l0
                @Override // h80.b
                public final void a(Object obj) {
                    this.f90285a.v1(str, (com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
            return;
        }
        BatCamAlarmConfig batCamAlarmConfigB0 = this.f60762c.b0();
        batCamAlarmConfigB0.setSirenType(str);
        this.f60762c.z0(batCamAlarmConfigB0).o(new f(str)).m(new e(F0().getValue() == null ? "Siren" : F0().getValue())).k(new d()).C();
    }

    public void X1() {
        ze0.q.h0(this.f60762c.h0()).H(new df0.g() { // from class: ty.o0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90295a.x1((io.reactivex.disposables.b) obj);
            }
        }).P(new p()).A(new df0.a() { // from class: ty.b
            @Override // df0.a
            public final void run() throws Exception {
                this.f90259a.y1();
            }
        }).L0();
    }

    public void Z1(final boolean z11, int i11, int i12, @NonNull List<BitwiseWeekDay> list) {
        int i13 = (i11 / 60) % 24;
        int i14 = i11 % 60;
        int i15 = (i12 / 60) % 24;
        int i16 = i12 % 60;
        final n20.b bVar = new n20.b(i13, i14, i15, i16, list);
        final Schedule scheduleB = bVar.b();
        final n20.b bVar2 = this.X;
        Y1(scheduleB);
        this.W.set(scheduleB.getIsCrossTwoDays());
        this.Q.set(scheduleB.getType());
        this.X = bVar;
        if (this.f60763d == 3) {
            this.f60762c.B0(new BatCamAlarmPlan(OptionSwitch.fromBoolean(z11).getRaw(), ScheduleParser.formatAlarmSchedule(bVar.b()))).E(new df0.a() { // from class: ty.j
                @Override // df0.a
                public final void run() throws Exception {
                    this.f90278a.z1(bVar);
                }
            }, new df0.g() { // from class: ty.k
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f90281a.A1(bVar2, (Throwable) obj);
                }
            });
            return;
        }
        if (u0(z11, i13, i14, i15, i16, BitwiseWeekDayUtils.daysToRawSet(list)) == CommonSchedule.CUSTOM) {
            if (this.f60764e) {
                r10.d.H0().I1(this.f60759a, xc0.b.g(bVar.b()));
            } else {
                r10.d.H0().q1(this.f60759a, xc0.b.g(bVar.b()));
            }
        }
        z70.o.H(this.f60759a, this.f60764e, new h80.b() { // from class: ty.m
            @Override // h80.b
            public final void a(Object obj) {
                BatteryCamAlarmSettingsViewModel.B1(z11, scheduleB, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    public int e0(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? f60757p1 : f60758v1 : f60757p1 : f60756i1;
    }

    public void o0(String str) {
        ze0.q.h0(this.f60762c.h0()).H(new df0.g() { // from class: ty.c0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90263a.N0((io.reactivex.disposables.b) obj);
            }
        }).P(new t(str)).i0(new s(str)).P(new r()).P(new q()).G(new df0.g() { // from class: ty.d0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90265a.O0((Boolean) obj);
            }
        }).E(new df0.g() { // from class: ty.e0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90267a.P0((Throwable) obj);
            }
        }).A(new df0.a() { // from class: ty.f0
            @Override // df0.a
            public final void run() throws Exception {
                this.f90269a.Q0();
            }
        }).L0();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        io.reactivex.disposables.b bVar = this.f60779z;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f60779z.dispose();
    }

    public MutableLiveData<Boolean> q0() {
        return this.f60762c.f65907h;
    }

    public n20.b r0() {
        return this.X;
    }

    public MutableLiveData<List> s0() {
        return this.f60762c.f65908i;
    }

    public int t0(String str) {
        if (str == null) {
            return 1;
        }
        if (str.equals("low")) {
            return 0;
        }
        return !str.equals("high") ? 1 : 2;
    }

    public DeviceModel v0() {
        return this.f60760b;
    }

    public MutableLiveData<Integer> w0() {
        return this.f60762c.f65914o;
    }

    public MutableLiveData<String> x0() {
        return this.f60768k;
    }

    public int y0(String str) {
        ArrayList<String> arrayListI0 = this.f60762c.i0();
        if (arrayListI0 == null || arrayListI0.isEmpty()) {
            return -1;
        }
        for (int i11 = 0; i11 < arrayListI0.size(); i11++) {
            if (TextUtils.equals(arrayListI0.get(i11), str)) {
                return i11;
            }
        }
        return -1;
    }

    public void z0() {
        this.f60762c.j0().H(new df0.g() { // from class: ty.v
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90302a.R0((io.reactivex.disposables.b) obj);
            }
        }).G(new df0.g() { // from class: ty.x
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90304a.S0((Boolean) obj);
            }
        }).E(new df0.g() { // from class: ty.y
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f90305a.T0((Throwable) obj);
            }
        }).A(new df0.a() { // from class: ty.z
            @Override // df0.a
            public final void run() throws Exception {
                this.f90306a.U0();
            }
        }).L0();
    }
}
