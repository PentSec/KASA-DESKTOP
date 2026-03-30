package com.tplink.iot.viewmodel.home;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;

/* JADX INFO: loaded from: classes5.dex */
public class HomeAllDeviceViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediatorLiveData<FamilyInfo> f58319a;

    class a implements Observer<FamilyInfo> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable FamilyInfo familyInfo) {
            HomeAllDeviceViewModel.this.f58319a.postValue(familyInfo);
        }
    }

    public HomeAllDeviceViewModel(@NonNull Application application) {
        super(application);
        this.f58319a = new MediatorLiveData<>();
        this.f58319a.addSource(((FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class)).i0(), new a());
    }

    public MediatorLiveData<FamilyInfo> p() {
        return this.f58319a;
    }
}
