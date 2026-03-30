package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.AndroidViewModel;

/* JADX INFO: loaded from: classes5.dex */
public class ModeAlarmSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f59120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f59121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f59122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableField<String> f59123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f59124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableField<String> f59125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableField<String> f59126g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableField<boolean[]> f59127i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f59128k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f59129o;

    public ModeAlarmSettingViewModel(@NonNull Application application) {
        super(application);
        this.f59120a = new ObservableBoolean(false);
        this.f59121b = new ObservableBoolean(false);
        this.f59122c = new ObservableBoolean(false);
        this.f59123d = new ObservableField<>();
        this.f59124e = new ObservableField<>();
        this.f59125f = new ObservableField<>("00:00");
        this.f59126g = new ObservableField<>("23:59");
        this.f59127i = new ObservableField<>();
        this.f59128k = new ObservableBoolean(false);
        this.f59129o = new ObservableBoolean(false);
    }
}
