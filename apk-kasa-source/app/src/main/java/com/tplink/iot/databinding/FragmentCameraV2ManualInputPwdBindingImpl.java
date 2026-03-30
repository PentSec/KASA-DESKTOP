package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraManualInputPwdViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2ManualInputPwdBindingImpl extends FragmentCameraV2ManualInputPwdBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32125y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32126z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32127r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32128s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private InverseBindingListener f32129v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private InverseBindingListener f32130w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f32131x;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String strE = vv.b.e(FragmentCameraV2ManualInputPwdBindingImpl.this.f32114b);
            CameraOnBoardingViewModel cameraOnBoardingViewModel = FragmentCameraV2ManualInputPwdBindingImpl.this.f32123p;
            if (cameraOnBoardingViewModel != null) {
                ObservableField<String> observableField = cameraOnBoardingViewModel.f58954a;
                if (observableField != null) {
                    observableField.set(strE);
                }
            }
        }
    }

    class b implements InverseBindingListener {
        b() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String strE = vv.b.e(FragmentCameraV2ManualInputPwdBindingImpl.this.f32115c);
            CameraOnBoardingViewModel cameraOnBoardingViewModel = FragmentCameraV2ManualInputPwdBindingImpl.this.f32123p;
            if (cameraOnBoardingViewModel != null) {
                ObservableField<String> observableField = cameraOnBoardingViewModel.f58955b;
                if (observableField != null) {
                    observableField.set(strE);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32126z = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.rl_content, 5);
        sparseIntArray.put(R.id.tv_title, 6);
        sparseIntArray.put(R.id.tv_tip_name, 7);
        sparseIntArray.put(R.id.tv_tip_password, 8);
        sparseIntArray.put(R.id.tv_password_tip, 9);
    }

    public FragmentCameraV2ManualInputPwdBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f32125y, f32126z));
    }

    private boolean d(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32131x |= 2;
        }
        return true;
    }

    private boolean e(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32131x |= 1;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32131x |= 4;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32124q;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentCameraV2ManualInputPwdBindingImpl.executeBindings():void");
    }

    public void h(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32123p = cameraOnBoardingViewModel;
        synchronized (this) {
            this.f32131x |= 16;
        }
        notifyPropertyChanged(BR.onBoardingViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32131x != 0;
        }
    }

    public void i(@Nullable f fVar) {
        this.f32124q = fVar;
        synchronized (this) {
            this.f32131x |= 8;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32131x = 64L;
        }
        requestRebind();
    }

    public void j(@Nullable CameraManualInputPwdViewModel cameraManualInputPwdViewModel) {
        this.f32122o = cameraManualInputPwdViewModel;
        synchronized (this) {
            this.f32131x |= 32;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((ObservableField) obj, i12);
        }
        if (i11 == 1) {
            return d((ObservableField) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            i((f) obj);
        } else if (150 == i11) {
            h((CameraOnBoardingViewModel) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            j((CameraManualInputPwdViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2ManualInputPwdBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (Button) objArr[3], (DrawableEditText) objArr[1], (DrawableEditText) objArr[2], (RelativeLayout) objArr[5], (Toolbar) objArr[4], (TextView) objArr[9], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[6]);
        this.f32129v = new a();
        this.f32130w = new b();
        this.f32131x = -1L;
        this.f32113a.setTag(null);
        this.f32114b.setTag(null);
        this.f32115c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32127r = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f32128s = new wr.a(this, 1);
        invalidateAll();
    }
}
