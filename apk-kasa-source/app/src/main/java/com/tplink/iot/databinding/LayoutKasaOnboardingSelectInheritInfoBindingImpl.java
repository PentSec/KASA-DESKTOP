package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutKasaOnboardingSelectInheritInfoBindingImpl extends LayoutKasaOnboardingSelectInheritInfoBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37425r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37426s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f37427p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f37428q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37426s = sparseIntArray;
        sparseIntArray.put(R.id.content_layout, 4);
        sparseIntArray.put(R.id.ll_content, 5);
        sparseIntArray.put(R.id.tv_title, 6);
        sparseIntArray.put(R.id.tv_tip2, 7);
        sparseIntArray.put(R.id.iv_guide, 8);
        sparseIntArray.put(R.id.bottom_layout, 9);
    }

    public LayoutKasaOnboardingSelectInheritInfoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f37425r, f37426s));
    }

    @Override // com.tplink.iot.databinding.LayoutKasaOnboardingSelectInheritInfoBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f37424o = onClickListener;
        synchronized (this) {
            this.f37428q |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37428q;
            this.f37428q = 0L;
        }
        View.OnClickListener onClickListener = this.f37424o;
        if ((j11 & 3) != 0) {
            this.f37416b.setOnClickListener(onClickListener);
            this.f37418d.setOnClickListener(onClickListener);
            this.f37421g.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37428q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37428q = 2L;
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

    private LayoutKasaOnboardingSelectInheritInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[9], (TextViewPlus) objArr[2], (NestedScrollView) objArr[4], (ImageView) objArr[1], (ImageView) objArr[8], (LinearLayout) objArr[5], (TextViewPlus) objArr[3], (TextViewPlus) objArr[7], (TextViewPlus) objArr[6]);
        this.f37428q = -1L;
        this.f37416b.setTag(null);
        this.f37418d.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f37427p = relativeLayout;
        relativeLayout.setTag(null);
        this.f37421g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
