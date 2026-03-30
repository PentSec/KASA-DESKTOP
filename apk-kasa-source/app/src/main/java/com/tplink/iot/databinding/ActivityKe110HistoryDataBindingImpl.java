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
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKe110HistoryDataBindingImpl extends ActivityKe110HistoryDataBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27951s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27952v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f27953q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f27954r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27952v = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tab_layout, 5);
        sparseIntArray.put(R.id.vp2, 6);
        sparseIntArray.put(R.id.toast_tip_bar, 7);
        sparseIntArray.put(R.id.ll_network_error, 8);
        sparseIntArray.put(R.id.iv_no_net, 9);
        sparseIntArray.put(R.id.tv_no_internet, 10);
    }

    public ActivityKe110HistoryDataBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f27951s, f27952v));
    }

    @Override // com.tplink.iot.databinding.ActivityKe110HistoryDataBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f27950p = onClickListener;
        synchronized (this) {
            this.f27954r |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27954r;
            this.f27954r = 0L;
        }
        View.OnClickListener onClickListener = this.f27950p;
        if ((j11 & 3) != 0) {
            this.f27940a.setOnClickListener(onClickListener);
            this.f27941b.setOnClickListener(onClickListener);
            this.f27942c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27954r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27954r = 2L;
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

    private ActivityKe110HistoryDataBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (ImageView) objArr[1], (ImageView) objArr[2], (ImageView) objArr[9], (RelativeLayout) objArr[8], (TabLayout) objArr[5], (ToastTipBarView) objArr[7], (TextView) objArr[10], (TextViewPlus) objArr[4], (ViewPager2) objArr[6]);
        this.f27954r = -1L;
        this.f27940a.setTag(null);
        this.f27941b.setTag(null);
        this.f27942c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f27953q = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
