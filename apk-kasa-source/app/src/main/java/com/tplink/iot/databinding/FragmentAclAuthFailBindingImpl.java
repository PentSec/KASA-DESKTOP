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
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentAclAuthFailBindingImpl extends FragmentAclAuthFailBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31123p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31124q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f31125k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f31126o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31124q = sparseIntArray;
        sparseIntArray.put(R.id.iv_success, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_hint, 5);
    }

    public FragmentAclAuthFailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f31123p, f31124q));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31126o |= 2;
        }
        return true;
    }

    private boolean f(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31126o |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentAclAuthFailBinding
    public void d(@Nullable LiveData<Boolean> liveData) {
        updateLiveDataRegistration(0, liveData);
        this.f31121g = liveData;
        synchronized (this) {
            this.f31126o |= 1;
        }
        notifyPropertyChanged(128);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        float f11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f31126o;
            this.f31126o = 0L;
        }
        LiveData<Boolean> liveData = this.f31121g;
        ObservableBoolean observableBoolean = this.f31122i;
        View.OnClickListener onClickListener = this.f31120f;
        long j12 = j11 & 9;
        String string = null;
        if (j12 != 0) {
            boolean zSafeUnbox2 = ViewDataBinding.safeUnbox(liveData != null ? liveData.getValue() : null);
            if (j12 != 0) {
                j11 |= zSafeUnbox2 ? 128L : 64L;
            }
            boolean z11 = !zSafeUnbox2;
            f11 = zSafeUnbox2 ? 0.5f : 1.0f;
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(z11));
        } else {
            f11 = 0.0f;
            zSafeUnbox = false;
        }
        long j13 = j11 & 10;
        if (j13 != 0) {
            boolean z12 = observableBoolean != null ? observableBoolean.get() : false;
            if (j13 != 0) {
                j11 |= z12 ? 32L : 16L;
            }
            string = this.f31115a.getResources().getString(z12 ? R.string.rate_positive_dialog_negative_btn_text : R.string.common_cancel);
        }
        long j14 = 12 & j11;
        if ((10 & j11) != 0) {
            TextViewBindingAdapter.setText(this.f31115a, string);
        }
        if (j14 != 0) {
            this.f31115a.setOnClickListener(onClickListener);
            this.f31116b.setOnClickListener(onClickListener);
        }
        if ((j11 & 9) != 0) {
            this.f31115a.setEnabled(zSafeUnbox);
            this.f31116b.setEnabled(zSafeUnbox);
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f31115a.setAlpha(f11);
                this.f31116b.setAlpha(f11);
            }
        }
    }

    public void h(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f31122i = observableBoolean;
        synchronized (this) {
            this.f31126o |= 2;
        }
        notifyPropertyChanged(52);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31126o != 0;
        }
    }

    public void i(@Nullable View.OnClickListener onClickListener) {
        this.f31120f = onClickListener;
        synchronized (this) {
            this.f31126o |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31126o = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (128 == i11) {
            d((LiveData) obj);
        } else if (52 == i11) {
            h((ObservableBoolean) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            i((View.OnClickListener) obj);
        }
        return true;
    }

    private FragmentAclAuthFailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (Button) objArr[2], (Button) objArr[1], (ImageView) objArr[3], (TextView) objArr[5], (TextView) objArr[4]);
        this.f31126o = -1L;
        this.f31115a.setTag(null);
        this.f31116b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f31125k = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
