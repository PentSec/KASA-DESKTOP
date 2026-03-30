package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentDeviceRemoveBindingImpl extends FragmentDeviceRemoveBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32606s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32607v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f32608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f32609r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32607v = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_instr, 4);
        sparseIntArray.put(R.id.tips_device, 5);
        sparseIntArray.put(R.id.tips_hub_child_remove, 6);
        sparseIntArray.put(R.id.tips_third_party, 7);
        sparseIntArray.put(R.id.tips_configure, 8);
        sparseIntArray.put(R.id.tips_camera_subscription, 9);
        sparseIntArray.put(R.id.tips_from_owner, 10);
    }

    public FragmentDeviceRemoveBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f32606s, f32607v));
    }

    @Override // com.tplink.iot.databinding.FragmentDeviceRemoveBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32605p = onClickListener;
        synchronized (this) {
            this.f32609r |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32609r;
            this.f32609r = 0L;
        }
        View.OnClickListener onClickListener = this.f32605p;
        if ((j11 & 3) != 0) {
            this.f32595a.setOnClickListener(onClickListener);
            this.f32596b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32609r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32609r = 2L;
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

    private FragmentDeviceRemoveBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (PointTextView) objArr[9], (PointTextView) objArr[8], (PointTextView) objArr[5], (PointTextView) objArr[10], (PointTextView) objArr[6], (PointTextView) objArr[7], (TextView) objArr[4], (TextView) objArr[3]);
        this.f32609r = -1L;
        this.f32595a.setTag(null);
        this.f32596b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f32608q = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
