package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaTrvBindKe110BindingImpl extends FragmentKasaTrvBindKe110Binding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33256p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33257q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33258k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f33259o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33257q = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 4);
        sparseIntArray.put(R.id.tv_note, 5);
        sparseIntArray.put(R.id.ll_device_list, 6);
        sparseIntArray.put(R.id.recycler_view_available_device, 7);
    }

    public FragmentKasaTrvBindKe110BindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f33256p, f33257q));
    }

    @Override // com.tplink.iot.databinding.FragmentKasaTrvBindKe110Binding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33255i = onClickListener;
        synchronized (this) {
            this.f33259o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33259o;
            this.f33259o = 0L;
        }
        View.OnClickListener onClickListener = this.f33255i;
        if ((j11 & 3) != 0) {
            this.f33248a.setOnClickListener(onClickListener);
            this.f33249b.setOnClickListener(onClickListener);
            this.f33250c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33259o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33259o = 2L;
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

    private FragmentKasaTrvBindKe110BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButtonFullScreenWidth) objArr[2], (TextView) objArr[3], (ImageView) objArr[1], (NestedScrollView) objArr[6], (RecyclerView) objArr[7], (TextViewPlus) objArr[4], (TextView) objArr[5]);
        this.f33259o = -1L;
        this.f33248a.setTag(null);
        this.f33249b.setTag(null);
        this.f33250c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33258k = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
