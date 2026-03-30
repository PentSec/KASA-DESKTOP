package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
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
public class FragmentKasaTrvBindKe110GuideBindingImpl extends FragmentKasaTrvBindKe110GuideBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33266k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33267o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33268g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f33269i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33267o = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 4);
        sparseIntArray.put(R.id.text_subtitle, 5);
    }

    public FragmentKasaTrvBindKe110GuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f33266k, f33267o));
    }

    @Override // com.tplink.iot.databinding.FragmentKasaTrvBindKe110GuideBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33265f = onClickListener;
        synchronized (this) {
            this.f33269i |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33269i;
            this.f33269i = 0L;
        }
        View.OnClickListener onClickListener = this.f33265f;
        if ((j11 & 3) != 0) {
            this.f33260a.setOnClickListener(onClickListener);
            this.f33261b.setOnClickListener(onClickListener);
            this.f33262c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33269i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33269i = 2L;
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

    private FragmentKasaTrvBindKe110GuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (TextView) objArr[3], (ImageView) objArr[1], (TextViewPlus) objArr[5], (TextViewPlus) objArr[4]);
        this.f33269i = -1L;
        this.f33260a.setTag(null);
        this.f33261b.setTag(null);
        this.f33262c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33268g = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
