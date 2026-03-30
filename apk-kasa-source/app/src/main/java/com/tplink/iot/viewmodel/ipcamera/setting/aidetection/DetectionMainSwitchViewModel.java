package com.tplink.iot.viewmodel.ipcamera.setting.aidetection;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;

/* JADX INFO: loaded from: classes5.dex */
public class DetectionMainSwitchViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f60447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<Boolean> f60448b;

    public DetectionMainSwitchViewModel(@NonNull Application application, TPCameraDeviceContext tPCameraDeviceContext) {
        super(application);
        this.f60448b = new MutableLiveData<>(Boolean.FALSE);
        this.f60447a = tPCameraDeviceContext.getDeviceIdMD5();
    }
}
