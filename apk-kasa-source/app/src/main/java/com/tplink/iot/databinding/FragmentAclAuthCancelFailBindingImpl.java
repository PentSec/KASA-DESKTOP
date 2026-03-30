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
import androidx.lifecycle.LiveData;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentAclAuthCancelFailBindingImpl extends FragmentAclAuthCancelFailBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31075o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31076p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f31077i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f31078k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31076p = sparseIntArray;
        sparseIntArray.put(R.id.iv_success, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_hint, 5);
    }

    public FragmentAclAuthCancelFailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f31075o, f31076p));
    }

    private boolean e(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31078k |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentAclAuthCancelFailBinding
    public void d(@Nullable LiveData<Boolean> liveData) {
        updateLiveDataRegistration(0, liveData);
        this.f31074g = liveData;
        synchronized (this) {
            this.f31078k |= 1;
        }
        notifyPropertyChanged(128);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        float f11;
        synchronized (this) {
            j11 = this.f31078k;
            this.f31078k = 0L;
        }
        LiveData<Boolean> liveData = this.f31074g;
        View.OnClickListener onClickListener = this.f31073f;
        long j12 = j11 & 5;
        if (j12 != 0) {
            boolean zSafeUnbox2 = ViewDataBinding.safeUnbox(liveData != null ? liveData.getValue() : null);
            if (j12 != 0) {
                j11 |= zSafeUnbox2 ? 16L : 8L;
            }
            boolean z11 = !zSafeUnbox2;
            f11 = zSafeUnbox2 ? 0.5f : 1.0f;
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(z11));
        } else {
            zSafeUnbox = false;
            f11 = 0.0f;
        }
        if ((6 & j11) != 0) {
            this.f31068a.setOnClickListener(onClickListener);
            this.f31069b.setOnClickListener(onClickListener);
        }
        if ((j11 & 5) != 0) {
            this.f31068a.setEnabled(zSafeUnbox);
            this.f31069b.setEnabled(zSafeUnbox);
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f31068a.setAlpha(f11);
                this.f31069b.setAlpha(f11);
            }
        }
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f31073f = onClickListener;
        synchronized (this) {
            this.f31078k |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31078k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31078k = 4L;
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
        if (128 == i11) {
            d((LiveData) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            f((View.OnClickListener) obj);
        }
        return true;
    }

    private FragmentAclAuthCancelFailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (Button) objArr[2], (Button) objArr[1], (ImageView) objArr[3], (TextView) objArr[5], (TextView) objArr[4]);
        this.f31078k = -1L;
        this.f31068a.setTag(null);
        this.f31069b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f31077i = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
