package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraC720InstallGuideSdcardLayoutBindingImpl extends FragmentCameraC720InstallGuideSdcardLayoutBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31600i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31601k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f31602g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31601k = sparseIntArray;
        sparseIntArray.put(R.id.tv_sub_camera_hint, 1);
        sparseIntArray.put(R.id.tv_do_following, 2);
        sparseIntArray.put(R.id.point_view1, 3);
        sparseIntArray.put(R.id.point_view3, 4);
        sparseIntArray.put(R.id.point_view2, 5);
    }

    public FragmentCameraC720InstallGuideSdcardLayoutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f31600i, f31601k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f31602g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31602g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31602g = 1L;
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

    private FragmentCameraC720InstallGuideSdcardLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[0], (PointTextView) objArr[3], (PointTextView) objArr[5], (PointTextView) objArr[4], (TextView) objArr[2], (TextView) objArr[1]);
        this.f31602g = -1L;
        this.f31594a.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
