package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.FrameRateSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityFrameRateSettingBindingImpl extends ActivityFrameRateSettingBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26902k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26903o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f26904g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f26905i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26903o = sparseIntArray;
        sparseIntArray.put(R.id.power_save_mode_frame_rate, 2);
        sparseIntArray.put(R.id.img_more_power_save_mode, 3);
        sparseIntArray.put(R.id.recycler_view, 4);
        sparseIntArray.put(R.id.cover, 5);
    }

    public ActivityFrameRateSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f26902k, f26903o));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26905i |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityFrameRateSettingBinding
    public void d(@Nullable FrameRateSettingViewModel frameRateSettingViewModel) {
        this.f26901f = frameRateSettingViewModel;
        synchronized (this) {
            this.f26905i |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f26905i;
            this.f26905i = 0L;
        }
        FrameRateSettingViewModel frameRateSettingViewModel = this.f26901f;
        long j12 = j11 & 7;
        if (j12 != 0) {
            ObservableBoolean isLoading = frameRateSettingViewModel != null ? frameRateSettingViewModel.getIsLoading() : null;
            updateRegistration(0, isLoading);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(isLoading != null ? isLoading.get() : false));
        }
        if (j12 != 0) {
            b.V(this.f26898c, Boolean.valueOf(zSafeUnbox));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26905i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26905i = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((FrameRateSettingViewModel) obj);
        return true;
    }

    private ActivityFrameRateSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (View) objArr[5], (ImageView) objArr[3], (CameraLoadingView) objArr[1], (RelativeLayout) objArr[2], (RecyclerView) objArr[4]);
        this.f26905i = -1L;
        this.f26898c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f26904g = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
