package com.tplink.libtapocameraapi.repo;

import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.AlarmCapability;
import com.tplink.libtapocameranetwork.model.AlarmEventTypeInfo;
import com.tplink.libtapocameranetwork.model.AlarmInfo;
import com.tplink.libtapocameranetwork.model.AlarmMode;
import com.tplink.libtapocameranetwork.model.AlarmPlanInfo;
import com.tplink.libtapocameranetwork.model.AlarmSoundType;
import com.tplink.libtapocameranetwork.model.AlarmType;
import com.tplink.libtapocameranetwork.model.AlarmTypeList;
import com.tplink.libtapocameranetwork.model.AlarmVolumeType;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.MsgAlarmConfigV2;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Schedule;
import com.tplink.libtapocameranetwork.model.ScheduleParser;
import com.tplink.libtapocameranetwork.model.SetMsgAlarmInfo;
import com.tplink.libtapocameranetwork.model.UsrDefAudioFile;
import com.tplink.libtapocameranetwork.model.UsrDefAudioFiles;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AlarmSettingRepository extends BaseAlarmSettingRepository {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AlarmEventTypeInfo f65892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f65893g;

    public AlarmSettingRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        if (tPCameraDeviceContext == null || tPCameraDeviceContext.getCameraDevice() == null || tPCameraDeviceContext.getCameraDevice().getCameraComponent() == null) {
            return;
        }
        this.f65893g = tPCameraDeviceContext.getCameraDevice().getCameraComponent().getComponent(ComponentType.ALERT) == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(String str, Response response) throws Exception {
        Iterator<UsrDefAudioFile> it = this.f65903d.iterator();
        while (it.hasNext()) {
            if (it.next().getId().equals(str)) {
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean B0(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C0(AlarmEventTypeInfo alarmEventTypeInfo) throws Exception {
        this.f65892f = alarmEventTypeInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(Response response) throws Exception {
        List<UsrDefAudioFile> usrDefAudio = ((UsrDefAudioFiles) response.getResult()).getUsrDefAudio();
        if (usrDefAudio != null) {
            this.f65903d.clear();
            this.f65903d.addAll(usrDefAudio);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(MsgAlarmConfigV2 msgAlarmConfigV2) throws Exception {
        this.f65901b.n(OptionSwitch.isOn(msgAlarmConfigV2.getChn1MsgAlarmInfo().getEnabled()));
        List<AlarmMode> listFromStringList = AlarmMode.fromStringList(msgAlarmConfigV2.getChn1MsgAlarmInfo().getAlarmMode());
        this.f65901b.o(listFromStringList.contains(AlarmMode.LIGHT));
        this.f65901b.r(listFromStringList.contains(AlarmMode.SOUND));
        this.f65901b.s(AlarmSoundType.fromString(msgAlarmConfigV2.getChn1MsgAlarmInfo().getAlarmType()));
        this.f65901b.l(msgAlarmConfigV2.getChn1MsgAlarmInfo().getAlarmType());
        this.f65901b.m(msgAlarmConfigV2.getChn1MsgAlarmInfo().getAlarmVolume());
        this.f65901b.k(msgAlarmConfigV2.getChn1MsgAlarmInfo().getAlarmDuration());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G0(Throwable th2) throws Exception {
        qb0.a.h(th2, "loadConfig failed: " + th2.getMessage(), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean H0(MsgAlarmConfigV2 msgAlarmConfigV2) throws Exception {
        return Boolean.valueOf(OptionSwitch.isOn(msgAlarmConfigV2.getChn1MsgAlarmInfo().getEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0(AlarmInfo alarmInfo) throws Exception {
        List<AlarmMode> listFromStringList = AlarmMode.fromStringList(alarmInfo.getModes());
        this.f65901b.n(OptionSwitch.isOn(alarmInfo.getEnabled()));
        this.f65901b.o(listFromStringList.contains(AlarmMode.LIGHT));
        this.f65901b.r(listFromStringList.contains(AlarmMode.SOUND));
        this.f65901b.s(AlarmSoundType.fromString(alarmInfo.getAlarmType()));
        this.f65901b.l(alarmInfo.getAlarmType());
        this.f65901b.m(alarmInfo.getAlarmVolume());
        this.f65901b.k(alarmInfo.getAlarmDuration());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean J0(AlarmInfo alarmInfo) throws Exception {
        return Boolean.valueOf(OptionSwitch.isOn(alarmInfo.getEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0(n20.c cVar) throws Exception {
        this.f65901b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L0(Throwable th2) throws Exception {
        qb0.a.h(th2, "loadConfig failed: " + th2.getMessage(), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response M0(Throwable th2) throws Exception {
        return new Response(0, "getAlertTypeList", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t N0(Response response) throws Exception {
        this.f65904e.clear();
        if (response.getResult() != null) {
            this.f65904e.addAll(((AlarmTypeList) response.getResult()).getAlertTypeList());
        }
        return t().s2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O0(n20.a aVar) throws Exception {
        this.f65901b = aVar.f83089a;
        AlarmCapability alarmCapability = aVar.f83090b;
        this.f65902c = alarmCapability;
        if (alarmCapability != null) {
            this.f65903d.clear();
            this.f65903d.addAll(aVar.f83091c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q0(Throwable th2) throws Exception {
        qb0.a.h(th2, "loadConfig failed: " + th2.getMessage(), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean S0(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0(AlarmInfo alarmInfo, Boolean bool) throws Exception {
        List<AlarmMode> listFromStringList = AlarmMode.fromStringList(alarmInfo.getModes());
        this.f65901b.n(OptionSwitch.isOn(alarmInfo.getEnabled()));
        this.f65901b.o(listFromStringList.contains(AlarmMode.LIGHT));
        this.f65901b.r(listFromStringList.contains(AlarmMode.SOUND));
        this.f65901b.s(AlarmSoundType.fromString(alarmInfo.getAlarmType()));
        this.f65901b.l(alarmInfo.getAlarmType());
        this.f65901b.m(alarmInfo.getAlarmVolume());
        this.f65901b.k(alarmInfo.getAlarmDuration());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean U0(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V0(AlarmPlanInfo alarmPlanInfo, Boolean bool) throws Exception {
        this.f65901b.q(OptionSwitch.isOn(alarmPlanInfo.getEnabled()));
        Schedule schedule = ScheduleParser.parseSchedule(alarmPlanInfo.getPlan());
        if (schedule != null) {
            this.f65901b.p(new n20.b(schedule));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean W0(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X0(SetMsgAlarmInfo setMsgAlarmInfo, Boolean bool) throws Exception {
        if (setMsgAlarmInfo.getAlarmMode() != null) {
            List<AlarmMode> listFromStringList = AlarmMode.fromStringList(setMsgAlarmInfo.getAlarmMode());
            this.f65901b.o(listFromStringList.contains(AlarmMode.LIGHT));
            this.f65901b.r(listFromStringList.contains(AlarmMode.SOUND));
        }
        if (setMsgAlarmInfo.getEnabled() != null) {
            this.f65901b.n(OptionSwitch.isOn(setMsgAlarmInfo.getEnabled()));
        }
        if (setMsgAlarmInfo.getAlarmType() != null) {
            this.f65901b.s(AlarmSoundType.fromString(setMsgAlarmInfo.getAlarmType()));
            this.f65901b.l(setMsgAlarmInfo.getAlarmType());
        }
        if (setMsgAlarmInfo.getAlarmDuration() != null) {
            this.f65901b.k(setMsgAlarmInfo.getAlarmDuration());
        }
        if (setMsgAlarmInfo.getAlarmVolume() != null) {
            this.f65901b.m(setMsgAlarmInfo.getAlarmVolume());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean Z0(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a1(AlarmVolumeType alarmVolumeType, Boolean bool) throws Exception {
        this.f65901b.m(alarmVolumeType.getRaw());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b1(Response response) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean c1(Response response) throws Exception {
        return Boolean.TRUE;
    }

    private ze0.q<Boolean> f1(final AlarmInfo alarmInfo) {
        return t().D7(alarmInfo).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return AlarmSettingRepository.S0((Response) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.x
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66705a.T0(alarmInfo, (Boolean) obj);
            }
        });
    }

    private ze0.q<Boolean> g1(final AlarmPlanInfo alarmPlanInfo) {
        return t().F7(alarmPlanInfo).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.o0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AlarmSettingRepository.U0((Response) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66485a.V0(alarmPlanInfo, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static n20.a t0(MsgAlarmConfigV2 msgAlarmConfigV2, AlarmPlanInfo alarmPlanInfo) {
        n20.c cVar = new n20.c();
        List<AlarmMode> listFromStringList = AlarmMode.fromStringList(msgAlarmConfigV2.getChn1MsgAlarmInfo().getAlarmMode());
        cVar.n(OptionSwitch.isOn(msgAlarmConfigV2.getChn1MsgAlarmInfo().getEnabled()));
        cVar.o(listFromStringList.contains(AlarmMode.LIGHT));
        cVar.r(listFromStringList.contains(AlarmMode.SOUND));
        cVar.s(AlarmSoundType.fromString(msgAlarmConfigV2.getChn1MsgAlarmInfo().getAlarmType()));
        cVar.l(msgAlarmConfigV2.getChn1MsgAlarmInfo().getAlarmType());
        cVar.m(msgAlarmConfigV2.getChn1MsgAlarmInfo().getAlarmVolume());
        cVar.k(msgAlarmConfigV2.getChn1MsgAlarmInfo().getAlarmDuration());
        if (alarmPlanInfo != null) {
            cVar.q(OptionSwitch.isOn(alarmPlanInfo.getEnabled()));
            Schedule schedule = ScheduleParser.parseSchedule(alarmPlanInfo.getPlan());
            if (schedule != null) {
                cVar.p(new n20.b(schedule));
            }
        }
        return new n20.a(cVar, msgAlarmConfigV2.getCapability(), msgAlarmConfigV2.getUsrDefAudioFiles());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static n20.c u0(AlarmInfo alarmInfo, AlarmPlanInfo alarmPlanInfo) {
        n20.c cVar = new n20.c();
        List<AlarmMode> listFromStringList = AlarmMode.fromStringList(alarmInfo.getModes());
        cVar.n(OptionSwitch.isOn(alarmInfo.getEnabled()));
        cVar.o(listFromStringList.contains(AlarmMode.LIGHT));
        cVar.r(listFromStringList.contains(AlarmMode.SOUND));
        cVar.s(AlarmSoundType.fromString(alarmInfo.getAlarmType()));
        cVar.l(alarmInfo.getAlarmType());
        cVar.m(alarmInfo.getAlarmVolume());
        cVar.k(alarmInfo.getAlarmDuration());
        cVar.q(OptionSwitch.isOn(alarmPlanInfo.getEnabled()));
        Schedule schedule = ScheduleParser.parseSchedule(alarmPlanInfo.getPlan());
        if (schedule != null) {
            cVar.p(new n20.b(schedule));
        }
        return cVar;
    }

    private AlarmInfo w0() {
        AlarmSoundType alarmSoundTypeF = this.f65901b.f();
        if (alarmSoundTypeF == null) {
            alarmSoundTypeF = AlarmSoundType.ALARM;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f65901b.j() || this.f65901b.h()) {
            if (this.f65901b.h()) {
                arrayList.add(AlarmMode.LIGHT.getRaw());
            }
            if (this.f65901b.j()) {
                arrayList.add(AlarmMode.SOUND.getRaw());
            }
        } else {
            arrayList.add(AlarmMode.SOUND.getRaw());
        }
        return new AlarmInfo(alarmSoundTypeF.getRaw(), OptionSwitch.fromBoolean(this.f65901b.g()).getRaw(), "0", arrayList);
    }

    @Override // com.tplink.libtapocameraapi.repo.BaseAlarmSettingRepository
    public ze0.q<Boolean> K() {
        return this.f65893g ? t().s2().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.a0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66193a.F0((MsgAlarmConfigV2) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.b0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                AlarmSettingRepository.G0((Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.c0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AlarmSettingRepository.H0((MsgAlarmConfigV2) obj);
            }
        }) : t().v2().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.d0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66319a.I0((AlarmInfo) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.e0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AlarmSettingRepository.J0((AlarmInfo) obj);
            }
        });
    }

    public ze0.q<n20.c> d1() {
        Object objK = t().x2().k(t20.m.i());
        return this.f65893g ? t().u2().s0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return AlarmSettingRepository.M0((Throwable) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66669a.N0((Response) obj);
            }
        }).k(t20.m.i()).s1(objK, new df0.c() { // from class: com.tplink.libtapocameraapi.repo.g0
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return AlarmSettingRepository.t0((MsgAlarmConfigV2) obj, (AlarmPlanInfo) obj2);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.i0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66430a.O0((n20.a) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.j0
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((n20.a) obj).f83089a;
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.k0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                AlarmSettingRepository.Q0((Throwable) obj);
            }
        }) : t().v2().k(t20.m.i()).s1(objK, new df0.c() { // from class: com.tplink.libtapocameraapi.repo.l0
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return AlarmSettingRepository.u0((AlarmInfo) obj, (AlarmPlanInfo) obj2);
            }
        }).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.m0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66512a.K0((n20.c) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.n0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                AlarmSettingRepository.L0((Throwable) obj);
            }
        });
    }

    public ze0.q<Boolean> e1(String str, String str2) {
        return t().p7(str, str2).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.y
            @Override // df0.g
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
    }

    public ze0.q<Boolean> h1(final SetMsgAlarmInfo setMsgAlarmInfo) {
        return t().A7(setMsgAlarmInfo).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.r
            @Override // df0.l
            public final Object apply(Object obj) {
                return AlarmSettingRepository.W0((Boolean) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.s
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66609a.X0(setMsgAlarmInfo, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.t
            @Override // df0.g
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
    }

    public void i1(boolean z11) {
        this.f65901b.n(z11);
    }

    public ze0.a j1(List<AlarmType> list) {
        return t().E7(list).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).b0();
    }

    public void k1(boolean z11) {
        this.f65893g = z11;
    }

    public ze0.q<Boolean> l1(final AlarmVolumeType alarmVolumeType) {
        return t().G7(alarmVolumeType).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return AlarmSettingRepository.Z0((Response) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66573a.a1(alarmVolumeType, (Boolean) obj);
            }
        });
    }

    public ze0.q<Boolean> m1() {
        return t().k9().R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.o
            @Override // df0.l
            public final Object apply(Object obj) {
                return AlarmSettingRepository.b1((Response) obj);
            }
        });
    }

    public void n1(AlarmInfo alarmInfo) {
        if (alarmInfo != null) {
            List<AlarmMode> listFromStringList = AlarmMode.fromStringList(alarmInfo.getModes());
            this.f65901b.n(OptionSwitch.isOn(alarmInfo.getEnabled()));
            this.f65901b.o(listFromStringList.contains(AlarmMode.LIGHT));
            this.f65901b.r(listFromStringList.contains(AlarmMode.SOUND));
            this.f65901b.s(AlarmSoundType.fromString(alarmInfo.getAlarmType()));
            this.f65901b.l(alarmInfo.getAlarmType());
            this.f65901b.m(alarmInfo.getAlarmVolume());
            this.f65901b.k(alarmInfo.getAlarmDuration());
        }
    }

    public ze0.q<Boolean> o1(String str, boolean z11) {
        return t().l9(str, z11).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return AlarmSettingRepository.c1((Response) obj);
            }
        });
    }

    public ze0.q<Boolean> q0(boolean z11, boolean z12) {
        ArrayList arrayList = new ArrayList();
        if (z12) {
            arrayList.add(AlarmMode.LIGHT.getRaw());
        }
        if (z11) {
            arrayList.add(AlarmMode.SOUND.getRaw());
        }
        if (this.f65893g) {
            return h1(new SetMsgAlarmInfo(null, null, arrayList));
        }
        AlarmInfo alarmInfoW0 = w0();
        return f1(new AlarmInfo(alarmInfoW0.getAlarmType(), alarmInfoW0.getEnabled(), alarmInfoW0.getLightType(), arrayList));
    }

    public ze0.q<Boolean> r0(boolean z11, n20.b bVar) {
        return g1(new AlarmPlanInfo(OptionSwitch.fromBoolean(z11).getRaw(), ScheduleParser.formatAlarmSchedule(bVar.b())));
    }

    public ze0.q<Boolean> s0(String str) {
        if (this.f65893g) {
            return h1(new SetMsgAlarmInfo(null, str));
        }
        AlarmInfo alarmInfoW0 = w0();
        return f1(new AlarmInfo(str, alarmInfoW0.getEnabled(), alarmInfoW0.getLightType(), alarmInfoW0.getModes()));
    }

    public ze0.q<Boolean> v0(final String str) {
        return t().i2(Collections.singletonList(str)).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.f0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66362a.A0(str, (Response) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.h0
            @Override // df0.l
            public final Object apply(Object obj) {
                return AlarmSettingRepository.B0((Response) obj);
            }
        });
    }

    public ze0.q<AlarmEventTypeInfo> x0() {
        return t().w2().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.u
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66649a.C0((AlarmEventTypeInfo) obj);
            }
        });
    }

    public ze0.q<Boolean> y0() {
        return t().n4().G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.m
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66511a.D0((Response) obj);
            }
        }).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.n
            @Override // df0.g
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
    }

    @Override // com.tplink.libtapocameraapi.repo.BaseAlarmSettingRepository
    public ze0.q<Boolean> z(boolean z11) {
        if (this.f65893g) {
            return h1(new SetMsgAlarmInfo(OptionSwitch.fromBoolean(z11).getRaw()));
        }
        AlarmInfo alarmInfoW0 = w0();
        return f1(new AlarmInfo(alarmInfoW0.getAlarmType(), OptionSwitch.fromBoolean(z11).getRaw(), alarmInfoW0.getLightType(), alarmInfoW0.getModes()));
    }

    public boolean z0() {
        return this.f65893g;
    }
}
