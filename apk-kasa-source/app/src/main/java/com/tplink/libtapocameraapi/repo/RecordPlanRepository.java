package com.tplink.libtapocameraapi.repo;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.business.model.DayOfWeek;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplink.libtapocameranetwork.model.RecordPlanInfo;
import com.tplink.libtapocameranetwork.model.Schedule;
import com.tplink.libtapocameranetwork.model.ScheduleParser;
import com.tplink.libtapocameranetwork.net.CameraException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class RecordPlanRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<n20.w> f66170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<p20.a<CameraException>> f66171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n20.w f66172d;

    public RecordPlanRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66170b = new MutableLiveData<>();
        this.f66171c = new MutableLiveData<>();
    }

    public static RecordPlanInfo G(Map<DayOfWeek, List<Schedule>> map) {
        return new RecordPlanInfo(OptionSwitch.fromBoolean(!map.isEmpty()).getRaw(), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.MONDAY)), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.TUESDAY)), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.WEDNESDAY)), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.THURSDAY)), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.FRIDAY)), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.SATURDAY)), ScheduleParser.formatRecordSchedules(map.get(DayOfWeek.SUNDAY)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(Throwable th2) {
        if (th2 instanceof CameraException) {
            this.f66171c.postValue(new p20.a<>((CameraException) th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(n20.w wVar) {
        this.f66172d = wVar;
        this.f66170b.postValue(wVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean M(n20.w wVar) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(Map map, Boolean bool) throws Exception {
        V(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(boolean z11, Throwable th2) throws Exception {
        I(th2);
        n20.w wVar = this.f66172d;
        if (wVar != null) {
            wVar.d(!z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static n20.w R(RecordPlanInfo recordPlanInfo) {
        n20.w wVar = new n20.w();
        wVar.d(OptionSwitch.fromString(recordPlanInfo.getEnabled()) == OptionSwitch.ON);
        wVar.e(DayOfWeek.SUNDAY, ScheduleParser.parseSchedules(recordPlanInfo.getSunday()));
        wVar.e(DayOfWeek.MONDAY, ScheduleParser.parseSchedules(recordPlanInfo.getMonday()));
        wVar.e(DayOfWeek.TUESDAY, ScheduleParser.parseSchedules(recordPlanInfo.getTuesday()));
        wVar.e(DayOfWeek.WEDNESDAY, ScheduleParser.parseSchedules(recordPlanInfo.getWednesday()));
        wVar.e(DayOfWeek.THURSDAY, ScheduleParser.parseSchedules(recordPlanInfo.getThursday()));
        wVar.e(DayOfWeek.FRIDAY, ScheduleParser.parseSchedules(recordPlanInfo.getFriday()));
        wVar.e(DayOfWeek.SATURDAY, ScheduleParser.parseSchedules(recordPlanInfo.getSaturday()));
        return wVar;
    }

    private void V(Map<DayOfWeek, List<Schedule>> map) {
        n20.w wVar = this.f66172d;
        if (wVar != null) {
            wVar.d(true);
            for (DayOfWeek dayOfWeek : DayOfWeek.values()) {
                this.f66172d.e(dayOfWeek, map.get(dayOfWeek));
            }
        }
    }

    public LiveData<n20.w> H() {
        return this.f66170b;
    }

    public boolean K() {
        n20.w wVar = this.f66172d;
        if (wVar != null && wVar.a() != null) {
            Iterator<List<Schedule>> it = this.f66172d.a().values().iterator();
            while (it.hasNext()) {
                Iterator<Schedule> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    if (it2.next().getType() == 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean L() {
        n20.w wVar = this.f66172d;
        if (wVar != null && wVar.a() != null) {
            Iterator<List<Schedule>> it = this.f66172d.a().values().iterator();
            while (it.hasNext()) {
                Iterator<Schedule> it2 = it.next().iterator();
                while (it2.hasNext()) {
                    if (it2.next().getType() == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public ze0.q<Boolean> Q() {
        return t().W3().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ng
            @Override // df0.l
            public final Object apply(Object obj) {
                return RecordPlanRepository.R((RecordPlanInfo) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.og
            @Override // df0.g
            public final void accept(Object obj) {
                this.f66558a.J((n20.w) obj);
            }
        }).E(new jg(this)).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.pg
            @Override // df0.l
            public final Object apply(Object obj) {
                return RecordPlanRepository.M((n20.w) obj);
            }
        });
    }

    public void S() {
        this.f66170b.setValue(this.f66172d);
    }

    public ze0.q<Boolean> T(final Map<DayOfWeek, List<Schedule>> map) {
        return t().N8(G(map)).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new jg(this)).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.kg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66483a.N(map, (Boolean) obj);
            }
        });
    }

    public ze0.q<Boolean> U(final boolean z11) {
        n20.w wVar = this.f66172d;
        if (wVar == null || wVar.a() == null) {
            return ze0.q.h0(Boolean.TRUE);
        }
        RecordPlanInfo recordPlanInfoG = G(this.f66172d.a());
        recordPlanInfoG.setEnabled(z11 ? "on" : "off");
        return t().N8(recordPlanInfoG).k(t20.m.o()).R0(jf0.a.c()).o0(bf0.a.a()).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.lg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66508a.O(z11, (Throwable) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.mg
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                RecordPlanRepository.P((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P(Boolean bool) throws Exception {
    }
}
