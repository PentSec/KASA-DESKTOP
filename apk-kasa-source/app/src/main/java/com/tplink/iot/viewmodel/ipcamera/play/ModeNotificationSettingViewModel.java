package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.core.view.PointerIconCompat;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.AndroidViewModel;

/* JADX INFO: loaded from: classes5.dex */
public class ModeNotificationSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f59172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ObservableBoolean f59173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableBoolean f59174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObservableBoolean f59175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableField<String> f59176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableField<String> f59177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableField<boolean[]> f59178g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableBoolean f59179i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableBoolean f59180k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f59181o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f59182p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f59183q;

    public ModeNotificationSettingViewModel(@NonNull Application application) {
        super(application);
        this.f59172a = new ObservableBoolean(false);
        this.f59173b = new ObservableBoolean(false);
        this.f59174c = new ObservableBoolean(false);
        this.f59175d = new ObservableBoolean(false);
        this.f59176e = new ObservableField<>("09:00");
        this.f59177f = new ObservableField<>("17:00");
        this.f59178g = new ObservableField<>();
        this.f59179i = new ObservableBoolean(false);
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.f59180k = observableBoolean;
        this.f59181o = 540;
        this.f59182p = PointerIconCompat.TYPE_GRAB;
        this.f59183q = BR.liveTagVisible;
        observableBoolean.set(yz.b.c());
    }
}
