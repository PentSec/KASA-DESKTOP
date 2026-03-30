package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MediatorLiveData;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.NightModeInfo;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityGroupKasaTrvNightModeBindingImpl extends ActivityGroupKasaTrvNightModeBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27001w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27002x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27003s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f27004v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27002x = sparseIntArray;
        sparseIntArray.put(R.id.rg_night_mode_state_radio, 3);
        sparseIntArray.put(R.id.enable_rb, 4);
        sparseIntArray.put(R.id.disable_rb, 5);
        sparseIntArray.put(R.id.switch_tips_tv, 6);
        sparseIntArray.put(R.id.item_title_hint_ll, 7);
        sparseIntArray.put(R.id.item_title_hint, 8);
        sparseIntArray.put(R.id.item_left_info_tv, 9);
        sparseIntArray.put(R.id.right_arrow, 10);
        sparseIntArray.put(R.id.bottom_divider, 11);
    }

    public ActivityGroupKasaTrvNightModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f27001w, f27002x));
    }

    private boolean d(MediatorLiveData<NightModeInfo> mediatorLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27004v |= 1;
        }
        return true;
    }

    public void e(@Nullable GroupSettingViewModel groupSettingViewModel) {
        this.f27000r = groupSettingViewModel;
        synchronized (this) {
            this.f27004v |= 2;
        }
        notifyPropertyChanged(BR.nightModeSetting);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27004v;
            this.f27004v = 0L;
        }
        GroupSettingViewModel groupSettingViewModel = this.f27000r;
        View.OnClickListener onClickListener = this.f26999q;
        long j12 = 11 & j11;
        boolean zSafeUnbox = false;
        if (j12 != 0) {
            MediatorLiveData<NightModeInfo> mediatorLiveDataJ = groupSettingViewModel != null ? groupSettingViewModel.J() : null;
            updateLiveDataRegistration(0, mediatorLiveDataJ);
            NightModeInfo value = mediatorLiveDataJ != null ? mediatorLiveDataJ.getValue() : null;
            zSafeUnbox = ViewDataBinding.safeUnbox(value != null ? value.getEnable() : null);
        }
        long j13 = j11 & 12;
        if (j12 != 0) {
            b.k(this.f26990c, zSafeUnbox);
        }
        if (j13 != 0) {
            this.f26992e.setOnClickListener(onClickListener);
        }
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f26999q = onClickListener;
        synchronized (this) {
            this.f27004v |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27004v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27004v = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((MediatorLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (149 == i11) {
            e((GroupSettingViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            f((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityGroupKasaTrvNightModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (View) objArr[11], (RadioButton) objArr[5], (ConstraintLayout) objArr[1], (RadioButton) objArr[4], (ConstraintLayout) objArr[2], (TextViewPlus) objArr[9], (TextViewPlus) objArr[8], (ConstraintLayout) objArr[7], (RadioGroup) objArr[3], (ImageView) objArr[10], (TextViewPlus) objArr[6]);
        this.f27004v = -1L;
        this.f26990c.setTag(null);
        this.f26992e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27003s = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
