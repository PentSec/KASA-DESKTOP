package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityWifiSwitchDimmingTestResultBindingImpl extends ActivityWifiSwitchDimmingTestResultBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30670i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30671k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f30673g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30671k = sparseIntArray;
        sparseIntArray.put(R.id.iv_nav_close, 1);
        sparseIntArray.put(R.id.pag_wifi_switch, 2);
        sparseIntArray.put(R.id.smooth_transition_btn, 3);
        sparseIntArray.put(R.id.no_light_change_btn, 4);
        sparseIntArray.put(R.id.tv_test_again, 5);
    }

    public ActivityWifiSwitchDimmingTestResultBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f30670i, f30671k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f30673g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30673g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30673g = 1L;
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

    private ActivityWifiSwitchDimmingTestResultBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (TextView) objArr[4], (PAGView) objArr[2], (TextView) objArr[3], (TextView) objArr[5]);
        this.f30673g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30672f = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
