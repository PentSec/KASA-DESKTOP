package com.tplink.iot.viewmodel.ipcamera.basic;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;

/* JADX INFO: loaded from: classes5.dex */
public class RegionEditViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f58899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f58900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f58901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f58902d;

    public RegionEditViewModel(@NonNull Application application) {
        super(application);
        this.f58899a = new ObservableBoolean(false);
        this.f58900b = new ObservableBoolean(false);
        this.f58901c = new ObservableBoolean(false);
        this.f58902d = new ObservableBoolean(false);
    }
}
