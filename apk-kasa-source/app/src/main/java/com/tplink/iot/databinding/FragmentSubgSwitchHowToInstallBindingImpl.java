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
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubgSwitchHowToInstallBindingImpl extends FragmentSubgSwitchHowToInstallBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35557v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35558w;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35559i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35560k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35561o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35562p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35563q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35564r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f35565s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35558w = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 6);
    }

    public FragmentSubgSwitchHowToInstallBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f35557v, f35558w));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35556g;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f35556g;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f35556g;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 4) {
            f fVar4 = this.f35556g;
            if (fVar4 != null) {
                fVar4.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 5) {
            return;
        }
        f fVar5 = this.f35556g;
        if (fVar5 != null) {
            fVar5.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35556g = fVar;
        synchronized (this) {
            this.f35565s |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35565s;
            this.f35565s = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f35550a.setOnClickListener(this.f35561o);
            this.f35551b.setOnClickListener(this.f35563q);
            this.f35552c.setOnClickListener(this.f35560k);
            this.f35554e.setOnClickListener(this.f35564r);
            this.f35555f.setOnClickListener(this.f35562p);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35565s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35565s = 2L;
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

    private FragmentSubgSwitchHowToInstallBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[5], (Button) objArr[3], (Button) objArr[4], (FrameLayout) objArr[6], (ImageView) objArr[1], (ImageView) objArr[2]);
        this.f35565s = -1L;
        this.f35550a.setTag(null);
        this.f35551b.setTag(null);
        this.f35552c.setTag(null);
        this.f35554e.setTag(null);
        this.f35555f.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35559i = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35560k = new a(this, 4);
        this.f35561o = new a(this, 5);
        this.f35562p = new a(this, 2);
        this.f35563q = new a(this, 3);
        this.f35564r = new a(this, 1);
        invalidateAll();
    }
}
