package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubGCheckLedStatusBindingImpl extends FragmentSubGCheckLedStatusBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35148g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35149i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f35150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f35151f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35149i = sparseIntArray;
        sparseIntArray.put(R.id.iv_guide, 3);
    }

    public FragmentSubGCheckLedStatusBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f35148g, f35149i));
    }

    @Override // com.tplink.iot.databinding.FragmentSubGCheckLedStatusBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35147d = onClickListener;
        synchronized (this) {
            this.f35151f |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35151f;
            this.f35151f = 0L;
        }
        View.OnClickListener onClickListener = this.f35147d;
        if ((j11 & 3) != 0) {
            this.f35144a.setOnClickListener(onClickListener);
            this.f35145b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35151f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35151f = 2L;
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

    private FragmentSubGCheckLedStatusBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (VariousImageViewLayout) objArr[3]);
        this.f35151f = -1L;
        this.f35144a.setTag(null);
        this.f35145b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f35150e = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
