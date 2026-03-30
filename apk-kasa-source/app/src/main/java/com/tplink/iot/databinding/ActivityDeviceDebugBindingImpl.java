package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.iot.debug.device.DeviceDebugViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDeviceDebugBindingImpl extends ActivityDeviceDebugBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B4 = null;

    @Nullable
    private static final SparseIntArray C4;
    private long A4;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26396q4;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    @NonNull
    private final TextInputLayout f26397r4;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    @NonNull
    private final TextInputLayout f26398s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    @NonNull
    private final TextInputLayout f26399t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    @NonNull
    private final TextInputLayout f26400u4;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private InverseBindingListener f26401v4;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private InverseBindingListener f26402w4;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private InverseBindingListener f26403x4;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private InverseBindingListener f26404y4;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private InverseBindingListener f26405z4;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String textString = TextViewBindingAdapter.getTextString(ActivityDeviceDebugBindingImpl.this.f26395z);
            DeviceDebugViewModel deviceDebugViewModel = ActivityDeviceDebugBindingImpl.this.f26380p4;
            if (deviceDebugViewModel != null) {
                ObservableField<String> mfiSetupCode = deviceDebugViewModel.getMfiSetupCode();
                if (mfiSetupCode != null) {
                    mfiSetupCode.set(textString);
                }
            }
        }
    }

    class b implements InverseBindingListener {
        b() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String textString = TextViewBindingAdapter.getTextString(ActivityDeviceDebugBindingImpl.this.A);
            DeviceDebugViewModel deviceDebugViewModel = ActivityDeviceDebugBindingImpl.this.f26380p4;
            if (deviceDebugViewModel != null) {
                ObservableField<String> mfiSetupId = deviceDebugViewModel.getMfiSetupId();
                if (mfiSetupId != null) {
                    mfiSetupId.set(textString);
                }
            }
        }
    }

    class c implements InverseBindingListener {
        c() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String textString = TextViewBindingAdapter.getTextString(ActivityDeviceDebugBindingImpl.this.B);
            DeviceDebugViewModel deviceDebugViewModel = ActivityDeviceDebugBindingImpl.this.f26380p4;
            if (deviceDebugViewModel != null) {
                ObservableField<String> mfiTokenToken = deviceDebugViewModel.getMfiTokenToken();
                if (mfiTokenToken != null) {
                    mfiTokenToken.set(textString);
                }
            }
        }
    }

    class d implements InverseBindingListener {
        d() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String textString = TextViewBindingAdapter.getTextString(ActivityDeviceDebugBindingImpl.this.H);
            DeviceDebugViewModel deviceDebugViewModel = ActivityDeviceDebugBindingImpl.this.f26380p4;
            if (deviceDebugViewModel != null) {
                ObservableField<String> mfiTokenUuid = deviceDebugViewModel.getMfiTokenUuid();
                if (mfiTokenUuid != null) {
                    mfiTokenUuid.set(textString);
                }
            }
        }
    }

    class e implements InverseBindingListener {
        e() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int selectedItemPosition = ActivityDeviceDebugBindingImpl.this.f26385v1.getSelectedItemPosition();
            DeviceDebugViewModel deviceDebugViewModel = ActivityDeviceDebugBindingImpl.this.f26380p4;
            if (deviceDebugViewModel != null) {
                ObservableInt deviceEnvPos = deviceDebugViewModel.getDeviceEnvPos();
                if (deviceEnvPos != null) {
                    deviceEnvPos.set(selectedItemPosition);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C4 = sparseIntArray;
        sparseIntArray.put(R.id.tv_connection_title, 13);
        sparseIntArray.put(R.id.ll_connection, 14);
        sparseIntArray.put(R.id.tv_connection_type, 15);
        sparseIntArray.put(R.id.guideline_vertical_half, 16);
        sparseIntArray.put(R.id.btn_device_components, 17);
        sparseIntArray.put(R.id.btn_view_thing_model, 18);
        sparseIntArray.put(R.id.barrier_device_info_buttons, 19);
        sparseIntArray.put(R.id.tv_fw_title, 20);
        sparseIntArray.put(R.id.til_ip, 21);
        sparseIntArray.put(R.id.et_ip, 22);
        sparseIntArray.put(R.id.til_port, 23);
        sparseIntArray.put(R.id.et_port, 24);
        sparseIntArray.put(R.id.til_file, 25);
        sparseIntArray.put(R.id.et_file, 26);
        sparseIntArray.put(R.id.ll_clip_btn, 27);
        sparseIntArray.put(R.id.btn_copy, 28);
        sparseIntArray.put(R.id.btn_paste, 29);
        sparseIntArray.put(R.id.progress_bar, 30);
        sparseIntArray.put(R.id.tv_progress, 31);
        sparseIntArray.put(R.id.btn_download, 32);
        sparseIntArray.put(R.id.tv_env_title, 33);
        sparseIntArray.put(R.id.ll_server_type, 34);
        sparseIntArray.put(R.id.tv_server_type, 35);
        sparseIntArray.put(R.id.btn_get_env, 36);
        sparseIntArray.put(R.id.btn_switch_env, 37);
        sparseIntArray.put(R.id.tv_wlan_title, 38);
        sparseIntArray.put(R.id.til_wlan_ssid, 39);
        sparseIntArray.put(R.id.et_wlan_ssid, 40);
        sparseIntArray.put(R.id.til_wlan_psd, 41);
        sparseIntArray.put(R.id.et_wlan_psd, 42);
        sparseIntArray.put(R.id.til_wlan_type, 43);
        sparseIntArray.put(R.id.et_wlan_type, 44);
        sparseIntArray.put(R.id.btn_change_wlan, 45);
        sparseIntArray.put(R.id.tv_time_title, 46);
        sparseIntArray.put(R.id.ll_time, 47);
        sparseIntArray.put(R.id.tv_device_time, 48);
        sparseIntArray.put(R.id.btn_get_time, 49);
        sparseIntArray.put(R.id.ll_homekit, 50);
        sparseIntArray.put(R.id.ll_homekit_header, 51);
        sparseIntArray.put(R.id.tv_homekit, 52);
        sparseIntArray.put(R.id.iv_homekit_arrow, 53);
        sparseIntArray.put(R.id.btn_sub1g_set_info, 54);
        sparseIntArray.put(R.id.btn_get_device_info, 55);
        sparseIntArray.put(R.id.btn_debug_device_local, 56);
    }

    public ActivityDeviceDebugBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 57, B4, C4));
    }

    private boolean e(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A4 |= 8;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A4 |= 1;
        }
        return true;
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A4 |= 4;
        }
        return true;
    }

    private boolean i(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A4 |= 32;
        }
        return true;
    }

    private boolean j(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A4 |= 16;
        }
        return true;
    }

    private boolean l(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A4 |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityDeviceDebugBinding
    public void d(@Nullable DeviceDebugViewModel deviceDebugViewModel) {
        this.f26380p4 = deviceDebugViewModel;
        synchronized (this) {
            this.A4 |= 64;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c8  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityDeviceDebugBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.A4 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A4 = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return l((ObservableField) obj, i12);
        }
        if (i11 == 2) {
            return h((ObservableField) obj, i12);
        }
        if (i11 == 3) {
            return e((ObservableInt) obj, i12);
        }
        if (i11 == 4) {
            return j((ObservableField) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return i((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((DeviceDebugViewModel) obj);
        return true;
    }

    private ActivityDeviceDebugBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (Barrier) objArr[19], (MaterialButton) objArr[45], (MaterialButton) objArr[28], (MaterialButton) objArr[56], (MaterialButton) objArr[17], (MaterialButton) objArr[32], (MaterialButton) objArr[55], (MaterialButton) objArr[36], (MaterialButton) objArr[11], (MaterialButton) objArr[49], (MaterialButton) objArr[29], (MaterialButton) objArr[12], (MaterialButton) objArr[10], (MaterialButton) objArr[54], (MaterialButton) objArr[37], (MaterialButton) objArr[18], (TextInputEditText) objArr[26], (TextInputEditText) objArr[22], (TextInputEditText) objArr[9], (TextInputEditText) objArr[7], (TextInputEditText) objArr[5], (TextInputEditText) objArr[3], (TextInputEditText) objArr[24], (TextInputEditText) objArr[42], (TextInputEditText) objArr[40], (TextInputEditText) objArr[44], (Guideline) objArr[16], (ImageView) objArr[53], (LinearLayout) objArr[27], (LinearLayout) objArr[14], (LinearLayout) objArr[50], (LinearLayout) objArr[51], (LinearLayout) objArr[34], (LinearLayout) objArr[47], (ProgressBar) objArr[30], (Spinner) objArr[1], (TextInputLayout) objArr[25], (TextInputLayout) objArr[21], (TextInputLayout) objArr[23], (TextInputLayout) objArr[41], (TextInputLayout) objArr[39], (TextInputLayout) objArr[43], (TextView) objArr[13], (TextView) objArr[15], (TextView) objArr[48], (TextView) objArr[33], (TextView) objArr[20], (TextView) objArr[52], (TextView) objArr[31], (TextView) objArr[35], (TextView) objArr[46], (TextView) objArr[38]);
        this.f26401v4 = new a();
        this.f26402w4 = new b();
        this.f26403x4 = new c();
        this.f26404y4 = new d();
        this.f26405z4 = new e();
        this.A4 = -1L;
        this.f26370k.setTag(null);
        this.f26381q.setTag(null);
        this.f26382r.setTag(null);
        this.f26395z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.H.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26396q4 = linearLayout;
        linearLayout.setTag(null);
        TextInputLayout textInputLayout = (TextInputLayout) objArr[2];
        this.f26397r4 = textInputLayout;
        textInputLayout.setTag(null);
        TextInputLayout textInputLayout2 = (TextInputLayout) objArr[4];
        this.f26398s4 = textInputLayout2;
        textInputLayout2.setTag(null);
        TextInputLayout textInputLayout3 = (TextInputLayout) objArr[6];
        this.f26399t4 = textInputLayout3;
        textInputLayout3.setTag(null);
        TextInputLayout textInputLayout4 = (TextInputLayout) objArr[8];
        this.f26400u4 = textInputLayout4;
        textInputLayout4.setTag(null);
        this.f26385v1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
