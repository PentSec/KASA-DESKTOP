package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesFilterViewModel;
import com.tplink.kasa_android.R;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityMemoriesFilterBindingImpl extends ActivityMemoriesFilterBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28241b2 = null;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28242i2;

    @NonNull
    private final RelativeLayout M;
    private InverseBindingListener M1;

    @NonNull
    private final LinearLayout P;

    @Nullable
    private final View.OnClickListener Q;
    private long V1;

    @Nullable
    private final View.OnClickListener W;

    @Nullable
    private final View.OnClickListener X;

    @Nullable
    private final View.OnClickListener Y;

    @Nullable
    private final View.OnClickListener Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f28243b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private InverseBindingListener f28244i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f28245p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private InverseBindingListener f28246p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private InverseBindingListener f28247v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private InverseBindingListener f28248x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private InverseBindingListener f28249y1;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivityMemoriesFilterBindingImpl.this.f28223b.isChecked();
            MemoriesFilterViewModel memoriesFilterViewModel = ActivityMemoriesFilterBindingImpl.this.L;
            if (memoriesFilterViewModel != null) {
                ObservableBoolean observableBoolean = memoriesFilterViewModel.f58911e;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    class b implements InverseBindingListener {
        b() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivityMemoriesFilterBindingImpl.this.f28224c.isChecked();
            MemoriesFilterViewModel memoriesFilterViewModel = ActivityMemoriesFilterBindingImpl.this.L;
            if (memoriesFilterViewModel != null) {
                ObservableBoolean observableBoolean = memoriesFilterViewModel.f58912f;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    class c implements InverseBindingListener {
        c() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivityMemoriesFilterBindingImpl.this.f28227f.isChecked();
            MemoriesFilterViewModel memoriesFilterViewModel = ActivityMemoriesFilterBindingImpl.this.L;
            if (memoriesFilterViewModel != null) {
                ObservableBoolean observableBoolean = memoriesFilterViewModel.f58913g;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    class d implements InverseBindingListener {
        d() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivityMemoriesFilterBindingImpl.this.f28232p.isChecked();
            MemoriesFilterViewModel memoriesFilterViewModel = ActivityMemoriesFilterBindingImpl.this.L;
            if (memoriesFilterViewModel != null) {
                ObservableBoolean observableBoolean = memoriesFilterViewModel.f58909c;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    class e implements InverseBindingListener {
        e() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivityMemoriesFilterBindingImpl.this.f28239y.isChecked();
            MemoriesFilterViewModel memoriesFilterViewModel = ActivityMemoriesFilterBindingImpl.this.L;
            if (memoriesFilterViewModel != null) {
                ObservableBoolean observableBoolean = memoriesFilterViewModel.f58914i;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    class f implements InverseBindingListener {
        f() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivityMemoriesFilterBindingImpl.this.B.isChecked();
            MemoriesFilterViewModel memoriesFilterViewModel = ActivityMemoriesFilterBindingImpl.this.L;
            if (memoriesFilterViewModel != null) {
                ObservableBoolean observableBoolean = memoriesFilterViewModel.f58910d;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28242i2 = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 15);
        sparseIntArray.put(R.id.filter_recycle_title, 16);
        sparseIntArray.put(R.id.filter_recycle_view, 17);
        sparseIntArray.put(R.id.image, 18);
        sparseIntArray.put(R.id.video, 19);
        sparseIntArray.put(R.id.tv_cloud_video, 20);
        sparseIntArray.put(R.id.tv_summary_video, 21);
        sparseIntArray.put(R.id.favorite, 22);
        sparseIntArray.put(R.id.unfavorite, 23);
    }

    public ActivityMemoriesFilterBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 24, f28241b2, f28242i2));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V1 |= 4;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V1 |= 8;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V1 |= 2;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V1 |= 1;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V1 |= 64;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V1 |= 16;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V1 |= 32;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        switch (i11) {
            case 1:
                vv.f fVar = this.I;
                if (fVar != null) {
                    fVar.onClick(view);
                }
                break;
            case 2:
                vv.f fVar2 = this.I;
                if (fVar2 != null) {
                    fVar2.onClick(view);
                }
                break;
            case 3:
                vv.f fVar3 = this.I;
                if (fVar3 != null) {
                    fVar3.onClick(view);
                }
                break;
            case 4:
                vv.f fVar4 = this.I;
                if (fVar4 != null) {
                    fVar4.onClick(view);
                }
                break;
            case 5:
                vv.f fVar5 = this.I;
                if (fVar5 != null) {
                    fVar5.onClick(view);
                }
                break;
            case 6:
                vv.f fVar6 = this.I;
                if (fVar6 != null) {
                    fVar6.onClick(view);
                }
                break;
            case 7:
                vv.f fVar7 = this.I;
                if (fVar7 != null) {
                    fVar7.onClick(view);
                }
                break;
        }
    }

    @Override // com.tplink.iot.databinding.ActivityMemoriesFilterBinding
    public void d(@Nullable MemoriesFilterViewModel memoriesFilterViewModel) {
        this.L = memoriesFilterViewModel;
        synchronized (this) {
            this.V1 |= 256;
        }
        notifyPropertyChanged(BR.memoriesFilterViewModel);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityMemoriesFilterBinding
    public void e(@Nullable vv.f fVar) {
        this.I = fVar;
        synchronized (this) {
            this.V1 |= 128;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f A[PHI: r2
  0x005f: PHI (r2v3 long) = (r2v0 long), (r2v5 long) binds: [B:18:0x003b, B:31:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityMemoriesFilterBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.V1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.V1 = 512L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return j((ObservableBoolean) obj, i12);
            case 1:
                return i((ObservableBoolean) obj, i12);
            case 2:
                return f((ObservableBoolean) obj, i12);
            case 3:
                return h((ObservableBoolean) obj, i12);
            case 4:
                return m((ObservableBoolean) obj, i12);
            case 5:
                return o((ObservableBoolean) obj, i12);
            case 6:
                return l((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            e((vv.f) obj);
        } else {
            if (141 != i11) {
                return false;
            }
            d((MemoriesFilterViewModel) obj);
        }
        return true;
    }

    private ActivityMemoriesFilterBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 7, (Button) objArr[14], (CheckBox) objArr[7], (CheckBox) objArr[9], (RelativeLayout) objArr[6], (TextView) objArr[22], (RadioButton) objArr[11], (RelativeLayout) objArr[10], (TextView) objArr[16], (RecyclerView) objArr[17], (TextView) objArr[18], (CheckBox) objArr[3], (RelativeLayout) objArr[2], (RelativeLayout) objArr[8], (View) objArr[15], (TextView) objArr[20], (TextView) objArr[21], (TextView) objArr[23], (RadioButton) objArr[13], (RelativeLayout) objArr[12], (TextView) objArr[19], (CheckBox) objArr[5], (RelativeLayout) objArr[4]);
        this.f28244i1 = new a();
        this.f28246p1 = new b();
        this.f28247v1 = new c();
        this.f28248x1 = new d();
        this.f28249y1 = new e();
        this.M1 = new f();
        this.V1 = -1L;
        this.f28222a.setTag(null);
        this.f28223b.setTag(null);
        this.f28224c.setTag(null);
        this.f28225d.setTag(null);
        this.f28227f.setTag(null);
        this.f28228g.setTag(null);
        this.f28232p.setTag(null);
        this.f28233q.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.M = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.P = linearLayout;
        linearLayout.setTag(null);
        this.f28234r.setTag(null);
        this.f28239y.setTag(null);
        this.f28240z.setTag(null);
        this.B.setTag(null);
        this.H.setTag(null);
        setRootTag(view);
        this.Q = new wr.a(this, 4);
        this.W = new wr.a(this, 3);
        this.X = new wr.a(this, 7);
        this.Y = new wr.a(this, 5);
        this.Z = new wr.a(this, 6);
        this.f28245p0 = new wr.a(this, 1);
        this.f28243b1 = new wr.a(this, 2);
        invalidateAll();
    }
}
