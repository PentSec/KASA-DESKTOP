package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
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
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.detection.DetectionSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDetectSettingBindingImpl extends ActivityDetectSettingBinding {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26335b1 = null;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26336i1;

    @NonNull
    private final RelativeLayout B;

    @NonNull
    private final View H;

    @NonNull
    private final View I;

    @NonNull
    private final TextView L;

    @NonNull
    private final ImageView M;

    @NonNull
    private final View P;

    @NonNull
    private final TextView Q;

    @NonNull
    private final View W;

    @NonNull
    private final TextView X;

    @NonNull
    private final View Y;
    private InverseBindingListener Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private long f26337p0;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivityDetectSettingBindingImpl.this.f26329s.isChecked();
            DetectionSettingsViewModel detectionSettingsViewModel = ActivityDetectSettingBindingImpl.this.f26333y;
            if (detectionSettingsViewModel != null) {
                ObservableBoolean observableBoolean = detectionSettingsViewModel.Z;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26336i1 = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 26);
    }

    public ActivityDetectSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 27, f26335b1, f26336i1));
    }

    private boolean A(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 8388608;
        }
        return true;
    }

    private boolean B(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 16777216;
        }
        return true;
    }

    private boolean F(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean G(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 256;
        }
        return true;
    }

    private boolean I(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 33554432;
        }
        return true;
    }

    private boolean K(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 67108864;
        }
        return true;
    }

    private boolean L(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 16;
        }
        return true;
    }

    private boolean N(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean O(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return true;
    }

    private boolean Q(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        return true;
    }

    private boolean R(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 64;
        }
        return true;
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 128;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 32;
        }
        return true;
    }

    private boolean i(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 1;
        }
        return true;
    }

    private boolean j(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 2;
        }
        return true;
    }

    private boolean l(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 16384;
        }
        return true;
    }

    private boolean p(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 4;
        }
        return true;
    }

    private boolean q(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 8192;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean v(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean w(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean x(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 512;
        }
        return true;
    }

    private boolean y(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26337p0 |= 8;
        }
        return true;
    }

    public void S(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch) {
        this.A = onStopTrackingTouch;
    }

    @Override // com.tplink.iot.databinding.ActivityDetectSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26334z = onClickListener;
        synchronized (this) {
            this.f26337p0 |= 134217728;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityDetectSettingBinding
    public void e(@Nullable DetectionSettingsViewModel detectionSettingsViewModel) {
        this.f26333y = detectionSettingsViewModel;
        synchronized (this) {
            this.f26337p0 |= 536870912;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x07da  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x07f9  */
    /* JADX WARN: Removed duplicated region for block: B:469:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012e  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 2052
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityDetectSettingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26337p0 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26337p0 = 1073741824L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return i((ObservableField) obj, i12);
            case 1:
                return j((ObservableField) obj, i12);
            case 2:
                return p((ObservableField) obj, i12);
            case 3:
                return y((ObservableBoolean) obj, i12);
            case 4:
                return L((ObservableBoolean) obj, i12);
            case 5:
                return h((ObservableBoolean) obj, i12);
            case 6:
                return R((ObservableBoolean) obj, i12);
            case 7:
                return f((ObservableField) obj, i12);
            case 8:
                return G((ObservableBoolean) obj, i12);
            case 9:
                return x((ObservableBoolean) obj, i12);
            case 10:
                return m((ObservableBoolean) obj, i12);
            case 11:
                return w((ObservableBoolean) obj, i12);
            case 12:
                return q((ObservableField) obj, i12);
            case 13:
                return s((ObservableBoolean) obj, i12);
            case 14:
                return o((ObservableBoolean) obj, i12);
            case 15:
                return N((ObservableField) obj, i12);
            case 16:
                return u((ObservableBoolean) obj, i12);
            case 17:
                return F((ObservableField) obj, i12);
            case 18:
                return v((ObservableBoolean) obj, i12);
            case 19:
                return l((ObservableField) obj, i12);
            case 20:
                return O((ObservableBoolean) obj, i12);
            case 21:
                return t((ObservableBoolean) obj, i12);
            case 22:
                return Q((ObservableField) obj, i12);
            case 23:
                return A((ObservableField) obj, i12);
            case 24:
                return B((ObservableBoolean) obj, i12);
            case 25:
                return I((ObservableBoolean) obj, i12);
            case 26:
                return K((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else if (196 == i11) {
            S((SeekBarBindingAdapter.OnStopTrackingTouch) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((DetectionSettingsViewModel) obj);
        }
        return true;
    }

    private ActivityDetectSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 27, (ItemSettingLayout) objArr[6], (ItemSettingLayout) objArr[19], (ItemSettingLayout) objArr[20], (ItemSettingLayout) objArr[10], (ItemSettingLayout) objArr[12], (CameraLoadingView) objArr[25], (ItemSettingLayout) objArr[8], (ItemSettingLayout) objArr[7], (ItemSettingLayout) objArr[5], (ItemSettingLayout) objArr[9], (ItemSettingLayout) objArr[2], (Toolbar) objArr[26], (LinearLayout) objArr[14], (CheckBox) objArr[16], (ItemSettingLayout) objArr[23], (TextView) objArr[1], (TextView) objArr[24]);
        this.Z = new a();
        this.f26337p0 = -1L;
        this.f26316a.setTag(null);
        this.f26317b.setTag(null);
        this.f26318c.setTag(null);
        this.f26319d.setTag(null);
        this.f26320e.setTag(null);
        this.f26321f.setTag(null);
        this.f26322g.setTag(null);
        this.f26323i.setTag(null);
        this.f26324k.setTag(null);
        this.f26325o.setTag(null);
        this.f26326p.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.B = relativeLayout;
        relativeLayout.setTag(null);
        View view2 = (View) objArr[11];
        this.H = view2;
        view2.setTag(null);
        View view3 = (View) objArr[13];
        this.I = view3;
        view3.setTag(null);
        TextView textView = (TextView) objArr[15];
        this.L = textView;
        textView.setTag(null);
        ImageView imageView = (ImageView) objArr[17];
        this.M = imageView;
        imageView.setTag(null);
        View view4 = (View) objArr[18];
        this.P = view4;
        view4.setTag(null);
        TextView textView2 = (TextView) objArr[21];
        this.Q = textView2;
        textView2.setTag(null);
        View view5 = (View) objArr[22];
        this.W = view5;
        view5.setTag(null);
        TextView textView3 = (TextView) objArr[3];
        this.X = textView3;
        textView3.setTag(null);
        View view6 = (View) objArr[4];
        this.Y = view6;
        view6.setTag(null);
        this.f26328r.setTag(null);
        this.f26329s.setTag(null);
        this.f26330v.setTag(null);
        this.f26331w.setTag(null);
        this.f26332x.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
