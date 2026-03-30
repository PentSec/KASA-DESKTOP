package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRadioListWithExplainBindingImpl extends ItemRadioListWithExplainBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36499k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36500o = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f36501i;

    public ItemRadioListWithExplainBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f36499k, f36500o));
    }

    @Override // com.tplink.iot.databinding.ItemRadioListWithExplainBinding
    public void d(@Nullable Boolean bool) {
        this.f36498g = bool;
        synchronized (this) {
            this.f36501i |= 2;
        }
        notifyPropertyChanged(40);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ItemRadioListWithExplainBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f36497f = onClickListener;
        synchronized (this) {
            this.f36501i |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        float f11;
        synchronized (this) {
            j11 = this.f36501i;
            this.f36501i = 0L;
        }
        View.OnClickListener onClickListener = this.f36497f;
        Boolean bool = this.f36498g;
        long j12 = j11 & 6;
        if (j12 != 0) {
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j12 != 0) {
                j11 |= zSafeUnbox ? 16L : 8L;
            }
            f11 = zSafeUnbox ? 0.5f : 1.0f;
        } else {
            f11 = 0.0f;
        }
        if ((6 & j11) != 0 && ViewDataBinding.getBuildSdkInt() >= 11) {
            this.f36492a.setAlpha(f11);
            this.f36495d.setAlpha(f11);
            this.f36496e.setAlpha(f11);
        }
        if ((j11 & 5) != 0) {
            this.f36493b.setOnClickListener(onClickListener);
            this.f36494c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36501i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36501i = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            e((View.OnClickListener) obj);
        } else {
            if (40 != i11) {
                return false;
            }
            d((Boolean) obj);
        }
        return true;
    }

    private ItemRadioListWithExplainBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[3], (ConstraintLayout) objArr[0], (AppCompatTextView) objArr[4], (AppCompatTextView) objArr[1]);
        this.f36501i = -1L;
        this.f36492a.setTag(null);
        this.f36493b.setTag(null);
        this.f36494c.setTag(null);
        this.f36495d.setTag(null);
        this.f36496e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
