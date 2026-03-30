package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
import com.tplink.iot.viewmodel.ipcamera.setting.DeviceSettingNewViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDeviceSettingNewIpcBindingImpl extends ActivityDeviceSettingNewIpcBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts J4 = null;

    @Nullable
    private static final SparseIntArray K4;

    @NonNull
    private final View A4;

    @NonNull
    private final View B4;

    @NonNull
    private final ImageView C4;

    @NonNull
    private final LinearLayout D4;
    private InverseBindingListener E4;
    private InverseBindingListener F4;
    private InverseBindingListener G4;
    private long H4;
    private long I4;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    @NonNull
    private final FrameLayout f26494r4;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    @NonNull
    private final View f26495s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    @NonNull
    private final FrameLayout f26496t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    @NonNull
    private final View f26497u4;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    @NonNull
    private final FrameLayout f26498v4;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    @NonNull
    private final View f26499w4;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    @NonNull
    private final FrameLayout f26500x4;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    @NonNull
    private final View f26501y4;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    @NonNull
    private final View f26502z4;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivityDeviceSettingNewIpcBindingImpl.this.A.isChecked();
            DeviceSettingNewViewModel deviceSettingNewViewModel = ActivityDeviceSettingNewIpcBindingImpl.this.f26477p4;
            if (deviceSettingNewViewModel != null) {
                ObservableBoolean observableBoolean = deviceSettingNewViewModel.f59955q;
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
            boolean zIsChecked = ActivityDeviceSettingNewIpcBindingImpl.this.f26483v1.isChecked();
            DeviceSettingNewViewModel deviceSettingNewViewModel = ActivityDeviceSettingNewIpcBindingImpl.this.f26477p4;
            if (deviceSettingNewViewModel != null) {
                ObservableBoolean observableBoolean = deviceSettingNewViewModel.f59958r;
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
            boolean zIsChecked = ActivityDeviceSettingNewIpcBindingImpl.this.M1.isChecked();
            DeviceSettingNewViewModel deviceSettingNewViewModel = ActivityDeviceSettingNewIpcBindingImpl.this.f26477p4;
            if (deviceSettingNewViewModel != null) {
                ObservableBoolean observableBoolean = deviceSettingNewViewModel.f59948p;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K4 = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 59);
        sparseIntArray.put(R.id.title, 60);
        sparseIntArray.put(R.id.preview, 61);
        sparseIntArray.put(R.id.arrow, 62);
        sparseIntArray.put(R.id.timezone_title, 63);
        sparseIntArray.put(R.id.trial_title, 64);
    }

    public ActivityDeviceSettingNewIpcBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 65, J4, K4));
    }

    private boolean A(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 9007199254740992L;
        }
        return true;
    }

    private boolean A0(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 64;
        }
        return true;
    }

    private boolean B(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean B0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 8;
        }
        return true;
    }

    private boolean C0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 70368744177664L;
        }
        return true;
    }

    private boolean D0(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean F(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean G(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 4294967296L;
        }
        return true;
    }

    private boolean I(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 2;
        }
        return true;
    }

    private boolean K(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 288230376151711744L;
        }
        return true;
    }

    private boolean L(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 17179869184L;
        }
        return true;
    }

    private boolean N(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 17592186044416L;
        }
        return true;
    }

    private boolean O(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 2147483648L;
        }
        return true;
    }

    private boolean Q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 549755813888L;
        }
        return true;
    }

    private boolean R(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 4398046511104L;
        }
        return true;
    }

    private boolean S(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 1;
        }
        return true;
    }

    private boolean W(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 8589934592L;
        }
        return true;
    }

    private boolean Y(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 1073741824;
        }
        return true;
    }

    private boolean Z(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 140737488355328L;
        }
        return true;
    }

    private boolean a0(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 2199023255552L;
        }
        return true;
    }

    private boolean b0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean c0(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 33554432;
        }
        return true;
    }

    private boolean d0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 16777216;
        }
        return true;
    }

    private boolean e0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        return true;
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 1152921504606846976L;
        }
        return true;
    }

    private boolean f0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        return true;
    }

    private boolean g0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 134217728;
        }
        return true;
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 274877906944L;
        }
        return true;
    }

    private boolean h0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 16384;
        }
        return true;
    }

    private boolean i(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 68719476736L;
        }
        return true;
    }

    private boolean i0(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 137438953472L;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 2251799813685248L;
        }
        return true;
    }

    private boolean j0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 8192;
        }
        return true;
    }

    private boolean k0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 32;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 536870912;
        }
        return true;
    }

    private boolean l0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 1125899906842624L;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 35184372088832L;
        }
        return true;
    }

    private boolean m0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return true;
    }

    private boolean n0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 34359738368L;
        }
        return true;
    }

    private boolean o(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 562949953421312L;
        }
        return true;
    }

    private boolean o0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 268435456;
        }
        return true;
    }

    private boolean p(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 8796093022208L;
        }
        return true;
    }

    private boolean p0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 8388608;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 72057594037927936L;
        }
        return true;
    }

    private boolean q0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 18014398509481984L;
        }
        return true;
    }

    private boolean r0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 144115188075855872L;
        }
        return true;
    }

    private boolean s(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 281474976710656L;
        }
        return true;
    }

    private boolean s0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 512;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private boolean t0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 67108864;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean u0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 1099511627776L;
        }
        return true;
    }

    private boolean v(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 576460752303423488L;
        }
        return true;
    }

    private boolean v0(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 4503599627370496L;
        }
        return true;
    }

    private boolean w(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 4;
        }
        return true;
    }

    private boolean w0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean x(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 16;
        }
        return true;
    }

    private boolean x0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 128;
        }
        return true;
    }

    private boolean y(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean y0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 36028797018963968L;
        }
        return true;
    }

    private boolean z0(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H4 |= 256;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityDeviceSettingNewIpcBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26479q4 = onClickListener;
        synchronized (this) {
            this.H4 |= 2305843009213693952L;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityDeviceSettingNewIpcBinding
    public void e(@Nullable DeviceSettingNewViewModel deviceSettingNewViewModel) {
        this.f26477p4 = deviceSettingNewViewModel;
        synchronized (this) {
            this.H4 |= 4611686018427387904L;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ec A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0807  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0819  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x0853  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0863  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0898  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x08ca  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:634:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x093b  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x0948  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x095a  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x0967  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x0991  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x099f  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x09b5  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x09d8  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x09e5  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x0a12  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x0a2a  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x0aa7  */
    /* JADX WARN: Removed duplicated region for block: B:781:0x0c47  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x0c50  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x0c67  */
    /* JADX WARN: Removed duplicated region for block: B:793:0x0c74  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x0c8a  */
    /* JADX WARN: Removed duplicated region for block: B:804:0x0c95  */
    /* JADX WARN: Removed duplicated region for block: B:810:0x0cab  */
    /* JADX WARN: Removed duplicated region for block: B:814:0x0cb8  */
    /* JADX WARN: Removed duplicated region for block: B:826:0x0cea  */
    /* JADX WARN: Removed duplicated region for block: B:829:0x0cf9  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x0d3b  */
    /* JADX WARN: Removed duplicated region for block: B:935:0x0e89  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017e  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 5248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityDeviceSettingNewIpcBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.H4 == 0 && this.I4 == 0) {
                return false;
            }
            return true;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.H4 = Long.MIN_VALUE;
            this.I4 = 0L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return S((ObservableBoolean) obj, i12);
            case 1:
                return I((ObservableBoolean) obj, i12);
            case 2:
                return w((ObservableBoolean) obj, i12);
            case 3:
                return B0((ObservableBoolean) obj, i12);
            case 4:
                return x((ObservableBoolean) obj, i12);
            case 5:
                return k0((ObservableBoolean) obj, i12);
            case 6:
                return A0((ObservableField) obj, i12);
            case 7:
                return x0((ObservableBoolean) obj, i12);
            case 8:
                return z0((ObservableField) obj, i12);
            case 9:
                return s0((ObservableBoolean) obj, i12);
            case 10:
                return F((ObservableBoolean) obj, i12);
            case 11:
                return u((ObservableBoolean) obj, i12);
            case 12:
                return w0((ObservableBoolean) obj, i12);
            case 13:
                return j0((ObservableBoolean) obj, i12);
            case 14:
                return h0((ObservableBoolean) obj, i12);
            case 15:
                return b0((ObservableBoolean) obj, i12);
            case 16:
                return y((ObservableBoolean) obj, i12);
            case 17:
                return D0((ObservableField) obj, i12);
            case 18:
                return B((ObservableBoolean) obj, i12);
            case 19:
                return t((ObservableBoolean) obj, i12);
            case 20:
                return m0((ObservableBoolean) obj, i12);
            case 21:
                return e0((ObservableBoolean) obj, i12);
            case 22:
                return f0((ObservableBoolean) obj, i12);
            case 23:
                return p0((ObservableBoolean) obj, i12);
            case 24:
                return d0((ObservableBoolean) obj, i12);
            case 25:
                return c0((ObservableField) obj, i12);
            case 26:
                return t0((ObservableBoolean) obj, i12);
            case 27:
                return g0((ObservableBoolean) obj, i12);
            case 28:
                return o0((ObservableBoolean) obj, i12);
            case 29:
                return l((ObservableBoolean) obj, i12);
            case 30:
                return Y((ObservableField) obj, i12);
            case 31:
                return O((ObservableBoolean) obj, i12);
            case 32:
                return G((ObservableBoolean) obj, i12);
            case 33:
                return W((ObservableField) obj, i12);
            case 34:
                return L((ObservableBoolean) obj, i12);
            case 35:
                return n0((ObservableBoolean) obj, i12);
            case 36:
                return i((ObservableField) obj, i12);
            case 37:
                return i0((ObservableField) obj, i12);
            case 38:
                return h((ObservableField) obj, i12);
            case 39:
                return Q((ObservableBoolean) obj, i12);
            case 40:
                return u0((ObservableBoolean) obj, i12);
            case 41:
                return a0((ObservableField) obj, i12);
            case 42:
                return R((ObservableBoolean) obj, i12);
            case 43:
                return p((ObservableBoolean) obj, i12);
            case 44:
                return N((ObservableBoolean) obj, i12);
            case 45:
                return m((ObservableBoolean) obj, i12);
            case 46:
                return C0((ObservableBoolean) obj, i12);
            case 47:
                return Z((ObservableBoolean) obj, i12);
            case 48:
                return s((ObservableField) obj, i12);
            case 49:
                return o((ObservableField) obj, i12);
            case 50:
                return l0((ObservableBoolean) obj, i12);
            case 51:
                return j((ObservableBoolean) obj, i12);
            case 52:
                return v0((ObservableField) obj, i12);
            case 53:
                return A((ObservableBoolean) obj, i12);
            case 54:
                return q0((ObservableBoolean) obj, i12);
            case 55:
                return y0((ObservableBoolean) obj, i12);
            case 56:
                return q((ObservableBoolean) obj, i12);
            case 57:
                return r0((ObservableBoolean) obj, i12);
            case 58:
                return K((ObservableBoolean) obj, i12);
            case 59:
                return v((ObservableField) obj, i12);
            case 60:
                return f((ObservableField) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((DeviceSettingNewViewModel) obj);
        }
        return true;
    }

    private ActivityDeviceSettingNewIpcBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 61, (ItemSettingLayout) objArr[45], (ItemSettingLayout) objArr[43], (ImageView) objArr[62], (ItemSettingLayout) objArr[53], (ItemSettingLayout) objArr[54], (ItemSettingLayout) objArr[46], (FrameLayout) objArr[16], (ImageView) objArr[2], (ItemSettingLayout) objArr[32], (TextView) objArr[5], (TextView) objArr[4], (ItemSettingLayout) objArr[42], (ItemSettingLayout) objArr[41], (ItemSettingLayout) objArr[26], (ItemSettingLayout) objArr[28], (ItemSettingLayout) objArr[49], (ItemSettingLayout) objArr[47], (ItemSettingLayout) objArr[48], (ItemSettingLayout) objArr[30], (CheckBox) objArr[22], (ItemSettingLayout) objArr[25], (CameraLoadingView) objArr[58], (ItemSettingLayout) objArr[7], (ItemSettingLayout) objArr[9], (RelativeLayout) objArr[1], (ItemSettingLayout) objArr[27], (ItemSettingLayout) objArr[40], (ItemSettingLayout) objArr[17], (ItemSettingLayout) objArr[29], (ItemSettingLayout) objArr[31], (TextView) objArr[57], (ItemSettingLayout) objArr[39], (ImageView) objArr[61], (ItemSettingLayout) objArr[24], (FrameLayout) objArr[34], (CheckBox) objArr[35], (ItemSettingLayout) objArr[38], (TextView) objArr[55], (CheckBox) objArr[19], (ItemSettingLayout) objArr[33], (ItemSettingLayout) objArr[51], (RelativeLayout) objArr[10], (TextView) objArr[11], (TextView) objArr[63], (TextView) objArr[60], (Toolbar) objArr[59], (RelativeLayout) objArr[13], (TextView) objArr[14], (CheckBox) objArr[15], (TextView) objArr[64], (TextView) objArr[56], (ItemSettingLayout) objArr[44]);
        this.E4 = new a();
        this.F4 = new b();
        this.G4 = new c();
        this.H4 = -1L;
        this.I4 = -1L;
        this.f26455a.setTag(null);
        this.f26456b.setTag(null);
        this.f26460d.setTag(null);
        this.f26461e.setTag(null);
        this.f26462f.setTag(null);
        this.f26463g.setTag(null);
        this.f26464i.setTag(null);
        this.f26467k.setTag(null);
        this.f26470o.setTag(null);
        this.f26472p.setTag(null);
        this.f26478q.setTag(null);
        this.f26480r.setTag(null);
        this.f26481s.setTag(null);
        this.f26482v.setTag(null);
        this.f26486w.setTag(null);
        this.f26487x.setTag(null);
        this.f26490y.setTag(null);
        this.f26493z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f26494r4 = frameLayout;
        frameLayout.setTag(null);
        View view2 = (View) objArr[12];
        this.f26495s4 = view2;
        view2.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArr[18];
        this.f26496t4 = frameLayout2;
        frameLayout2.setTag(null);
        View view3 = (View) objArr[20];
        this.f26497u4 = view3;
        view3.setTag(null);
        FrameLayout frameLayout3 = (FrameLayout) objArr[21];
        this.f26498v4 = frameLayout3;
        frameLayout3.setTag(null);
        View view4 = (View) objArr[23];
        this.f26499w4 = view4;
        view4.setTag(null);
        FrameLayout frameLayout4 = (FrameLayout) objArr[3];
        this.f26500x4 = frameLayout4;
        frameLayout4.setTag(null);
        View view5 = (View) objArr[36];
        this.f26501y4 = view5;
        view5.setTag(null);
        View view6 = (View) objArr[37];
        this.f26502z4 = view6;
        view6.setTag(null);
        View view7 = (View) objArr[50];
        this.A4 = view7;
        view7.setTag(null);
        View view8 = (View) objArr[52];
        this.B4 = view8;
        view8.setTag(null);
        ImageView imageView = (ImageView) objArr[6];
        this.C4 = imageView;
        imageView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[8];
        this.D4 = linearLayout;
        linearLayout.setTag(null);
        this.P.setTag(null);
        this.Q.setTag(null);
        this.W.setTag(null);
        this.X.setTag(null);
        this.Y.setTag(null);
        this.Z.setTag(null);
        this.f26473p0.setTag(null);
        this.f26465i1.setTag(null);
        this.f26474p1.setTag(null);
        this.f26483v1.setTag(null);
        this.f26488x1.setTag(null);
        this.f26491y1.setTag(null);
        this.M1.setTag(null);
        this.V1.setTag(null);
        this.f26458b2.setTag(null);
        this.f26466i2.setTag(null);
        this.f26475p2.setTag(null);
        this.V2.setTag(null);
        this.f26476p3.setTag(null);
        this.f26485v3.setTag(null);
        this.f26469n4.setTag(null);
        this.f26471o4.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
