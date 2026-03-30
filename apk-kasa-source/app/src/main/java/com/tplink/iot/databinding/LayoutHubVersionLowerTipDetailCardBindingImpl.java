package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutHubVersionLowerTipDetailCardBindingImpl extends LayoutHubVersionLowerTipDetailCardBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37277g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37278i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f37279f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37278i = sparseIntArray;
        sparseIntArray.put(R.id.iv_hub_ver_low, 2);
        sparseIntArray.put(R.id.tv_hint, 3);
    }

    public LayoutHubVersionLowerTipDetailCardBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f37277g, f37278i));
    }

    @Override // com.tplink.iot.databinding.LayoutHubVersionLowerTipDetailCardBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f37276e = onClickListener;
        synchronized (this) {
            this.f37279f |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37279f;
            this.f37279f = 0L;
        }
        View.OnClickListener onClickListener = this.f37276e;
        if ((j11 & 3) != 0) {
            this.f37275d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37279f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37279f = 2L;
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

    private LayoutHubVersionLowerTipDetailCardBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[0], (ImageView) objArr[2], (TextView) objArr[3], (TextView) objArr[1]);
        this.f37279f = -1L;
        this.f37272a.setTag(null);
        this.f37275d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
