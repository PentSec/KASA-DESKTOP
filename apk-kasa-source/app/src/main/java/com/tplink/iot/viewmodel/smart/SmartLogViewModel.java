package com.tplink.iot.viewmodel.smart;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.smart.common.SmartLog;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import n7.b;
import zp.a;

/* JADX INFO: loaded from: classes5.dex */
public class SmartLogViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f62268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SmartRepository f62269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SingleLiveEvent<List<SmartLog>> f62270c;

    public SmartLogViewModel(@NonNull Application application) {
        super(application);
        this.f62270c = new SingleLiveEvent<>();
        a aVarG = u10.a.g();
        this.f62268a = aVarG;
        SmartRepository smartRepository = (SmartRepository) s7.b.a(aVarG, SmartRepository.class);
        this.f62269b = smartRepository;
        this.f62270c.addSource(smartRepository.H0(), new Observer() { // from class: cz.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74102a.E((List) obj);
            }
        });
        this.f62270c.addSource(this.f62269b.D0(), new Observer() { // from class: cz.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f74103a.D((List) obj);
            }
        });
    }

    private boolean A(@NonNull List<SmartLog> list, @NonNull List<SmartLog> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            SmartLog smartLog = list.get(i11);
            SmartLog smartLog2 = list2.get(i11);
            if (!smartLog.getTimestamp().equals(smartLog2.getTimestamp()) || !smartLog.getTriggerId().equals(smartLog2.getTriggerId()) || !smartLog.getSmartId().equals(smartLog2.getSmartId())) {
                return false;
            }
        }
        return true;
    }

    private void B(List<SmartLog> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (SmartLog smartLog : list) {
            if (!hashSet.contains(smartLog.getId())) {
                arrayList.add(smartLog);
                hashSet.add(smartLog.getId());
            }
        }
        hashSet.clear();
        list.clear();
        list.addAll(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(List<SmartLog> list) {
        List<SmartLog> listU = u();
        if (list == null) {
            list = new ArrayList<>();
        }
        if (!z(listU)) {
            listU = new ArrayList<>();
        }
        listU.addAll(list);
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -30);
        long timeInMillis = calendar.getTimeInMillis();
        Iterator<SmartLog> it = listU.iterator();
        while (it.hasNext()) {
            if (Long.parseLong(it.next().getTimestamp()) * 1000 < timeInMillis) {
                it.remove();
            }
        }
        B(listU);
        C(listU);
        this.f62270c.postValue(listU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(List<SmartLog> list) {
        List<SmartLog> listU = u();
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list.size() < 100 && z(listU) && !A(list, listU)) {
            list.addAll(listU);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -30);
        long timeInMillis = calendar.getTimeInMillis();
        Iterator<SmartLog> it = list.iterator();
        while (it.hasNext()) {
            if (Long.parseLong(it.next().getTimestamp()) * 1000 < timeInMillis) {
                it.remove();
            }
        }
        B(list);
        C(list);
        this.f62270c.postValue(list);
    }

    private boolean z(List<SmartLog> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (SmartLog smartLog : list) {
            if (smartLog.getTimestamp() == null || smartLog.getTriggerId() == null || smartLog.getSmartId() == null) {
                return false;
            }
        }
        return true;
    }

    public void C(List<SmartLog> list) {
        if (this.f62268a.e() == null || this.f62268a.e().getCloudUserName() == null) {
            return;
        }
        yb0.a.j(ac0.a.h(this.f62268a.e().getCloudUserName()), list, "smart_log_cache_list", "smart_log_cache_list");
    }

    public void q() {
        this.f62269b.Z().C();
    }

    public SingleLiveEvent<Boolean> r() {
        return this.f62269b.w0();
    }

    public SingleLiveEvent<List<SmartLog>> s() {
        return this.f62270c;
    }

    public void t(Integer num) {
        this.f62269b.F0(null, num).L0();
    }

    public List<SmartLog> u() {
        if (this.f62268a.e() == null || this.f62268a.e().getCloudUserName() == null) {
            return new ArrayList();
        }
        List<SmartLog> listC = yb0.a.c(ac0.a.h(this.f62268a.e().getCloudUserName()), "smart_log_cache_list", "smart_log_cache_list", SmartLog.class);
        if (listC != null && !listC.isEmpty()) {
            B(listC);
        }
        return listC;
    }

    public Integer v() {
        List<SmartLog> listU = u();
        if (z(listU)) {
            return Integer.valueOf(Integer.parseInt(listU.get(listU.size() - 1).getTimestamp()));
        }
        return 0;
    }

    public void w(Integer num) {
        this.f62269b.G0(num, null).L0();
    }

    public Integer y() {
        List<SmartLog> listU = u();
        if (z(listU)) {
            return Integer.valueOf(Integer.parseInt(listU.get(0).getTimestamp()));
        }
        return 0;
    }
}
