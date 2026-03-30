package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.LineCrossingDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.business.model.DayOfWeek;
import com.tplink.libtapocameranetwork.model.IntrusionSchedule;
import com.tplink.libtapocameranetwork.model.RecordPlanBean;
import com.tplink.libtapocameranetwork.model.ScheduleParser;
import com.tplink.libtpmediaother.database.model.e;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public class LineCrossingScheduleViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f60096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LineCrossingDetectionRepository f60097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f60098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<String> f60099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<RecordPlanBean> f60100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<ArrayList<RecordPlanBean>> f60101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f60102g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final io.reactivex.disposables.a f60103i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MediatorLiveData<p20.a<String>> f60104k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f60105o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f60106p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f60107q;

    public LineCrossingScheduleViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60098c = new ObservableBoolean(false);
        this.f60099d = new ObservableField<>();
        this.f60100e = new ArrayList<>();
        this.f60101f = new MutableLiveData<>();
        this.f60102g = new ObservableBoolean(false);
        this.f60103i = new io.reactivex.disposables.a();
        this.f60104k = new MediatorLiveData<>();
        this.f60107q = 3;
        this.f60105o = application.getString(R.string.setting_recording_schedule);
        this.f60106p = application.getString(R.string.edit_record_plan);
        H(false);
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f60096a = deviceIdMD5;
        this.f60097b = (LineCrossingDetectionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, LineCrossingDetectionRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(com.tplink.libtpmediaother.database.model.e eVar) {
        e.b bVarI = eVar.I();
        n20.g gVar = new n20.g();
        I(gVar, bVarI);
        u(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() throws Exception {
        this.f60098c.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(Throwable th2) throws Exception {
        this.f60104k.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
        th2.printStackTrace();
    }

    private void G() {
        z70.o.s(this.f60096a, this.f60107q == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.q9
            @Override // h80.b
            public final void a(Object obj) {
                this.f61441a.A((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private void I(n20.g gVar, e.b bVar) {
        gVar.f(DayOfWeek.SUNDAY, ScheduleParser.parseIntrusionSchedules(bVar.f()));
        gVar.f(DayOfWeek.MONDAY, ScheduleParser.parseIntrusionSchedules(bVar.d()));
        gVar.f(DayOfWeek.TUESDAY, ScheduleParser.parseIntrusionSchedules(bVar.h()));
        gVar.f(DayOfWeek.WEDNESDAY, ScheduleParser.parseIntrusionSchedules(bVar.i()));
        gVar.f(DayOfWeek.THURSDAY, ScheduleParser.parseIntrusionSchedules(bVar.g()));
        gVar.f(DayOfWeek.FRIDAY, ScheduleParser.parseIntrusionSchedules(bVar.c()));
        gVar.f(DayOfWeek.SATURDAY, ScheduleParser.parseIntrusionSchedules(bVar.e()));
    }

    private static Pair<DayOfWeek, IntrusionSchedule> J(RecordPlanBean recordPlanBean) {
        int dayIndex = recordPlanBean.getDayIndex();
        return new Pair<>(dayIndex == 0 ? DayOfWeek.SUNDAY : DayOfWeek.of(dayIndex), new IntrusionSchedule(recordPlanBean.getStartTime() / 60, recordPlanBean.getStartTime() % 60, recordPlanBean.getEndTime() / 60, recordPlanBean.getEndTime() % 60));
    }

    private void L(Map<DayOfWeek, List<IntrusionSchedule>> map) {
        boolean z11 = this.f60107q == 1;
        final e.b bVarT = t(map);
        z70.o.H(this.f60096a, z11, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.r9
            @Override // h80.b
            public final void a(Object obj) {
                ((com.tplink.libtpmediaother.database.model.e) obj).T0(bVarT);
            }
        });
    }

    private static RecordPlanBean M(DayOfWeek dayOfWeek, IntrusionSchedule intrusionSchedule) {
        return new RecordPlanBean(1, dayOfWeek == DayOfWeek.SUNDAY ? 0 : dayOfWeek.ordinal() + 1, (intrusionSchedule.getStartHour() * 60) + intrusionSchedule.getStartMinute(), (intrusionSchedule.getEndHour() * 60) + intrusionSchedule.getEndMinute());
    }

    private e.b t(Map<DayOfWeek, List<IntrusionSchedule>> map) {
        return new e.b(ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.MONDAY)), ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.TUESDAY)), ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.WEDNESDAY)), ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.THURSDAY)), ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.FRIDAY)), ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.SATURDAY)), ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.SUNDAY)));
    }

    private void u(n20.g gVar) {
        for (DayOfWeek dayOfWeek : DayOfWeek.values()) {
            List<IntrusionSchedule> listB = gVar.b(dayOfWeek);
            if (listB != null) {
                Iterator<IntrusionSchedule> it = listB.iterator();
                while (it.hasNext()) {
                    this.f60100e.add(M(dayOfWeek, it.next()));
                }
            }
        }
    }

    public void F() {
        this.f60100e.clear();
        if (this.f60107q == 3) {
            u(this.f60097b.getLineCrossingSetting());
        } else {
            G();
        }
        this.f60101f.postValue(this.f60100e);
    }

    public void H(boolean z11) {
        this.f60099d.set(z11 ? this.f60106p : this.f60105o);
        this.f60102g.set(z11);
    }

    public String K(List<RecordPlanBean> list) {
        EnumMap enumMap = new EnumMap(DayOfWeek.class);
        TreeSet<DayOfWeek> treeSet = new TreeSet();
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<RecordPlanBean> it = list.iterator();
        while (it.hasNext()) {
            Pair<DayOfWeek, IntrusionSchedule> pairJ = J(it.next());
            List<IntrusionSchedule> arrayList = enumMap.get(pairJ.first);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add((IntrusionSchedule) pairJ.second);
            enumMap.put((DayOfWeek) pairJ.first, arrayList);
        }
        for (Map.Entry<DayOfWeek, List<IntrusionSchedule>> entry : enumMap.entrySet()) {
            if (entry.getValue().size() > 6) {
                treeSet.add(entry.getKey());
            }
        }
        if (treeSet.size() > 0) {
            for (DayOfWeek dayOfWeek : treeSet) {
                if (stringBuffer.length() == 0) {
                    stringBuffer.append(dayOfWeek.name());
                } else {
                    stringBuffer.append(", ");
                    stringBuffer.append(dayOfWeek.name());
                }
            }
            return stringBuffer.toString();
        }
        if (this.f60107q != 3) {
            L(enumMap);
        } else if (this.f60097b != null) {
            this.f60098c.set(true);
            this.f60103i.c(this.f60097b.Y(enumMap).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.n9
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61283a.B();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.o9
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    LineCrossingScheduleViewModel.C((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.p9
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61322a.D((Throwable) obj);
                }
            }));
        }
        uo.e.e(this.f60096a, t(enumMap), this.f60107q != 3);
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f60103i.dispose();
    }

    public ArrayList<RecordPlanBean> v() {
        return this.f60100e;
    }

    public MutableLiveData<ArrayList<RecordPlanBean>> w() {
        return this.f60101f;
    }

    public void y(int i11) {
        this.f60107q = i11;
    }

    public boolean z() {
        return this.f60102g.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C(Boolean bool) throws Exception {
    }
}
