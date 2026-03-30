package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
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
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentBillSettingBindingImpl extends FragmentBillSettingBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31374x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31375y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31376v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f31377w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31375y = sparseIntArray;
        sparseIntArray.put(R.id.rl_bill_type, 1);
        sparseIntArray.put(R.id.tv_bill_type_title, 2);
        sparseIntArray.put(R.id.iv_more, 3);
        sparseIntArray.put(R.id.tv_bill_type, 4);
        sparseIntArray.put(R.id.rl_singular_bill, 5);
        sparseIntArray.put(R.id.tv_per_kwh, 6);
        sparseIntArray.put(R.id.et_bill, 7);
        sparseIntArray.put(R.id.tv_bill_unit, 8);
        sparseIntArray.put(R.id.fl_tab, 9);
        sparseIntArray.put(R.id.tab_layout, 10);
        sparseIntArray.put(R.id.tab_summer, 11);
        sparseIntArray.put(R.id.tab_winter, 12);
        sparseIntArray.put(R.id.vp2, 13);
        sparseIntArray.put(R.id.tv_sync, 14);
    }

    public FragmentBillSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, f31374x, f31375y));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f31377w = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31377w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31377w = 1L;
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

    private FragmentBillSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatEditText) objArr[7], (FrameLayout) objArr[9], (ImageView) objArr[3], (RelativeLayout) objArr[1], (ConstraintLayout) objArr[5], (TabLayout) objArr[10], (TabItem) objArr[11], (TabItem) objArr[12], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[14], (ViewPager2) objArr[13]);
        this.f31377w = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31376v = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
