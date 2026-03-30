package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.Utils.extension.b;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentAclAuthConfirmBindingImpl extends FragmentAclAuthConfirmBinding {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31098v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31099w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31100p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31101q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private InverseBindingListener f31102r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f31103s;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = FragmentAclAuthConfirmBindingImpl.this.f31089b.isChecked();
            ObservableBoolean observableBoolean = FragmentAclAuthConfirmBindingImpl.this.f31097o;
            if (observableBoolean != null) {
                observableBoolean.set(zIsChecked);
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31099w = sparseIntArray;
        sparseIntArray.put(R.id.content_scroll_view, 7);
    }

    public FragmentAclAuthConfirmBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f31098v, f31099w));
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31103s |= 4;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31103s |= 1;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31103s |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentAclAuthConfirmBinding
    public void d(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.f31096k = observableBoolean;
        synchronized (this) {
            this.f31103s |= 4;
        }
        notifyPropertyChanged(52);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentAclAuthConfirmBinding
    public void e(@Nullable LiveData<Boolean> liveData) {
        updateLiveDataRegistration(0, liveData);
        this.f31095i = liveData;
        synchronized (this) {
            this.f31103s |= 1;
        }
        notifyPropertyChanged(128);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        float f11;
        boolean zSafeUnbox;
        boolean z11;
        synchronized (this) {
            j11 = this.f31103s;
            this.f31103s = 0L;
        }
        LiveData<Boolean> liveData = this.f31095i;
        ObservableBoolean observableBoolean = this.f31097o;
        ObservableBoolean observableBoolean2 = this.f31096k;
        View.OnClickListener onClickListener = this.f31094g;
        long j12 = j11 & 17;
        if (j12 != 0) {
            boolean zSafeUnbox2 = ViewDataBinding.safeUnbox(liveData != null ? liveData.getValue() : null);
            if (j12 != 0) {
                j11 |= zSafeUnbox2 ? 64L : 32L;
            }
            boolean z12 = !zSafeUnbox2;
            f11 = zSafeUnbox2 ? 0.5f : 1.0f;
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(z12));
        } else {
            f11 = 0.0f;
            zSafeUnbox = false;
        }
        long j13 = 18 & j11;
        boolean z13 = (j13 == 0 || observableBoolean == null) ? false : observableBoolean.get();
        long j14 = 20 & j11;
        if (j14 != 0) {
            z = observableBoolean2 != null ? observableBoolean2.get() : false;
            boolean z14 = z;
            z = !z;
            z11 = z14;
        } else {
            z11 = false;
        }
        if ((j11 & 24) != 0) {
            this.f31088a.setOnClickListener(onClickListener);
            this.f31091d.setOnClickListener(onClickListener);
            this.f31092e.setOnClickListener(onClickListener);
            this.f31093f.setOnClickListener(onClickListener);
        }
        if ((j11 & 17) != 0) {
            this.f31088a.setEnabled(zSafeUnbox);
            this.f31093f.setEnabled(zSafeUnbox);
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f31088a.setAlpha(f11);
                this.f31093f.setAlpha(f11);
            }
        }
        if (j13 != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f31089b, z13);
        }
        if ((j11 & 16) != 0) {
            CompoundButtonBindingAdapter.setListeners(this.f31089b, null, this.f31102r);
        }
        if (j14 != 0) {
            b.k(this.f31091d, z);
            b.k(this.f31092e, z11);
            b.k(this.f31101q, z11);
            b.k(this.f31093f, z11);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentAclAuthConfirmBinding
    public void f(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f31097o = observableBoolean;
        synchronized (this) {
            this.f31103s |= 2;
        }
        notifyPropertyChanged(BR.privacyPolicyChecked);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31103s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31103s = 16L;
        }
        requestRebind();
    }

    public void l(@Nullable View.OnClickListener onClickListener) {
        this.f31094g = onClickListener;
        synchronized (this) {
            this.f31103s |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (128 == i11) {
            e((LiveData) obj);
        } else if (167 == i11) {
            f((ObservableBoolean) obj);
        } else if (52 == i11) {
            d((ObservableBoolean) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            l((View.OnClickListener) obj);
        }
        return true;
    }

    private FragmentAclAuthConfirmBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (Button) objArr[6], (CheckBox) objArr[4], (NestedScrollView) objArr[7], (ImageView) objArr[1], (ImageView) objArr[2], (TextView) objArr[5]);
        this.f31102r = new a();
        this.f31103s = -1L;
        this.f31088a.setTag(null);
        this.f31089b.setTag(null);
        this.f31091d.setTag(null);
        this.f31092e.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31100p = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[3];
        this.f31101q = linearLayout2;
        linearLayout2.setTag(null);
        this.f31093f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
