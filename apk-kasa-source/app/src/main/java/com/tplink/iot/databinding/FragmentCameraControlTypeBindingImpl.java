package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraControlTypeBindingImpl extends FragmentCameraControlTypeBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31670v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31671w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f31672r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f31673s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31671w = sparseIntArray;
        sparseIntArray.put(R.id.item_patrol_mode, 8);
        sparseIntArray.put(R.id.item_title_hint, 9);
        sparseIntArray.put(R.id.tv_patrol_mode_hint, 10);
        sparseIntArray.put(R.id.bottom_divider, 11);
    }

    public FragmentCameraControlTypeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f31670v, f31671w));
    }

    @Override // com.tplink.iot.databinding.FragmentCameraControlTypeBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f31669q = onClickListener;
        synchronized (this) {
            this.f31673s |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31673s;
            this.f31673s = 0L;
        }
        View.OnClickListener onClickListener = this.f31669q;
        if ((j11 & 3) != 0) {
            this.f31659b.setOnClickListener(onClickListener);
            this.f31660c.setOnClickListener(onClickListener);
            this.f31662e.setOnClickListener(onClickListener);
            this.f31663f.setOnClickListener(onClickListener);
            this.f31664g.setOnClickListener(onClickListener);
            this.f31666k.setOnClickListener(onClickListener);
            this.f31667o.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31673s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31673s = 2L;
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

    private FragmentCameraControlTypeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[11], (ItemSettingLayout) objArr[3], (ItemSettingLayout) objArr[7], (ConstraintLayout) objArr[8], (ItemSettingLayout) objArr[1], (ItemSettingLayout) objArr[2], (ItemSettingLayout) objArr[4], (TextView) objArr[9], (ImageView) objArr[6], (LinearLayout) objArr[5], (TextView) objArr[10]);
        this.f31673s = -1L;
        this.f31659b.setTag(null);
        this.f31660c.setTag(null);
        this.f31662e.setTag(null);
        this.f31663f.setTag(null);
        this.f31664g.setTag(null);
        this.f31666k.setTag(null);
        this.f31667o.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f31672r = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
