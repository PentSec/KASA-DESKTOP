package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
public class FragmentDoorbellTalkBindingImpl extends FragmentDoorbellTalkBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts M = null;

    @Nullable
    private static final SparseIntArray P;

    @Nullable
    private final View.OnClickListener A;

    @Nullable
    private final View.OnClickListener B;

    @Nullable
    private final View.OnClickListener H;

    @Nullable
    private final View.OnClickListener I;
    private long L;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f32717x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32718y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32719z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.tv_toast, 14);
    }

    public FragmentDoorbellTalkBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, M, P));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 8;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 2;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 16;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 32;
        }
        return true;
    }

    private boolean m(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 4;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        switch (i11) {
            case 1:
                f fVar = this.f32715v;
                if (fVar != null) {
                    fVar.onClick(view);
                }
                break;
            case 2:
                f fVar2 = this.f32715v;
                if (fVar2 != null) {
                    fVar2.onClick(view);
                }
                break;
            case 3:
                f fVar3 = this.f32715v;
                if (fVar3 != null) {
                    fVar3.onClick(view);
                }
                break;
            case 4:
                f fVar4 = this.f32715v;
                if (fVar4 != null) {
                    fVar4.onClick(view);
                }
                break;
            case 5:
                f fVar5 = this.f32715v;
                if (fVar5 != null) {
                    fVar5.onClick(view);
                }
                break;
            case 6:
                f fVar6 = this.f32715v;
                if (fVar6 != null) {
                    fVar6.onClick(view);
                }
                break;
        }
    }

    @Override // com.tplink.iot.databinding.FragmentDoorbellTalkBinding
    public void d(@Nullable f fVar) {
        this.f32715v = fVar;
        synchronized (this) {
            this.L |= 64;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentDoorbellTalkBinding
    public void e(@Nullable DoorbellViewModel doorbellViewModel) {
        this.f32716w = doorbellViewModel;
        synchronized (this) {
            this.L |= 128;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0111  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 678
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentDoorbellTalkBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.L != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.L = 256L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return m((ObservableField) obj, i12);
        }
        if (i11 == 3) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 4) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return l((ObservableBoolean) obj, i12);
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

    private FragmentDoorbellTalkBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (ImageView) objArr[3], (ImageView) objArr[8], (TextView) objArr[13], (ImageView) objArr[4], (TextView) objArr[11], (ImageView) objArr[10], (TextView) objArr[12], (ImageView) objArr[2], (ImageView) objArr[9], (TextView) objArr[1], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[6], (ToastTipBarView) objArr[14]);
        this.L = -1L;
        this.f32701a.setTag(null);
        this.f32702b.setTag(null);
        this.f32703c.setTag(null);
        this.f32704d.setTag(null);
        this.f32705e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f32717x = constraintLayout;
        constraintLayout.setTag(null);
        this.f32706f.setTag(null);
        this.f32707g.setTag(null);
        this.f32708i.setTag(null);
        this.f32709k.setTag(null);
        this.f32710o.setTag(null);
        this.f32711p.setTag(null);
        this.f32712q.setTag(null);
        this.f32713r.setTag(null);
        setRootTag(view);
        this.f32718y = new a(this, 6);
        this.f32719z = new a(this, 2);
        this.A = new a(this, 3);
        this.B = new a(this, 4);
        this.H = new a(this, 5);
        this.I = new a(this, 1);
        invalidateAll();
    }
}
