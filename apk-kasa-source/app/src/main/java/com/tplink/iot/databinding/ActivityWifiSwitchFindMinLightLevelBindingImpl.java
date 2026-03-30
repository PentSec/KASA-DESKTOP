package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.wifiswitch.widget.LightLevelAdjustView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityWifiSwitchFindMinLightLevelBindingImpl extends ActivityWifiSwitchFindMinLightLevelBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray I;

    @NonNull
    private final ScrollView A;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.iv_nav_back, 1);
        sparseIntArray.put(R.id.iv_nav_close, 2);
        sparseIntArray.put(R.id.top_title, 3);
        sparseIntArray.put(R.id.ll_step_1, 4);
        sparseIntArray.put(R.id.step_1_title, 5);
        sparseIntArray.put(R.id.step_1_info, 6);
        sparseIntArray.put(R.id.ll_step_2, 7);
        sparseIntArray.put(R.id.step_2_title, 8);
        sparseIntArray.put(R.id.step_2_info, 9);
        sparseIntArray.put(R.id.brightness_controller, 10);
        sparseIntArray.put(R.id.ll_min_light_level_indicator, 11);
        sparseIntArray.put(R.id.tv_light_level_indicator, 12);
        sparseIntArray.put(R.id.cv_reduce_add, 13);
        sparseIntArray.put(R.id.rl_reduce, 14);
        sparseIntArray.put(R.id.icon_reduce, 15);
        sparseIntArray.put(R.id.rl_add, 16);
        sparseIntArray.put(R.id.icon_add, 17);
        sparseIntArray.put(R.id.done_btn, 18);
        sparseIntArray.put(R.id.tv_what_is_this, 19);
    }

    public ActivityWifiSwitchFindMinLightLevelBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, H, I));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.B = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.B != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.B = 1L;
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

    private ActivityWifiSwitchFindMinLightLevelBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LightLevelAdjustView) objArr[10], (CardView) objArr[13], (TextView) objArr[18], (ImageView) objArr[17], (ImageView) objArr[15], (ImageView) objArr[1], (ImageView) objArr[2], (LinearLayout) objArr[11], (LinearLayout) objArr[4], (LinearLayout) objArr[7], (RelativeLayout) objArr[16], (RelativeLayout) objArr[14], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[9], (TextView) objArr[8], (TextView) objArr[3], (TextView) objArr[12], (TextView) objArr[19]);
        this.B = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.A = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
