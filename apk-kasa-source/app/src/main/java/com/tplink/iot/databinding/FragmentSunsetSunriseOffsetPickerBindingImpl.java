package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSunsetSunriseOffsetPickerBindingImpl extends FragmentSunsetSunriseOffsetPickerBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35600g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f35602e;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(4);
        f35599f = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"layout_trv_sunrise_offset_pick"}, new int[]{1}, new int[]{R.layout.layout_trv_sunrise_offset_pick});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35600g = sparseIntArray;
        sparseIntArray.put(R.id.tv_cancel, 2);
        sparseIntArray.put(R.id.tv_done, 3);
    }

    public FragmentSunsetSunriseOffsetPickerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f35599f, f35600g));
    }

    private boolean d(LayoutTrvSunriseOffsetPickBinding layoutTrvSunriseOffsetPickBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f35602e |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f35602e = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.f35596a);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f35602e != 0) {
                return true;
            }
            return this.f35596a.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35602e = 2L;
        }
        this.f35596a.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((LayoutTrvSunriseOffsetPickBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f35596a.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private FragmentSunsetSunriseOffsetPickerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (LayoutTrvSunriseOffsetPickBinding) objArr[1], (TextView) objArr[2], (TextView) objArr[3]);
        this.f35602e = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35601d = linearLayout;
        linearLayout.setTag(null);
        setContainedBinding(this.f35596a);
        setRootTag(view);
        invalidateAll();
    }
}
