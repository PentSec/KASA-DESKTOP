package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubCameraWpsQuickPairGuideBindingImpl extends FragmentSubCameraWpsQuickPairGuideBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35138r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35139s;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35140k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35141o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35142p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f35143q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35139s = sparseIntArray;
        sparseIntArray.put(R.id.tv_tip1, 3);
        sparseIntArray.put(R.id.iv_picture, 4);
        sparseIntArray.put(R.id.tv_tip2, 5);
        sparseIntArray.put(R.id.ll_bottom, 6);
    }

    public FragmentSubCameraWpsQuickPairGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f35138r, f35139s));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35137i;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f35137i;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35137i = fVar;
        synchronized (this) {
            this.f35143q |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35136g = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35143q;
            this.f35143q = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35130a.setOnClickListener(this.f35141o);
            this.f35131b.setOnClickListener(this.f35142p);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35143q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35143q = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (198 == i11) {
            e((SubGViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            d((f) obj);
        }
        return true;
    }

    private FragmentSubCameraWpsQuickPairGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (ImageView) objArr[4], (FrameLayout) objArr[6], (PointTextView) objArr[3], (PointTextView) objArr[5]);
        this.f35143q = -1L;
        this.f35130a.setTag(null);
        this.f35131b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35140k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35141o = new a(this, 2);
        this.f35142p = new a(this, 1);
        invalidateAll();
    }
}
