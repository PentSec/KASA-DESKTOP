package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import gp.d;
import gp.e;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemMultiLiveBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f36432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f36433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f36434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final VideoSurfaceViewLayout f36435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected String f36436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected Integer f36437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Integer> f36438g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36439i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f36440k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36441o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36442p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected d f36443q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected e f36444r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected PublishSubject<Integer> f36445s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected PublishSubject<String> f36446v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected PublishSubject<String> f36447w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected PublishSubject<String> f36448x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<String> f36449y;

    protected ItemMultiLiveBinding(Object obj, View view, int i11, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, FrameLayout frameLayout, VideoSurfaceViewLayout videoSurfaceViewLayout) {
        super(obj, view, i11);
        this.f36432a = relativeLayout;
        this.f36433b = relativeLayout2;
        this.f36434c = frameLayout;
        this.f36435d = videoSurfaceViewLayout;
    }
}
