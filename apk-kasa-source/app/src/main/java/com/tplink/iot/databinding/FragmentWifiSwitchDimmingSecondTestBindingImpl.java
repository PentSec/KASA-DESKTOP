package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.kasadevicescommon.widget.KasaProgressBarButton;
import com.tplink.kasa_android.R;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentWifiSwitchDimmingSecondTestBindingImpl extends FragmentWifiSwitchDimmingSecondTestBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36056i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36057k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f36059g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36057k = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 1);
        sparseIntArray.put(R.id.tv_content, 2);
        sparseIntArray.put(R.id.pag_wifi_switch, 3);
        sparseIntArray.put(R.id.btn_next, 4);
        sparseIntArray.put(R.id.btn_back, 5);
    }

    public FragmentWifiSwitchDimmingSecondTestBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f36056i, f36057k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f36059g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36059g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36059g = 1L;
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

    private FragmentWifiSwitchDimmingSecondTestBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[5], (KasaProgressBarButton) objArr[4], (PAGView) objArr[3], (TextView) objArr[2], (TextView) objArr[1]);
        this.f36059g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36058f = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
