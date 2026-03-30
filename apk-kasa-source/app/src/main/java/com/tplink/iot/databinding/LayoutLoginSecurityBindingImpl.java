package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutLoginSecurityBindingImpl extends LayoutLoginSecurityBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37574y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37575z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final ScrollView f37576w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f37577x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37575z = sparseIntArray;
        sparseIntArray.put(R.id.mfa_reachable_content, 2);
        sparseIntArray.put(R.id.two_step_verification_switch, 3);
        sparseIntArray.put(R.id.layout_enabled_features, 4);
        sparseIntArray.put(R.id.receive_code_via_app, 5);
        sparseIntArray.put(R.id.receive_code_via_app_des, 6);
        sparseIntArray.put(R.id.receive_code_via_email, 7);
        sparseIntArray.put(R.id.alternative_method_user_email, 8);
        sparseIntArray.put(R.id.change_email, 9);
        sparseIntArray.put(R.id.alternative_method_user_email_des, 10);
        sparseIntArray.put(R.id.layout_trusted_devices, 11);
        sparseIntArray.put(R.id.trusted_devices_count_text, 12);
        sparseIntArray.put(R.id.login_record, 13);
        sparseIntArray.put(R.id.mfa_rollback_content, 14);
        sparseIntArray.put(R.id.layout_empty, 15);
    }

    public LayoutLoginSecurityBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f37574y, f37575z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f37577x = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37577x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37577x = 1L;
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

    private LayoutLoginSecurityBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[8], (TextView) objArr[10], (TextView) objArr[9], (LinearLayout) objArr[1], (FrameLayout) objArr[15], (LinearLayout) objArr[4], (ConstraintLayout) objArr[11], (TextView) objArr[13], (LinearLayout) objArr[2], (LinearLayout) objArr[14], (TextView) objArr[5], (TextView) objArr[6], (ConstraintLayout) objArr[7], (TextView) objArr[12], (SwitchCompat) objArr[3]);
        this.f37577x = -1L;
        this.f37562d.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f37576w = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
