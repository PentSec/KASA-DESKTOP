package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.RecordPlanRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.business.model.DayOfWeek;
import com.tplink.libtapocameranetwork.model.RecordPlanBean;
import com.tplink.libtapocameranetwork.model.Schedule;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
public class RecordPlanViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f60268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableField<String> f60269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f60270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f60271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RecordPlanRepository f60272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CameraSettingRepository f60273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.disposables.a f60274g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediatorLiveData<n20.w> f60275i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList<RecordPlanBean> f60276k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public MediatorLiveData<p20.a<String>> f60277o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f60278p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f60279q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f60280r;

    public RecordPlanViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60268a = new ObservableBoolean(false);
        this.f60269b = new ObservableField<>();
        this.f60270c = new ObservableBoolean(false);
        this.f60271d = new ObservableBoolean(false);
        this.f60274g = new io.reactivex.disposables.a();
        this.f60275i = new MediatorLiveData<>();
        this.f60276k = new ArrayList<>();
        this.f60277o = new MediatorLiveData<>();
        this.f60278p = application.getString(R.string.setting_recording_schedule);
        this.f60279q = application.getString(R.string.edit_record_plan);
        L(false);
        this.f60280r = tPCameraDeviceContext.getDeviceIdMD5();
        if (tPCameraDeviceContext.getCameraDevice() != null && tPCameraDeviceContext.getCameraDevice().getCameraComponent() != null) {
            this.f60271d.set(tPCameraDeviceContext.getCameraDevice().getCameraComponent().hasBatteryComponent());
        }
        this.f60273f = (CameraSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60280r, CameraSettingRepository.class);
        this.f60272e = (RecordPlanRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.f60280r, RecordPlanRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(Boolean bool) throws Exception {
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Boolean bool) throws Exception {
        this.f60268a.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(Throwable th2) throws Exception {
        this.f60268a.set(false);
        this.f60277o.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() throws Exception {
        this.f60272e.S();
        this.f60268a.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(Throwable th2) throws Exception {
        this.f60277o.postValue(new p20.a<>(getApplication().getString(R.string.general_failed)));
        th2.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(Observer observer, n20.w wVar) {
        this.f60276k.clear();
        for (DayOfWeek dayOfWeek : DayOfWeek.values()) {
            List<Schedule> listB = wVar.b(dayOfWeek);
            if (listB != null) {
                Iterator<Schedule> it = listB.iterator();
                while (it.hasNext()) {
                    this.f60276k.add(O(dayOfWeek, it.next()));
                }
            }
        }
        observer.onChanged(this.f60276k);
    }

    private static Pair<DayOfWeek, Schedule> M(RecordPlanBean recordPlanBean) {
        int dayIndex = recordPlanBean.getDayIndex();
        return new Pair<>(dayIndex == 0 ? DayOfWeek.SUNDAY : DayOfWeek.of(dayIndex), new Schedule(recordPlanBean.getStartTime() / 60, recordPlanBean.getStartTime() % 60, recordPlanBean.getEndTime() / 60, recordPlanBean.getEndTime() % 60, recordPlanBean.getRecordType()));
    }

    private static RecordPlanBean O(DayOfWeek dayOfWeek, Schedule schedule) {
        return new RecordPlanBean(schedule.getType(), dayOfWeek == DayOfWeek.SUNDAY ? 0 : dayOfWeek.ordinal() + 1, (schedule.getStartHour() * 60) + schedule.getStartMinute(), (schedule.getEndHour() * 60) + schedule.getEndMinute());
    }

    private void Q() {
        LiveData<n20.w> liveDataH = this.f60272e.H();
        this.f60275i.removeSource(liveDataH);
        final MediatorLiveData<n20.w> mediatorLiveData = this.f60275i;
        Objects.requireNonNull(mediatorLiveData);
        mediatorLiveData.addSource(liveDataH, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ef
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData.setValue((n20.w) obj);
            }
        });
    }

    public boolean A() {
        CameraSettingRepository cameraSettingRepository = this.f60273f;
        if (cameraSettingRepository == null) {
            return true;
        }
        return cameraSettingRepository.I0();
    }

    public boolean B() {
        RecordPlanRepository recordPlanRepository = this.f60272e;
        if (recordPlanRepository != null) {
            return recordPlanRepository.L();
        }
        return false;
    }

    public boolean C() {
        return this.f60270c.get();
    }

    public void K(@Nullable String str) {
        if (str == null) {
            return;
        }
        this.f60274g.c(this.f60272e.Q().G(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.af
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60384a.D((Boolean) obj);
            }
        }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.bf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60844a.E((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.cf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f60878a.F((Throwable) obj);
            }
        }));
    }

    public void L(boolean z11) {
        this.f60269b.set(z11 ? this.f60279q : this.f60278p);
        this.f60270c.set(z11);
    }

    public String N(List<RecordPlanBean> list) {
        EnumMap enumMap = new EnumMap(DayOfWeek.class);
        TreeSet<DayOfWeek> treeSet = new TreeSet();
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<RecordPlanBean> it = list.iterator();
        while (it.hasNext()) {
            Pair<DayOfWeek, Schedule> pairM = M(it.next());
            List arrayList = (List) enumMap.get(pairM.first);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add((Schedule) pairM.second);
            enumMap.put((DayOfWeek) pairM.first, arrayList);
        }
        for (Map.Entry entry : enumMap.entrySet()) {
            if (((List) entry.getValue()).size() > 10) {
                treeSet.add((DayOfWeek) entry.getKey());
            }
        }
        if (treeSet.size() <= 0) {
            if (this.f60272e == null) {
                return null;
            }
            uo.h.l(this.f60280r, enumMap);
            this.f60268a.set(true);
            this.f60274g.c(this.f60272e.T(enumMap).A(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.xe
                @Override // df0.a
                public final void run() throws Exception {
                    this.f61647a.G();
                }
            }).N0(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ye
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    RecordPlanViewModel.H((Boolean) obj);
                }
            }, new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.ze
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f61679a.I((Throwable) obj);
                }
            }));
            return null;
        }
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

    public void P(LifecycleOwner lifecycleOwner, final Observer<ArrayList<RecordPlanBean>> observer) {
        this.f60275i.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.df
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f60949a.J(observer, (n20.w) obj);
            }
        });
    }

    public ze0.q<Boolean> v() {
        RecordPlanRepository recordPlanRepository = this.f60272e;
        return recordPlanRepository != null ? recordPlanRepository.U(false) : ze0.q.h0(Boolean.TRUE);
    }

    public String w() {
        return this.f60280r;
    }

    public ArrayList<RecordPlanBean> y() {
        return this.f60276k;
    }

    public boolean z() {
        RecordPlanRepository recordPlanRepository = this.f60272e;
        if (recordPlanRepository != null) {
            return recordPlanRepository.K();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H(Boolean bool) throws Exception {
    }
}
