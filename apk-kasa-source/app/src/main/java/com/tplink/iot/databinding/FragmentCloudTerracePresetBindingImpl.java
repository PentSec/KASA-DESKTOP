package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerracePresetViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCloudTerracePresetBindingImpl extends FragmentCloudTerracePresetBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32441k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32442o = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f32443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final TextView f32444g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f32445i;

    public FragmentCloudTerracePresetBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f32441k, f32442o));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32445i |= 1;
        }
        return true;
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32445i |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentCloudTerracePresetBinding
    public void d(@Nullable CloudTerracePresetViewModel cloudTerracePresetViewModel) {
        this.f32440e = cloudTerracePresetViewModel;
        synchronized (this) {
            this.f32445i |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f32445i;
            this.f32445i = 0L;
        }
        CloudTerracePresetViewModel cloudTerracePresetViewModel = this.f32440e;
        boolean z12 = false;
        if ((15 & j11) != 0) {
            if ((j11 & 13) != 0) {
                MutableLiveData<Boolean> mutableLiveDataB0 = cloudTerracePresetViewModel != null ? cloudTerracePresetViewModel.b0() : null;
                updateLiveDataRegistration(0, mutableLiveDataB0);
                zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataB0 != null ? mutableLiveDataB0.getValue() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j11 & 14) != 0) {
                MutableLiveData<Boolean> mutableLiveDataM0 = cloudTerracePresetViewModel != null ? cloudTerracePresetViewModel.m0() : null;
                updateLiveDataRegistration(1, mutableLiveDataM0);
                boolean zSafeUnbox2 = ViewDataBinding.safeUnbox(mutableLiveDataM0 != null ? mutableLiveDataM0.getValue() : null);
                z12 = !zSafeUnbox2;
                z11 = zSafeUnbox2;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
            zSafeUnbox = false;
        }
        if ((14 & j11) != 0) {
            b.f0(this.f32436a, z12);
            b.f0(this.f32438c, z11);
            b.f0(this.f32444g, z11);
            b.f0(this.f32439d, z11);
        }
        if ((j11 & 13) != 0) {
            b.V(this.f32437b, Boolean.valueOf(zSafeUnbox));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32445i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32445i = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((MutableLiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((CloudTerracePresetViewModel) obj);
        return true;
    }

    private FragmentCloudTerracePresetBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (RecyclerView) objArr[1], (CameraLoadingView) objArr[5], (ImageView) objArr[2], (TextView) objArr[3]);
        this.f32445i = -1L;
        this.f32436a.setTag(null);
        this.f32437b.setTag(null);
        this.f32438c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f32443f = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[4];
        this.f32444g = textView;
        textView.setTag(null);
        this.f32439d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
