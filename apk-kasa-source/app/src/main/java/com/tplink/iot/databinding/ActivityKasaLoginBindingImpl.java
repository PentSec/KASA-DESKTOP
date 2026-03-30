package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaLoginBindingImpl extends ActivityKasaLoginBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27423i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27424k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f27426g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27424k = sparseIntArray;
        sparseIntArray.put(R.id.layout_register_email, 2);
        sparseIntArray.put(R.id.layout_register_password, 3);
        sparseIntArray.put(R.id.tv_forgot_password, 4);
        sparseIntArray.put(R.id.login_button, 5);
    }

    public ActivityKasaLoginBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f27423i, f27424k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27426g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27426g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27426g = 1L;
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

    private ActivityKasaLoginBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[2], (View) objArr[3], (TextViewPlus) objArr[5], (TitleBarView) objArr[1], (TextViewPlus) objArr[4]);
        this.f27426g = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27425f = constraintLayout;
        constraintLayout.setTag(null);
        this.f27421d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
