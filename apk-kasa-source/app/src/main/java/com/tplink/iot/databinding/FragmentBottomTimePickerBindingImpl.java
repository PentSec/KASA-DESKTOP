package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentBottomTimePickerBindingImpl extends FragmentBottomTimePickerBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31505q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31506r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31507k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final FrameLayout f31508o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f31509p;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(10);
        f31505q = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"layout_trv_time_combine_pick", "layout_trv_sunrise_offset_pick", "layout_trv_sunset_offset_pick"}, new int[]{2, 3, 4}, new int[]{R.layout.layout_trv_time_combine_pick, R.layout.layout_trv_sunrise_offset_pick, R.layout.layout_trv_sunset_offset_pick});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31506r = sparseIntArray;
        sparseIntArray.put(R.id.tv_cancel, 5);
        sparseIntArray.put(R.id.tv_done, 6);
        sparseIntArray.put(R.id.regular_tv, 7);
        sparseIntArray.put(R.id.sunrise_tv, 8);
        sparseIntArray.put(R.id.sunset_tv, 9);
    }

    public FragmentBottomTimePickerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f31505q, f31506r));
    }

    private boolean d(LayoutTrvSunriseOffsetPickBinding layoutTrvSunriseOffsetPickBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31509p |= 1;
        }
        return true;
    }

    private boolean e(LayoutTrvSunsetOffsetPickBinding layoutTrvSunsetOffsetPickBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31509p |= 4;
        }
        return true;
    }

    private boolean f(LayoutTrvTimeCombinePickBinding layoutTrvTimeCombinePickBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31509p |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f31509p = 0L;
        }
        ViewDataBinding.executeBindingsOn(this.f31502f);
        ViewDataBinding.executeBindingsOn(this.f31498b);
        ViewDataBinding.executeBindingsOn(this.f31500d);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f31509p != 0) {
                return true;
            }
            return this.f31502f.hasPendingBindings() || this.f31498b.hasPendingBindings() || this.f31500d.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31509p = 8L;
        }
        this.f31502f.invalidateAll();
        this.f31498b.invalidateAll();
        this.f31500d.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return d((LayoutTrvSunriseOffsetPickBinding) obj, i12);
        }
        if (i11 == 1) {
            return f((LayoutTrvTimeCombinePickBinding) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return e((LayoutTrvSunsetOffsetPickBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f31502f.setLifecycleOwner(lifecycleOwner);
        this.f31498b.setLifecycleOwner(lifecycleOwner);
        this.f31500d.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private FragmentBottomTimePickerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (TextView) objArr[7], (LayoutTrvSunriseOffsetPickBinding) objArr[3], (TextView) objArr[8], (LayoutTrvSunsetOffsetPickBinding) objArr[4], (TextView) objArr[9], (LayoutTrvTimeCombinePickBinding) objArr[2], (TextView) objArr[5], (TextView) objArr[6]);
        this.f31509p = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31507k = linearLayout;
        linearLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[1];
        this.f31508o = frameLayout;
        frameLayout.setTag(null);
        setContainedBinding(this.f31498b);
        setContainedBinding(this.f31500d);
        setContainedBinding(this.f31502f);
        setRootTag(view);
        invalidateAll();
    }
}
