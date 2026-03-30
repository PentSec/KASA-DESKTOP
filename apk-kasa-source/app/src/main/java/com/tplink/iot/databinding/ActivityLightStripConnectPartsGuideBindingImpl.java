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
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityLightStripConnectPartsGuideBindingImpl extends ActivityLightStripConnectPartsGuideBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28032o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28033p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28034i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f28035k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28033p = sparseIntArray;
        sparseIntArray.put(R.id.tv_guide_title, 3);
        sparseIntArray.put(R.id.tv_guide_desc, 4);
        sparseIntArray.put(R.id.tv_guide_tips, 5);
        sparseIntArray.put(R.id.iv_figure, 6);
    }

    public ActivityLightStripConnectPartsGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f28032o, f28033p));
    }

    @Override // com.tplink.iot.databinding.ActivityLightStripConnectPartsGuideBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28031g = onClickListener;
        synchronized (this) {
            this.f28035k |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f28035k;
            this.f28035k = 0L;
        }
        View.OnClickListener onClickListener = this.f28031g;
        if ((j11 & 3) != 0) {
            this.f28025a.setOnClickListener(onClickListener);
            this.f28026b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28035k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28035k = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivityLightStripConnectPartsGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (ImageView) objArr[6], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3]);
        this.f28035k = -1L;
        this.f28025a.setTag(null);
        this.f28026b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f28034i = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
