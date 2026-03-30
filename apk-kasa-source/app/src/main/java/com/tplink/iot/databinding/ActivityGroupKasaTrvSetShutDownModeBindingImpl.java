package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityGroupKasaTrvSetShutDownModeBindingImpl extends ActivityGroupKasaTrvSetShutDownModeBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27033w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27034x;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ScrollView f27035r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27036s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f27037v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27034x = sparseIntArray;
        sparseIntArray.put(R.id.rg_sleep_mode_radio, 2);
        sparseIntArray.put(R.id.enable_rb, 3);
        sparseIntArray.put(R.id.disable_rb, 4);
        sparseIntArray.put(R.id.tv_tip, 5);
        sparseIntArray.put(R.id.ll_sleep_mode_on, 6);
        sparseIntArray.put(R.id.rg_shutdown_mode, 7);
        sparseIntArray.put(R.id.rb_full_closed, 8);
        sparseIntArray.put(R.id.rb_full_open, 9);
        sparseIntArray.put(R.id.ll_anti_blocking, 10);
        sparseIntArray.put(R.id.item_anti_blocking_enable, 11);
        sparseIntArray.put(R.id.item_anti_blocking_schedule, 12);
        sparseIntArray.put(R.id.tv_not_support_anti_block, 13);
    }

    public ActivityGroupKasaTrvSetShutDownModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f27033w, f27034x));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27037v = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27037v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27037v = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ActivityGroupKasaTrvSetShutDownModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RadioButton) objArr[4], (RadioButton) objArr[3], (ItemSettingLayout2) objArr[11], (ItemSettingLayout2) objArr[12], (LinearLayout) objArr[10], (LinearLayout) objArr[6], (RadioButton) objArr[8], (RadioButton) objArr[9], (RadioGroup) objArr[7], (RadioGroup) objArr[2], (TextViewPlus) objArr[13], (TextViewPlus) objArr[5]);
        this.f27037v = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f27035r = scrollView;
        scrollView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f27036s = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
