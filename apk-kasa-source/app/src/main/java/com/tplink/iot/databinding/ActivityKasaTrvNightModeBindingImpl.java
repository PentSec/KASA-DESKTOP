package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvNightModeBindingImpl extends ActivityKasaTrvNightModeBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27685x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27686y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27687v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f27688w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27686y = sparseIntArray;
        sparseIntArray.put(R.id.rl_switch, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.switch_button, 5);
        sparseIntArray.put(R.id.switch_tips_tv, 6);
        sparseIntArray.put(R.id.divide_line, 7);
        sparseIntArray.put(R.id.item_title_hint_ll, 8);
        sparseIntArray.put(R.id.item_title_hint, 9);
        sparseIntArray.put(R.id.item_left_info_tv, 10);
        sparseIntArray.put(R.id.right_arrow, 11);
        sparseIntArray.put(R.id.bottom_divider, 12);
    }

    public ActivityKasaTrvNightModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f27685x, f27686y));
    }

    private boolean d(LiveData<NightModeInfo> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27688w |= 1;
        }
        return true;
    }

    public void e(@Nullable TRVSettingsViewModel tRVSettingsViewModel) {
        this.f27684s = tRVSettingsViewModel;
        synchronized (this) {
            this.f27688w |= 2;
        }
        notifyPropertyChanged(BR.nightModeSetting);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27688w;
            this.f27688w = 0L;
        }
        TRVSettingsViewModel tRVSettingsViewModel = this.f27684s;
        View.OnClickListener onClickListener = this.f27683r;
        long j12 = 11 & j11;
        boolean zSafeUnbox = false;
        if (j12 != 0) {
            LiveData<NightModeInfo> liveDataF1 = tRVSettingsViewModel != null ? tRVSettingsViewModel.F1() : null;
            updateLiveDataRegistration(0, liveDataF1);
            NightModeInfo value = liveDataF1 != null ? liveDataF1.getValue() : null;
            zSafeUnbox = ViewDataBinding.safeUnbox(value != null ? value.getEnable() : null);
        }
        long j13 = j11 & 12;
        if (j12 != 0) {
            b.k(this.f27673c, zSafeUnbox);
        }
        if (j13 != 0) {
            this.f27674d.setOnClickListener(onClickListener);
        }
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f27683r = onClickListener;
        synchronized (this) {
            this.f27688w |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27688w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27688w = 8L;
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
        if (149 == i11) {
            e((TRVSettingsViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            f((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityKasaTrvNightModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (View) objArr[12], (View) objArr[7], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[2], (TextViewPlus) objArr[10], (TextViewPlus) objArr[9], (ConstraintLayout) objArr[8], (ImageView) objArr[11], (RelativeLayout) objArr[3], (TPSwitchCompat) objArr[5], (TextViewPlus) objArr[6], (TextViewPlus) objArr[4]);
        this.f27688w = -1L;
        this.f27673c.setTag(null);
        this.f27674d.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27687v = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
