package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvSetShutdownModeBindingImpl extends ActivityKasaTrvSetShutdownModeBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27843z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27844x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f27845y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.rl_switch, 1);
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.switch_button, 3);
        sparseIntArray.put(R.id.tv_tip, 4);
        sparseIntArray.put(R.id.ll_sleep_mode_on, 5);
        sparseIntArray.put(R.id.rg_shutdown_mode, 6);
        sparseIntArray.put(R.id.rb_full_closed, 7);
        sparseIntArray.put(R.id.rb_full_open, 8);
        sparseIntArray.put(R.id.tv_full_close_hint, 9);
        sparseIntArray.put(R.id.tv_full_open_hint, 10);
        sparseIntArray.put(R.id.ll_anti_blocking, 11);
        sparseIntArray.put(R.id.rl_anti_blocking, 12);
        sparseIntArray.put(R.id.switch_anti_blocking, 13);
        sparseIntArray.put(R.id.tv_anti_blocking_hint, 14);
        sparseIntArray.put(R.id.item_anti_blocking_schedule, 15);
    }

    public ActivityKasaTrvSetShutdownModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f27843z, A));
    }

    public void d(@Nullable TRVSettingsViewModel tRVSettingsViewModel) {
        this.f27842w = tRVSettingsViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27845y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27845y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27845y = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (181 != i11) {
            return false;
        }
        d((TRVSettingsViewModel) obj);
        return true;
    }

    private ActivityKasaTrvSetShutdownModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ItemSettingLayout2) objArr[15], (LinearLayout) objArr[11], (LinearLayout) objArr[5], (TPRadioButton) objArr[7], (TPRadioButton) objArr[8], (RadioGroup) objArr[6], (RelativeLayout) objArr[12], (RelativeLayout) objArr[1], (TPSwitchCompat) objArr[13], (TPSwitchCompat) objArr[3], (TextViewPlus) objArr[14], (TextViewPlus) objArr[9], (TextViewPlus) objArr[10], (TextViewPlus) objArr[4], (TextViewPlus) objArr[2]);
        this.f27845y = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27844x = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
