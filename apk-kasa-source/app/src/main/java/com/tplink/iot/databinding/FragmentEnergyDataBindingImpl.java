package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.widget.PowerStripBottomDots;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentEnergyDataBindingImpl extends FragmentEnergyDataBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32756k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32757o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f32758g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f32759i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32757o = sparseIntArray;
        sparseIntArray.put(R.id.fl_chart, 1);
        sparseIntArray.put(R.id.vp2, 2);
        sparseIntArray.put(R.id.iv_full_screen, 3);
        sparseIntArray.put(R.id.bottom_dots, 4);
        sparseIntArray.put(R.id.fl_empty, 5);
        sparseIntArray.put(R.id.tv_empty, 6);
    }

    public FragmentEnergyDataBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f32756k, f32757o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f32759i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32759i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32759i = 1L;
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

    private FragmentEnergyDataBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (PowerStripBottomDots) objArr[4], (FrameLayout) objArr[1], (FrameLayout) objArr[5], (ImageView) objArr[3], (TextView) objArr[6], (ViewPager2) objArr[2]);
        this.f32759i = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f32758g = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
