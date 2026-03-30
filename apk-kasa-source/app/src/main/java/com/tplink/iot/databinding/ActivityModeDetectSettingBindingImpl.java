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
import com.tplink.iot.viewmodel.ipcamera.play.ModeDetectionSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityModeDetectSettingBindingImpl extends ActivityModeDetectSettingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts P = null;

    @Nullable
    private static final SparseIntArray Q;

    @NonNull
    private final TextView A;

    @NonNull
    private final View B;

    @NonNull
    private final TextView H;

    @NonNull
    private final TextView I;
    private InverseBindingListener L;
    private long M;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f28325x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final ImageView f28326y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final View f28327z;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivityModeDetectSettingBindingImpl.this.f28319p.isChecked();
            ModeDetectionSettingsViewModel modeDetectionSettingsViewModel = ActivityModeDetectSettingBindingImpl.this.f28322s;
            if (modeDetectionSettingsViewModel != null) {
                ObservableBoolean observableBoolean = modeDetectionSettingsViewModel.Z;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 19);
    }

    public ActivityModeDetectSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, P, Q));
    }

    private boolean A(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 128;
        }
        return true;
    }

    private boolean B(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean F(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 64;
        }
        return true;
    }

    private boolean G(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 2;
        }
        return true;
    }

    private boolean I(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 256;
        }
        return true;
    }

    private boolean K(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 8192;
        }
        return true;
    }

    private boolean L(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean i(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 4;
        }
        return true;
    }

    private boolean j(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 8;
        }
        return true;
    }

    private boolean l(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 1;
        }
        return true;
    }

    private boolean p(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 16384;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 16;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 512;
        }
        return true;
    }

    private boolean v(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return true;
    }

    private boolean w(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean x(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 32;
        }
        return true;
    }

    private boolean y(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    public void N(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch) {
        this.f28324w = onStopTrackingTouch;
    }

    @Override // com.tplink.iot.databinding.ActivityModeDetectSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28323v = onClickListener;
        synchronized (this) {
            this.M |= 8388608;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityModeDetectSettingBinding
    public void e(@Nullable ModeDetectionSettingsViewModel modeDetectionSettingsViewModel) {
        this.f28322s = modeDetectionSettingsViewModel;
        synchronized (this) {
            this.M |= 33554432;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x04ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:398:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ff  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 1659
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityModeDetectSettingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.M != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.M = 67108864L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return o((ObservableBoolean) obj, i12);
            case 1:
                return G((ObservableField) obj, i12);
            case 2:
                return i((ObservableField) obj, i12);
            case 3:
                return j((ObservableField) obj, i12);
            case 4:
                return t((ObservableBoolean) obj, i12);
            case 5:
                return x((ObservableBoolean) obj, i12);
            case 6:
                return F((ObservableBoolean) obj, i12);
            case 7:
                return A((ObservableField) obj, i12);
            case 8:
                return I((ObservableBoolean) obj, i12);
            case 9:
                return u((ObservableBoolean) obj, i12);
            case 10:
                return h((ObservableBoolean) obj, i12);
            case 11:
                return l((ObservableField) obj, i12);
            case 12:
                return f((ObservableField) obj, i12);
            case 13:
                return K((ObservableBoolean) obj, i12);
            case 14:
                return s((ObservableBoolean) obj, i12);
            case 15:
                return L((ObservableField) obj, i12);
            case 16:
                return y((ObservableField) obj, i12);
            case 17:
                return w((ObservableBoolean) obj, i12);
            case 18:
                return B((ObservableBoolean) obj, i12);
            case 19:
                return m((ObservableBoolean) obj, i12);
            case 20:
                return v((ObservableBoolean) obj, i12);
            case 21:
                return p((ObservableField) obj, i12);
            case 22:
                return q((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else if (196 == i11) {
            N((SeekBarBindingAdapter.OnStopTrackingTouch) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((ModeDetectionSettingsViewModel) obj);
        }
        return true;
    }

    private ActivityModeDetectSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 23, (ItemSettingLayout) objArr[3], (ItemSettingLayout) objArr[12], (ItemSettingLayout) objArr[13], (CameraLoadingView) objArr[18], (ItemSettingLayout) objArr[5], (ItemSettingLayout) objArr[4], (ItemSettingLayout) objArr[2], (ItemSettingLayout) objArr[6], (Toolbar) objArr[19], (LinearLayout) objArr[7], (CheckBox) objArr[9], (ItemSettingLayout) objArr[16], (TextView) objArr[1]);
        this.L = new a();
        this.M = -1L;
        this.f28309a.setTag(null);
        this.f28310b.setTag(null);
        this.f28311c.setTag(null);
        this.f28312d.setTag(null);
        this.f28313e.setTag(null);
        this.f28314f.setTag(null);
        this.f28315g.setTag(null);
        this.f28316i.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f28325x = relativeLayout;
        relativeLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[10];
        this.f28326y = imageView;
        imageView.setTag(null);
        View view2 = (View) objArr[11];
        this.f28327z = view2;
        view2.setTag(null);
        TextView textView = (TextView) objArr[14];
        this.A = textView;
        textView.setTag(null);
        View view3 = (View) objArr[15];
        this.B = view3;
        view3.setTag(null);
        TextView textView2 = (TextView) objArr[17];
        this.H = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[8];
        this.I = textView3;
        textView3.setTag(null);
        this.f28318o.setTag(null);
        this.f28319p.setTag(null);
        this.f28320q.setTag(null);
        this.f28321r.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
