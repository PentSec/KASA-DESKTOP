package com.tplink.hellotp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.ui.SilentSwitch;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityLinkieOnSettingBindingImpl extends ActivityLinkieOnSettingBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f10845k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f10846o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f10847g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f10848i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10846o = sparseIntArray;
        sparseIntArray.put(i.switch_linkie_on, 2);
        sparseIntArray.put(i.switch_with_progress_view, 3);
        sparseIntArray.put(i.progress_control_view, 4);
        sparseIntArray.put(i.switch_view, 5);
        sparseIntArray.put(i.linkie_on_desc, 6);
    }

    public ActivityLinkieOnSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f10845k, f10846o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f10848i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f10848i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10848i = 1L;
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

    private ActivityLinkieOnSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[6], (CircularProgressView) objArr[4], (LinearLayout) objArr[2], (SilentSwitch) objArr[5], (SwitchWithProgressView) objArr[3], (TitleBarView) objArr[1]);
        this.f10848i = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f10847g = linearLayout;
        linearLayout.setTag(null);
        this.f10844f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
