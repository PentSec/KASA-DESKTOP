package com.tplink.libbaseui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import rz.a;
import rz.f;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentDeleteViewpointBindingImpl extends FragmentDeleteViewpointBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f65314i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f65315k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f65316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f65317g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f65315k = sparseIntArray;
        sparseIntArray.put(f.tv_bottom_dialog_title, 4);
    }

    public FragmentDeleteViewpointBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f65314i, f65315k));
    }

    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f65313e = onClickListener;
        synchronized (this) {
            this.f65317g |= 1;
        }
        notifyPropertyChanged(a.f88501a);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f65317g;
            this.f65317g = 0L;
        }
        View.OnClickListener onClickListener = this.f65313e;
        if ((j11 & 3) != 0) {
            this.f65309a.setOnClickListener(onClickListener);
            this.f65311c.setOnClickListener(onClickListener);
            this.f65312d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f65317g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f65317g = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (a.f88501a != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private FragmentDeleteViewpointBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[2]);
        this.f65317g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f65316f = linearLayout;
        linearLayout.setTag(null);
        this.f65309a.setTag(null);
        this.f65311c.setTag(null);
        this.f65312d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
