package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BulbPresetsView;
import com.tplink.libbaseui.base.widget.colorbulb.HorizontalVP2LightBulbView;
import com.tplink.libbaseui.base.widget.colorbulb.SimpleTextSwitcher;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentPowerStripChildBulbBindingImpl extends FragmentPowerStripChildBulbBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33849o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33850p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33851i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f33852k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33850p = sparseIntArray;
        sparseIntArray.put(R.id.cv_overheat_tip, 1);
        sparseIntArray.put(R.id.iv_overheat_warning, 2);
        sparseIntArray.put(R.id.iv_more, 3);
        sparseIntArray.put(R.id.tv_overheat_tip, 4);
        sparseIntArray.put(R.id.preset_view, 5);
        sparseIntArray.put(R.id.brightness_switcher, 6);
        sparseIntArray.put(R.id.bulb_view, 7);
    }

    public FragmentPowerStripChildBulbBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f33849o, f33850p));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33852k = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33852k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33852k = 1L;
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

    private FragmentPowerStripChildBulbBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (SimpleTextSwitcher) objArr[6], (HorizontalVP2LightBulbView) objArr[7], (CardView) objArr[1], (ImageView) objArr[3], (ImageView) objArr[2], (BulbPresetsView) objArr[5], (TextView) objArr[4]);
        this.f33852k = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33851i = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
