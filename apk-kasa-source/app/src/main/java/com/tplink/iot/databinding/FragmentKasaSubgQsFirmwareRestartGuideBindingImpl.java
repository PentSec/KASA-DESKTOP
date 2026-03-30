package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaSubgQsFirmwareRestartGuideBindingImpl extends FragmentKasaSubgQsFirmwareRestartGuideBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33192i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33193k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f33194g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33193k = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 3);
        sparseIntArray.put(R.id.tv_bottom_tip, 4);
    }

    public FragmentKasaSubgQsFirmwareRestartGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f33192i, f33193k));
    }

    @Override // com.tplink.iot.databinding.FragmentKasaSubgQsFirmwareRestartGuideBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33191f = onClickListener;
        synchronized (this) {
            this.f33194g |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33194g;
            this.f33194g = 0L;
        }
        View.OnClickListener onClickListener = this.f33191f;
        if ((j11 & 3) != 0) {
            this.f33186a.setOnClickListener(onClickListener);
            this.f33188c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33194g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33194g = 2L;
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

    private FragmentKasaSubgQsFirmwareRestartGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButton2) objArr[2], (FrameLayout) objArr[3], (ImageView) objArr[1], (LinearLayout) objArr[0], (TextView) objArr[4]);
        this.f33194g = -1L;
        this.f33186a.setTag(null);
        this.f33188c.setTag(null);
        this.f33189d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
