package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentBillSettingKasaStyleBindingImpl extends FragmentBillSettingKasaStyleBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Q = null;

    @Nullable
    private static final SparseIntArray W;

    @NonNull
    private final LinearLayout M;
    private long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 1);
        sparseIntArray.put(R.id.scroll_view, 2);
        sparseIntArray.put(R.id.rl_bill_type, 3);
        sparseIntArray.put(R.id.tv_bill_type_title, 4);
        sparseIntArray.put(R.id.iv_more, 5);
        sparseIntArray.put(R.id.tv_bill_type, 6);
        sparseIntArray.put(R.id.view_divider, 7);
        sparseIntArray.put(R.id.rl_singular_bill, 8);
        sparseIntArray.put(R.id.tv_per_kwh, 9);
        sparseIntArray.put(R.id.et_bill, 10);
        sparseIntArray.put(R.id.tv_bill_unit, 11);
        sparseIntArray.put(R.id.view_summer_winter_divider, 12);
        sparseIntArray.put(R.id.switch_divide_season, 13);
        sparseIntArray.put(R.id.layout_bill_season_divide_cofig, 14);
        sparseIntArray.put(R.id.fl_tab, 15);
        sparseIntArray.put(R.id.tab_layout, 16);
        sparseIntArray.put(R.id.tab_summer, 17);
        sparseIntArray.put(R.id.tab_winter, 18);
        sparseIntArray.put(R.id.vp2, 19);
        sparseIntArray.put(R.id.tv_sync, 20);
        sparseIntArray.put(R.id.btn_save, 21);
        sparseIntArray.put(R.id.btn_next, 22);
        sparseIntArray.put(R.id.btn_save_to_sync, 23);
        sparseIntArray.put(R.id.toast_tip_bar, 24);
    }

    public FragmentBillSettingKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 25, Q, W));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.P = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.P != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.P = 1L;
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

    private FragmentBillSettingKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[22], (TextView) objArr[21], (TextView) objArr[23], (AppCompatEditText) objArr[10], (FrameLayout) objArr[15], (ImageView) objArr[5], (LinearLayout) objArr[14], (RelativeLayout) objArr[3], (ConstraintLayout) objArr[8], (ScrollView) objArr[2], (TPSwitchCompat) objArr[13], (TabLayout) objArr[16], (TabItem) objArr[17], (TabItem) objArr[18], (ToastTipBarView) objArr[24], (View) objArr[1], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[11], (TextView) objArr[9], (TextView) objArr[20], (View) objArr[7], (RelativeLayout) objArr[12], (ViewPager2) objArr[19]);
        this.P = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.M = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
