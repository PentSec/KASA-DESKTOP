package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentAclAuthConfirmCancelBindingImpl extends FragmentAclAuthConfirmCancelBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31111k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31112o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31113g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f31114i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31112o = sparseIntArray;
        sparseIntArray.put(R.id.rv_devices, 4);
        sparseIntArray.put(R.id.loading_view, 5);
    }

    public FragmentAclAuthConfirmCancelBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f31111k, f31112o));
    }

    @Override // com.tplink.iot.databinding.FragmentAclAuthConfirmCancelBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f31110f = onClickListener;
        synchronized (this) {
            this.f31114i |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31114i;
            this.f31114i = 0L;
        }
        View.OnClickListener onClickListener = this.f31110f;
        if ((j11 & 3) != 0) {
            this.f31105a.setOnClickListener(onClickListener);
            this.f31106b.setOnClickListener(onClickListener);
            this.f31109e.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31114i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31114i = 2L;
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

    private FragmentAclAuthConfirmCancelBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (ImageView) objArr[1], (CameraLoadingView) objArr[5], (RecyclerView) objArr[4], (TextView) objArr[2]);
        this.f31114i = -1L;
        this.f31105a.setTag(null);
        this.f31106b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31113g = linearLayout;
        linearLayout.setTag(null);
        this.f31109e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
