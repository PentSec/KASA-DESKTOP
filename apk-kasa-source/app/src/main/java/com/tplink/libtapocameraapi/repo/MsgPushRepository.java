package com.tplink.libtapocameraapi.repo;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.MsgPushEvent;
import com.tplink.libtapocameranetwork.model.MsgPushInfo;
import com.tplink.libtapocameranetwork.model.MsgPushPlanInfo;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.PushEventItem;
import com.tplink.libtapocameranetwork.model.Schedule;
import com.tplink.libtapocameranetwork.model.ScheduleParser;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class MsgPushRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n20.i f66083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MutableLiveData<Boolean> f66084c;

    class a implements df0.c<MsgPushInfo, MsgPushPlanInfo, Boolean> {
        a() {
        }

        @Override // df0.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(MsgPushInfo msgPushInfo, MsgPushPlanInfo msgPushPlanInfo) throws Exception {
            MsgPushRepository.this.f66083b.f(OptionSwitch.isOn(msgPushInfo.getNotificationEnabled()));
            MsgPushRepository.this.f66083b.g(OptionSwitch.isOn(msgPushInfo.getRichNotificationEnabled()));
            MsgPushRepository.this.f66084c.postValue(Boolean.valueOf(OptionSwitch.isOn(msgPushInfo.getRichNotificationEnabled())));
            MsgPushRepository.this.f66083b.e(OptionSwitch.isOn(msgPushPlanInfo.getEnabled()));
            MsgPushRepository.this.f66083b.h(ScheduleParser.parseSchedule(msgPushPlanInfo.getPlan()));
            return Boolean.TRUE;
        }
    }

    public MsgPushRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66083b = new n20.i();
        this.f66084c = new MutableLiveData<>();
    }

    private MsgPushInfo F(boolean z11, boolean z12) {
        return new MsgPushInfo(OptionSwitch.fromBoolean(z11).getRaw(), OptionSwitch.fromBoolean(z12).getRaw());
    }

    private MsgPushPlanInfo G(boolean z11, Schedule schedule) {
        return new MsgPushPlanInfo(OptionSwitch.fromBoolean(z11).getRaw(), ScheduleParser.formatAlarmSchedule(schedule));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean K(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(boolean z11, boolean z12, Boolean bool) throws Exception {
        this.f66083b.f(z11);
        this.f66083b.g(z12);
        this.f66084c.postValue(Boolean.valueOf(z12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean M(Boolean bool) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(boolean z11, Schedule schedule, Boolean bool) throws Exception {
        this.f66083b.e(z11);
        this.f66083b.h(schedule);
    }

    public ze0.q<MsgPushEvent> H() {
        return t().B3().E(new bb.d()).k(t20.m.i()).o0(bf0.a.a());
    }

    public n20.i I() {
        return this.f66083b;
    }

    public MutableLiveData<Boolean> J() {
        return this.f66084c;
    }

    public ze0.q<Boolean> O() {
        return t().A3().k(t20.m.i()).s1(t().C3().k(t20.m.i()), new a()).R0(jf0.a.c()).E(new bb.d());
    }

    public ze0.q<Boolean> P(final boolean z11, final boolean z12) {
        return t().u8(F(z11, z12)).E(new bb.d()).k(t20.m.o()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.p9
            @Override // df0.l
            public final Object apply(Object obj) {
                return MsgPushRepository.K((Boolean) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.q9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66583a.L(z11, z12, (Boolean) obj);
            }
        });
    }

    public ze0.a Q(ArrayList<PushEventItem> arrayList) {
        return t().v8(arrayList).E(new bb.d()).k(t20.m.o()).o0(bf0.a.a()).b0();
    }

    public ze0.q<Boolean> R(final boolean z11, final Schedule schedule) {
        return t().w8(G(z11, schedule)).E(new bb.d()).k(t20.m.o()).R0(jf0.a.c()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.r9
            @Override // df0.l
            public final Object apply(Object obj) {
                return MsgPushRepository.M((Boolean) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.s9
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66618a.N(z11, schedule, (Boolean) obj);
            }
        });
    }

    public void S(MsgPushInfo msgPushInfo) {
        if (msgPushInfo != null) {
            this.f66083b.f(OptionSwitch.isOn(msgPushInfo.getNotificationEnabled()));
            this.f66083b.g(OptionSwitch.isOn(msgPushInfo.getRichNotificationEnabled()));
            this.f66084c.postValue(Boolean.valueOf(OptionSwitch.isOn(msgPushInfo.getRichNotificationEnabled())));
        }
    }
}
