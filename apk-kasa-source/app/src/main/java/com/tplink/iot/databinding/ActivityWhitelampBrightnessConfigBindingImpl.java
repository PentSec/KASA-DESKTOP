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
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.viewmodel.ipcamera.setting.WhitelampConfigV3ViewModel;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import io.reactivex.subjects.PublishSubject;
import iz.j0;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityWhitelampBrightnessConfigBindingImpl extends ActivityWhitelampBrightnessConfigBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts X = null;

    @Nullable
    private static final SparseIntArray Y;

    @NonNull
    private final RelativeLayout P;

    @NonNull
    private final LinearLayout Q;
    private long W;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Y = sparseIntArray;
        sparseIntArray.put(R.id.img_more_local, 10);
        sparseIntArray.put(R.id.iv_white_lamp_icon, 11);
        sparseIntArray.put(R.id.tv_enable_white_lamp_tip, 12);
        sparseIntArray.put(R.id.tv_whitelamp_brightness_divider, 13);
        sparseIntArray.put(R.id.rl_seek_bar, 14);
        sparseIntArray.put(R.id.ll_level_text, 15);
        sparseIntArray.put(R.id.seekbar_brightness, 16);
        sparseIntArray.put(R.id.rl_brightness_v100, 17);
        sparseIntArray.put(R.id.tv_current_whitelamp_brightness, 18);
        sparseIntArray.put(R.id.seekbar_whitelamp_brightness_100, 19);
        sparseIntArray.put(R.id.tv_wlb_hint, 20);
    }

    public ActivityWhitelampBrightnessConfigBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 21, X, Y));
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 4;
        }
        return true;
    }

    private boolean j(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 1;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityWhitelampBrightnessConfigBinding
    public void d(@Nullable String str) {
        this.H = str;
        synchronized (this) {
            this.W |= 16;
        }
        notifyPropertyChanged(37);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityWhitelampBrightnessConfigBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.B = onClickListener;
        synchronized (this) {
            this.W |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        boolean zSafeUnbox2;
        synchronized (this) {
            j11 = this.W;
            this.W = 0L;
        }
        MutableLiveData<String> mutableLiveData = this.M;
        ObservableBoolean observableBoolean = this.I;
        View.OnClickListener onClickListener = this.B;
        String str = this.H;
        PublishSubject<Integer> publishSubject = this.L;
        WhitelampConfigV3ViewModel whitelampConfigV3ViewModel = this.A;
        long j12 = 129 & j11;
        String value = (j12 == 0 || mutableLiveData == null) ? null : mutableLiveData.getValue();
        long j13 = 132 & j11;
        if (j13 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
        } else {
            zSafeUnbox = false;
        }
        long j14 = 136 & j11;
        long j15 = j11 & 144;
        boolean z11 = j15 != 0 ? !TextUtils.isEmpty(str) : false;
        long j16 = j11 & 160;
        long j17 = j11 & 194;
        if (j17 != 0) {
            ObservableBoolean observableBoolean2 = whitelampConfigV3ViewModel != null ? whitelampConfigV3ViewModel.f60356e : null;
            updateRegistration(1, observableBoolean2);
            zSafeUnbox2 = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean2 != null ? observableBoolean2.get() : false));
        } else {
            zSafeUnbox2 = false;
        }
        if ((j11 & 128) != 0) {
            TextViewBindingAdapter.setText(this.f30608b, String.format(TimeModel.NUMBER_FORMAT, 5));
            TextViewBindingAdapter.setText(this.f30609c, String.format(TimeModel.NUMBER_FORMAT, 4));
            TextViewBindingAdapter.setText(this.f30610d, String.format(TimeModel.NUMBER_FORMAT, 1));
            TextViewBindingAdapter.setText(this.f30611e, String.format(TimeModel.NUMBER_FORMAT, 3));
            TextViewBindingAdapter.setText(this.f30612f, String.format(TimeModel.NUMBER_FORMAT, 2));
        }
        if (j17 != 0) {
            b.V(this.f30614i, Boolean.valueOf(zSafeUnbox2));
        }
        if (j14 != 0) {
            this.f30617p.setOnClickListener(onClickListener);
        }
        if (j15 != 0) {
            j0.a(this.f30625z, str);
            b.f0(this.f30625z, z11);
        }
        if (j13 != 0) {
            j0.c(this.f30625z, zSafeUnbox);
        }
        if (j16 != 0) {
            j0.f(this.f30625z, publishSubject);
        }
        if (j12 != 0) {
            j0.h(this.f30625z, value);
        }
    }

    @Override // com.tplink.iot.databinding.ActivityWhitelampBrightnessConfigBinding
    public void f(@Nullable PublishSubject<Integer> publishSubject) {
        this.L = publishSubject;
        synchronized (this) {
            this.W |= 32;
        }
        notifyPropertyChanged(BR.relayEventSubject);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityWhitelampBrightnessConfigBinding
    public void h(@Nullable WhitelampConfigV3ViewModel whitelampConfigV3ViewModel) {
        this.A = whitelampConfigV3ViewModel;
        synchronized (this) {
            this.W |= 64;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.W != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.W = 128L;
        }
        requestRebind();
    }

    public void m(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.I = observableBoolean;
        synchronized (this) {
            this.W |= 4;
        }
        notifyPropertyChanged(80);
        super.requestRebind();
    }

    public void o(@Nullable MutableLiveData<String> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.M = mutableLiveData;
        synchronized (this) {
            this.W |= 1;
        }
        notifyPropertyChanged(BR.videoResolution);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return j((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return l((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return i((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (217 == i11) {
            o((MutableLiveData) obj);
        } else if (80 == i11) {
            m((ObservableBoolean) obj);
        } else if (151 == i11) {
            e((View.OnClickListener) obj);
        } else if (37 == i11) {
            d((String) obj);
        } else if (171 == i11) {
            f((PublishSubject) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            h((WhitelampConfigV3ViewModel) obj);
        }
        return true;
    }

    private ActivityWhitelampBrightnessConfigBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (ImageView) objArr[10], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[5], (ImageView) objArr[11], (CameraLoadingView) objArr[9], (LinearLayout) objArr[15], (RelativeLayout) objArr[17], (RelativeLayout) objArr[2], (RelativeLayout) objArr[14], (SmoothSeekbar) objArr[16], (SmoothSeekbar) objArr[19], (TextView) objArr[18], (TextView) objArr[12], (TextView) objArr[13], (TextView) objArr[20], (VideoSurfaceViewLayout) objArr[3]);
        this.W = -1L;
        this.f30608b.setTag(null);
        this.f30609c.setTag(null);
        this.f30610d.setTag(null);
        this.f30611e.setTag(null);
        this.f30612f.setTag(null);
        this.f30614i.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.P = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.Q = linearLayout;
        linearLayout.setTag(null);
        this.f30617p.setTag(null);
        this.f30625z.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
