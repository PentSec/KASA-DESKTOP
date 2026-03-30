package com.tplink.iot.viewmodel.smart;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import java.util.ArrayList;
import java.util.List;
import s7.b;

/* JADX INFO: loaded from: classes5.dex */
public class ShortcutResortViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SmartRepository f62247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SingleLiveEvent<List<SmartInfo>> f62248b;

    class a implements Observer<List<SmartInfo>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<SmartInfo> list) {
            ShortcutResortViewModel.this.q(list);
        }
    }

    public ShortcutResortViewModel(@NonNull Application application) {
        super(application);
        this.f62248b = new SingleLiveEvent<>();
        SmartRepository smartRepository = (SmartRepository) b.a(u10.a.g(), SmartRepository.class);
        this.f62247a = smartRepository;
        this.f62248b.addSource(smartRepository.l0(), new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(List<SmartInfo> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (SmartInfo smartInfo : list) {
                if (smartInfo != null && smartInfo.getTriggerSetting() != null && smartInfo.getTriggerSetting().isManual()) {
                    arrayList.add(smartInfo);
                }
            }
        }
        this.f62248b.postValue(arrayList);
    }

    public void p() {
        this.f62247a.p0().L0();
    }

    public SingleLiveEvent<List<SmartInfo>> r() {
        return this.f62248b;
    }

    public void s(List<SmartInfo> list) throws Throwable {
        this.f62247a.J1(list);
    }
}
