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
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaSoftapDeviceSsidListBindingImpl extends ActivityKasaSoftapDeviceSsidListBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27607k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27608o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27609g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f27610i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27608o = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_subtext_1, 4);
        sparseIntArray.put(R.id.ssid_recycle_view, 5);
    }

    public ActivityKasaSoftapDeviceSsidListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f27607k, f27608o));
    }

    @Override // com.tplink.iot.databinding.ActivityKasaSoftapDeviceSsidListBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f27606f = onClickListener;
        synchronized (this) {
            this.f27610i |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27610i;
            this.f27610i = 0L;
        }
        View.OnClickListener onClickListener = this.f27606f;
        if ((j11 & 3) != 0) {
            this.f27601a.setOnClickListener(onClickListener);
            this.f27603c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27610i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27610i = 2L;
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

    private ActivityKasaSoftapDeviceSsidListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (RecyclerView) objArr[5], (TextView) objArr[2], (TextViewPlus) objArr[4], (TextViewPlus) objArr[3]);
        this.f27610i = -1L;
        this.f27601a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27609g = constraintLayout;
        constraintLayout.setTag(null);
        this.f27603c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
