package com.tplink.iot.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightBrightnessConfigViewModel;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import io.reactivex.subjects.PublishSubject;
import iz.j0;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityFloodlightBrightnessConfigBindingImpl extends ActivityFloodlightBrightnessConfigBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26856z = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f26857w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26858x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f26859y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.iv_white_lamp_icon, 4);
        sparseIntArray.put(R.id.tv_enable_white_lamp_tip, 5);
        sparseIntArray.put(R.id.tv_whitelamp_brightness_divider, 6);
        sparseIntArray.put(R.id.rl_seek_bar, 7);
        sparseIntArray.put(R.id.quickSelectRv, 8);
        sparseIntArray.put(R.id.ll_level_text, 9);
        sparseIntArray.put(R.id.seekbar_brightness, 10);
    }

    public ActivityFloodlightBrightnessConfigBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f26856z, A));
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26859y |= 1;
        }
        return true;
    }

    private boolean i(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26859y |= 2;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26859y |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityFloodlightBrightnessConfigBinding
    public void d(@Nullable String str) {
        this.f26852q = str;
        synchronized (this) {
            this.f26859y |= 16;
        }
        notifyPropertyChanged(37);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityFloodlightBrightnessConfigBinding
    public void e(@Nullable PublishSubject<Integer> publishSubject) {
        this.f26854s = publishSubject;
        synchronized (this) {
            this.f26859y |= 32;
        }
        notifyPropertyChanged(BR.relayEventSubject);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f26859y;
            this.f26859y = 0L;
        }
        ObservableBoolean observableBoolean = this.f26853r;
        String str = this.f26852q;
        PublishSubject<Integer> publishSubject = this.f26854s;
        MutableLiveData<String> mutableLiveData = this.f26855v;
        FloodLightBrightnessConfigViewModel floodLightBrightnessConfigViewModel = this.f26850o;
        long j12 = 129 & j11;
        if (j12 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
        } else {
            zSafeUnbox = false;
        }
        long j13 = 144 & j11;
        boolean z11 = j13 != 0 ? !TextUtils.isEmpty(str) : false;
        long j14 = 160 & j11;
        long j15 = 130 & j11;
        String value = (j15 == 0 || mutableLiveData == null) ? null : mutableLiveData.getValue();
        long j16 = j11 & 196;
        if (j16 != 0) {
            ObservableBoolean isLoading = floodLightBrightnessConfigViewModel != null ? floodLightBrightnessConfigViewModel.getIsLoading() : null;
            updateRegistration(2, isLoading);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(isLoading != null ? isLoading.get() : false));
        }
        if (j16 != 0) {
            b.V(this.f26842b, Boolean.valueOf(zSafeUnbox));
        }
        if (j13 != 0) {
            j0.a(this.f26849k, str);
            b.f0(this.f26849k, z11);
        }
        if (j12 != 0) {
            j0.c(this.f26849k, zSafeUnbox);
        }
        if (j14 != 0) {
            j0.f(this.f26849k, publishSubject);
        }
        if (j15 != 0) {
            j0.h(this.f26849k, value);
        }
    }

    @Override // com.tplink.iot.databinding.ActivityFloodlightBrightnessConfigBinding
    public void f(@Nullable FloodLightBrightnessConfigViewModel floodLightBrightnessConfigViewModel) {
        this.f26850o = floodLightBrightnessConfigViewModel;
        synchronized (this) {
            this.f26859y |= 64;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26859y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26859y = 128L;
        }
        requestRebind();
    }

    public void l(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.f26853r = observableBoolean;
        synchronized (this) {
            this.f26859y |= 1;
        }
        notifyPropertyChanged(80);
        super.requestRebind();
    }

    public void m(@Nullable View.OnClickListener onClickListener) {
        this.f26851p = onClickListener;
    }

    public void o(@Nullable MutableLiveData<String> mutableLiveData) {
        updateLiveDataRegistration(1, mutableLiveData);
        this.f26855v = mutableLiveData;
        synchronized (this) {
            this.f26859y |= 2;
        }
        notifyPropertyChanged(BR.videoResolution);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return i((MutableLiveData) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return j((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (80 == i11) {
            l((ObservableBoolean) obj);
        } else if (151 == i11) {
            m((View.OnClickListener) obj);
        } else if (37 == i11) {
            d((String) obj);
        } else if (171 == i11) {
            e((PublishSubject) obj);
        } else if (217 == i11) {
            o((MutableLiveData) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((FloodLightBrightnessConfigViewModel) obj);
        }
        return true;
    }

    private ActivityFloodlightBrightnessConfigBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (ImageView) objArr[4], (CameraLoadingView) objArr[3], (LinearLayout) objArr[9], (RecyclerView) objArr[8], (RelativeLayout) objArr[7], (BrightnessSeekBar) objArr[10], (TextView) objArr[5], (TextView) objArr[6], (VideoSurfaceViewLayout) objArr[2]);
        this.f26859y = -1L;
        this.f26842b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f26857w = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f26858x = linearLayout;
        linearLayout.setTag(null);
        this.f26849k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
