package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityVerifyPasswordBindingImpl extends ActivityVerifyPasswordBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30532p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30533q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30534k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f30535o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30533q = sparseIntArray;
        sparseIntArray.put(R.id.collapsing_toolbar_layout, 1);
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.tv_sub_toolbar, 3);
        sparseIntArray.put(R.id.layout_userEmail, 4);
        sparseIntArray.put(R.id.et_userEmail, 5);
        sparseIntArray.put(R.id.layout_userPassword, 6);
        sparseIntArray.put(R.id.et_userPassword, 7);
        sparseIntArray.put(R.id.btn_continue, 8);
    }

    public ActivityVerifyPasswordBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f30532p, f30533q));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f30535o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30535o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30535o = 1L;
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

    private ActivityVerifyPasswordBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButtonFullScreenWidth) objArr[8], (CollapsingToolbarLayout) objArr[1], (TextInputEditText) objArr[5], (TextInputEditText) objArr[7], (TextInputLayout) objArr[4], (TextInputLayout) objArr[6], (Toolbar) objArr[2], (TextView) objArr[3]);
        this.f30535o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30534k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
