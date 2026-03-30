package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySensorComfortConfigKasaStyleBindingImpl extends ActivitySensorComfortConfigKasaStyleBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29670r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29671s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29672p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f29673q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29671s = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 1);
        sparseIntArray.put(R.id.toolbar_title, 2);
        sparseIntArray.put(R.id.main_switch_layout, 3);
        sparseIntArray.put(R.id.rl_switch, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.main_switch, 6);
        sparseIntArray.put(R.id.tv_tip, 7);
        sparseIntArray.put(R.id.comfort_set_layout, 8);
        sparseIntArray.put(R.id.tab_layout, 9);
        sparseIntArray.put(R.id.vp2, 10);
    }

    public ActivitySensorComfortConfigKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f29670r, f29671s));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f29673q = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29673q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29673q = 1L;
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

    private ActivitySensorComfortConfigKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[8], (TPSwitchCompat) objArr[6], (LinearLayout) objArr[3], (RelativeLayout) objArr[4], (TabLayout) objArr[9], (Toolbar) objArr[1], (TextViewPlus) objArr[2], (TextViewPlus) objArr[7], (TextViewPlus) objArr[5], (ViewPager2) objArr[10]);
        this.f29673q = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f29672p = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
