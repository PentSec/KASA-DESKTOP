package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.PanoramaViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class DialogFragmentPanoramaBindingImpl extends DialogFragmentPanoramaBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts L = null;

    @Nullable
    private static final SparseIntArray M;

    @Nullable
    private final View.OnClickListener A;

    @Nullable
    private final View.OnClickListener B;

    @Nullable
    private final View.OnClickListener H;
    private long I;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final ScrollView f30822r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final TextView f30823s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final TextView f30824v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final TextView f30825w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30826x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30827y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f30828z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.panorama_pad_layout, 12);
    }

    public DialogFragmentPanoramaBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, L, M));
    }

    private boolean h(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 2;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        switch (i11) {
            case 1:
                f fVar = this.f30819o;
                if (fVar != null) {
                    fVar.onClick(view);
                }
                break;
            case 2:
                f fVar2 = this.f30819o;
                if (fVar2 != null) {
                    fVar2.onClick(view);
                }
                break;
            case 3:
                f fVar3 = this.f30819o;
                if (fVar3 != null) {
                    fVar3.onClick(view);
                }
                break;
            case 4:
                f fVar4 = this.f30819o;
                if (fVar4 != null) {
                    fVar4.onClick(view);
                }
                break;
            case 5:
                f fVar5 = this.f30819o;
                if (fVar5 != null) {
                    fVar5.onClick(view);
                }
                break;
            case 6:
                f fVar6 = this.f30819o;
                if (fVar6 != null) {
                    fVar6.onClick(view);
                }
                break;
        }
    }

    @Override // com.tplink.iot.databinding.DialogFragmentPanoramaBinding
    public void d(@Nullable VideoPlayViewModel videoPlayViewModel) {
        this.f30821q = videoPlayViewModel;
    }

    @Override // com.tplink.iot.databinding.DialogFragmentPanoramaBinding
    public void e(@Nullable f fVar) {
        this.f30819o = fVar;
        synchronized (this) {
            this.I |= 8;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.DialogFragmentPanoramaBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.DialogFragmentPanoramaBinding
    public void f(@Nullable PanoramaViewModel panoramaViewModel) {
        this.f30820p = panoramaViewModel;
        synchronized (this) {
            this.I |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.I != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.I = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((ObservableInt) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (159 == i11) {
            d((VideoPlayViewModel) obj);
        } else if (163 == i11) {
            e((f) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((PanoramaViewModel) obj);
        }
        return true;
    }

    private DialogFragmentPanoramaBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TextView) objArr[11], (TextView) objArr[2], (ImageView) objArr[3], (CardView) objArr[8], (CardView) objArr[6], (CardView) objArr[4], (ConstraintLayout) objArr[12], (Button) objArr[10], (TextView) objArr[1]);
        this.I = -1L;
        this.f30810a.setTag(null);
        this.f30811b.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f30822r = scrollView;
        scrollView.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.f30823s = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[7];
        this.f30824v = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[9];
        this.f30825w = textView3;
        textView3.setTag(null);
        this.f30812c.setTag(null);
        this.f30813d.setTag(null);
        this.f30814e.setTag(null);
        this.f30815f.setTag(null);
        this.f30817i.setTag(null);
        this.f30818k.setTag(null);
        setRootTag(view);
        this.f30826x = new a(this, 4);
        this.f30827y = new a(this, 1);
        this.f30828z = new a(this, 5);
        this.A = new a(this, 2);
        this.B = new a(this, 6);
        this.H = new a(this, 3);
        invalidateAll();
    }
}
