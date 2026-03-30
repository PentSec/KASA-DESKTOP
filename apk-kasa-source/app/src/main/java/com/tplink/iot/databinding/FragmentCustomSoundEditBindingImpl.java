package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
import com.tplink.iot.viewmodel.ipcamera.play.QuickRespViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.RippleLayout;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCustomSoundEditBindingImpl extends FragmentCustomSoundEditBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final FrameLayout f32534v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final TextView f32535w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final TextView f32536x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private b f32537y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private InverseBindingListener f32538z;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            String strE = vv.b.e(FragmentCustomSoundEditBindingImpl.this.f32525f);
            QuickRespViewModel quickRespViewModel = FragmentCustomSoundEditBindingImpl.this.f32533s;
            if (quickRespViewModel != null) {
                ObservableField<String> observableField = quickRespViewModel.B;
                if (observableField != null) {
                    observableField.set(strE);
                }
            }
        }
    }

    public static class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View.OnClickListener f32540a;

        public b a(View.OnClickListener onClickListener) {
            this.f32540a = onClickListener;
            if (onClickListener == null) {
                return null;
            }
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f32540a.onClick(view);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 11);
        sparseIntArray.put(R.id.tv_sound_name_title, 12);
        sparseIntArray.put(R.id.tv_click_to_listen, 13);
        sparseIntArray.put(R.id.live_loading_view, 14);
    }

    public FragmentCustomSoundEditBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, B, H));
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 32;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 2;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 128;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 16;
        }
        return true;
    }

    private boolean m(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    private boolean o(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 4;
        }
        return true;
    }

    private boolean p(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 64;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentCustomSoundEditBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f32532r = onClickListener;
        synchronized (this) {
            this.A |= 256;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentCustomSoundEditBinding
    public void e(@Nullable QuickRespViewModel quickRespViewModel) {
        this.f32533s = quickRespViewModel;
        synchronized (this) {
            this.A |= 512;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:257:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010e  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 944
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentCustomSoundEditBindingImpl.executeBindings():void");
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
            this.A = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return j((ObservableBoolean) obj, i12);
            case 1:
                return h((ObservableBoolean) obj, i12);
            case 2:
                return o((ObservableField) obj, i12);
            case 3:
                return m((ObservableField) obj, i12);
            case 4:
                return l((ObservableBoolean) obj, i12);
            case 5:
                return f((ObservableField) obj, i12);
            case 6:
                return p((ObservableField) obj, i12);
            case 7:
                return i((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((QuickRespViewModel) obj);
        }
        return true;
    }

    private FragmentCustomSoundEditBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 8, (TextView) objArr[1], (ImageView) objArr[9], (CameraLoadingView) objArr[14], (ImageView) objArr[8], (RippleLayout) objArr[4], (DrawableEditText) objArr[3], (ImageView) objArr[7], (Toolbar) objArr[11], (TextView) objArr[13], (TextView) objArr[10], (TextView) objArr[12], (TextView) objArr[2]);
        this.f32538z = new a();
        this.A = -1L;
        this.f32520a.setTag(null);
        this.f32521b.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f32534v = frameLayout;
        frameLayout.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.f32535w = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[6];
        this.f32536x = textView2;
        textView2.setTag(null);
        this.f32523d.setTag(null);
        this.f32524e.setTag(null);
        this.f32525f.setTag(null);
        this.f32526g.setTag(null);
        this.f32529o.setTag(null);
        this.f32531q.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
