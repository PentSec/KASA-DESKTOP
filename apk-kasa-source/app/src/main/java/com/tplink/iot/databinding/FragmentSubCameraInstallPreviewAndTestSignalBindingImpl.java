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
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.widget.BatteryView;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import io.reactivex.subjects.PublishSubject;
import iz.j0;
import org.libpag.PAGView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubCameraInstallPreviewAndTestSignalBindingImpl extends FragmentSubCameraInstallPreviewAndTestSignalBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35039b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35040p0 = null;

    @NonNull
    private final LinearLayout M;

    @NonNull
    private final BatteryView P;

    @Nullable
    private final View.OnClickListener Q;

    @Nullable
    private final View.OnClickListener W;

    @Nullable
    private final View.OnClickListener X;

    @Nullable
    private final View.OnClickListener Y;
    private long Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35039b1 = sparseIntArray;
        sparseIntArray.put(R.id.tv_description, 10);
        sparseIntArray.put(R.id.load_cover, 11);
        sparseIntArray.put(R.id.ll_test_signal, 12);
        sparseIntArray.put(R.id.iv_signal_strength, 13);
        sparseIntArray.put(R.id.pag_view, 14);
        sparseIntArray.put(R.id.tv_hint, 15);
        sparseIntArray.put(R.id.ll_bottom, 16);
    }

    public FragmentSubCameraInstallPreviewAndTestSignalBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, f35040p0, f35039b1));
    }

    private boolean o(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Z |= 32;
        }
        return true;
    }

    private boolean p(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Z |= 16;
        }
        return true;
    }

    private boolean q(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Z |= 4;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Z |= 8;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Z |= 1;
        }
        return true;
    }

    private boolean u(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Z |= 2;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35035w;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f35035w;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f35035w;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        f fVar4 = this.f35035w;
        if (fVar4 != null) {
            fVar4.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentSubCameraInstallPreviewAndTestSignalBinding
    public void d(@Nullable ObservableInt observableInt) {
        updateRegistration(5, observableInt);
        this.B = observableInt;
        synchronized (this) {
            this.Z |= 32;
        }
        notifyPropertyChanged(7);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentSubCameraInstallPreviewAndTestSignalBinding
    public void e(@Nullable ObservableInt observableInt) {
        updateRegistration(4, observableInt);
        this.A = observableInt;
        synchronized (this) {
            this.Z |= 16;
        }
        notifyPropertyChanged(9);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        synchronized (this) {
            j11 = this.Z;
            this.Z = 0L;
        }
        ObservableBoolean observableBoolean = this.L;
        ObservableField<String> observableField = this.f35038z;
        ObservableField<String> observableField2 = this.H;
        ObservableBoolean observableBoolean2 = this.I;
        ObservableInt observableInt = this.A;
        PublishSubject<Integer> publishSubject = this.f35036x;
        ObservableInt observableInt2 = this.B;
        String str = this.f35037y;
        long j12 = 513 & j11;
        int i11 = 0;
        if (j12 != 0) {
            z11 = !(observableBoolean != null ? observableBoolean.get() : false);
        } else {
            z11 = false;
        }
        long j13 = 514 & j11;
        String str2 = null;
        String str3 = (j13 == 0 || observableField == null) ? null : observableField.get();
        long j14 = j11 & 516;
        if (j14 != 0 && observableField2 != null) {
            str2 = observableField2.get();
        }
        String str4 = str2;
        long j15 = j11 & 520;
        boolean z12 = (j15 == 0 || observableBoolean2 == null) ? false : observableBoolean2.get();
        long j16 = j11 & 528;
        int i12 = (j16 == 0 || observableInt == null) ? 0 : observableInt.get();
        long j17 = j11 & 640;
        long j18 = j11 & 544;
        if (j18 != 0 && observableInt2 != null) {
            i11 = observableInt2.get();
        }
        long j19 = j11 & 768;
        if (j15 != 0) {
            b.k(this.f35020a, z12);
        }
        if ((j11 & 512) != 0) {
            this.f35021b.setOnClickListener(this.X);
            this.f35022c.setOnClickListener(this.Q);
            this.f35023d.setOnClickListener(this.W);
            this.f35024e.setOnClickListener(this.Y);
        }
        if (j16 != 0) {
            vv.b.u(this.P, i12);
        }
        if (j18 != 0) {
            vv.b.t(this.P, i11);
        }
        if (j14 != 0) {
            vv.b.v(this.P, str4);
        }
        if (j12 != 0) {
            b.k(this.f35030p, z11);
        }
        if (j13 != 0) {
            TextViewBindingAdapter.setText(this.f35033s, str3);
        }
        if (j17 != 0) {
            j0.f(this.f35034v, publishSubject);
        }
        if (j19 != 0) {
            j0.h(this.f35034v, str);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentSubCameraInstallPreviewAndTestSignalBinding
    public void f(@Nullable ObservableField<String> observableField) {
        updateRegistration(2, observableField);
        this.H = observableField;
        synchronized (this) {
            this.Z |= 4;
        }
        notifyPropertyChanged(10);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentSubCameraInstallPreviewAndTestSignalBinding
    public void h(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(3, observableBoolean);
        this.I = observableBoolean;
        synchronized (this) {
            this.Z |= 8;
        }
        notifyPropertyChanged(66);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Z != 0;
        }
    }

    @Override // com.tplink.iot.databinding.FragmentSubCameraInstallPreviewAndTestSignalBinding
    public void i(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.L = observableBoolean;
        synchronized (this) {
            this.Z |= 1;
        }
        notifyPropertyChanged(85);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Z = 512L;
        }
        requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentSubCameraInstallPreviewAndTestSignalBinding
    public void j(@Nullable PublishSubject<Integer> publishSubject) {
        this.f35036x = publishSubject;
        synchronized (this) {
            this.Z |= 128;
        }
        notifyPropertyChanged(BR.relayEventSubject);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentSubCameraInstallPreviewAndTestSignalBinding
    public void l(@Nullable ObservableField<String> observableField) {
        updateRegistration(1, observableField);
        this.f35038z = observableField;
        synchronized (this) {
            this.Z |= 2;
        }
        notifyPropertyChanged(BR.speedTagValue);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentSubCameraInstallPreviewAndTestSignalBinding
    public void m(@Nullable String str) {
        this.f35037y = str;
        synchronized (this) {
            this.Z |= 256;
        }
        notifyPropertyChanged(BR.videoResolution);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return t((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return u((ObservableField) obj, i12);
        }
        if (i11 == 2) {
            return q((ObservableField) obj, i12);
        }
        if (i11 == 3) {
            return s((ObservableBoolean) obj, i12);
        }
        if (i11 == 4) {
            return p((ObservableInt) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return o((ObservableInt) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (85 == i11) {
            i((ObservableBoolean) obj);
        } else if (192 == i11) {
            l((ObservableField) obj);
        } else if (10 == i11) {
            f((ObservableField) obj);
        } else if (163 == i11) {
            v((f) obj);
        } else if (66 == i11) {
            h((ObservableBoolean) obj);
        } else if (9 == i11) {
            e((ObservableInt) obj);
        } else if (171 == i11) {
            j((PublishSubject) obj);
        } else if (7 == i11) {
            d((ObservableInt) obj);
        } else {
            if (217 != i11) {
                return false;
            }
            m((String) obj);
        }
        return true;
    }

    public void v(@Nullable f fVar) {
        this.f35035w = fVar;
        synchronized (this) {
            this.Z |= 64;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    private FragmentSubCameraInstallPreviewAndTestSignalBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (LinearLayout) objArr[6], (Button) objArr[9], (Button) objArr[8], (ImageView) objArr[1], (ImageView) objArr[2], (ImageView) objArr[13], (LinearLayout) objArr[16], (LinearLayout) objArr[12], (ImageView) objArr[11], (PAGView) objArr[14], (LinearLayout) objArr[4], (TextView) objArr[10], (TextView) objArr[15], (TextView) objArr[5], (VideoSurfaceViewLayout) objArr[3]);
        this.Z = -1L;
        this.f35020a.setTag(null);
        this.f35021b.setTag(null);
        this.f35022c.setTag(null);
        this.f35023d.setTag(null);
        this.f35024e.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.M = linearLayout;
        linearLayout.setTag(null);
        BatteryView batteryView = (BatteryView) objArr[7];
        this.P = batteryView;
        batteryView.setTag(null);
        this.f35030p.setTag(null);
        this.f35033s.setTag(null);
        this.f35034v.setTag(null);
        setRootTag(view);
        this.Q = new a(this, 3);
        this.W = new a(this, 1);
        this.X = new a(this, 4);
        this.Y = new a(this, 2);
        invalidateAll();
    }
}
