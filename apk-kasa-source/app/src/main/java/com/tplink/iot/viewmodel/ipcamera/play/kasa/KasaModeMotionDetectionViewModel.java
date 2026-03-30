package com.tplink.iot.viewmodel.ipcamera.play.kasa;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import io.reactivex.disposables.a;

/* JADX INFO: loaded from: classes5.dex */
public class KasaModeMotionDetectionViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableInt f59579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MutableLiveData<Integer> f59580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableBoolean f59581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f59582f;

    public KasaModeMotionDetectionViewModel(@NonNull Application application) {
        super(application);
        Boolean bool = Boolean.FALSE;
        this.f59577a = new MutableLiveData<>(bool);
        this.f59578b = new MutableLiveData<>(bool);
        this.f59579c = new ObservableInt(30);
        this.f59580d = new MutableLiveData<>();
        this.f59581e = new ObservableBoolean(true);
        this.f59582f = new a();
    }

    public void o(boolean z11) {
        this.f59577a.postValue(Boolean.valueOf(z11));
    }

    public void p(int i11) {
    }
}
