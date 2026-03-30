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
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubCameraInstallPlaceGuideBindingImpl extends FragmentSubCameraInstallPlaceGuideBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35001y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35002z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35003r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35004s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35005v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35006w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f35007x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35002z = sparseIntArray;
        sparseIntArray.put(R.id.tv_hint, 4);
        sparseIntArray.put(R.id.iv_image1, 5);
        sparseIntArray.put(R.id.tv_tip1, 6);
        sparseIntArray.put(R.id.tv_tip2, 7);
        sparseIntArray.put(R.id.tv_tip3, 8);
        sparseIntArray.put(R.id.tv_tip4, 9);
        sparseIntArray.put(R.id.tv_tip5, 10);
        sparseIntArray.put(R.id.ll_bottom, 11);
    }

    public FragmentSubCameraInstallPlaceGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f35001y, f35002z));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35000q;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f35000q;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        f fVar3 = this.f35000q;
        if (fVar3 != null) {
            fVar3.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35000q = fVar;
        synchronized (this) {
            this.f35007x |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35007x;
            this.f35007x = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f34989a.setOnClickListener(this.f35005v);
            this.f34990b.setOnClickListener(this.f35006w);
            this.f34991c.setOnClickListener(this.f35004s);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35007x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35007x = 2L;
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

    private FragmentSubCameraInstallPlaceGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (ImageView) objArr[1], (ImageView) objArr[2], (ImageView) objArr[5], (LinearLayout) objArr[11], (TextView) objArr[4], (PointTextView) objArr[6], (PointTextView) objArr[7], (PointTextView) objArr[8], (PointTextView) objArr[9], (PointTextView) objArr[10]);
        this.f35007x = -1L;
        this.f34989a.setTag(null);
        this.f34990b.setTag(null);
        this.f34991c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35003r = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35004s = new a(this, 2);
        this.f35005v = new a(this, 3);
        this.f35006w = new a(this, 1);
        invalidateAll();
    }
}
