package com.tplink.hellotp.features.device.detail.camera.cvr;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes3.dex */
public class KasaPlaybackViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MutableLiveData<p20.a<Boolean>> f12956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ObservableBoolean f12957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<Integer> f12958c;

    public KasaPlaybackViewModel(@NonNull Application application) {
        super(application);
        this.f12956a = new MutableLiveData<>();
        this.f12957b = new ObservableBoolean(false);
        this.f12958c = new MutableLiveData<>(null);
    }

    public LiveData<p20.a<Boolean>> o() {
        return this.f12956a;
    }

    public void p(boolean z11) {
        if (this.f12957b.get() != z11) {
            this.f12957b.set(z11);
            this.f12956a.postValue(new p20.a<>(Boolean.valueOf(z11)));
        }
    }
}
