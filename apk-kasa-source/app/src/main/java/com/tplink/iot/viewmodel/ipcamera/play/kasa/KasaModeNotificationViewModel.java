package com.tplink.iot.viewmodel.ipcamera.play.kasa;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplinkra.common.date.DayOfWeek;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class KasaModeNotificationViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static String f59583r = "always";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static String f59584s = "custom_time";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableBoolean f59585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f59586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f59587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59591g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData<String> f59592i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData<Integer> f59593k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MutableLiveData<Integer> f59594o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final MutableLiveData<List<DayOfWeek>> f59595p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final MutableLiveData<Boolean> f59596q;

    public KasaModeNotificationViewModel(@NonNull Application application) {
        super(application);
        this.f59585a = new ObservableBoolean(false);
        this.f59588d = new MutableLiveData<>();
        this.f59589e = new MutableLiveData<>();
        this.f59590f = new MutableLiveData<>();
        this.f59591g = new MutableLiveData<>();
        this.f59592i = new MutableLiveData<>();
        this.f59593k = new MutableLiveData<>();
        this.f59594o = new MutableLiveData<>();
        this.f59595p = new MutableLiveData<>();
        this.f59596q = new MutableLiveData<>();
    }

    public void o(String str, boolean z11) {
        this.f59586b = str;
        this.f59587c = z11;
    }

    public boolean p() {
        return this.f59587c;
    }
}
