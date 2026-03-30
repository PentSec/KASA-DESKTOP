package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutHubVersionLowerTipCardBindingImpl extends LayoutHubVersionLowerTipCardBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37269f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37270g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f37271e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37270g = sparseIntArray;
        sparseIntArray.put(R.id.tv_hint, 2);
    }

    public LayoutHubVersionLowerTipCardBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f37269f, f37270g));
    }

    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f37268d = onClickListener;
        synchronized (this) {
            this.f37271e |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37271e;
            this.f37271e = 0L;
        }
        View.OnClickListener onClickListener = this.f37268d;
        if ((j11 & 3) != 0) {
            this.f37267c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37271e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37271e = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private LayoutHubVersionLowerTipCardBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[0], (TextView) objArr[2], (TextView) objArr[1]);
        this.f37271e = -1L;
        this.f37265a.setTag(null);
        this.f37267c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
