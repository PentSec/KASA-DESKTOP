package com.tplink.iot.viewmodel.home.nextevent;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.Utils.q;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.cloud.bean.thing.common.ThingNextEvent;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import df0.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class NextEventViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ThingCloudRepository f58520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MutableLiveData<List<ThingNextEvent>> f58521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.reactivex.disposables.b f58522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Comparator<ThingNextEvent> f58523d;

    class a implements g<List<ThingNextEvent>> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<ThingNextEvent> list) throws Exception {
            NextEventViewModel.this.y(NextEventViewModel.this.s(list));
        }
    }

    class b implements g<Throwable> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            NextEventViewModel.this.z();
            NextEventViewModel.this.f58521b.postValue(new ArrayList());
        }
    }

    class c implements Comparator<ThingNextEvent> {
        c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ThingNextEvent thingNextEvent, ThingNextEvent thingNextEvent2) {
            if (thingNextEvent.getNextEvent() == null || thingNextEvent2.getNextEvent() == null) {
                return 1;
            }
            return thingNextEvent.getNextEvent().getStartTime() - thingNextEvent2.getNextEvent().getStartTime();
        }
    }

    class d implements g<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f58527a;

        d(List list) {
            this.f58527a = list;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Long l11) throws Exception {
            NextEventViewModel.this.A(this.f58527a);
            NextEventViewModel.this.f58521b.postValue(this.f58527a);
        }
    }

    public NextEventViewModel(@NonNull Application application) {
        super(application);
        this.f58521b = new MutableLiveData<>();
        this.f58523d = new c();
        this.f58520a = (ThingCloudRepository) s7.b.c(u10.a.g()).a(ThingCloudRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(List<ThingNextEvent> list) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Iterator<ThingNextEvent> it = list.iterator();
        while (it.hasNext()) {
            NextEvent nextEvent = it.next().getNextEvent();
            if (nextEvent.getType() == 2) {
                int startTime = (int) (((long) nextEvent.getStartTime()) - jCurrentTimeMillis);
                if (startTime < 0) {
                    it.remove();
                } else {
                    nextEvent.setEndTime(startTime);
                }
            }
        }
        if (w(list)) {
            return;
        }
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<ThingNextEvent> s(List<ThingNextEvent> list) {
        BaseALIoTDevice baseALIoTDeviceW0;
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            Iterator<ThingNextEvent> it = list.iterator();
            while (it.hasNext()) {
                ThingNextEvent next = it.next();
                if (q.k(next, (next == null || TextUtils.isEmpty(next.getThingName()) || (baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(next.getThingName()))) == null) ? null : baseALIoTDeviceW0.getDeviceRegion())) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    private boolean w(List<ThingNextEvent> list) {
        Iterator<ThingNextEvent> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getNextEvent().getType() == 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(List<ThingNextEvent> list) {
        z();
        if (list == null || list.isEmpty()) {
            this.f58521b.postValue(list);
            return;
        }
        Collections.sort(list, t());
        if (w(list)) {
            this.f58522c = ze0.q.c0(0L, 1L, TimeUnit.SECONDS).G(new d(list)).L0();
        } else {
            this.f58521b.postValue(list);
        }
    }

    public Comparator<ThingNextEvent> t() {
        return this.f58523d;
    }

    @SuppressLint({"CheckResult"})
    public void u(String str) {
        this.f58520a.e0(str).N0(new a(), new b());
    }

    public MutableLiveData<List<ThingNextEvent>> v() {
        return this.f58521b;
    }

    public void z() {
        io.reactivex.disposables.b bVar = this.f58522c;
        if (bVar != null) {
            bVar.dispose();
        }
    }
}
