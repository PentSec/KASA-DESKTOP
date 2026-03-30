package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.iot.widget.plug.EnergyChartBottomDots;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentEnergyDataKasaStyleBindingImpl extends FragmentEnergyDataKasaStyleBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32767o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32768p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f32769i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f32770k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32768p = sparseIntArray;
        sparseIntArray.put(R.id.fl_chart, 1);
        sparseIntArray.put(R.id.vp2, 2);
        sparseIntArray.put(R.id.bottom_dots, 3);
        sparseIntArray.put(R.id.fl_empty, 4);
        sparseIntArray.put(R.id.tv_empty, 5);
        sparseIntArray.put(R.id.loading_view, 6);
        sparseIntArray.put(R.id.progress_view, 7);
    }

    public FragmentEnergyDataKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f32767o, f32768p));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f32770k = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32770k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32770k = 1L;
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

    private FragmentEnergyDataKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (EnergyChartBottomDots) objArr[3], (FrameLayout) objArr[1], (FrameLayout) objArr[4], (RelativeLayout) objArr[6], (CircularProgressView) objArr[7], (TextView) objArr[5], (ViewPager2) objArr[2]);
        this.f32770k = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f32769i = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
