package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.PlayBackControlViewModel;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class PlayBackTopBarBindingImpl extends PlayBackTopBarBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38612v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38613w = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f38614i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f38615k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f38616o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f38617p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f38618q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f38619r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f38620s;

    public PlayBackTopBarBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f38612v, f38613w));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38620s |= 8;
        }
        return true;
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38620s |= 2;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38620s |= 4;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38620s |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f38610f;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f38610f;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f38610f;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 4) {
            f fVar4 = this.f38610f;
            if (fVar4 != null) {
                fVar4.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 5) {
            return;
        }
        f fVar5 = this.f38610f;
        if (fVar5 != null) {
            fVar5.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.PlayBackTopBarBinding
    public void d(@Nullable f fVar) {
        this.f38610f = fVar;
        synchronized (this) {
            this.f38620s |= 16;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.PlayBackTopBarBinding
    public void e(@Nullable PlayBackControlViewModel playBackControlViewModel) {
        this.f38611g = playBackControlViewModel;
        synchronized (this) {
            this.f38620s |= 32;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e A[PHI: r2
  0x009e: PHI (r2v4 long) = (r2v3 long), (r2v8 long) binds: [B:38:0x007a, B:51:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d9  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.PlayBackTopBarBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38620s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38620s = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return h((ObservableField) obj, i12);
        }
        if (i11 == 2) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            d((f) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((PlayBackControlViewModel) obj);
        }
        return true;
    }

    private PlayBackTopBarBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (TextView) objArr[2], (ImageView) objArr[1], (ImageView) objArr[3], (ImageView) objArr[4], (TextView) objArr[5]);
        this.f38620s = -1L;
        this.f38605a.setTag(null);
        this.f38606b.setTag(null);
        this.f38607c.setTag(null);
        this.f38608d.setTag(null);
        this.f38609e.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f38614i = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        this.f38615k = new a(this, 5);
        this.f38616o = new a(this, 3);
        this.f38617p = new a(this, 2);
        this.f38618q = new a(this, 4);
        this.f38619r = new a(this, 1);
        invalidateAll();
    }
}
