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
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaKe110BindTrvBindingImpl extends FragmentKasaKe110BindTrvBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32980s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32981v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f32982q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f32983r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32981v = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 5);
        sparseIntArray.put(R.id.trv_display_choose_tip_tv, 6);
        sparseIntArray.put(R.id.iv_bind_trv, 7);
        sparseIntArray.put(R.id.tv_bind_trv, 8);
        sparseIntArray.put(R.id.iv_add_trv, 9);
        sparseIntArray.put(R.id.tv_add_trv, 10);
    }

    public FragmentKasaKe110BindTrvBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f32980s, f32981v));
    }

    @Override // com.tplink.iot.databinding.FragmentKasaKe110BindTrvBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32979p = onClickListener;
        synchronized (this) {
            this.f32983r |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32983r;
            this.f32983r = 0L;
        }
        View.OnClickListener onClickListener = this.f32979p;
        if ((j11 & 3) != 0) {
            this.f32969a.setOnClickListener(onClickListener);
            this.f32970b.setOnClickListener(onClickListener);
            this.f32971c.setOnClickListener(onClickListener);
            this.f32972d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32983r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32983r = 2L;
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

    private FragmentKasaKe110BindTrvBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[4], (ImageView) objArr[1], (ConstraintLayout) objArr[3], (ConstraintLayout) objArr[2], (ImageView) objArr[9], (ImageView) objArr[7], (TextViewPlus) objArr[5], (TextViewPlus) objArr[6], (TextViewPlus) objArr[10], (TextViewPlus) objArr[8]);
        this.f32983r = -1L;
        this.f32969a.setTag(null);
        this.f32970b.setTag(null);
        this.f32971c.setTag(null);
        this.f32972d.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f32982q = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
