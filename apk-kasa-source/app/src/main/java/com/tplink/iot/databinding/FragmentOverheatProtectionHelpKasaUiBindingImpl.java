package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentOverheatProtectionHelpKasaUiBindingImpl extends FragmentOverheatProtectionHelpKasaUiBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33672v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33673w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ScrollView f33674r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f33675s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33673w = sparseIntArray;
        sparseIntArray.put(R.id.tool_bar, 1);
        sparseIntArray.put(R.id.iv_close, 2);
        sparseIntArray.put(R.id.iv_title1, 3);
        sparseIntArray.put(R.id.tv_overheat_tip_content, 4);
        sparseIntArray.put(R.id.iv_title2, 5);
        sparseIntArray.put(R.id.tv_cool_down_tip_content, 6);
        sparseIntArray.put(R.id.iv_title3, 7);
        sparseIntArray.put(R.id.tv_avoid_overheating_tip1, 8);
        sparseIntArray.put(R.id.tv_avoid_overheating_tip2, 9);
        sparseIntArray.put(R.id.tv_avoid_overheating_tip3, 10);
        sparseIntArray.put(R.id.tv_avoid_overheating_tip4, 11);
        sparseIntArray.put(R.id.tv_avoid_overheating_tip5, 12);
    }

    public FragmentOverheatProtectionHelpKasaUiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f33672v, f33673w));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33675s = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33675s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33675s = 1L;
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

    private FragmentOverheatProtectionHelpKasaUiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[2], (ImageView) objArr[3], (ImageView) objArr[5], (ImageView) objArr[7], (RelativeLayout) objArr[1], (PointTextView) objArr[8], (PointTextView) objArr[9], (PointTextView) objArr[10], (PointTextView) objArr[11], (PointTextView) objArr[12], (TextView) objArr[6], (TextView) objArr[4]);
        this.f33675s = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f33674r = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
