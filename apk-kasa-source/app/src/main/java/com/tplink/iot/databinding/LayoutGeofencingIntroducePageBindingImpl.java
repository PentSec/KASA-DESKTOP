package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutGeofencingIntroducePageBindingImpl extends LayoutGeofencingIntroducePageBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37188f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37189g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final ScrollView f37190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f37191e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37189g = sparseIntArray;
        sparseIntArray.put(R.id.f64066iv, 1);
        sparseIntArray.put(R.id.title, 2);
        sparseIntArray.put(R.id.message, 3);
    }

    public LayoutGeofencingIntroducePageBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f37188f, f37189g));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f37191e = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37191e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37191e = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private LayoutGeofencingIntroducePageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[2]);
        this.f37191e = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f37190d = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
