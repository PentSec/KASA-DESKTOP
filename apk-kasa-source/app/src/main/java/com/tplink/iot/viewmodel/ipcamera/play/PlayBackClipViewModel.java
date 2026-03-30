package com.tplink.iot.viewmodel.ipcamera.play;

import android.app.Application;
import android.graphics.Bitmap;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class PlayBackClipViewModel extends AndroidViewModel {
    private final MutableLiveData<p20.a<Boolean>> A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private py.k f59245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PlayBackControlViewModel f59246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PlaybackMainViewModel f59247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f59248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableInt f59249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableInt f59250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableInt f59251g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableField<String> f59252i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableField<String> f59253k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ObservableBoolean f59254o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f59255p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f59256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f59257r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MutableLiveData<x40.f<Pair<Bitmap, String>>> f59258s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f59259v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f59260w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f59261x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f59262y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final MutableLiveData<p20.a<String>> f59263z;

    public PlayBackClipViewModel(@NonNull Application application) {
        super(application);
        this.f59249e = new ObservableInt();
        this.f59250f = new ObservableInt();
        this.f59251g = new ObservableInt();
        this.f59252i = new ObservableField<>();
        this.f59253k = new ObservableField<>();
        this.f59254o = new ObservableBoolean(true);
        this.f59255p = true;
        this.f59256q = null;
        this.f59257r = null;
        this.f59258s = new MediatorLiveData();
        this.f59259v = -1;
        this.f59261x = -1;
        this.f59263z = new MutableLiveData<>();
        this.A = new MutableLiveData<>();
        this.f59245a = py.k.k();
    }

    private boolean q() {
        List<qt.a> listJ = this.f59245a.j(this.f59248d);
        ArrayList arrayList = new ArrayList();
        for (qt.a aVar : listJ) {
            if (4 == aVar.m()) {
                arrayList.add(aVar);
            }
        }
        if (listJ.size() != 10) {
            return false;
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f59245a.s((qt.a) it.next());
        }
        return false;
    }

    public void A(String str) {
        this.f59248d = str;
    }

    public void B(boolean z11) {
        this.f59255p = z11;
    }

    public void C(String str) {
        String str2 = this.f59256q;
        this.f59256q = str;
        if (str2 != null) {
            a80.d.s(str2);
        }
        this.f59257r = str;
    }

    public void D(PlaybackMainViewModel playbackMainViewModel) {
        this.f59247c = playbackMainViewModel;
    }

    public void E(PlayBackControlViewModel playBackControlViewModel) {
        this.f59246b = playBackControlViewModel;
    }

    public void F() {
        int i11 = this.f59261x;
        int i12 = this.f59259v;
        int i13 = i11 - i12;
        if (i13 <= 60) {
            this.f59261x = i12 + 60;
        } else if (i13 >= 600) {
            this.f59261x = i12 + 600;
        }
        long jK = this.f59246b.K(i12, this.f59260w);
        long J = this.f59246b.J(this.f59261x, this.f59262y);
        long jI = this.f59246b.I(jK, J);
        String str = this.f59256q;
        if (str == null) {
            str = this.f59257r;
        }
        String str2 = str;
        this.f59256q = null;
        int iH0 = this.f59246b.h0();
        String strH = this.f59246b.H(1000 * jK);
        if (this.f59260w) {
            strH = strH + getApplication().getString(R.string.camera_playback_daylight_saving_symbol);
        }
        String str3 = strH;
        qb0.a.f("PlayBackClipViewModel", "startTime " + jK + " endTime " + J + " duration " + jI + " userId " + iH0 + " displayTime " + str3 + " snapUri " + str2);
        if (!g80.d.f(this.f59248d)) {
            this.f59247c.Z.postValue(new p20.a<>(Boolean.TRUE));
            return;
        }
        if (jK <= 0 || J <= 0 || jK >= J || iH0 <= 0) {
            return;
        }
        if (q()) {
            this.f59263z.postValue(new p20.a<>(getApplication().getString(R.string.play_back_download_video_reach_limit, 10)));
            return;
        }
        qt.a aVar = new qt.a(this.f59248d, iH0, jK, J, jI, str2, str3);
        PlayBackControlViewModel playBackControlViewModel = this.f59246b;
        aVar.u(playBackControlViewModel != null ? playBackControlViewModel.Q() : null);
        if (this.f59245a.f(aVar)) {
            this.f59263z.postValue(new p20.a<>(getApplication().getString(R.string.playback_download_downloading)));
            this.A.postValue(new p20.a<>(Boolean.TRUE));
        }
    }

    public void G(qt.d dVar) {
        if (!g80.d.f(this.f59248d)) {
            this.f59247c.Z.postValue(new p20.a<>(Boolean.TRUE));
            return;
        }
        if (q()) {
            this.f59263z.postValue(new p20.a<>(getApplication().getString(R.string.play_back_download_video_reach_limit, 10)));
            return;
        }
        qt.a aVar = new qt.a(dVar);
        PlayBackControlViewModel playBackControlViewModel = this.f59246b;
        aVar.u(playBackControlViewModel != null ? playBackControlViewModel.Q() : null);
        if (this.f59245a.f(aVar)) {
            this.f59263z.postValue(new p20.a<>(getApplication().getString(R.string.playback_download_downloading)));
            this.A.postValue(new p20.a<>(Boolean.TRUE));
        }
    }

    public void H(int i11, boolean z11, int i12, boolean z12) {
        this.f59259v = i11;
        this.f59260w = z11;
        this.f59261x = i12;
        this.f59262y = z12;
        int i13 = i12 - i11;
        if (i13 <= 60) {
            this.f59253k.set(getApplication().getString(R.string.play_back_select_time_min_sec, "1"));
            this.f59252i.set(getApplication().getString(R.string.play_back_clip_shortest_limit));
        } else if (i13 >= 600) {
            this.f59253k.set(getApplication().getString(R.string.play_back_select_time_min_sec, "10"));
            this.f59252i.set(getApplication().getString(R.string.play_back_clip_longest_limit, 10));
        } else {
            this.f59252i.set("");
            int i14 = i13 % 60;
            if (i14 == 0) {
                this.f59253k.set(getApplication().getString(R.string.play_back_select_time_min_sec, String.format(Locale.getDefault(), "%d:00", Integer.valueOf(i13 / 60))));
            } else {
                this.f59253k.set(getApplication().getString(R.string.play_back_select_time_min_sec, String.format(Locale.getDefault(), "%d:%02d", Integer.valueOf(i13 / 60), Integer.valueOf(i14))));
            }
        }
        this.f59254o.set(o());
    }

    public boolean o() {
        return this.f59246b.s0(this.f59246b.f0(this.f59259v, this.f59260w), this.f59246b.f0(this.f59261x, this.f59262y));
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        String str = this.f59256q;
        if (str != null) {
            a80.d.s(str);
        }
    }

    public void p() {
        boolean z11;
        Iterator<qt.a> it = this.f59245a.j(this.f59248d).iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            } else if (4 != it.next().m()) {
                z11 = true;
                break;
            }
        }
        this.A.postValue(new p20.a<>(Boolean.valueOf(z11)));
    }

    public LiveData<p20.a<qt.b>> r() {
        return this.f59245a.m();
    }

    public LiveData<p20.a<Boolean>> s() {
        return this.A;
    }

    public int t() {
        return this.f59261x;
    }

    public MutableLiveData<x40.f<Pair<Bitmap, String>>> u() {
        return this.f59258s;
    }

    public int v() {
        return this.f59259v;
    }

    public LiveData<p20.a<String>> w() {
        return this.f59263z;
    }

    public boolean y() {
        return this.f59255p;
    }

    public boolean z() {
        return this.f59260w;
    }
}
