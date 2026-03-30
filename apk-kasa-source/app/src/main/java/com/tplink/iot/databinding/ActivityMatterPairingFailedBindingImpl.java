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
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityMatterPairingFailedBindingImpl extends ActivityMatterPairingFailedBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28209q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28210r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28211o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f28212p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28210r = sparseIntArray;
        sparseIntArray.put(R.id.img_close, 1);
        sparseIntArray.put(R.id.ll_content, 2);
        sparseIntArray.put(R.id.img_ble_state, 3);
        sparseIntArray.put(R.id.tv_reset_title1, 4);
        sparseIntArray.put(R.id.failed_to_connect_one, 5);
        sparseIntArray.put(R.id.tv_reset_title2, 6);
        sparseIntArray.put(R.id.failed_to_connect_two, 7);
        sparseIntArray.put(R.id.btn_bottom, 8);
        sparseIntArray.put(R.id.tv_contact_us, 9);
    }

    public ActivityMatterPairingFailedBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f28209q, f28210r));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f28212p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28212p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28212p = 1L;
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

    private ActivityMatterPairingFailedBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[8], (TextView) objArr[5], (TextView) objArr[7], (ImageView) objArr[3], (ImageView) objArr[1], (LinearLayout) objArr[2], (TextView) objArr[9], (PointTextView) objArr[4], (PointTextView) objArr[6]);
        this.f28212p = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f28211o = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
