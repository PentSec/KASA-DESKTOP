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
public class FragmentCameraWiredSetWirelessFailedBindingImpl extends FragmentCameraWiredSetWirelessFailedBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32404q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32405r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32406k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32407o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f32408p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32405r = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.ll_content, 3);
        sparseIntArray.put(R.id.img_ble_state, 4);
        sparseIntArray.put(R.id.point_view1, 5);
        sparseIntArray.put(R.id.point_view2, 6);
        sparseIntArray.put(R.id.tv_skip_wireless, 7);
    }

    public FragmentCameraWiredSetWirelessFailedBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f32404q, f32405r));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32403i;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f32403i = fVar;
        synchronized (this) {
            this.f32408p |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32408p;
            this.f32408p = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f32396a.setOnClickListener(this.f32407o);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32408p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32408p = 2L;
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

    private FragmentCameraWiredSetWirelessFailedBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[1], (ImageView) objArr[4], (LinearLayout) objArr[3], (PointTextView) objArr[5], (PointTextView) objArr[6], (Toolbar) objArr[2], (TextView) objArr[7]);
        this.f32408p = -1L;
        this.f32396a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32406k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f32407o = new a(this, 1);
        invalidateAll();
    }
}
