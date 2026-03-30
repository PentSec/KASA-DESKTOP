package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.ChipGroup;
import com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityLightingEffectDebugBindingImpl extends ActivityLightingEffectDebugBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Q4 = null;

    @Nullable
    private static final SparseIntArray R4;

    @NonNull
    private final TextView A4;

    @NonNull
    private final TextView B4;

    @NonNull
    private final TextView C4;
    private OnStopTrackingTouchImpl D4;
    private InverseBindingListener E4;
    private InverseBindingListener F4;
    private InverseBindingListener G4;
    private InverseBindingListener H4;
    private InverseBindingListener I4;
    private InverseBindingListener J4;
    private InverseBindingListener K4;
    private InverseBindingListener L4;

    @NonNull
    private final LinearLayout M;

    @NonNull
    private final Button M1;
    private InverseBindingListener M4;
    private InverseBindingListener N4;
    private InverseBindingListener O4;

    @NonNull
    private final TextView P;
    private long P4;

    @NonNull
    private final TextView Q;

    @NonNull
    private final LinearLayout V1;

    @NonNull
    private final TextView V2;

    @NonNull
    private final TextView W;

    @NonNull
    private final TextView X;

    @NonNull
    private final TextView Y;

    @NonNull
    private final TextView Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    private final TextView f28104b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28105b2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    private final TextView f28106i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @NonNull
    private final TextView f28107i2;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    @NonNull
    private final TextView f28108m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28109n4;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    @NonNull
    private final Button f28110o4;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    private final TextView f28111p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    private final TextView f28112p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @NonNull
    private final TextView f28113p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    @NonNull
    private final TextView f28114p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    @NonNull
    private final Button f28115p4;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    @NonNull
    private final TextView f28116q4;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28117r4;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    @NonNull
    private final Button f28118s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    @NonNull
    private final TextView f28119t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    @NonNull
    private final Button f28120u4;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NonNull
    private final TextView f28121v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    @NonNull
    private final TextView f28122v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    @NonNull
    private final SeekBar f28123v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    @NonNull
    private final TextView f28124v4;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28125w4;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28126x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @NonNull
    private final TextView f28127x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    @NonNull
    private final Button f28128x4;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @NonNull
    private final Button f28129y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @NonNull
    private final TextView f28130y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    @NonNull
    private final Button f28131y4;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    @NonNull
    private final TextView f28132z4;

    public static class OnStopTrackingTouchImpl implements SeekBarBindingAdapter.OnStopTrackingTouch {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LightingEffectDebugViewModel f28133a;

        public OnStopTrackingTouchImpl a(LightingEffectDebugViewModel lightingEffectDebugViewModel) {
            this.f28133a = lightingEffectDebugViewModel;
            if (lightingEffectDebugViewModel == null) {
                return null;
            }
            return this;
        }

        @Override // androidx.databinding.adapters.SeekBarBindingAdapter.OnStopTrackingTouch
        public void onStopTrackingTouch(SeekBar seekBar) {
            this.f28133a.n0(seekBar);
        }
    }

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int selectedItemPosition = ActivityLightingEffectDebugBindingImpl.this.A.getSelectedItemPosition();
            LightingEffectDebugViewModel lightingEffectDebugViewModel = ActivityLightingEffectDebugBindingImpl.this.L;
            if (lightingEffectDebugViewModel != null) {
                ObservableInt effectType = lightingEffectDebugViewModel.getEffectType();
                if (effectType != null) {
                    effectType.set(selectedItemPosition);
                }
            }
        }
    }

    class b implements InverseBindingListener {
        b() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int selectedItemPosition = ActivityLightingEffectDebugBindingImpl.this.B.getSelectedItemPosition();
            LightingEffectDebugViewModel lightingEffectDebugViewModel = ActivityLightingEffectDebugBindingImpl.this.L;
            if (lightingEffectDebugViewModel != null) {
                ObservableInt observableInt = lightingEffectDebugViewModel.getCom.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect.EXPANSIONSTRATEGY java.lang.String();
                if (observableInt != null) {
                    observableInt.set(selectedItemPosition);
                }
            }
        }
    }

    class c implements InverseBindingListener {
        c() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int progress = ActivityLightingEffectDebugBindingImpl.this.f28123v3.getProgress();
            LightingEffectDebugViewModel lightingEffectDebugViewModel = ActivityLightingEffectDebugBindingImpl.this.L;
            if (lightingEffectDebugViewModel != null) {
                ObservableInt randomSeed = lightingEffectDebugViewModel.getRandomSeed();
                if (randomSeed != null) {
                    randomSeed.set(progress);
                }
            }
        }
    }

    class d implements InverseBindingListener {
        d() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int progress = ActivityLightingEffectDebugBindingImpl.this.f28096q.getProgress();
            LightingEffectDebugViewModel lightingEffectDebugViewModel = ActivityLightingEffectDebugBindingImpl.this.L;
            if (lightingEffectDebugViewModel != null) {
                ObservableInt durationInMillis = lightingEffectDebugViewModel.getDurationInMillis();
                if (durationInMillis != null) {
                    durationInMillis.set(progress);
                }
            }
        }
    }

    class e implements InverseBindingListener {
        e() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int progress = ActivityLightingEffectDebugBindingImpl.this.f28097r.getProgress();
            LightingEffectDebugViewModel lightingEffectDebugViewModel = ActivityLightingEffectDebugBindingImpl.this.L;
            if (lightingEffectDebugViewModel != null) {
                ObservableInt fadeOffInMillis = lightingEffectDebugViewModel.getFadeOffInMillis();
                if (fadeOffInMillis != null) {
                    fadeOffInMillis.set(progress);
                }
            }
        }
    }

    class f implements InverseBindingListener {
        f() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int progress = ActivityLightingEffectDebugBindingImpl.this.f28098s.getProgress();
            LightingEffectDebugViewModel lightingEffectDebugViewModel = ActivityLightingEffectDebugBindingImpl.this.L;
            if (lightingEffectDebugViewModel != null) {
                ObservableInt repeatTimes = lightingEffectDebugViewModel.getRepeatTimes();
                if (repeatTimes != null) {
                    repeatTimes.set(progress);
                }
            }
        }
    }

    class g implements InverseBindingListener {
        g() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int progress = ActivityLightingEffectDebugBindingImpl.this.f28099v.getProgress();
            LightingEffectDebugViewModel lightingEffectDebugViewModel = ActivityLightingEffectDebugBindingImpl.this.L;
            if (lightingEffectDebugViewModel != null) {
                ObservableInt spreadNumber = lightingEffectDebugViewModel.getSpreadNumber();
                if (spreadNumber != null) {
                    spreadNumber.set(progress);
                }
            }
        }
    }

    class h implements InverseBindingListener {
        h() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int progress = ActivityLightingEffectDebugBindingImpl.this.f28100w.getProgress();
            LightingEffectDebugViewModel lightingEffectDebugViewModel = ActivityLightingEffectDebugBindingImpl.this.L;
            if (lightingEffectDebugViewModel != null) {
                ObservableInt transitionInMillis = lightingEffectDebugViewModel.getTransitionInMillis();
                if (transitionInMillis != null) {
                    transitionInMillis.set(progress);
                }
            }
        }
    }

    class i implements InverseBindingListener {
        i() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int progress = ActivityLightingEffectDebugBindingImpl.this.f28101x.getProgress();
            LightingEffectDebugViewModel lightingEffectDebugViewModel = ActivityLightingEffectDebugBindingImpl.this.L;
            if (lightingEffectDebugViewModel != null) {
                ObservableInt transitionRangeEnd = lightingEffectDebugViewModel.getTransitionRangeEnd();
                if (transitionRangeEnd != null) {
                    transitionRangeEnd.set(progress);
                }
            }
        }
    }

    class j implements InverseBindingListener {
        j() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int progress = ActivityLightingEffectDebugBindingImpl.this.f28102y.getProgress();
            LightingEffectDebugViewModel lightingEffectDebugViewModel = ActivityLightingEffectDebugBindingImpl.this.L;
            if (lightingEffectDebugViewModel != null) {
                ObservableInt transitionRangeStart = lightingEffectDebugViewModel.getTransitionRangeStart();
                if (transitionRangeStart != null) {
                    transitionRangeStart.set(progress);
                }
            }
        }
    }

    class k implements InverseBindingListener {
        k() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            int selectedItemPosition = ActivityLightingEffectDebugBindingImpl.this.f28103z.getSelectedItemPosition();
            LightingEffectDebugViewModel lightingEffectDebugViewModel = ActivityLightingEffectDebugBindingImpl.this.L;
            if (lightingEffectDebugViewModel != null) {
                ObservableInt direction = lightingEffectDebugViewModel.getDirection();
                if (direction != null) {
                    direction.set(selectedItemPosition);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R4 = sparseIntArray;
        sparseIntArray.put(R.id.rv_predefined_effects, 61);
        sparseIntArray.put(R.id.tv_filter_params, 62);
        sparseIntArray.put(R.id.chip_group_params, 63);
    }

    public ActivityLightingEffectDebugBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 64, Q4, R4));
    }

    private boolean A(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 16777216;
        }
        return true;
    }

    private boolean B(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 2;
        }
        return true;
    }

    private boolean F(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 67108864;
        }
        return true;
    }

    private boolean G(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 134217728;
        }
        return true;
    }

    private boolean I(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        return true;
    }

    private boolean K(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 128;
        }
        return true;
    }

    private boolean L(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 8589934592L;
        }
        return true;
    }

    private boolean N(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        return true;
    }

    private boolean O(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 4;
        }
        return true;
    }

    private boolean Q(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean R(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 268435456;
        }
        return true;
    }

    private boolean S(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
        }
        return true;
    }

    private boolean W(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean Y(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 536870912;
        }
        return true;
    }

    private boolean Z(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 2147483648L;
        }
        return true;
    }

    private boolean a0(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 4294967296L;
        }
        return true;
    }

    private boolean b0(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 8192;
        }
        return true;
    }

    private boolean c0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean d0(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 8;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 32;
        }
        return true;
    }

    private boolean i(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 16384;
        }
        return true;
    }

    private boolean j(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 16;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 512;
        }
        return true;
    }

    private boolean m(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 8388608;
        }
        return true;
    }

    private boolean p(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 1073741824;
        }
        return true;
    }

    private boolean s(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 256;
        }
        return true;
    }

    private boolean t(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        return true;
    }

    private boolean v(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 33554432;
        }
        return true;
    }

    private boolean w(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean x(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 1;
        }
        return true;
    }

    private boolean y(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P4 |= 64;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityLightingEffectDebugBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.I = onClickListener;
        synchronized (this) {
            this.P4 |= 17179869184L;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityLightingEffectDebugBinding
    public void e(@Nullable LightingEffectDebugViewModel lightingEffectDebugViewModel) {
        this.L = lightingEffectDebugViewModel;
        synchronized (this) {
            this.P4 |= 34359738368L;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018c  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 2771
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityLightingEffectDebugBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.P4 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.P4 = 68719476736L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return x((ObservableInt) obj, i12);
            case 1:
                return B((ObservableInt) obj, i12);
            case 2:
                return O((ObservableInt) obj, i12);
            case 3:
                return d0((ObservableBoolean) obj, i12);
            case 4:
                return j((ObservableInt) obj, i12);
            case 5:
                return h((ObservableBoolean) obj, i12);
            case 6:
                return y((ObservableBoolean) obj, i12);
            case 7:
                return K((ObservableBoolean) obj, i12);
            case 8:
                return s((ObservableField) obj, i12);
            case 9:
                return l((ObservableBoolean) obj, i12);
            case 10:
                return W((ObservableInt) obj, i12);
            case 11:
                return Q((ObservableInt) obj, i12);
            case 12:
                return t((ObservableInt) obj, i12);
            case 13:
                return b0((ObservableInt) obj, i12);
            case 14:
                return i((ObservableInt) obj, i12);
            case 15:
                return c0((ObservableBoolean) obj, i12);
            case 16:
                return w((ObservableBoolean) obj, i12);
            case 17:
                return p((ObservableInt) obj, i12);
            case 18:
                return m((ObservableInt) obj, i12);
            case 19:
                return N((ObservableBoolean) obj, i12);
            case 20:
                return I((ObservableInt) obj, i12);
            case 21:
                return S((ObservableBoolean) obj, i12);
            case 22:
                return u((ObservableBoolean) obj, i12);
            case 23:
                return o((ObservableBoolean) obj, i12);
            case 24:
                return A((ObservableInt) obj, i12);
            case 25:
                return v((ObservableInt) obj, i12);
            case 26:
                return F((ObservableBoolean) obj, i12);
            case 27:
                return G((ObservableBoolean) obj, i12);
            case 28:
                return R((ObservableBoolean) obj, i12);
            case 29:
                return Y((ObservableBoolean) obj, i12);
            case 30:
                return q((ObservableBoolean) obj, i12);
            case 31:
                return Z((ObservableInt) obj, i12);
            case 32:
                return a0((ObservableInt) obj, i12);
            case 33:
                return L((ObservableInt) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((LightingEffectDebugViewModel) obj);
        }
        return true;
    }

    private ActivityLightingEffectDebugBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 34, (Button) objArr[56], (Button) objArr[46], (Button) objArr[38], (Button) objArr[60], (Button) objArr[20], (Button) objArr[51], (ChipGroup) objArr[63], (RecyclerView) objArr[37], (RecyclerView) objArr[59], (RecyclerView) objArr[61], (RecyclerView) objArr[19], (SeekBar) objArr[16], (SeekBar) objArr[34], (SeekBar) objArr[6], (SeekBar) objArr[23], (SeekBar) objArr[13], (SeekBar) objArr[31], (SeekBar) objArr[29], (AppCompatSpinner) objArr[8], (AppCompatSpinner) objArr[3], (AppCompatSpinner) objArr[10], (TextView) objArr[62]);
        this.E4 = new c();
        this.F4 = new d();
        this.G4 = new e();
        this.H4 = new f();
        this.I4 = new g();
        this.J4 = new h();
        this.K4 = new i();
        this.L4 = new j();
        this.M4 = new k();
        this.N4 = new a();
        this.O4 = new b();
        this.P4 = -1L;
        this.f28085a.setTag(null);
        this.f28086b.setTag(null);
        this.f28087c.setTag(null);
        this.f28088d.setTag(null);
        this.f28089e.setTag(null);
        this.f28090f.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.M = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.P = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[11];
        this.Q = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[12];
        this.W = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArr[14];
        this.X = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArr[15];
        this.Y = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArr[17];
        this.Z = textView6;
        textView6.setTag(null);
        TextView textView7 = (TextView) objArr[18];
        this.f28111p0 = textView7;
        textView7.setTag(null);
        TextView textView8 = (TextView) objArr[2];
        this.f28104b1 = textView8;
        textView8.setTag(null);
        TextView textView9 = (TextView) objArr[21];
        this.f28106i1 = textView9;
        textView9.setTag(null);
        TextView textView10 = (TextView) objArr[22];
        this.f28112p1 = textView10;
        textView10.setTag(null);
        TextView textView11 = (TextView) objArr[24];
        this.f28121v1 = textView11;
        textView11.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[25];
        this.f28126x1 = linearLayout2;
        linearLayout2.setTag(null);
        Button button = (Button) objArr[26];
        this.f28129y1 = button;
        button.setTag(null);
        Button button2 = (Button) objArr[27];
        this.M1 = button2;
        button2.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArr[28];
        this.V1 = linearLayout3;
        linearLayout3.setTag(null);
        LinearLayout linearLayout4 = (LinearLayout) objArr[30];
        this.f28105b2 = linearLayout4;
        linearLayout4.setTag(null);
        TextView textView12 = (TextView) objArr[32];
        this.f28107i2 = textView12;
        textView12.setTag(null);
        TextView textView13 = (TextView) objArr[33];
        this.f28113p2 = textView13;
        textView13.setTag(null);
        TextView textView14 = (TextView) objArr[35];
        this.f28122v2 = textView14;
        textView14.setTag(null);
        TextView textView15 = (TextView) objArr[36];
        this.f28127x2 = textView15;
        textView15.setTag(null);
        TextView textView16 = (TextView) objArr[39];
        this.f28130y2 = textView16;
        textView16.setTag(null);
        TextView textView17 = (TextView) objArr[4];
        this.V2 = textView17;
        textView17.setTag(null);
        TextView textView18 = (TextView) objArr[40];
        this.f28114p3 = textView18;
        textView18.setTag(null);
        SeekBar seekBar = (SeekBar) objArr[41];
        this.f28123v3 = seekBar;
        seekBar.setTag(null);
        TextView textView19 = (TextView) objArr[42];
        this.f28108m4 = textView19;
        textView19.setTag(null);
        LinearLayout linearLayout5 = (LinearLayout) objArr[43];
        this.f28109n4 = linearLayout5;
        linearLayout5.setTag(null);
        Button button3 = (Button) objArr[44];
        this.f28110o4 = button3;
        button3.setTag(null);
        Button button4 = (Button) objArr[45];
        this.f28115p4 = button4;
        button4.setTag(null);
        TextView textView20 = (TextView) objArr[47];
        this.f28116q4 = textView20;
        textView20.setTag(null);
        LinearLayout linearLayout6 = (LinearLayout) objArr[48];
        this.f28117r4 = linearLayout6;
        linearLayout6.setTag(null);
        Button button5 = (Button) objArr[49];
        this.f28118s4 = button5;
        button5.setTag(null);
        TextView textView21 = (TextView) objArr[5];
        this.f28119t4 = textView21;
        textView21.setTag(null);
        Button button6 = (Button) objArr[50];
        this.f28120u4 = button6;
        button6.setTag(null);
        TextView textView22 = (TextView) objArr[52];
        this.f28124v4 = textView22;
        textView22.setTag(null);
        LinearLayout linearLayout7 = (LinearLayout) objArr[53];
        this.f28125w4 = linearLayout7;
        linearLayout7.setTag(null);
        Button button7 = (Button) objArr[54];
        this.f28128x4 = button7;
        button7.setTag(null);
        Button button8 = (Button) objArr[55];
        this.f28131y4 = button8;
        button8.setTag(null);
        TextView textView23 = (TextView) objArr[57];
        this.f28132z4 = textView23;
        textView23.setTag(null);
        TextView textView24 = (TextView) objArr[58];
        this.A4 = textView24;
        textView24.setTag(null);
        TextView textView25 = (TextView) objArr[7];
        this.B4 = textView25;
        textView25.setTag(null);
        TextView textView26 = (TextView) objArr[9];
        this.C4 = textView26;
        textView26.setTag(null);
        this.f28092i.setTag(null);
        this.f28093k.setTag(null);
        this.f28095p.setTag(null);
        this.f28096q.setTag(null);
        this.f28097r.setTag(null);
        this.f28098s.setTag(null);
        this.f28099v.setTag(null);
        this.f28100w.setTag(null);
        this.f28101x.setTag(null);
        this.f28102y.setTag(null);
        this.f28103z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
