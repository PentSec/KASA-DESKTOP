package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaHubAlarmSoundSettingsBindingImpl extends ActivityKasaHubAlarmSoundSettingsBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27280e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27281f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f27283d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27281f = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 2);
    }

    public ActivityKasaHubAlarmSoundSettingsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f27280e, f27281f));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f27283d = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27283d != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27283d = 1L;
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

    private ActivityKasaHubAlarmSoundSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[2], (TitleBarView) objArr[1]);
        this.f27283d = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27282c = linearLayout;
        linearLayout.setTag(null);
        this.f27279b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
