package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSwitchInstallGuideBindingImpl extends FragmentSwitchInstallGuideBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35630f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35631g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f35632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f35633e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35631g = sparseIntArray;
        sparseIntArray.put(R.id.tv_tip4, 1);
        sparseIntArray.put(R.id.iv_guide_4, 2);
        sparseIntArray.put(R.id.iv_guide_7, 3);
    }

    public FragmentSwitchInstallGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f35630f, f35631g));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f35633e = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35633e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35633e = 1L;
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

    private FragmentSwitchInstallGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[2], (ImageView) objArr[3], (TextView) objArr[1]);
        this.f35633e = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f35632d = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
