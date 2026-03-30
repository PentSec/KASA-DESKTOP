package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaSignUpBindingImpl extends ActivityKasaSignUpBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27574s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27575v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27576p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27577q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f27578r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27575v = sparseIntArray;
        sparseIntArray.put(R.id.layout_register_email, 3);
        sparseIntArray.put(R.id.layout_register_password, 4);
        sparseIntArray.put(R.id.layout_confirm_register_password, 5);
        sparseIntArray.put(R.id.account_region, 6);
        sparseIntArray.put(R.id.bottom_privacy, 7);
        sparseIntArray.put(R.id.cloud_register_agree_policy, 8);
        sparseIntArray.put(R.id.cloud_register_agree_policy_text, 9);
        sparseIntArray.put(R.id.cb_receive_email, 10);
        sparseIntArray.put(R.id.create_account_button, 11);
    }

    public ActivityKasaSignUpBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f27574s, f27575v));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27578r = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27578r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27578r = 1L;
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

    private ActivityKasaSignUpBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[6], (LinearLayout) objArr[7], (CheckBox) objArr[10], (CheckBox) objArr[8], (TextViewPlus) objArr[9], (TextViewPlus) objArr[11], (View) objArr[5], (View) objArr[3], (View) objArr[4], (TitleBarView) objArr[1]);
        this.f27578r = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27576p = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[2];
        this.f27577q = constraintLayout2;
        constraintLayout2.setTag(null);
        this.f27573o.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
