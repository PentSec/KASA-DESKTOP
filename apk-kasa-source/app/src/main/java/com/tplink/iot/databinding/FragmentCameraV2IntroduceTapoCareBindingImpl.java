package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraTapoCareIntroduceViewModel;
import com.tplink.iot.widget.PowerStripBottomDots;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2IntroduceTapoCareBindingImpl extends FragmentCameraV2IntroduceTapoCareBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32074p1 = null;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32075v1;

    @NonNull
    private final LinearLayout W;

    @Nullable
    private final View.OnClickListener X;

    @Nullable
    private final View.OnClickListener Y;

    @Nullable
    private final View.OnClickListener Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32076b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private long f32077i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32078p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32075v1 = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 7);
        sparseIntArray.put(R.id.sv_parent, 8);
        sparseIntArray.put(R.id.ll_content, 9);
        sparseIntArray.put(R.id.tv_title, 10);
        sparseIntArray.put(R.id.tv_tips, 11);
        sparseIntArray.put(R.id.function_view_pager, 12);
        sparseIntArray.put(R.id.position_dots, 13);
        sparseIntArray.put(R.id.tv_tapo_care_question_1, 14);
        sparseIntArray.put(R.id.tv_tapo_care_answer_1, 15);
        sparseIntArray.put(R.id.tv_tapo_care_question_2, 16);
        sparseIntArray.put(R.id.tv_tapo_care_answer_2, 17);
        sparseIntArray.put(R.id.tv_tapo_care_question_3, 18);
        sparseIntArray.put(R.id.tv_tapo_care_answer_3, 19);
        sparseIntArray.put(R.id.tv_tapo_care_question_4, 20);
        sparseIntArray.put(R.id.tv_tapo_care_answer_4, 21);
        sparseIntArray.put(R.id.tv_tapo_care_question_5, 22);
        sparseIntArray.put(R.id.tv_tapo_care_answer_5, 23);
        sparseIntArray.put(R.id.tv_tapo_care_question_6, 24);
        sparseIntArray.put(R.id.tv_tapo_care_answer_6, 25);
    }

    public FragmentCameraV2IntroduceTapoCareBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 26, f32074p1, f32075v1));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32077i1 |= 2;
        }
        return true;
    }

    private boolean e(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32077i1 |= 8;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32077i1 |= 16;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32077i1 |= 32;
        }
        return true;
    }

    private boolean i(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32077i1 |= 4;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32077i1 |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.Q;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.Q;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.Q;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 4) {
            f fVar4 = this.Q;
            if (fVar4 != null) {
                fVar4.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 5) {
            return;
        }
        f fVar5 = this.Q;
        if (fVar5 != null) {
            fVar5.onClick(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c A[PHI: r2
  0x004c: PHI (r2v8 long) = (r2v0 long), (r2v15 long) binds: [B:9:0x0027, B:22:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentCameraV2IntroduceTapoCareBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32077i1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32077i1 = 256L;
        }
        requestRebind();
    }

    public void l(@Nullable f fVar) {
        this.Q = fVar;
        synchronized (this) {
            this.f32077i1 |= 64;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void m(@Nullable CameraTapoCareIntroduceViewModel cameraTapoCareIntroduceViewModel) {
        this.P = cameraTapoCareIntroduceViewModel;
        synchronized (this) {
            this.f32077i1 |= 128;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return d((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return i((ObservableField) obj, i12);
        }
        if (i11 == 3) {
            return e((ObservableField) obj, i12);
        }
        if (i11 == 4) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            l((f) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            m((CameraTapoCareIntroduceViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2IntroduceTapoCareBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (TextView) objArr[1], (Button) objArr[4], (Button) objArr[3], (ViewPager2) objArr[12], (CameraLoadingView) objArr[6], (LinearLayout) objArr[9], (PowerStripBottomDots) objArr[13], (Button) objArr[5], (ScrollView) objArr[8], (Toolbar) objArr[7], (TextView) objArr[2], (TextView) objArr[15], (TextView) objArr[17], (TextView) objArr[19], (TextView) objArr[21], (TextView) objArr[23], (TextView) objArr[25], (TextView) objArr[14], (TextView) objArr[16], (TextView) objArr[18], (TextView) objArr[20], (TextView) objArr[22], (TextView) objArr[24], (TextView) objArr[11], (TextView) objArr[10]);
        this.f32077i1 = -1L;
        this.f32055a.setTag(null);
        this.f32056b.setTag(null);
        this.f32057c.setTag(null);
        this.f32059e.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.W = linearLayout;
        linearLayout.setTag(null);
        this.f32062i.setTag(null);
        this.f32065p.setTag(null);
        setRootTag(view);
        this.X = new a(this, 2);
        this.Y = new a(this, 3);
        this.Z = new a(this, 4);
        this.f32078p0 = new a(this, 1);
        this.f32076b1 = new a(this, 5);
        invalidateAll();
    }
}
