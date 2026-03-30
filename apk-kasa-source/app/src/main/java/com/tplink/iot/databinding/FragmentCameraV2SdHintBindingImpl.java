package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2SdHintBindingImpl extends FragmentCameraV2SdHintBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32263v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32264w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32265q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32266r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f32267s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32264w = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.ll_content, 3);
        sparseIntArray.put(R.id.img_device, 4);
        sparseIntArray.put(R.id.tv_sub_camera_hint, 5);
        sparseIntArray.put(R.id.tv_do_following, 6);
        sparseIntArray.put(R.id.sub_camera_point_view, 7);
        sparseIntArray.put(R.id.point_view1, 8);
        sparseIntArray.put(R.id.point_view3, 9);
        sparseIntArray.put(R.id.point_view2, 10);
    }

    public FragmentCameraV2SdHintBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f32263v, f32264w));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32262p;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f32262p = fVar;
        synchronized (this) {
            this.f32267s |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32267s;
            this.f32267s = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f32252a.setOnClickListener(this.f32266r);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32267s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32267s = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 != i11) {
            return false;
        }
        d((f) obj);
        return true;
    }

    private FragmentCameraV2SdHintBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[1], (ImageView) objArr[4], (LinearLayout) objArr[3], (PointTextView) objArr[8], (PointTextView) objArr[10], (PointTextView) objArr[9], (PointTextView) objArr[7], (Toolbar) objArr[2], (TextView) objArr[6], (TextView) objArr[5]);
        this.f32267s = -1L;
        this.f32252a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32265q = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f32266r = new a(this, 1);
        invalidateAll();
    }
}
