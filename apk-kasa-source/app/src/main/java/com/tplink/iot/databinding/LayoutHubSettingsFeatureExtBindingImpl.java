package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.devices.iothub.viewmodel.HubSettingsViewModel;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutHubSettingsFeatureExtBindingImpl extends LayoutHubSettingsFeatureExtBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37253f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37254g = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f37256e;

    public LayoutHubSettingsFeatureExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f37253f, f37254g));
    }

    private boolean f(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37256e |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        float f11;
        synchronized (this) {
            j11 = this.f37256e;
            this.f37256e = 0L;
        }
        HubSettingsViewModel hubSettingsViewModel = this.f37252c;
        long j12 = j11 & 11;
        boolean zSafeUnbox = false;
        if (j12 != 0) {
            LiveData<Boolean> liveDataH0 = hubSettingsViewModel != null ? hubSettingsViewModel.h0() : null;
            updateLiveDataRegistration(0, liveDataH0);
            boolean zSafeUnbox2 = ViewDataBinding.safeUnbox(liveDataH0 != null ? liveDataH0.getValue() : null);
            if (j12 != 0) {
                j11 |= zSafeUnbox2 ? 32L : 16L;
            }
            f11 = zSafeUnbox2 ? 0.5f : 1.0f;
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(!zSafeUnbox2));
        } else {
            f11 = 0.0f;
        }
        if ((j11 & 11) != 0) {
            this.f37250a.setEnabled(zSafeUnbox);
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f37250a.setAlpha(f11);
            }
        }
    }

    public void h(@Nullable View.OnClickListener onClickListener) {
        this.f37251b = onClickListener;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37256e != 0;
        }
    }

    public void i(@Nullable HubSettingsViewModel hubSettingsViewModel) {
        this.f37252c = hubSettingsViewModel;
        synchronized (this) {
            this.f37256e |= 2;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37256e = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (181 == i11) {
            i((HubSettingsViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            h((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutHubSettingsFeatureExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ItemSettingLayout) objArr[1]);
        this.f37256e = -1L;
        this.f37250a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37255d = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
