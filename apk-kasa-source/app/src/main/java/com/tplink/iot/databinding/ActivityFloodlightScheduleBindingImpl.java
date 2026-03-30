package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightScheduleStatusViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityFloodlightScheduleBindingImpl extends ActivityFloodlightScheduleBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26866o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26867p;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f26868g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26869i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f26870k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26867p = sparseIntArray;
        sparseIntArray.put(R.id.ll_schedule_switch, 5);
        sparseIntArray.put(R.id.item_on_time_schedule, 6);
    }

    public ActivityFloodlightScheduleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f26866o, f26867p));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26870k |= 1;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26870k |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityFloodlightScheduleBinding
    public void d(@Nullable FloodLightScheduleStatusViewModel floodLightScheduleStatusViewModel) {
        this.f26865f = floodLightScheduleStatusViewModel;
        synchronized (this) {
            this.f26870k |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f26870k;
            this.f26870k = 0L;
        }
        FloodLightScheduleStatusViewModel floodLightScheduleStatusViewModel = this.f26865f;
        boolean z11 = false;
        if ((15 & j11) != 0) {
            if ((j11 & 13) != 0) {
                LiveData<?> liveDataV = floodLightScheduleStatusViewModel != null ? floodLightScheduleStatusViewModel.v() : null;
                updateLiveDataRegistration(0, liveDataV);
                zSafeUnbox = ViewDataBinding.safeUnbox(liveDataV != null ? liveDataV.getValue() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j11 & 14) != 0) {
                ObservableBoolean isLoading = floodLightScheduleStatusViewModel != null ? floodLightScheduleStatusViewModel.getIsLoading() : null;
                updateRegistration(1, isLoading);
                if (isLoading != null) {
                    z11 = isLoading.get();
                }
            }
        } else {
            zSafeUnbox = false;
        }
        if ((14 & j11) != 0) {
            b.V(this.f26861b, Boolean.valueOf(z11));
        }
        if ((j11 & 13) != 0) {
            b.f0(this.f26862c, zSafeUnbox);
            CompoundButtonBindingAdapter.setChecked(this.f26864e, zSafeUnbox);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26870k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26870k = 8L;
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
        d((FloodLightScheduleStatusViewModel) obj);
        return true;
    }

    private ActivityFloodlightScheduleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ItemSettingLayout) objArr[6], (CameraLoadingView) objArr[4], (LinearLayout) objArr[3], (LinearLayout) objArr[5], (TPSwitchCompat) objArr[2]);
        this.f26870k = -1L;
        this.f26861b.setTag(null);
        this.f26862c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f26868g = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f26869i = linearLayout;
        linearLayout.setTag(null);
        this.f26864e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
