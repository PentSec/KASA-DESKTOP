package com.tplink.iot.viewmodel.quicksetup.softap;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import p20.a;

/* JADX INFO: loaded from: classes5.dex */
public class SoftApViewModel extends SoftApBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MutableLiveData<a<Integer>> f61943a;

    public SoftApViewModel(@NonNull Application application) {
        super(application);
        this.f61943a = new MutableLiveData<>();
    }
}
