package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentAclAuthGrantedBindingImpl extends FragmentAclAuthGrantedBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31132i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31133k = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f31135g;

    public FragmentAclAuthGrantedBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f31132i, f31133k));
    }

    private boolean e(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31135g |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentAclAuthGrantedBinding
    public void d(@Nullable LiveData<String> liveData) {
        updateLiveDataRegistration(0, liveData);
        this.f31131e = liveData;
        synchronized (this) {
            this.f31135g |= 1;
        }
        notifyPropertyChanged(6);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31135g;
            this.f31135g = 0L;
        }
        View.OnClickListener onClickListener = this.f31130d;
        LiveData<String> liveData = this.f31131e;
        long j12 = 6 & j11;
        long j13 = j11 & 5;
        String value = (j13 == 0 || liveData == null) ? null : liveData.getValue();
        if (j12 != 0) {
            this.f31127a.setOnClickListener(onClickListener);
            this.f31128b.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            TextViewBindingAdapter.setText(this.f31129c, value);
        }
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f31130d = onClickListener;
        synchronized (this) {
            this.f31135g |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31135g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31135g = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            f((View.OnClickListener) obj);
        } else {
            if (6 != i11) {
                return false;
            }
            d((LiveData) obj);
        }
        return true;
    }

    private FragmentAclAuthGrantedBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[1], (ImageView) objArr[2], (TextView) objArr[3]);
        this.f31135g = -1L;
        this.f31127a.setTag(null);
        this.f31128b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31134f = linearLayout;
        linearLayout.setTag(null);
        this.f31129c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
