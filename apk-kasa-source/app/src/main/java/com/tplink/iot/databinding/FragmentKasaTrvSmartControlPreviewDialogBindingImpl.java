package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.widget.WrapContentHeightViewPager;
import com.tplink.kasa_android.R;
import com.viewpagerindicator.CirclePageIndicator;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaTrvSmartControlPreviewDialogBindingImpl extends FragmentKasaTrvSmartControlPreviewDialogBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33392s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33393v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f33394q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f33395r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33393v = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.img_close, 2);
        sparseIntArray.put(R.id.repetitive_rules, 3);
        sparseIntArray.put(R.id.item_left_tv, 4);
        sparseIntArray.put(R.id.item_right_tv, 5);
        sparseIntArray.put(R.id.smart_control_cl, 6);
        sparseIntArray.put(R.id.clock_view_pager, 7);
        sparseIntArray.put(R.id.view_pager_indicator_cl, 8);
        sparseIntArray.put(R.id.previous_iv, 9);
        sparseIntArray.put(R.id.indicator, 10);
        sparseIntArray.put(R.id.next_iv, 11);
    }

    public FragmentKasaTrvSmartControlPreviewDialogBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f33392s, f33393v));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33395r = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33395r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33395r = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private FragmentKasaTrvSmartControlPreviewDialogBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (WrapContentHeightViewPager) objArr[7], (ImageView) objArr[2], (CirclePageIndicator) objArr[10], (TextViewPlus) objArr[4], (TextViewPlus) objArr[5], (ImageView) objArr[11], (ImageView) objArr[9], (LinearLayout) objArr[3], (ConstraintLayout) objArr[6], (TextViewPlus) objArr[1], (ConstraintLayout) objArr[8]);
        this.f33395r = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f33394q = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
