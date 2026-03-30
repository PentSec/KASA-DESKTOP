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
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import io.reactivex.subjects.PublishSubject;
import iz.j0;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubCameraInstallPreviewBindingImpl extends FragmentSubCameraInstallPreviewBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35050w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35051x;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35052o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35053p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35054q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35055r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35056s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f35057v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35051x = sparseIntArray;
        sparseIntArray.put(R.id.load_cover, 6);
    }

    public FragmentSubCameraInstallPreviewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f35050w, f35051x));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35047g;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f35047g;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f35047g;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        f fVar4 = this.f35047g;
        if (fVar4 != null) {
            fVar4.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentSubCameraInstallPreviewBinding
    public void d(@Nullable PublishSubject<Integer> publishSubject) {
        this.f35048i = publishSubject;
        synchronized (this) {
            this.f35057v |= 1;
        }
        notifyPropertyChanged(BR.relayEventSubject);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentSubCameraInstallPreviewBinding
    public void e(@Nullable String str) {
        this.f35049k = str;
        synchronized (this) {
            this.f35057v |= 4;
        }
        notifyPropertyChanged(BR.videoResolution);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35057v;
            this.f35057v = 0L;
        }
        PublishSubject<Integer> publishSubject = this.f35048i;
        String str = this.f35049k;
        long j12 = 9 & j11;
        long j13 = 12 & j11;
        if ((j11 & 8) != 0) {
            this.f35041a.setOnClickListener(this.f35056s);
            this.f35042b.setOnClickListener(this.f35053p);
            this.f35043c.setOnClickListener(this.f35054q);
            this.f35044d.setOnClickListener(this.f35055r);
        }
        if (j12 != 0) {
            j0.f(this.f35046f, publishSubject);
        }
        if (j13 != 0) {
            j0.h(this.f35046f, str);
        }
    }

    public void f(@Nullable f fVar) {
        this.f35047g = fVar;
        synchronized (this) {
            this.f35057v |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35057v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35057v = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (171 == i11) {
            d((PublishSubject) obj);
        } else if (163 == i11) {
            f((f) obj);
        } else {
            if (217 != i11) {
                return false;
            }
            e((String) obj);
        }
        return true;
    }

    private FragmentSubCameraInstallPreviewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[5], (ImageView) objArr[1], (ImageView) objArr[2], (TextView) objArr[4], (ImageView) objArr[6], (VideoSurfaceViewLayout) objArr[3]);
        this.f35057v = -1L;
        this.f35041a.setTag(null);
        this.f35042b.setTag(null);
        this.f35043c.setTag(null);
        this.f35044d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35052o = linearLayout;
        linearLayout.setTag(null);
        this.f35046f.setTag(null);
        setRootTag(view);
        this.f35053p = new a(this, 1);
        this.f35054q = new a(this, 2);
        this.f35055r = new a(this, 3);
        this.f35056s = new a(this, 4);
        invalidateAll();
    }
}
