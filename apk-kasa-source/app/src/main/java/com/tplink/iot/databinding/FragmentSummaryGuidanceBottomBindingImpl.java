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
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSummaryGuidanceBottomBindingImpl extends FragmentSummaryGuidanceBottomBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35573o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35574p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f35575i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f35576k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35574p = sparseIntArray;
        sparseIntArray.put(R.id.tv_summary_first_guidance_title, 3);
        sparseIntArray.put(R.id.iv_summary_first_guidance_iamge, 4);
        sparseIntArray.put(R.id.tv_summary_first_guidance_content1, 5);
        sparseIntArray.put(R.id.tv_summary_first_guidance_content2, 6);
    }

    public FragmentSummaryGuidanceBottomBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f35573o, f35574p));
    }

    @Override // com.tplink.iot.databinding.FragmentSummaryGuidanceBottomBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35572g = onClickListener;
        synchronized (this) {
            this.f35576k |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35576k;
            this.f35576k = 0L;
        }
        View.OnClickListener onClickListener = this.f35572g;
        if ((j11 & 3) != 0) {
            this.f35566a.setOnClickListener(onClickListener);
            this.f35570e.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35576k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35576k = 2L;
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

    private FragmentSummaryGuidanceBottomBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ImageView) objArr[4], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[2], (TextView) objArr[3]);
        this.f35576k = -1L;
        this.f35566a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f35575i = constraintLayout;
        constraintLayout.setTag(null);
        this.f35570e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
