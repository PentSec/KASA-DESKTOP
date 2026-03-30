package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.tipsbar.TipsBar;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityPlaybackNewIpcBindingImpl extends ActivityPlaybackNewIpcBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28735k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28736o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f28737i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28736o = sparseIntArray;
        sparseIntArray.put(R.id.tips_bar, 1);
        sparseIntArray.put(R.id.video_fragment, 2);
        sparseIntArray.put(R.id.tips_bar_layout, 3);
        sparseIntArray.put(R.id.tips_bar_tv, 4);
        sparseIntArray.put(R.id.tips_bar_close_btn, 5);
        sparseIntArray.put(R.id.control_fragment, 6);
    }

    public ActivityPlaybackNewIpcBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f28735k, f28736o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f28737i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28737i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28737i = 1L;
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

    private ActivityPlaybackNewIpcBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[6], (RelativeLayout) objArr[0], (TipsBar) objArr[1], (ImageView) objArr[5], (ConstraintLayout) objArr[3], (TextView) objArr[4], (FrameLayout) objArr[2]);
        this.f28737i = -1L;
        this.f28729b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
