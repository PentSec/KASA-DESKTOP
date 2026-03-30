package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityThsHistoryDataBindingImpl extends ActivityThsHistoryDataBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30222q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30223r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f30224o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f30225p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30223r = sparseIntArray;
        sparseIntArray.put(R.id.tab_layout, 3);
        sparseIntArray.put(R.id.vp2, 4);
        sparseIntArray.put(R.id.ll_network_error, 5);
        sparseIntArray.put(R.id.iv_no_net, 6);
        sparseIntArray.put(R.id.tv_no_internet, 7);
        sparseIntArray.put(R.id.btn_retry, 8);
    }

    public ActivityThsHistoryDataBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f30222q, f30223r));
    }

    @Override // com.tplink.iot.databinding.ActivityThsHistoryDataBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30221k = onClickListener;
        synchronized (this) {
            this.f30225p |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f30225p;
            this.f30225p = 0L;
        }
        View.OnClickListener onClickListener = this.f30221k;
        if ((j11 & 3) != 0) {
            this.f30214b.setOnClickListener(onClickListener);
            this.f30215c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30225p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30225p = 2L;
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

    private ActivityThsHistoryDataBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[8], (ImageView) objArr[1], (ImageView) objArr[2], (ImageView) objArr[6], (RelativeLayout) objArr[5], (TabLayout) objArr[3], (TextView) objArr[7], (ViewPager2) objArr[4]);
        this.f30225p = -1L;
        this.f30214b.setTag(null);
        this.f30215c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f30224o = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
