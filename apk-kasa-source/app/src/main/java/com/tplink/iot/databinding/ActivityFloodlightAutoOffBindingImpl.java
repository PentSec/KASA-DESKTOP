package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoOffViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityFloodlightAutoOffBindingImpl extends ActivityFloodlightAutoOffBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26824p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26825q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f26826k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f26827o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26825q = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 5);
        sparseIntArray.put(R.id.rl_switch_auto_off_view, 6);
        sparseIntArray.put(R.id.tv_auto_off_tip, 7);
    }

    public ActivityFloodlightAutoOffBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f26824p, f26825q));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26827o |= 1;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26827o |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityFloodlightAutoOffBinding
    public void d(@Nullable FloodLightAutoOffViewModel floodLightAutoOffViewModel) {
        this.f26823i = floodLightAutoOffViewModel;
        synchronized (this) {
            this.f26827o |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int i11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f26827o;
            this.f26827o = 0L;
        }
        FloodLightAutoOffViewModel floodLightAutoOffViewModel = this.f26823i;
        if ((15 & j11) != 0) {
            long j12 = j11 & 13;
            if (j12 != 0) {
                LiveData<?> liveDataW = floodLightAutoOffViewModel != null ? floodLightAutoOffViewModel.w() : null;
                updateLiveDataRegistration(0, liveDataW);
                zSafeUnbox = ViewDataBinding.safeUnbox(liveDataW != null ? liveDataW.getValue() : null);
                if (j12 != 0) {
                    j11 |= zSafeUnbox ? 32L : 16L;
                }
                i11 = zSafeUnbox ? 0 : 8;
            } else {
                i11 = 0;
                zSafeUnbox = false;
            }
            if ((j11 & 14) != 0) {
                ObservableBoolean isLoading = floodLightAutoOffViewModel != null ? floodLightAutoOffViewModel.getIsLoading() : null;
                updateRegistration(1, isLoading);
                zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(isLoading != null ? isLoading.get() : false));
            }
        } else {
            i11 = 0;
            zSafeUnbox = false;
        }
        if ((14 & j11) != 0) {
            b.V(this.f26816a, Boolean.valueOf(zSafeUnbox));
        }
        if ((j11 & 13) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f26818c, zSafeUnbox);
            b.f0(this.f26819d, zSafeUnbox);
            this.f26822g.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26827o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26827o = 8L;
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
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((FloodLightAutoOffViewModel) obj);
        return true;
    }

    private ActivityFloodlightAutoOffBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (CameraLoadingView) objArr[4], (RelativeLayout) objArr[6], (TPSwitchCompat) objArr[1], (NumberPickerView) objArr[3], (View) objArr[5], (TextView) objArr[7], (TextView) objArr[2]);
        this.f26827o = -1L;
        this.f26816a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f26826k = constraintLayout;
        constraintLayout.setTag(null);
        this.f26818c.setTag(null);
        this.f26819d.setTag(null);
        this.f26822g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
