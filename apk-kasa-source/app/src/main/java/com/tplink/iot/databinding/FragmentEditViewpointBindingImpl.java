package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.setting.WheelPicker;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.ViewPointSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentEditViewpointBindingImpl extends FragmentEditViewpointBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray I;

    @NonNull
    private final TextView A;
    private long B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final FrameLayout f32749z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 7);
        sparseIntArray.put(R.id.mtb_title, 8);
        sparseIntArray.put(R.id.patrol_area_layout, 9);
        sparseIntArray.put(R.id.patrol_viewpoint_image, 10);
        sparseIntArray.put(R.id.patrol_viewpoint_no_image, 11);
        sparseIntArray.put(R.id.viewpoint_set_name, 12);
        sparseIntArray.put(R.id.viewpoint_name_editor, 13);
        sparseIntArray.put(R.id.divider, 14);
        sparseIntArray.put(R.id.divider1, 15);
        sparseIntArray.put(R.id.viewpoint_setting_description, 16);
        sparseIntArray.put(R.id.loading_view, 17);
    }

    public FragmentEditViewpointBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 18, H, I));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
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
            this.B |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentEditViewpointBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32747x = onClickListener;
        synchronized (this) {
            this.B |= 8;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentEditViewpointBinding
    public void e(@Nullable ViewPointSettingViewModel viewPointSettingViewModel) {
        this.f32748y = viewPointSettingViewModel;
        synchronized (this) {
            this.B |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r21 = this;
            r1 = r21
            monitor-enter(r21)
            long r2 = r1.B     // Catch: java.lang.Throwable -> Lad
            r4 = 0
            r1.B = r4     // Catch: java.lang.Throwable -> Lad
            monitor-exit(r21)     // Catch: java.lang.Throwable -> Lad
            android.view.View$OnClickListener r0 = r1.f32747x
            com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.ViewPointSettingViewModel r6 = r1.f32748y
            r7 = 40
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 55
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 50
            r11 = 49
            r13 = 52
            r15 = 0
            r16 = 0
            if (r8 == 0) goto L72
            long r17 = r2 & r11
            int r8 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r11 = 1
            if (r8 == 0) goto L3e
            if (r6 == 0) goto L2f
            androidx.databinding.ObservableBoolean r8 = r6.f61362i
            goto L31
        L2f:
            r8 = r16
        L31:
            r1.updateRegistration(r15, r8)
            if (r8 == 0) goto L3b
            boolean r8 = r8.get()
            goto L3c
        L3b:
            r8 = r15
        L3c:
            r8 = r8 ^ r11
            goto L3f
        L3e:
            r8 = r15
        L3f:
            long r19 = r2 & r9
            int r12 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r12 == 0) goto L58
            if (r6 == 0) goto L4a
            androidx.databinding.ObservableField<java.lang.String> r12 = r6.f61361g
            goto L4c
        L4a:
            r12 = r16
        L4c:
            r1.updateRegistration(r11, r12)
            if (r12 == 0) goto L58
            java.lang.Object r11 = r12.get()
            java.lang.String r11 = (java.lang.String) r11
            goto L5a
        L58:
            r11 = r16
        L5a:
            long r19 = r2 & r13
            int r12 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r12 == 0) goto L75
            if (r6 == 0) goto L65
            androidx.databinding.ObservableBoolean r6 = r6.f61363k
            goto L67
        L65:
            r6 = r16
        L67:
            r12 = 2
            r1.updateRegistration(r12, r6)
            if (r6 == 0) goto L75
            boolean r15 = r6.get()
            goto L75
        L72:
            r8 = r15
            r11 = r16
        L75:
            long r12 = r2 & r13
            int r6 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r6 == 0) goto L85
            android.widget.TextView r6 = r1.A
            vv.b.f0(r6, r15)
            com.tplink.iot.view.ipcamera.setting.WheelPicker r6 = r1.f32740o
            vv.b.f0(r6, r15)
        L85:
            if (r7 == 0) goto L96
            android.widget.LinearLayout r6 = r1.f32737g
            r6.setOnClickListener(r0)
            android.widget.TextView r6 = r1.f32741p
            r6.setOnClickListener(r0)
            android.widget.TextView r6 = r1.f32742q
            r6.setOnClickListener(r0)
        L96:
            r6 = 49
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto La2
            android.widget.TextView r0 = r1.f32741p
            vv.b.f0(r0, r8)
        La2:
            long r2 = r2 & r9
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lac
            android.widget.TextView r0 = r1.f32746w
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r11)
        Lac:
            return
        Lad:
            r0 = move-exception
            monitor-exit(r21)     // Catch: java.lang.Throwable -> Lad
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentEditViewpointBindingImpl.executeBindings():void");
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
            this.B = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return i((ObservableField) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((ViewPointSettingViewModel) obj);
        }
        return true;
    }

    private FragmentEditViewpointBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (View) objArr[14], (View) objArr[15], (CameraLoadingView) objArr[17], (Toolbar) objArr[7], (TextView) objArr[8], (FrameLayout) objArr[9], (LinearLayout) objArr[2], (ImageView) objArr[10], (ImageView) objArr[11], (WheelPicker) objArr[4], (TextView) objArr[6], (TextView) objArr[1], (DrawableEditText) objArr[13], (LinearLayout) objArr[12], (TextView) objArr[16], (TextView) objArr[3]);
        this.B = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f32749z = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.A = textView;
        textView.setTag(null);
        this.f32737g.setTag(null);
        this.f32740o.setTag(null);
        this.f32741p.setTag(null);
        this.f32742q.setTag(null);
        this.f32746w.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
