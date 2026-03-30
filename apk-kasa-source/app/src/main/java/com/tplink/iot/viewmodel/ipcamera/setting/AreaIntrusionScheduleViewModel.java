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
import com.tplink.libtapocameraapi.repo.AreaIntrusionRepository;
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
public class AreaIntrusionScheduleViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f59805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AreaIntrusionRepository f59806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f59807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<String> f59808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<RecordPlanBean> f59809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MutableLiveData<ArrayList<RecordPlanBean>> f59810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableBoolean f59811g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final io.reactivex.disposables.a f59812i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MediatorLiveData<p20.a<String>> f59813k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f59814o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f59815p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f59816q;

    public AreaIntrusionScheduleViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f59807c = new ObservableBoolean(false);
        this.f59808d = new ObservableField<>();
        this.f59809e = new ArrayList<>();
        this.f59810f = new MutableLiveData<>();
        this.f59811g = new ObservableBoolean(false);
        this.f59812i = new io.reactivex.disposables.a();
        this.f59813k = new MediatorLiveData<>();
        this.f59816q = 3;
        this.f59814o = application.getString(R.string.setting_recording_schedule);
        this.f59815p = application.getString(R.string.edit_record_plan);
        H(false);
        String deviceIdMD5 = tPCameraDeviceContext.getDeviceIdMD5();
        this.f59805a = deviceIdMD5;
        this.f59806b = (AreaIntrusionRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(deviceIdMD5, AreaIntrusionRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(com.tplink.libtpmediaother.database.model.e eVar) {
        e.b bVarR = eVar.r();
        n20.d dVar = new n20.d();
        I(dVar, bVarR);
        u(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() throws Exception {
        this.f59807c.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(Throwable th2) throws Exception {
        this.f59813k.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
        th2.printStackTrace();
    }

    private void F() {
        z70.o.s(this.f59805a, this.f59816q == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.c2
            @Override // h80.b
            public final void a(Object obj) {
                this.f60863a.A((com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    private void I(n20.d dVar, e.b bVar) {
        dVar.f(DayOfWeek.SUNDAY, ScheduleParser.parseIntrusionSchedules(bVar.f()));
        dVar.f(DayOfWeek.MONDAY, ScheduleParser.parseIntrusionSchedules(bVar.d()));
        dVar.f(DayOfWeek.TUESDAY, ScheduleParser.parseIntrusionSchedules(bVar.h()));
        dVar.f(DayOfWeek.WEDNESDAY, ScheduleParser.parseIntrusionSchedules(bVar.i()));
        dVar.f(DayOfWeek.THURSDAY, ScheduleParser.parseIntrusionSchedules(bVar.g()));
        dVar.f(DayOfWeek.FRIDAY, ScheduleParser.parseIntrusionSchedules(bVar.c()));
        dVar.f(DayOfWeek.SATURDAY, ScheduleParser.parseIntrusionSchedules(bVar.e()));
    }

    private Pair<DayOfWeek, IntrusionSchedule> J(RecordPlanBean recordPlanBean) {
        int dayIndex = recordPlanBean.getDayIndex();
        return new Pair<>(dayIndex == 0 ? DayOfWeek.SUNDAY : DayOfWeek.of(dayIndex), new IntrusionSchedule(recordPlanBean.getStartTime() / 60, recordPlanBean.getStartTime() % 60, recordPlanBean.getEndTime() / 60, recordPlanBean.getEndTime() % 60));
    }

    private void L(Map<DayOfWeek, List<IntrusionSchedule>> map) {
        boolean z11 = this.f59816q == 1;
        final e.b bVarT = t(map);
        z70.o.H(this.f59805a, z11, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.b2
            @Override // h80.b
            public final void a(Object obj) {
                ((com.tplink.libtpmediaother.database.model.e) obj).C0(bVarT);
            }
        });
    }

    private RecordPlanBean M(DayOfWeek dayOfWeek, IntrusionSchedule intrusionSchedule) {
        return new RecordPlanBean(1, dayOfWeek == DayOfWeek.SUNDAY ? 0 : dayOfWeek.ordinal() + 1, (intrusionSchedule.getStartHour() * 60) + intrusionSchedule.getStartMinute(), (intrusionSchedule.getEndHour() * 60) + intrusionSchedule.getEndMinute());
    }

    private e.b t(Map<DayOfWeek, List<IntrusionSchedule>> map) {
        return new e.b(ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.MONDAY)), ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.TUESDAY)), ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.WEDNESDAY)), ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.THURSDAY)), ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.FRIDAY)), ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.SATURDAY)), ScheduleParser.formatIntrusionSchedules(map.get(DayOfWeek.SUNDAY)));
    }

    private void u(n20.d dVar) {
        for (DayOfWeek dayOfWeek : DayOfWeek.values()) {
            List<IntrusionSchedule> listB = dVar.b(dayOfWeek);
            if (listB != null) {
                Iterator<IntrusionSchedule> it = listB.iterator();
                while (it.hasNext()) {
                    this.f59809e.add(M(dayOfWeek, it.next()));
                }
            }
        }
    }

    public void G() {
        this.f59809e.clear();
        if (this.f59816q == 3) {
            u(this.f59806b.getAreaIntrusionSetting());
        } else {
            F();
        }
        this.f59810f.postValue(this.f59809e);
    }

    public void H(boolean z11) {
        this.f59808d.set(z11 ? this.f59815p : this.f59814o);
        this.f59811g.set(z11);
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
        if (this.f59816q != 3) {
            L(enumMap);
        } else if (this.f59806b != null) {
            this.f59807c.set(true);
            this.f59812i.c(this.f59806b.f0(enumMap).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.y1
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61653a.B();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.z1
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    AreaIntrusionScheduleViewModel.C((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.a2
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f60371a.D((Throwable) obj);
                }
            }));
        }
        uo.e.d(this.f59805a, t(enumMap), this.f59816q != 3);
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.f59812i.dispose();
    }

    public ArrayList<RecordPlanBean> v() {
        return this.f59809e;
    }

    public MutableLiveData<ArrayList<RecordPlanBean>> w() {
        return this.f59810f;
    }

    public void y(int i11) {
        this.f59816q = i11;
    }

    public boolean z() {
        return this.f59811g.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C(Boolean bool) throws Exception {
    }
}
