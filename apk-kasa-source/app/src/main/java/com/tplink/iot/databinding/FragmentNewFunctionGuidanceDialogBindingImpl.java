package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.widget.PowerStripBottomDots;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentNewFunctionGuidanceDialogBindingImpl extends FragmentNewFunctionGuidanceDialogBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33621p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33622q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f33623k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f33624o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33622q = sparseIntArray;
        sparseIntArray.put(R.id.layout_banner, 3);
        sparseIntArray.put(R.id.view_pager, 4);
        sparseIntArray.put(R.id.bottom_dots, 5);
        sparseIntArray.put(R.id.layout_start_welcome, 6);
        sparseIntArray.put(R.id.scroll_start, 7);
    }

    public FragmentNewFunctionGuidanceDialogBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f33621p, f33622q));
    }

    @Override // com.tplink.iot.databinding.FragmentNewFunctionGuidanceDialogBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33620i = onClickListener;
        synchronized (this) {
            this.f33624o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33624o;
            this.f33624o = 0L;
        }
        View.OnClickListener onClickListener = this.f33620i;
        if ((j11 & 3) != 0) {
            this.f33614b.setOnClickListener(onClickListener);
            this.f33615c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33624o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33624o = 2L;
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

    private FragmentNewFunctionGuidanceDialogBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (PowerStripBottomDots) objArr[5], (ImageView) objArr[2], (ImageView) objArr[1], (RelativeLayout) objArr[3], (ConstraintLayout) objArr[6], (ScrollView) objArr[7], (ViewPager2) objArr[4]);
        this.f33624o = -1L;
        this.f33614b.setTag(null);
        this.f33615c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f33623k = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
