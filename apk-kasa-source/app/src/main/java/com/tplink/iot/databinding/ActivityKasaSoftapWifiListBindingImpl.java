package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaSoftapWifiListBindingImpl extends ActivityKasaSoftapWifiListBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27619p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27620q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27621k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f27622o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27620q = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_subtext_1, 5);
        sparseIntArray.put(R.id.container_swipe, 6);
        sparseIntArray.put(R.id.ssid_recycle_view, 7);
    }

    public ActivityKasaSoftapWifiListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f27619p, f27620q));
    }

    @Override // com.tplink.iot.databinding.ActivityKasaSoftapWifiListBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f27618i = onClickListener;
        synchronized (this) {
            this.f27622o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27622o;
            this.f27622o = 0L;
        }
        View.OnClickListener onClickListener = this.f27618i;
        if ((j11 & 3) != 0) {
            this.f27611a.setOnClickListener(onClickListener);
            this.f27613c.setOnClickListener(onClickListener);
            this.f27615e.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27622o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27622o = 2L;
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

    private ActivityKasaSoftapWifiListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[3], (SwipeRefreshLayout) objArr[6], (ImageView) objArr[1], (RecyclerView) objArr[7], (TextView) objArr[2], (TextViewPlus) objArr[5], (TextViewPlus) objArr[4]);
        this.f27622o = -1L;
        this.f27611a.setTag(null);
        this.f27613c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27621k = constraintLayout;
        constraintLayout.setTag(null);
        this.f27615e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
