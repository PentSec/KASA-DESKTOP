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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripSettingsViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutPowerStripSettingsFeatureExtKasaStyleBindingImpl extends LayoutPowerStripSettingsFeatureExtKasaStyleBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37770o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37771p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37772i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f37773k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37771p = sparseIntArray;
        sparseIntArray.put(R.id.rv_plug, 4);
        sparseIntArray.put(R.id.title_basics, 5);
    }

    public LayoutPowerStripSettingsFeatureExtKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f37770o, f37771p));
    }

    private boolean d(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37773k |= 1;
        }
        return true;
    }

    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f37768f = onClickListener;
        synchronized (this) {
            this.f37773k |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        float f11;
        synchronized (this) {
            j11 = this.f37773k;
            this.f37773k = 0L;
        }
        PowerStripSettingsViewModel powerStripSettingsViewModel = this.f37769g;
        View.OnClickListener onClickListener = this.f37768f;
        long j12 = j11 & 11;
        boolean zSafeUnbox = false;
        if (j12 != 0) {
            LiveData<Boolean> liveDataH0 = powerStripSettingsViewModel != null ? powerStripSettingsViewModel.h0() : null;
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
        if ((12 & j11) != 0) {
            this.f37763a.setOnClickListener(onClickListener);
            this.f37764b.setOnClickListener(onClickListener);
            this.f37765c.setOnClickListener(onClickListener);
        }
        if ((j11 & 11) != 0) {
            this.f37765c.setEnabled(zSafeUnbox);
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f37765c.setAlpha(f11);
            }
        }
    }

    public void f(@Nullable PowerStripSettingsViewModel powerStripSettingsViewModel) {
        this.f37769g = powerStripSettingsViewModel;
        synchronized (this) {
            this.f37773k |= 2;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37773k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37773k = 8L;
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
            f((PowerStripSettingsViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutPowerStripSettingsFeatureExtKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ItemSettingLayout2) objArr[3], (ItemSettingLayout2) objArr[2], (ItemSettingLayout2) objArr[1], (RecyclerView) objArr[4], (TextViewPlus) objArr[5]);
        this.f37773k = -1L;
        this.f37763a.setTag(null);
        this.f37764b.setTag(null);
        this.f37765c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37772i = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
