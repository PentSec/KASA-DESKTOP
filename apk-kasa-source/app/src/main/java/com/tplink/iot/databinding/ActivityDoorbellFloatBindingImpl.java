package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.DoorbellViewModel;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDoorbellFloatBindingImpl extends ActivityDoorbellFloatBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26585x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26586y;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f26587q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final TextView f26588r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f26589s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f26590v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f26591w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26586y = sparseIntArray;
        sparseIntArray.put(R.id.toast_container, 8);
        sparseIntArray.put(R.id.toast_stop_voice_call, 9);
        sparseIntArray.put(R.id.video_fragment, 10);
    }

    public ActivityDoorbellFloatBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f26585x, f26586y));
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26591w |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26591w |= 8;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26591w |= 1;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26591w |= 4;
        }
        return true;
    }

    private boolean l(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26591w |= 16;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f26583o;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f26583o;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.ActivityDoorbellFloatBinding
    public void d(@Nullable f fVar) {
        this.f26583o = fVar;
        synchronized (this) {
            this.f26591w |= 32;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityDoorbellFloatBinding
    public void e(@Nullable DoorbellViewModel doorbellViewModel) {
        this.f26584p = doorbellViewModel;
        synchronized (this) {
            this.f26591w |= 64;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityDoorbellFloatBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26591w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26591w = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return f((ObservableField) obj, i12);
        }
        if (i11 == 2) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 == 3) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 4) {
            return false;
        }
        return l((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            d((f) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((DoorbellViewModel) obj);
        }
        return true;
    }

    private ActivityDoorbellFloatBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (TextView) objArr[7], (TextView) objArr[2], (ImageView) objArr[3], (FrameLayout) objArr[6], (TextView) objArr[4], (CardView) objArr[8], (ToastTipBarView) objArr[9], (ConstraintLayout) objArr[1], (FrameLayout) objArr[10]);
        this.f26591w = -1L;
        this.f26574a.setTag(null);
        this.f26575b.setTag(null);
        this.f26576c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f26587q = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.f26588r = textView;
        textView.setTag(null);
        this.f26577d.setTag(null);
        this.f26578e.setTag(null);
        this.f26581i.setTag(null);
        setRootTag(view);
        this.f26589s = new a(this, 2);
        this.f26590v = new a(this, 1);
        invalidateAll();
    }
}
