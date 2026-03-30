package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentLightStripLightEffectsBindingImpl extends FragmentLightStripLightEffectsBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33432k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33433o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f33434g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f33435i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33433o = sparseIntArray;
        sparseIntArray.put(R.id.tv_colors, 1);
        sparseIntArray.put(R.id.rv_color_presets, 2);
        sparseIntArray.put(R.id.tv_color_painting, 3);
        sparseIntArray.put(R.id.rv_color_painting, 4);
        sparseIntArray.put(R.id.rv_customized_effects, 5);
        sparseIntArray.put(R.id.rv_predefined_effects, 6);
    }

    public FragmentLightStripLightEffectsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f33432k, f33433o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33435i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33435i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33435i = 1L;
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

    private FragmentLightStripLightEffectsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[4], (RecyclerView) objArr[2], (RecyclerView) objArr[5], (RecyclerView) objArr[6], (TextView) objArr[3], (TextView) objArr[1]);
        this.f33435i = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f33434g = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
