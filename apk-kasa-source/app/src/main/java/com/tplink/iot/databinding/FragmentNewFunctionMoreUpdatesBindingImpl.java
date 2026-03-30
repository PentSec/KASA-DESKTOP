package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentNewFunctionMoreUpdatesBindingImpl extends FragmentNewFunctionMoreUpdatesBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33627e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33628f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final ScrollView f33629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f33630d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33628f = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
    }

    public FragmentNewFunctionMoreUpdatesBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f33627e, f33628f));
    }

    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33626b = onClickListener;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33630d = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33630d != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33630d = 2L;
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

    private FragmentNewFunctionMoreUpdatesBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1]);
        this.f33630d = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f33629c = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
