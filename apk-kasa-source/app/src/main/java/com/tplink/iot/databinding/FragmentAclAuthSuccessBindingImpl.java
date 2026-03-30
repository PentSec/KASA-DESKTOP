package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentAclAuthSuccessBindingImpl extends FragmentAclAuthSuccessBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31141i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31142k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f31144g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31142k = sparseIntArray;
        sparseIntArray.put(R.id.rv_devices, 2);
        sparseIntArray.put(R.id.tv_more, 3);
        sparseIntArray.put(R.id.circle_progress_bar, 4);
    }

    public FragmentAclAuthSuccessBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f31141i, f31142k));
    }

    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f31140e = onClickListener;
        synchronized (this) {
            this.f31144g |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31144g;
            this.f31144g = 0L;
        }
        View.OnClickListener onClickListener = this.f31140e;
        if ((j11 & 3) != 0) {
            this.f31136a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31144g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31144g = 2L;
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

    private FragmentAclAuthSuccessBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[1], (TPCircleProgressBar) objArr[4], (RecyclerView) objArr[2], (TextView) objArr[3]);
        this.f31144g = -1L;
        this.f31136a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31143f = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
