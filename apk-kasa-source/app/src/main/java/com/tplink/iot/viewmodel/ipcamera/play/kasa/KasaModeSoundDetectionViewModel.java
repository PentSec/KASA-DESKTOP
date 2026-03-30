package com.tplink.iot.viewmodel.ipcamera.play.kasa;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplinkra.iot.devices.camera.Sensitivity;

/* JADX INFO: loaded from: classes5.dex */
public class KasaModeSoundDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MutableLiveData<Integer> f59600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MutableLiveData<Boolean> f59601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MutableLiveData<Boolean> f59602f;

    public KasaModeSoundDetectionViewModel(@NonNull Application application) {
        super(application);
        this.f59597a = 0;
        this.f59598b = 50;
        this.f59599c = 100;
        this.f59600d = new MutableLiveData<>();
        this.f59601e = new MutableLiveData<>();
        this.f59602f = new MutableLiveData<>();
    }

    public Integer o(String str) {
        return str == null ? Integer.valueOf(this.f59598b) : str.equals(Sensitivity.HIGH.getValue()) ? Integer.valueOf(this.f59599c) : str.equals(Sensitivity.MEDIUM.getValue()) ? Integer.valueOf(this.f59598b) : Integer.valueOf(this.f59597a);
    }

    public Integer p(Integer num) {
        return num == null ? Integer.valueOf(this.f59598b) : num.intValue() <= 25 ? Integer.valueOf(this.f59597a) : num.intValue() <= 75 ? Integer.valueOf(this.f59598b) : Integer.valueOf(this.f59599c);
    }

    public String q(Integer num) {
        return num == null ? Sensitivity.MEDIUM.getValue() : num.intValue() == this.f59599c ? Sensitivity.HIGH.getValue() : num.intValue() == this.f59598b ? Sensitivity.MEDIUM.getValue() : Sensitivity.LOW.getValue();
    }
}
