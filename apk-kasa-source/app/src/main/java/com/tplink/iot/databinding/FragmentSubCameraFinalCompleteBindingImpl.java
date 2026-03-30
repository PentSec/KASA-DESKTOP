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
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubCameraFinalCompleteBindingImpl extends FragmentSubCameraFinalCompleteBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34933s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34934v;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34935k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34936o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34937p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34938q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f34939r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34934v = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_hint, 6);
        sparseIntArray.put(R.id.image_device, 7);
    }

    public FragmentSubCameraFinalCompleteBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f34933s, f34934v));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f34932i;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f34932i;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        f fVar3 = this.f34932i;
        if (fVar3 != null) {
            fVar3.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f34932i = fVar;
        synchronized (this) {
            this.f34939r |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34939r;
            this.f34939r = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f34925a.setOnClickListener(this.f34937p);
            this.f34927c.setOnClickListener(this.f34938q);
            this.f34928d.setOnClickListener(this.f34936o);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34939r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34939r = 2L;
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

    private FragmentSubCameraFinalCompleteBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (ImageView) objArr[7], (ImageView) objArr[1], (ImageView) objArr[2], (LinearLayout) objArr[4], (TextView) objArr[6], (TextView) objArr[5]);
        this.f34939r = -1L;
        this.f34925a.setTag(null);
        this.f34927c.setTag(null);
        this.f34928d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34935k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f34936o = new a(this, 2);
        this.f34937p = new a(this, 3);
        this.f34938q = new a(this, 1);
        invalidateAll();
    }
}
