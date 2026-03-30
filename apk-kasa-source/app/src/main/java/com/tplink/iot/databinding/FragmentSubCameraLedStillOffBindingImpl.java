package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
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
public class FragmentSubCameraLedStillOffBindingImpl extends FragmentSubCameraLedStillOffBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35079i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35080k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f35083g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35080k = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 2);
        sparseIntArray.put(R.id.tv_contact_us, 3);
    }

    public FragmentSubCameraLedStillOffBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f35079i, f35080k));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f35078d;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35078d = fVar;
        synchronized (this) {
            this.f35083g |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35083g;
            this.f35083g = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f35075a.setOnClickListener(this.f35082f);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35083g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35083g = 2L;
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

    private FragmentSubCameraLedStillOffBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[2]);
        this.f35083g = -1L;
        this.f35075a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35081e = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35082f = new a(this, 1);
        invalidateAll();
    }
}
