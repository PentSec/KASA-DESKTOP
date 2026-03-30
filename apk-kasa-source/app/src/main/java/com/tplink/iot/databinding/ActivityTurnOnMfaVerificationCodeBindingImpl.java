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
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.tplink.iot.mfa.accountsetting.view.RefreshSendCodeView;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTurnOnMfaVerificationCodeBindingImpl extends ActivityTurnOnMfaVerificationCodeBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30421r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30422s;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30423o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30424p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f30425q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30422s = sparseIntArray;
        sparseIntArray.put(R.id.input_verify_code, 3);
        sparseIntArray.put(R.id.abl_home_bar, 4);
        sparseIntArray.put(R.id.collapsing_toolbar_layout, 5);
        sparseIntArray.put(R.id.toolbar, 6);
        sparseIntArray.put(R.id.tv_sub_toolbar, 7);
        sparseIntArray.put(R.id.btn_resend_code, 8);
        sparseIntArray.put(R.id.cannot_receive_code, 9);
    }

    public ActivityTurnOnMfaVerificationCodeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f30421r, f30422s));
    }

    @Override // com.tplink.iot.databinding.ActivityTurnOnMfaVerificationCodeBinding
    public void d(@Nullable Boolean bool) {
        this.f30420k = bool;
        synchronized (this) {
            this.f30425q |= 1;
        }
        notifyPropertyChanged(29);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f30425q;
            this.f30425q = 0L;
        }
        long j12 = j11 & 3;
        boolean zSafeUnbox = j12 != 0 ? ViewDataBinding.safeUnbox(this.f30420k) : false;
        if (j12 != 0) {
            this.f30413b.setEnabled(zSafeUnbox);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30425q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30425q = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (29 != i11) {
            return false;
        }
        d((Boolean) obj);
        return true;
    }

    private ActivityTurnOnMfaVerificationCodeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppBarLayout) objArr[4], (TPRefreshableButtonFullScreenWidth) objArr[2], (RefreshSendCodeView) objArr[8], (TextView) objArr[9], (CollapsingToolbarLayout) objArr[5], (View) objArr[3], (Toolbar) objArr[6], (TextView) objArr[7]);
        this.f30425q = -1L;
        this.f30413b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30423o = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[1];
        this.f30424p = linearLayout2;
        linearLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
