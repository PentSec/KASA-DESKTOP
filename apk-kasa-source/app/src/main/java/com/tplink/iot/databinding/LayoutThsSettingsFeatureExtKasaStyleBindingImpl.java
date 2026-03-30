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
import com.tplink.iot.devices.ths.viewmodel.THSSettingsViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutThsSettingsFeatureExtKasaStyleBindingImpl extends LayoutThsSettingsFeatureExtKasaStyleBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38268q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38269r = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f38270o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f38271p;

    public LayoutThsSettingsFeatureExtKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f38268q, f38269r));
    }

    private boolean d(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38271p |= 1;
        }
        return true;
    }

    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f38267k = onClickListener;
        synchronized (this) {
            this.f38271p |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        float f11;
        synchronized (this) {
            j11 = this.f38271p;
            this.f38271p = 0L;
        }
        THSSettingsViewModel tHSSettingsViewModel = this.f38266i;
        View.OnClickListener onClickListener = this.f38267k;
        long j12 = j11 & 11;
        boolean zSafeUnbox = false;
        if (j12 != 0) {
            LiveData<Boolean> liveDataP0 = tHSSettingsViewModel != null ? tHSSettingsViewModel.P0() : null;
            updateLiveDataRegistration(0, liveDataP0);
            boolean zSafeUnbox2 = ViewDataBinding.safeUnbox(liveDataP0 != null ? liveDataP0.getValue() : null);
            if (j12 != 0) {
                j11 |= zSafeUnbox2 ? 32L : 16L;
            }
            f11 = zSafeUnbox2 ? 0.5f : 1.0f;
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(!zSafeUnbox2));
        } else {
            f11 = 0.0f;
        }
        long j13 = 12 & j11;
        if ((j11 & 11) != 0) {
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f38259a.setAlpha(f11);
                this.f38262d.setAlpha(f11);
                this.f38263e.setAlpha(f11);
            }
            this.f38259a.setEnabled(zSafeUnbox);
            this.f38262d.setEnabled(zSafeUnbox);
            this.f38263e.setEnabled(zSafeUnbox);
        }
        if (j13 != 0) {
            this.f38259a.setOnClickListener(onClickListener);
            this.f38260b.setOnClickListener(onClickListener);
            this.f38261c.setOnClickListener(onClickListener);
            this.f38262d.setOnClickListener(onClickListener);
            this.f38263e.setOnClickListener(onClickListener);
            this.f38264f.setOnClickListener(onClickListener);
            this.f38265g.setOnClickListener(onClickListener);
        }
    }

    public void f(@Nullable THSSettingsViewModel tHSSettingsViewModel) {
        this.f38266i = tHSSettingsViewModel;
        synchronized (this) {
            this.f38271p |= 2;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38271p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38271p = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (181 == i11) {
            f((THSSettingsViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutThsSettingsFeatureExtKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ItemSettingLayout2) objArr[2], (ItemSettingLayout2) objArr[4], (ItemSettingLayout2) objArr[6], (ItemSettingLayout2) objArr[3], (ItemSettingLayout2) objArr[1], (ItemSettingLayout2) objArr[5], (ItemSettingLayout2) objArr[7]);
        this.f38271p = -1L;
        this.f38259a.setTag(null);
        this.f38260b.setTag(null);
        this.f38261c.setTag(null);
        this.f38262d.setTag(null);
        this.f38263e.setTag(null);
        this.f38264f.setTag(null);
        this.f38265g.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f38270o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
