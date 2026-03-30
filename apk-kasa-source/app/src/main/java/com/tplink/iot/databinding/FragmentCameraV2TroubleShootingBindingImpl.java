package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraTroubleShootingViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2TroubleShootingBindingImpl extends FragmentCameraV2TroubleShootingBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32321q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final TextView f32322r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final TextView f32323s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final ImageView f32324v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final TextView f32325w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final TextView f32326x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final ImageView f32327y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32328z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 8);
        sparseIntArray.put(R.id.ll_layout, 9);
        sparseIntArray.put(R.id.title, 10);
        sparseIntArray.put(R.id.tipsTextView, 11);
        sparseIntArray.put(R.id.dividerView1, 12);
        sparseIntArray.put(R.id.step1, 13);
        sparseIntArray.put(R.id.dividerView2, 14);
        sparseIntArray.put(R.id.step2, 15);
    }

    public FragmentCameraV2TroubleShootingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, B, H));
    }

    private boolean d(ObservableField<Drawable> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    private boolean e(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    private boolean h(ObservableField<Drawable> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 32;
        }
        return true;
    }

    private boolean i(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 16;
        }
        return true;
    }

    private boolean j(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32320p;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b3  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentCameraV2TroubleShootingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.A != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A = 256L;
        }
        requestRebind();
    }

    public void l(@Nullable f fVar) {
        this.f32320p = fVar;
        synchronized (this) {
            this.A |= 64;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void m(@Nullable CameraTroubleShootingViewModel cameraTroubleShootingViewModel) {
        this.f32319o = cameraTroubleShootingViewModel;
        synchronized (this) {
            this.A |= 128;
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
        if (i11 == 2) {
            return j((ObservableField) obj, i12);
        }
        if (i11 == 3) {
            return f((ObservableField) obj, i12);
        }
        if (i11 == 4) {
            return i((ObservableField) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return h((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            l((f) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            m((CameraTroubleShootingViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2TroubleShootingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (Button) objArr[7], (FrameLayout) objArr[12], (FrameLayout) objArr[14], (RelativeLayout) objArr[9], (LinearLayout) objArr[13], (LinearLayout) objArr[15], (TextView) objArr[11], (TextView) objArr[10], (Toolbar) objArr[8]);
        this.A = -1L;
        this.f32310a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32321q = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.f32322r = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[2];
        this.f32323s = textView2;
        textView2.setTag(null);
        ImageView imageView = (ImageView) objArr[3];
        this.f32324v = imageView;
        imageView.setTag(null);
        TextView textView3 = (TextView) objArr[4];
        this.f32325w = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[5];
        this.f32326x = textView4;
        textView4.setTag(null);
        ImageView imageView2 = (ImageView) objArr[6];
        this.f32327y = imageView2;
        imageView2.setTag(null);
        setRootTag(view);
        this.f32328z = new a(this, 1);
        invalidateAll();
    }
}
