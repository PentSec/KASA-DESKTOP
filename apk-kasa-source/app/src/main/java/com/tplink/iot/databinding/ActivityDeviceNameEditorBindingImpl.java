package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.DeviceNameEditorViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDeviceNameEditorBindingImpl extends ActivityDeviceNameEditorBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26451q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26452r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f26453o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f26454p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26452r = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.edit_title, 5);
        sparseIntArray.put(R.id.edit_tips, 6);
        sparseIntArray.put(R.id.editor_title, 7);
    }

    public ActivityDeviceNameEditorBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f26451q, f26452r));
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26454p |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26454p |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityDeviceNameEditorBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26450k = onClickListener;
        synchronized (this) {
            this.f26454p |= 4;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityDeviceNameEditorBinding
    public void e(@Nullable DeviceNameEditorViewModel deviceNameEditorViewModel) {
        this.f26449i = deviceNameEditorViewModel;
        synchronized (this) {
            this.f26454p |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f26454p     // Catch: java.lang.Throwable -> L76
            r4 = 0
            r1.f26454p = r4     // Catch: java.lang.Throwable -> L76
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L76
            android.view.View$OnClickListener r0 = r1.f26450k
            com.tplink.iot.viewmodel.ipcamera.setting.DeviceNameEditorViewModel r6 = r1.f26449i
            r7 = 20
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 27
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 25
            r11 = 26
            r13 = 0
            r14 = 0
            if (r8 == 0) goto L56
            long r15 = r2 & r9
            int r8 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r8 == 0) goto L38
            if (r6 == 0) goto L2b
            androidx.databinding.ObservableField<java.lang.String> r8 = r6.f59911b
            goto L2c
        L2b:
            r8 = r13
        L2c:
            r1.updateRegistration(r14, r8)
            if (r8 == 0) goto L38
            java.lang.Object r8 = r8.get()
            java.lang.String r8 = (java.lang.String) r8
            goto L39
        L38:
            r8 = r13
        L39:
            long r15 = r2 & r11
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L55
            if (r6 == 0) goto L43
            androidx.databinding.ObservableBoolean r13 = r6.f59910a
        L43:
            r6 = 1
            r1.updateRegistration(r6, r13)
            if (r13 == 0) goto L4d
            boolean r14 = r13.get()
        L4d:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r14)
            boolean r14 = androidx.databinding.ViewDataBinding.safeUnbox(r6)
        L55:
            r13 = r8
        L56:
            long r11 = r11 & r2
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 == 0) goto L64
            com.tplink.libbaseui.base.widget.CameraLoadingView r6 = r1.f26445d
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r14)
            vv.b.V(r6, r8)
        L64:
            long r2 = r2 & r9
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L6e
            com.tplink.libbaseui.base.widget.DrawableEditText r2 = r1.f26446e
            r2.setText(r13)
        L6e:
            if (r7 == 0) goto L75
            android.widget.Button r2 = r1.f26447f
            r2.setOnClickListener(r0)
        L75:
            return
        L76:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L76
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityDeviceNameEditorBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26454p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26454p = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableField) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((DeviceNameEditorViewModel) obj);
        }
        return true;
    }

    private ActivityDeviceNameEditorBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[7], (CameraLoadingView) objArr[3], (DrawableEditText) objArr[1], (Button) objArr[2], (Toolbar) objArr[4]);
        this.f26454p = -1L;
        this.f26445d.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f26453o = relativeLayout;
        relativeLayout.setTag(null);
        this.f26446e.setTag(null);
        this.f26447f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
