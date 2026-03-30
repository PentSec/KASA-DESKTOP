package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.OsdViewModel;
import com.tplink.iot.widget.ErrorBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityOsdNewIpcBindingImpl extends ActivityOsdNewIpcBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray I;
    private InverseBindingListener A;
    private long B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f28618r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28619s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28620v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28621w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private InverseBindingListener f28622x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private InverseBindingListener f28623y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private InverseBindingListener f28624z;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String textString = TextViewBindingAdapter.getTextString(ActivityOsdNewIpcBindingImpl.this.f28609d);
            OsdViewModel osdViewModel = ActivityOsdNewIpcBindingImpl.this.f28616p;
            if (osdViewModel != null) {
                ObservableField<String> observableField = osdViewModel.f60244e;
                if (observableField != null) {
                    observableField.set(textString);
                }
            }
        }
    }

    class b implements InverseBindingListener {
        b() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivityOsdNewIpcBindingImpl.this.f28610e.isChecked();
            OsdViewModel osdViewModel = ActivityOsdNewIpcBindingImpl.this.f28616p;
            if (osdViewModel != null) {
                ObservableBoolean observableBoolean = osdViewModel.f60242c;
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
            boolean zIsChecked = ActivityOsdNewIpcBindingImpl.this.f28611f.isChecked();
            OsdViewModel osdViewModel = ActivityOsdNewIpcBindingImpl.this.f28616p;
            if (osdViewModel != null) {
                ObservableBoolean observableBoolean = osdViewModel.f60246g;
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
            boolean zIsChecked = ActivityOsdNewIpcBindingImpl.this.f28612g.isChecked();
            OsdViewModel osdViewModel = ActivityOsdNewIpcBindingImpl.this.f28616p;
            if (osdViewModel != null) {
                ObservableBoolean observableBoolean = osdViewModel.f60243d;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 10);
        sparseIntArray.put(R.id.title, 11);
        sparseIntArray.put(R.id.tv_text, 12);
        sparseIntArray.put(R.id.login_error_bar, 13);
    }

    public ActivityOsdNewIpcBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, H, I));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 32;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 4;
        }
        return true;
    }

    private boolean i(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 8;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 16;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityOsdNewIpcBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28617q = onClickListener;
        synchronized (this) {
            this.B |= 64;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityOsdNewIpcBinding
    public void e(@Nullable OsdViewModel osdViewModel) {
        this.f28616p = osdViewModel;
        synchronized (this) {
            this.B |= 128;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityOsdNewIpcBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.B != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.B = 256L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableField) obj, i12);
        }
        if (i11 == 1) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 3) {
            return l((ObservableBoolean) obj, i12);
        }
        if (i11 == 4) {
            return m((ObservableBoolean) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((OsdViewModel) obj);
        }
        return true;
    }

    private ActivityOsdNewIpcBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (ConstraintLayout) objArr[5], (CameraLoadingView) objArr[9], (ErrorBar) objArr[13], (TextView) objArr[6], (CheckBox) objArr[1], (CheckBox) objArr[8], (CheckBox) objArr[4], (TextView) objArr[11], (Toolbar) objArr[10], (TextView) objArr[12]);
        this.f28622x = new a();
        this.f28623y = new b();
        this.f28624z = new c();
        this.A = new d();
        this.B = -1L;
        this.f28606a.setTag(null);
        this.f28607b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f28618r = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[2];
        this.f28619s = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[3];
        this.f28620v = linearLayout2;
        linearLayout2.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArr[7];
        this.f28621w = linearLayout3;
        linearLayout3.setTag(null);
        this.f28609d.setTag(null);
        this.f28610e.setTag(null);
        this.f28611f.setTag(null);
        this.f28612g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
