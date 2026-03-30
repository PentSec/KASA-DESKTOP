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
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubCameraCheckLedStatusBindingImpl extends FragmentSubCameraCheckLedStatusBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34885v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34886w;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34887k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34888o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34889p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34890q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34891r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f34892s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34886w = sparseIntArray;
        sparseIntArray.put(R.id.iv_check_led, 5);
        sparseIntArray.put(R.id.ll_bottom, 6);
    }

    public FragmentSubCameraCheckLedStatusBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f34885v, f34886w));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f34884i;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f34884i;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f34884i;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        f fVar4 = this.f34884i;
        if (fVar4 != null) {
            fVar4.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f34884i = fVar;
        synchronized (this) {
            this.f34892s |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f34883g = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34892s;
            this.f34892s = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f34877a.setOnClickListener(this.f34891r);
            this.f34878b.setOnClickListener(this.f34890q);
            this.f34881e.setOnClickListener(this.f34888o);
            this.f34882f.setOnClickListener(this.f34889p);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34892s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34892s = 4L;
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

    private FragmentSubCameraCheckLedStatusBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (VariousImageViewLayout) objArr[5], (LinearLayout) objArr[6], (TextView) objArr[3], (TextView) objArr[4]);
        this.f34892s = -1L;
        this.f34877a.setTag(null);
        this.f34878b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34887k = linearLayout;
        linearLayout.setTag(null);
        this.f34881e.setTag(null);
        this.f34882f.setTag(null);
        setRootTag(view);
        this.f34888o = new a(this, 3);
        this.f34889p = new a(this, 4);
        this.f34890q = new a(this, 1);
        this.f34891r = new a(this, 2);
        invalidateAll();
    }
}
