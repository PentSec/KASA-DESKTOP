package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripSettingsViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutLightStripSettingsFeatureExtBindingImpl extends LayoutLightStripSettingsFeatureExtBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37486o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37487p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37488i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f37489k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37487p = sparseIntArray;
        sparseIntArray.put(R.id.item_info, 5);
    }

    public LayoutLightStripSettingsFeatureExtBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f37486o, f37487p));
    }

    private boolean d(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37489k |= 2;
        }
        return true;
    }

    private boolean e(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37489k |= 4;
        }
        return true;
    }

    private boolean f(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37489k |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        float f11;
        boolean zSafeUnbox2;
        boolean zSafeUnbox3;
        synchronized (this) {
            j11 = this.f37489k;
            this.f37489k = 0L;
        }
        LightStripSettingsViewModel lightStripSettingsViewModel = this.f37485g;
        View.OnClickListener onClickListener = this.f37484f;
        if ((47 & j11) != 0) {
            if ((j11 & 41) != 0) {
                LiveData<Boolean> liveDataD0 = lightStripSettingsViewModel != null ? lightStripSettingsViewModel.D0() : null;
                updateLiveDataRegistration(0, liveDataD0);
                zSafeUnbox = ViewDataBinding.safeUnbox(liveDataD0 != null ? liveDataD0.getValue() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j11 & 42) != 0) {
                LiveData<Boolean> liveDataB0 = lightStripSettingsViewModel != null ? lightStripSettingsViewModel.B0() : null;
                updateLiveDataRegistration(1, liveDataB0);
                zSafeUnbox3 = ViewDataBinding.safeUnbox(liveDataB0 != null ? liveDataB0.getValue() : null);
            } else {
                zSafeUnbox3 = false;
            }
            long j12 = j11 & 44;
            if (j12 != 0) {
                LiveData<Boolean> liveDataH0 = lightStripSettingsViewModel != null ? lightStripSettingsViewModel.h0() : null;
                updateLiveDataRegistration(2, liveDataH0);
                boolean zSafeUnbox4 = ViewDataBinding.safeUnbox(liveDataH0 != null ? liveDataH0.getValue() : null);
                if (j12 != 0) {
                    j11 |= zSafeUnbox4 ? 128L : 64L;
                }
                f11 = zSafeUnbox4 ? 0.5f : 1.0f;
                zSafeUnbox2 = ViewDataBinding.safeUnbox(Boolean.valueOf(!zSafeUnbox4));
            } else {
                f11 = 0.0f;
                zSafeUnbox2 = false;
            }
        } else {
            zSafeUnbox = false;
            f11 = 0.0f;
            zSafeUnbox2 = false;
            zSafeUnbox3 = false;
        }
        long j13 = j11 & 48;
        if ((j11 & 44) != 0) {
            this.f37479a.setEnabled(zSafeUnbox2);
            this.f37481c.setEnabled(zSafeUnbox2);
            this.f37482d.setEnabled(zSafeUnbox2);
            this.f37483e.setEnabled(zSafeUnbox2);
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f37479a.setAlpha(f11);
                this.f37481c.setAlpha(f11);
                this.f37482d.setAlpha(f11);
                this.f37483e.setAlpha(f11);
            }
        }
        if (j13 != 0) {
            this.f37479a.setOnClickListener(onClickListener);
            this.f37482d.setOnClickListener(onClickListener);
        }
        if ((j11 & 41) != 0) {
            b.k(this.f37481c, zSafeUnbox);
        }
        if ((j11 & 42) != 0) {
            b.j(this.f37483e, zSafeUnbox3);
        }
    }

    public void h(@Nullable View.OnClickListener onClickListener) {
        this.f37484f = onClickListener;
        synchronized (this) {
            this.f37489k |= 16;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37489k != 0;
        }
    }

    public void i(@Nullable LightStripSettingsViewModel lightStripSettingsViewModel) {
        this.f37485g = lightStripSettingsViewModel;
        synchronized (this) {
            this.f37489k |= 8;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37489k = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return d((LiveData) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return e((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (181 == i11) {
            i((LightStripSettingsViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            h((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutLightStripSettingsFeatureExtBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (ItemSettingLayout) objArr[1], (TextView) objArr[5], (RelativeLayout) objArr[2], (ItemInfoLayout) objArr[4], (TPSwitchCompat) objArr[3]);
        this.f37489k = -1L;
        this.f37479a.setTag(null);
        this.f37481c.setTag(null);
        this.f37482d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37488i = linearLayout;
        linearLayout.setTag(null);
        this.f37483e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
