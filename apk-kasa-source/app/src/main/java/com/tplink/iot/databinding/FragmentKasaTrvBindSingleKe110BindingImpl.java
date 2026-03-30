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
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaTrvBindSingleKe110BindingImpl extends FragmentKasaTrvBindSingleKe110Binding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33277o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33278p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33279i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f33280k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33278p = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 5);
        sparseIntArray.put(R.id.tv_note, 6);
    }

    public FragmentKasaTrvBindSingleKe110BindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f33277o, f33278p));
    }

    @Override // com.tplink.iot.databinding.FragmentKasaTrvBindSingleKe110Binding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33276g = onClickListener;
        synchronized (this) {
            this.f33280k |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33280k;
            this.f33280k = 0L;
        }
        View.OnClickListener onClickListener = this.f33276g;
        if ((j11 & 3) != 0) {
            this.f33270a.setOnClickListener(onClickListener);
            this.f33271b.setOnClickListener(onClickListener);
            this.f33272c.setOnClickListener(onClickListener);
            this.f33273d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33280k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33280k = 2L;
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

    private FragmentKasaTrvBindSingleKe110BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (TPRefreshableButtonFullScreenWidth) objArr[2], (TextView) objArr[4], (ImageView) objArr[1], (TextViewPlus) objArr[5], (TextView) objArr[6]);
        this.f33280k = -1L;
        this.f33270a.setTag(null);
        this.f33271b.setTag(null);
        this.f33272c.setTag(null);
        this.f33273d.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33279i = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
