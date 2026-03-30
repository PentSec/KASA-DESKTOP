package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import com.tplink.iot.viewmodel.ipcamera.setting.DeviceDetailInfoViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDeviceDetailInfoNewIpcBindingImpl extends ActivityDeviceDetailInfoNewIpcBinding {

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26430v2 = null;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26431x2;

    @NonNull
    private final ImageView M1;

    @NonNull
    private final TextView V1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    private final View f26432b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @NonNull
    private final View f26433b2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f26434i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26435i2;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    private final FrameLayout f26436p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    private final TextView f26437p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private long f26438p2;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NonNull
    private final ImageView f26439v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    private final View f26440x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @NonNull
    private final FrameLayout f26441y1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26431x2 = sparseIntArray;
        sparseIntArray.put(R.id.content, 28);
        sparseIntArray.put(R.id.toolbar, 29);
        sparseIntArray.put(R.id.main_info, 30);
        sparseIntArray.put(R.id.icon_title, 31);
        sparseIntArray.put(R.id.img_icon, 32);
        sparseIntArray.put(R.id.name_title, 33);
        sparseIntArray.put(R.id.wifi_title, 34);
        sparseIntArray.put(R.id.ip_address_title, 35);
        sparseIntArray.put(R.id.mac_address_title, 36);
        sparseIntArray.put(R.id.hardware_title, 37);
        sparseIntArray.put(R.id.firmware_title, 38);
        sparseIntArray.put(R.id.firmware_next, 39);
    }

    public ActivityDeviceDetailInfoNewIpcBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 40, f26430v2, f26431x2));
    }

    private boolean A(ObservableField<Drawable> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= 1;
        }
        return true;
    }

    private boolean B(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= 128;
        }
        return true;
    }

    private boolean F(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= 32;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= 256;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean i(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean l(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= 2;
        }
        return true;
    }

    private boolean m(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= 8;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= 16;
        }
        return true;
    }

    private boolean p(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= 4;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= 16384;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= 64;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean v(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= 512;
        }
        return true;
    }

    private boolean w(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= 8192;
        }
        return true;
    }

    private boolean x(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean y(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26438p2 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityDeviceDetailInfoNewIpcBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.Z = onClickListener;
        synchronized (this) {
            this.f26438p2 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityDeviceDetailInfoNewIpcBinding
    public void e(@Nullable DeviceDetailInfoViewModel deviceDetailInfoViewModel) {
        this.Y = deviceDetailInfoViewModel;
        synchronized (this) {
            this.f26438p2 |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x024e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0436 A[PHI: r2
  0x0436: PHI (r2v3 long) = (r2v2 long), (r2v6 long) binds: [B:277:0x0421, B:286:0x0434] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009f A[PHI: r2
  0x009f: PHI (r2v11 long) = (r2v0 long), (r2v39 long) binds: [B:27:0x0078, B:40:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0147  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 1457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityDeviceDetailInfoNewIpcBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26438p2 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26438p2 = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return A((ObservableField) obj, i12);
            case 1:
                return l((ObservableField) obj, i12);
            case 2:
                return q((ObservableBoolean) obj, i12);
            case 3:
                return m((ObservableField) obj, i12);
            case 4:
                return o((ObservableBoolean) obj, i12);
            case 5:
                return F((ObservableField) obj, i12);
            case 6:
                return t((ObservableBoolean) obj, i12);
            case 7:
                return B((ObservableField) obj, i12);
            case 8:
                return f((ObservableBoolean) obj, i12);
            case 9:
                return v((ObservableBoolean) obj, i12);
            case 10:
                return p((ObservableField) obj, i12);
            case 11:
                return j((ObservableBoolean) obj, i12);
            case 12:
                return h((ObservableBoolean) obj, i12);
            case 13:
                return w((ObservableField) obj, i12);
            case 14:
                return s((ObservableBoolean) obj, i12);
            case 15:
                return i((ObservableField) obj, i12);
            case 16:
                return u((ObservableBoolean) obj, i12);
            case 17:
                return x((ObservableField) obj, i12);
            case 18:
                return y((ObservableBoolean) obj, i12);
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
            e((DeviceDetailInfoViewModel) obj);
        }
        return true;
    }

    private ActivityDeviceDetailInfoNewIpcBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 19, (RelativeLayout) objArr[4], (RelativeLayout) objArr[6], (LinearLayout) objArr[28], (ImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[24], (ImageView) objArr[39], (TextView) objArr[38], (RelativeLayout) objArr[23], (TextView) objArr[22], (TextView) objArr[37], (RelativeLayout) objArr[21], (TextView) objArr[31], (ImageView) objArr[32], (RelativeLayout) objArr[17], (TextView) objArr[18], (TextView) objArr[35], (CameraLoadingView) objArr[27], (RelativeLayout) objArr[19], (TextView) objArr[20], (TextView) objArr[36], (LinearLayout) objArr[30], (TextView) objArr[7], (TextView) objArr[33], (FrameLayout) objArr[13], (Toolbar) objArr[29], (TextView) objArr[10], (RelativeLayout) objArr[9], (TextView) objArr[34]);
        this.f26438p2 = -1L;
        this.f26411a.setTag(null);
        this.f26412b.setTag(null);
        this.f26414d.setTag(null);
        this.f26415e.setTag(null);
        this.f26416f.setTag(null);
        this.f26419k.setTag(null);
        this.f26420o.setTag(null);
        this.f26422q.setTag(null);
        this.f26425v.setTag(null);
        this.f26426w.setTag(null);
        this.f26428y.setTag(null);
        this.f26429z.setTag(null);
        this.A.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f26436p0 = frameLayout;
        frameLayout.setTag(null);
        View view2 = (View) objArr[11];
        this.f26432b1 = view2;
        view2.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[12];
        this.f26434i1 = relativeLayout;
        relativeLayout.setTag(null);
        TextView textView = (TextView) objArr[14];
        this.f26437p1 = textView;
        textView.setTag(null);
        ImageView imageView = (ImageView) objArr[15];
        this.f26439v1 = imageView;
        imageView.setTag(null);
        View view3 = (View) objArr[16];
        this.f26440x1 = view3;
        view3.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArr[2];
        this.f26441y1 = frameLayout2;
        frameLayout2.setTag(null);
        ImageView imageView2 = (ImageView) objArr[25];
        this.M1 = imageView2;
        imageView2.setTag(null);
        TextView textView2 = (TextView) objArr[26];
        this.V1 = textView2;
        textView2.setTag(null);
        View view4 = (View) objArr[5];
        this.f26433b2 = view4;
        view4.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[8];
        this.f26435i2 = linearLayout;
        linearLayout.setTag(null);
        this.I.setTag(null);
        this.M.setTag(null);
        this.Q.setTag(null);
        this.W.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
