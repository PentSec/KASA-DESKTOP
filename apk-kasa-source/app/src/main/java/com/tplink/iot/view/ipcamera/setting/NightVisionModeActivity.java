package com.tplink.iot.view.ipcamera.setting;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityNightVisionModeBinding;
import com.tplink.iot.view.ipcamera.setting.battery.BatteryPowerSaveSettingActivity;
import com.tplink.iot.view.ipcamera.setting.detection.DetectionSettingActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtapocameranetwork.model.DnSwitchMode;
import com.tplink.libtapocameranetwork.model.InfLampType;
import com.tplink.libtapocameranetwork.model.NightVisionModeType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: NightVisionModeActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 42\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b2\u00103J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0003J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0012\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\f\u001a\u00020\u0002H\u0014J\b\u0010\r\u001a\u00020\u0002H\u0014R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0010R\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010R\u0014\u0010\u001f\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u0010R\u0014\u0010!\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010\u0010R\u0014\u0010#\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010\u0010R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010\u0010R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00065"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/NightVisionModeActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "hi", "fi", "initData", "initView", "Jh", "Uh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onStart", "onDestroy", "", "a", "Ljava/lang/String;", "NIGHT_VISION_MODE_FULL_COLOR_MODE", "b", "WHITE_LAMP_NIGHT_VISION", "c", "NIGHT_VISION_MODE_SMART_MODE", "d", "NIGHT_VISION_MODE_INFRARED_MODE", "e", "NIGHT_VISION_MODE_STARLIGHT", "f", "NIGHT_VISION_MODE_DOORBELL", "g", "NORMAL", "i", "NIGHT_NIGHT_VISION_DISTANCE_NEAR", "k", "NIGHT_NIGHT_VISION_DISTANCE_MEDIUM", "o", "NIGHT_NIGHT_VISION_DISTANCE_FAR", "Lcom/tplink/iot/viewmodel/ipcamera/setting/NightVisionModeViewModel;", "p", "Lcom/tplink/iot/viewmodel/ipcamera/setting/NightVisionModeViewModel;", "mViewModel", "Lcom/tplink/iot/databinding/ActivityNightVisionModeBinding;", "q", "Lcom/tplink/iot/databinding/ActivityNightVisionModeBinding;", "mBinding", "r", "mDeviceIdMD5", "Lio/reactivex/disposables/a;", "s", "Lio/reactivex/disposables/a;", "compositeDisposable", "<init>", "()V", "w", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NightVisionModeActivity extends BaseActivity {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private NightVisionModeViewModel mViewModel;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ActivityNightVisionModeBinding mBinding;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f53552v = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_VISION_MODE_FULL_COLOR_MODE = "full_color_mode";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String WHITE_LAMP_NIGHT_VISION = "wtl_night_vision";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_VISION_MODE_SMART_MODE = "md_night_vision";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_VISION_MODE_INFRARED_MODE = "inf_night_vision";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_VISION_MODE_STARLIGHT = "starLight";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_VISION_MODE_DOORBELL = "dbl_night_vision";

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String NORMAL = "normal";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_NIGHT_VISION_DISTANCE_NEAR = "near";

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_NIGHT_VISION_DISTANCE_MEDIUM = "medium";

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final String NIGHT_NIGHT_VISION_DISTANCE_FAR = "far";

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.NightVisionModeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NightVisionModeActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/NightVisionModeActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            context.startActivity(new Intent(context, (Class<?>) NightVisionModeActivity.class).putExtra("device_id_md5", deviceIdMD5));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: NightVisionModeActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/ipcamera/setting/NightVisionModeActivity$b", "Lcom/tplink/iot/widget/SmoothSeekbar$b;", "", "visibleProgress", "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SmoothSeekbar.b {
        b() {
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void a(int i11) {
            NightVisionModeViewModel nightVisionModeViewModel = NightVisionModeActivity.this.mViewModel;
            NightVisionModeViewModel nightVisionModeViewModel2 = null;
            if (nightVisionModeViewModel == null) {
                kotlin.jvm.internal.j.y("mViewModel");
                nightVisionModeViewModel = null;
            }
            MutableLiveData<Integer> mutableLiveDataV0 = nightVisionModeViewModel.V0();
            NightVisionModeViewModel nightVisionModeViewModel3 = NightVisionModeActivity.this.mViewModel;
            if (nightVisionModeViewModel3 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
            } else {
                nightVisionModeViewModel2 = nightVisionModeViewModel3;
            }
            mutableLiveDataV0.postValue(Integer.valueOf(nightVisionModeViewModel2.C0(Integer.valueOf(i11))));
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        @SuppressLint({"CheckResult"})
        public void b(int i11) {
            NightVisionModeViewModel nightVisionModeViewModel = NightVisionModeActivity.this.mViewModel;
            NightVisionModeViewModel nightVisionModeViewModel2 = null;
            if (nightVisionModeViewModel == null) {
                kotlin.jvm.internal.j.y("mViewModel");
                nightVisionModeViewModel = null;
            }
            int iC0 = nightVisionModeViewModel.C0(Integer.valueOf(i11));
            if (iC0 == 1) {
                String str = NightVisionModeActivity.this.mDeviceIdMD5;
                if (str == null) {
                    kotlin.jvm.internal.j.y("mDeviceIdMD5");
                    str = null;
                }
                uo.h.j(str, NightVisionModeActivity.this.NIGHT_VISION_MODE_INFRARED_MODE, NightVisionModeActivity.this.NIGHT_NIGHT_VISION_DISTANCE_NEAR);
            } else if (iC0 == 3) {
                String str2 = NightVisionModeActivity.this.mDeviceIdMD5;
                if (str2 == null) {
                    kotlin.jvm.internal.j.y("mDeviceIdMD5");
                    str2 = null;
                }
                uo.h.j(str2, NightVisionModeActivity.this.NIGHT_VISION_MODE_INFRARED_MODE, NightVisionModeActivity.this.NIGHT_NIGHT_VISION_DISTANCE_MEDIUM);
            } else if (iC0 == 5) {
                String str3 = NightVisionModeActivity.this.mDeviceIdMD5;
                if (str3 == null) {
                    kotlin.jvm.internal.j.y("mDeviceIdMD5");
                    str3 = null;
                }
                uo.h.j(str3, NightVisionModeActivity.this.NIGHT_VISION_MODE_INFRARED_MODE, NightVisionModeActivity.this.NIGHT_NIGHT_VISION_DISTANCE_FAR);
            }
            NightVisionModeViewModel nightVisionModeViewModel3 = NightVisionModeActivity.this.mViewModel;
            if (nightVisionModeViewModel3 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
            } else {
                nightVisionModeViewModel2 = nightVisionModeViewModel3;
            }
            nightVisionModeViewModel2.E1(iC0);
        }
    }

    @SuppressLint({"CheckResult"})
    private final void Jh() {
        ActivityNightVisionModeBinding activityNightVisionModeBinding = this.mBinding;
        ActivityNightVisionModeBinding activityNightVisionModeBinding2 = null;
        if (activityNightVisionModeBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityNightVisionModeBinding = null;
        }
        activityNightVisionModeBinding.L.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.r8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NightVisionModeActivity.Ph(this.f54632a, view);
            }
        });
        activityNightVisionModeBinding.M.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.s8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NightVisionModeActivity.Qh(this.f54684a, view);
            }
        });
        activityNightVisionModeBinding.W.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.t8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NightVisionModeActivity.Rh(this.f54700a, view);
            }
        });
        activityNightVisionModeBinding.I.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.u8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NightVisionModeActivity.Sh(this.f54752a, view);
            }
        });
        activityNightVisionModeBinding.Z.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.v8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NightVisionModeActivity.Th(this.f54768a, view);
            }
        });
        activityNightVisionModeBinding.Y.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.w8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NightVisionModeActivity.Kh(this.f54798a, view);
            }
        });
        activityNightVisionModeBinding.f28407c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.x8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NightVisionModeActivity.Lh(this.f54815a, view);
            }
        });
        activityNightVisionModeBinding.f28420p1.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.y8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NightVisionModeActivity.Mh(this.f54830a, view);
            }
        });
        activityNightVisionModeBinding.f28405b1.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.z8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NightVisionModeActivity.Nh(this.f54842a, view);
            }
        });
        activityNightVisionModeBinding.f28409e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.b9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NightVisionModeActivity.Oh(this.f54100a, view);
            }
        });
        ActivityNightVisionModeBinding activityNightVisionModeBinding3 = this.mBinding;
        if (activityNightVisionModeBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityNightVisionModeBinding2 = activityNightVisionModeBinding3;
        }
        activityNightVisionModeBinding2.f28435y1.setVisibleProgressListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(NightVisionModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        NightVisionModeViewModel nightVisionModeViewModel = this$0.mViewModel;
        NightVisionModeViewModel nightVisionModeViewModel2 = null;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel = null;
        }
        String str = nightVisionModeViewModel.getLampTypeFar().get() ? this$0.NIGHT_NIGHT_VISION_DISTANCE_FAR : this$0.NIGHT_NIGHT_VISION_DISTANCE_NEAR;
        String str2 = this$0.mDeviceIdMD5;
        if (str2 == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str2 = null;
        }
        uo.h.j(str2, this$0.NIGHT_VISION_MODE_STARLIGHT, str);
        NightVisionModeViewModel nightVisionModeViewModel3 = this$0.mViewModel;
        if (nightVisionModeViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            nightVisionModeViewModel2 = nightVisionModeViewModel3;
        }
        nightVisionModeViewModel2.z1(DnSwitchMode.STAR_LIGHT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(NightVisionModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String str = this$0.mDeviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        DetectionSettingActivity.sh(this$0, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(NightVisionModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Intent intent = new Intent(this$0, (Class<?>) BatteryPowerSaveSettingActivity.class);
        String str = this$0.mDeviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        intent.putExtra("device_id_md5", str);
        this$0.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(NightVisionModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        NightVisionModeViewModel nightVisionModeViewModel = this$0.mViewModel;
        NightVisionModeViewModel nightVisionModeViewModel2 = null;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel = null;
        }
        String str = g80.i.j(nightVisionModeViewModel.b1()) ? this$0.NIGHT_VISION_MODE_STARLIGHT : this$0.NIGHT_VISION_MODE_INFRARED_MODE;
        String str2 = this$0.mDeviceIdMD5;
        if (str2 == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str2 = null;
        }
        uo.h.j(str2, str, this$0.NIGHT_NIGHT_VISION_DISTANCE_NEAR);
        NightVisionModeViewModel nightVisionModeViewModel3 = this$0.mViewModel;
        if (nightVisionModeViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            nightVisionModeViewModel2 = nightVisionModeViewModel3;
        }
        nightVisionModeViewModel2.J1(InfLampType.NEAR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(NightVisionModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        NightVisionModeViewModel nightVisionModeViewModel = this$0.mViewModel;
        NightVisionModeViewModel nightVisionModeViewModel2 = null;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel = null;
        }
        String str = g80.i.j(nightVisionModeViewModel.b1()) ? this$0.NIGHT_VISION_MODE_STARLIGHT : this$0.NIGHT_VISION_MODE_INFRARED_MODE;
        String str2 = this$0.mDeviceIdMD5;
        if (str2 == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str2 = null;
        }
        uo.h.j(str2, str, this$0.NIGHT_NIGHT_VISION_DISTANCE_FAR);
        NightVisionModeViewModel nightVisionModeViewModel3 = this$0.mViewModel;
        if (nightVisionModeViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            nightVisionModeViewModel2 = nightVisionModeViewModel3;
        }
        nightVisionModeViewModel2.J1(InfLampType.FAR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(NightVisionModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String str = this$0.mDeviceIdMD5;
        NightVisionModeViewModel nightVisionModeViewModel = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        uo.h.j(str, this$0.NIGHT_VISION_MODE_FULL_COLOR_MODE, null);
        NightVisionModeViewModel nightVisionModeViewModel2 = this$0.mViewModel;
        if (nightVisionModeViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            nightVisionModeViewModel = nightVisionModeViewModel2;
        }
        nightVisionModeViewModel.O1(NightVisionModeType.FULL_COLOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(NightVisionModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        NightVisionModeViewModel nightVisionModeViewModel = this$0.mViewModel;
        NightVisionModeViewModel nightVisionModeViewModel2 = null;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel = null;
        }
        int iIntValue = ((Integer) g80.i.f(nightVisionModeViewModel.k0(), 1)).intValue();
        String str = iIntValue != 3 ? iIntValue != 5 ? this$0.NIGHT_NIGHT_VISION_DISTANCE_NEAR : this$0.NIGHT_NIGHT_VISION_DISTANCE_FAR : this$0.NIGHT_NIGHT_VISION_DISTANCE_MEDIUM;
        String str2 = this$0.mDeviceIdMD5;
        if (str2 == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str2 = null;
        }
        uo.h.j(str2, this$0.NIGHT_VISION_MODE_INFRARED_MODE, str);
        NightVisionModeViewModel nightVisionModeViewModel3 = this$0.mViewModel;
        if (nightVisionModeViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            nightVisionModeViewModel2 = nightVisionModeViewModel3;
        }
        nightVisionModeViewModel2.O1(NightVisionModeType.INFRARED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(NightVisionModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String str = this$0.mDeviceIdMD5;
        NightVisionModeViewModel nightVisionModeViewModel = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        uo.h.j(str, this$0.NIGHT_VISION_MODE_SMART_MODE, null);
        NightVisionModeViewModel nightVisionModeViewModel2 = this$0.mViewModel;
        if (nightVisionModeViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            nightVisionModeViewModel = nightVisionModeViewModel2;
        }
        nightVisionModeViewModel.O1(NightVisionModeType.SMART);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(NightVisionModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String str = this$0.mDeviceIdMD5;
        NightVisionModeViewModel nightVisionModeViewModel = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        uo.h.j(str, this$0.NIGHT_VISION_MODE_DOORBELL, null);
        NightVisionModeViewModel nightVisionModeViewModel2 = this$0.mViewModel;
        if (nightVisionModeViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            nightVisionModeViewModel = nightVisionModeViewModel2;
        }
        nightVisionModeViewModel.O1(NightVisionModeType.DOORBELL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Th(NightVisionModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        NightVisionModeViewModel nightVisionModeViewModel = this$0.mViewModel;
        NightVisionModeViewModel nightVisionModeViewModel2 = null;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel = null;
        }
        String str = nightVisionModeViewModel.getLampTypeFar().get() ? this$0.NIGHT_NIGHT_VISION_DISTANCE_FAR : this$0.NIGHT_NIGHT_VISION_DISTANCE_NEAR;
        String str2 = this$0.mDeviceIdMD5;
        if (str2 == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str2 = null;
        }
        uo.h.j(str2, this$0.NIGHT_VISION_MODE_INFRARED_MODE, str);
        NightVisionModeViewModel nightVisionModeViewModel3 = this$0.mViewModel;
        if (nightVisionModeViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            nightVisionModeViewModel2 = nightVisionModeViewModel3;
        }
        nightVisionModeViewModel2.z1(DnSwitchMode.NORMAL);
    }

    private final void Uh() {
        NightVisionModeViewModel nightVisionModeViewModel = this.mViewModel;
        NightVisionModeViewModel nightVisionModeViewModel2 = null;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel = null;
        }
        MutableLiveData<Boolean> mutableLiveDataQ1 = nightVisionModeViewModel.q1();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.NightVisionModeActivity$initObserver$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    ((CameraLoadingView) this.this$0._$_findCachedViewById(oo.a.live_loading_view)).b();
                } else {
                    ((CameraLoadingView) this.this$0._$_findCachedViewById(oo.a.live_loading_view)).a();
                }
            }
        };
        mutableLiveDataQ1.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.p8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NightVisionModeActivity.Vh(lVar, obj);
            }
        });
        NightVisionModeViewModel nightVisionModeViewModel3 = this.mViewModel;
        if (nightVisionModeViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel3 = null;
        }
        MutableLiveData<Boolean> mutableLiveDataQ12 = nightVisionModeViewModel3.q1();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.NightVisionModeActivity$initObserver$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                ActivityNightVisionModeBinding activityNightVisionModeBinding = null;
                if (it.booleanValue()) {
                    ActivityNightVisionModeBinding activityNightVisionModeBinding2 = this.this$0.mBinding;
                    if (activityNightVisionModeBinding2 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                    } else {
                        activityNightVisionModeBinding = activityNightVisionModeBinding2;
                    }
                    activityNightVisionModeBinding.B.b();
                    return;
                }
                ActivityNightVisionModeBinding activityNightVisionModeBinding3 = this.this$0.mBinding;
                if (activityNightVisionModeBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityNightVisionModeBinding = activityNightVisionModeBinding3;
                }
                activityNightVisionModeBinding.B.a();
            }
        };
        mutableLiveDataQ12.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.a9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NightVisionModeActivity.Wh(lVar2, obj);
            }
        });
        NightVisionModeViewModel nightVisionModeViewModel4 = this.mViewModel;
        if (nightVisionModeViewModel4 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel4 = null;
        }
        MutableLiveData<Boolean> mutableLiveDataX0 = nightVisionModeViewModel4.x0();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.NightVisionModeActivity$initObserver$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    TSnackbar.x(this.this$0, R.string.general_failed, 0).O();
                }
            }
        };
        mutableLiveDataX0.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.d9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NightVisionModeActivity.Xh(lVar3, obj);
            }
        });
        NightVisionModeViewModel nightVisionModeViewModel5 = this.mViewModel;
        if (nightVisionModeViewModel5 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel5 = null;
        }
        MediatorLiveData<NightVisionModeType> mediatorLiveDataW0 = nightVisionModeViewModel5.W0();
        final yf0.l<NightVisionModeType, pf0.j> lVar4 = new yf0.l<NightVisionModeType, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.NightVisionModeActivity$initObserver$4

            /* JADX INFO: compiled from: NightVisionModeActivity.kt */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            public /* synthetic */ class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f53554a;

                static {
                    int[] iArr = new int[NightVisionModeType.values().length];
                    try {
                        iArr[NightVisionModeType.FULL_COLOR.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[NightVisionModeType.SMART.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[NightVisionModeType.INFRARED.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[NightVisionModeType.DOORBELL.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f53554a = iArr;
                }
            }

            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(NightVisionModeType nightVisionModeType) {
                invoke2(nightVisionModeType);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(NightVisionModeType nightVisionModeType) {
                if (nightVisionModeType != null) {
                    NightVisionModeActivity nightVisionModeActivity = this.this$0;
                    int i11 = a.f53554a[nightVisionModeType.ordinal()];
                    NightVisionModeViewModel nightVisionModeViewModel6 = null;
                    if (i11 == 1) {
                        NightVisionModeViewModel nightVisionModeViewModel7 = nightVisionModeActivity.mViewModel;
                        if (nightVisionModeViewModel7 == null) {
                            kotlin.jvm.internal.j.y("mViewModel");
                            nightVisionModeViewModel7 = null;
                        }
                        nightVisionModeViewModel7.y1(NightVisionModeType.FULL_COLOR);
                        ((Group) nightVisionModeActivity._$_findCachedViewById(oo.a.gp_normal_whitelamp_camera)).setVisibility(8);
                        ImageView imageView = (ImageView) nightVisionModeActivity._$_findCachedViewById(oo.a.iv_night_vision);
                        NightVisionModeViewModel nightVisionModeViewModel8 = nightVisionModeActivity.mViewModel;
                        if (nightVisionModeViewModel8 == null) {
                            kotlin.jvm.internal.j.y("mViewModel");
                            nightVisionModeViewModel8 = null;
                        }
                        imageView.setBackgroundResource(nightVisionModeViewModel8.m0());
                        ((RelativeLayout) nightVisionModeActivity._$_findCachedViewById(oo.a.power_save_mode_night_mode_tip)).setVisibility(8);
                        NightVisionModeViewModel nightVisionModeViewModel9 = nightVisionModeActivity.mViewModel;
                        if (nightVisionModeViewModel9 == null) {
                            kotlin.jvm.internal.j.y("mViewModel");
                        } else {
                            nightVisionModeViewModel6 = nightVisionModeViewModel9;
                        }
                        nightVisionModeViewModel6.a1().postValue(Boolean.TRUE);
                        return;
                    }
                    if (i11 == 2) {
                        NightVisionModeViewModel nightVisionModeViewModel10 = nightVisionModeActivity.mViewModel;
                        if (nightVisionModeViewModel10 == null) {
                            kotlin.jvm.internal.j.y("mViewModel");
                            nightVisionModeViewModel10 = null;
                        }
                        nightVisionModeViewModel10.y1(NightVisionModeType.SMART);
                        ((Group) nightVisionModeActivity._$_findCachedViewById(oo.a.gp_normal_whitelamp_camera)).setVisibility(8);
                        ((RelativeLayout) nightVisionModeActivity._$_findCachedViewById(oo.a.power_save_mode_night_mode_tip)).setVisibility(8);
                        ImageView imageView2 = (ImageView) nightVisionModeActivity._$_findCachedViewById(oo.a.iv_night_vision);
                        NightVisionModeViewModel nightVisionModeViewModel11 = nightVisionModeActivity.mViewModel;
                        if (nightVisionModeViewModel11 == null) {
                            kotlin.jvm.internal.j.y("mViewModel");
                            nightVisionModeViewModel11 = null;
                        }
                        imageView2.setBackgroundResource(nightVisionModeViewModel11.X0());
                        NightVisionModeViewModel nightVisionModeViewModel12 = nightVisionModeActivity.mViewModel;
                        if (nightVisionModeViewModel12 == null) {
                            kotlin.jvm.internal.j.y("mViewModel");
                        } else {
                            nightVisionModeViewModel6 = nightVisionModeViewModel12;
                        }
                        nightVisionModeViewModel6.t1();
                        return;
                    }
                    if (i11 != 3) {
                        if (i11 != 4) {
                            return;
                        }
                        NightVisionModeViewModel nightVisionModeViewModel13 = nightVisionModeActivity.mViewModel;
                        if (nightVisionModeViewModel13 == null) {
                            kotlin.jvm.internal.j.y("mViewModel");
                            nightVisionModeViewModel13 = null;
                        }
                        nightVisionModeViewModel13.y1(NightVisionModeType.DOORBELL);
                        ((Group) nightVisionModeActivity._$_findCachedViewById(oo.a.gp_normal_whitelamp_camera)).setVisibility(8);
                        ((RelativeLayout) nightVisionModeActivity._$_findCachedViewById(oo.a.power_save_mode_night_mode_tip)).setVisibility(8);
                        ((ImageView) nightVisionModeActivity._$_findCachedViewById(oo.a.iv_night_vision)).setBackgroundResource(R.mipmap.doorbell_night_vision_image);
                        NightVisionModeViewModel nightVisionModeViewModel14 = nightVisionModeActivity.mViewModel;
                        if (nightVisionModeViewModel14 == null) {
                            kotlin.jvm.internal.j.y("mViewModel");
                        } else {
                            nightVisionModeViewModel6 = nightVisionModeViewModel14;
                        }
                        nightVisionModeViewModel6.a1().postValue(Boolean.TRUE);
                        return;
                    }
                    NightVisionModeViewModel nightVisionModeViewModel15 = nightVisionModeActivity.mViewModel;
                    if (nightVisionModeViewModel15 == null) {
                        kotlin.jvm.internal.j.y("mViewModel");
                        nightVisionModeViewModel15 = null;
                    }
                    nightVisionModeViewModel15.y1(NightVisionModeType.INFRARED);
                    Group group = (Group) nightVisionModeActivity._$_findCachedViewById(oo.a.gp_normal_whitelamp_camera);
                    NightVisionModeViewModel nightVisionModeViewModel16 = nightVisionModeActivity.mViewModel;
                    if (nightVisionModeViewModel16 == null) {
                        kotlin.jvm.internal.j.y("mViewModel");
                        nightVisionModeViewModel16 = null;
                    }
                    group.setVisibility(org.apache.commons.lang.b.d(nightVisionModeViewModel16.d1().getValue()) ? 0 : 8);
                    NightVisionModeViewModel nightVisionModeViewModel17 = nightVisionModeActivity.mViewModel;
                    if (nightVisionModeViewModel17 == null) {
                        kotlin.jvm.internal.j.y("mViewModel");
                        nightVisionModeViewModel17 = null;
                    }
                    if (nightVisionModeViewModel17.p1()) {
                        ActivityNightVisionModeBinding activityNightVisionModeBinding = nightVisionModeActivity.mBinding;
                        if (activityNightVisionModeBinding == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityNightVisionModeBinding = null;
                        }
                        activityNightVisionModeBinding.f28435y1.setEnabled(false);
                        ActivityNightVisionModeBinding activityNightVisionModeBinding2 = nightVisionModeActivity.mBinding;
                        if (activityNightVisionModeBinding2 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityNightVisionModeBinding2 = null;
                        }
                        activityNightVisionModeBinding2.f28420p1.setVisibility(0);
                    } else {
                        ActivityNightVisionModeBinding activityNightVisionModeBinding3 = nightVisionModeActivity.mBinding;
                        if (activityNightVisionModeBinding3 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityNightVisionModeBinding3 = null;
                        }
                        activityNightVisionModeBinding3.f28435y1.setEnabled(true);
                        ActivityNightVisionModeBinding activityNightVisionModeBinding4 = nightVisionModeActivity.mBinding;
                        if (activityNightVisionModeBinding4 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                            activityNightVisionModeBinding4 = null;
                        }
                        activityNightVisionModeBinding4.f28420p1.setVisibility(8);
                    }
                    ImageView imageView3 = (ImageView) nightVisionModeActivity._$_findCachedViewById(oo.a.iv_night_vision);
                    NightVisionModeViewModel nightVisionModeViewModel18 = nightVisionModeActivity.mViewModel;
                    if (nightVisionModeViewModel18 == null) {
                        kotlin.jvm.internal.j.y("mViewModel");
                        nightVisionModeViewModel18 = null;
                    }
                    imageView3.setBackgroundResource(nightVisionModeViewModel18.l0());
                    NightVisionModeViewModel nightVisionModeViewModel19 = nightVisionModeActivity.mViewModel;
                    if (nightVisionModeViewModel19 == null) {
                        kotlin.jvm.internal.j.y("mViewModel");
                    } else {
                        nightVisionModeViewModel6 = nightVisionModeViewModel19;
                    }
                    nightVisionModeViewModel6.a1().postValue(Boolean.TRUE);
                }
            }
        };
        mediatorLiveDataW0.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.e9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NightVisionModeActivity.Yh(lVar4, obj);
            }
        });
        NightVisionModeViewModel nightVisionModeViewModel6 = this.mViewModel;
        if (nightVisionModeViewModel6 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel6 = null;
        }
        MediatorLiveData<List<NightVisionModeType>> mediatorLiveDataP0 = nightVisionModeViewModel6.P0();
        final yf0.l<List<? extends NightVisionModeType>, pf0.j> lVar5 = new yf0.l<List<? extends NightVisionModeType>, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.NightVisionModeActivity$initObserver$5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends NightVisionModeType> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends NightVisionModeType> list) {
                if (list != null) {
                    NightVisionModeActivity nightVisionModeActivity = this.this$0;
                    if (list.contains(NightVisionModeType.INFRARED)) {
                        ((LinearLayout) nightVisionModeActivity._$_findCachedViewById(oo.a.ll_infrared)).setVisibility(0);
                    }
                    if (list.contains(NightVisionModeType.SMART)) {
                        ((LinearLayout) nightVisionModeActivity._$_findCachedViewById(oo.a.ll_smart)).setVisibility(0);
                    }
                    if (list.contains(NightVisionModeType.FULL_COLOR)) {
                        ((LinearLayout) nightVisionModeActivity._$_findCachedViewById(oo.a.ll_full_color)).setVisibility(0);
                    }
                    if (list.contains(NightVisionModeType.DOORBELL)) {
                        ((LinearLayout) nightVisionModeActivity._$_findCachedViewById(oo.a.ll_doorbell)).setVisibility(0);
                    }
                }
            }
        };
        mediatorLiveDataP0.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.f9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NightVisionModeActivity.Zh(lVar5, obj);
            }
        });
        NightVisionModeViewModel nightVisionModeViewModel7 = this.mViewModel;
        if (nightVisionModeViewModel7 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel7 = null;
        }
        MutableLiveData<Boolean> mutableLiveDataB1 = nightVisionModeViewModel7.b1();
        final yf0.l<Boolean, pf0.j> lVar6 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.NightVisionModeActivity$initObserver$6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                ActivityNightVisionModeBinding activityNightVisionModeBinding = this.this$0.mBinding;
                if (activityNightVisionModeBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityNightVisionModeBinding = null;
                }
                activityNightVisionModeBinding.f28431x.setBackgroundResource(R.mipmap.star_light_image);
            }
        };
        mutableLiveDataB1.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.g9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NightVisionModeActivity.ai(lVar6, obj);
            }
        });
        NightVisionModeViewModel nightVisionModeViewModel8 = this.mViewModel;
        if (nightVisionModeViewModel8 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel8 = null;
        }
        MutableLiveData<Boolean> mutableLiveDataX02 = nightVisionModeViewModel8.x0();
        final yf0.l<Boolean, pf0.j> lVar7 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.NightVisionModeActivity$initObserver$7
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    if (com.tplink.libbaseui.base.utils.g0.g(this.this$0)) {
                        TSnackbar.x(this.this$0, R.string.general_failed, 0).O();
                    } else {
                        TSnackbar.x(this.this$0, R.string.no_internet_connection_tip, 0).O();
                    }
                }
            }
        };
        mutableLiveDataX02.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.h9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NightVisionModeActivity.bi(lVar7, obj);
            }
        });
        NightVisionModeViewModel nightVisionModeViewModel9 = this.mViewModel;
        if (nightVisionModeViewModel9 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel9 = null;
        }
        MutableLiveData<Boolean> mutableLiveDataA1 = nightVisionModeViewModel9.a1();
        final yf0.l<Boolean, pf0.j> lVar8 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.NightVisionModeActivity$initObserver$8
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    ((CardView) this.this$0._$_findCachedViewById(oo.a.card_no_detection_enable)).setVisibility(8);
                } else {
                    ((CardView) this.this$0._$_findCachedViewById(oo.a.card_no_detection_enable)).setVisibility(0);
                }
            }
        };
        mutableLiveDataA1.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.i9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NightVisionModeActivity.ci(lVar8, obj);
            }
        });
        NightVisionModeViewModel nightVisionModeViewModel10 = this.mViewModel;
        if (nightVisionModeViewModel10 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            nightVisionModeViewModel2 = nightVisionModeViewModel10;
        }
        MediatorLiveData<Boolean> mediatorLiveDataU0 = nightVisionModeViewModel2.U0();
        final yf0.l<Boolean, pf0.j> lVar9 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.NightVisionModeActivity$initObserver$9
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                NightVisionModeViewModel nightVisionModeViewModel11 = this.this$0.mViewModel;
                if (nightVisionModeViewModel11 == null) {
                    kotlin.jvm.internal.j.y("mViewModel");
                    nightVisionModeViewModel11 = null;
                }
                if (nightVisionModeViewModel11.W0().getValue() == NightVisionModeType.INFRARED) {
                    if (org.apache.commons.lang.b.d(bool)) {
                        this.this$0.hi();
                    } else {
                        this.this$0.fi();
                    }
                }
            }
        };
        mediatorLiveDataU0.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.j9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NightVisionModeActivity.di(lVar9, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ai(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ci(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void di(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ei(NightVisionModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fi() {
        NightVisionModeViewModel nightVisionModeViewModel = this.mViewModel;
        ActivityNightVisionModeBinding activityNightVisionModeBinding = null;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel = null;
        }
        nightVisionModeViewModel.k0().removeObservers(this);
        NightVisionModeViewModel nightVisionModeViewModel2 = this.mViewModel;
        if (nightVisionModeViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel2 = null;
        }
        MediatorLiveData<Integer> mediatorLiveDataK0 = nightVisionModeViewModel2.k0();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.NightVisionModeActivity$loadConfigWhenPowerSaveModeOff$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                ActivityNightVisionModeBinding activityNightVisionModeBinding2 = this.this$0.mBinding;
                NightVisionModeViewModel nightVisionModeViewModel3 = null;
                if (activityNightVisionModeBinding2 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityNightVisionModeBinding2 = null;
                }
                SmoothSeekbar smoothSeekbar = activityNightVisionModeBinding2.f28435y1;
                NightVisionModeViewModel nightVisionModeViewModel4 = this.this$0.mViewModel;
                if (nightVisionModeViewModel4 == null) {
                    kotlin.jvm.internal.j.y("mViewModel");
                    nightVisionModeViewModel4 = null;
                }
                smoothSeekbar.setVisibleProgress(nightVisionModeViewModel4.B0(num));
                NightVisionModeViewModel nightVisionModeViewModel5 = this.this$0.mViewModel;
                if (nightVisionModeViewModel5 == null) {
                    kotlin.jvm.internal.j.y("mViewModel");
                } else {
                    nightVisionModeViewModel3 = nightVisionModeViewModel5;
                }
                nightVisionModeViewModel3.V0().postValue(num);
            }
        };
        mediatorLiveDataK0.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.k9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NightVisionModeActivity.gi(lVar, obj);
            }
        });
        ActivityNightVisionModeBinding activityNightVisionModeBinding2 = this.mBinding;
        if (activityNightVisionModeBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityNightVisionModeBinding2 = null;
        }
        activityNightVisionModeBinding2.f28420p1.setVisibility(8);
        ActivityNightVisionModeBinding activityNightVisionModeBinding3 = this.mBinding;
        if (activityNightVisionModeBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityNightVisionModeBinding = activityNightVisionModeBinding3;
        }
        activityNightVisionModeBinding.f28435y1.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hi() {
        NightVisionModeViewModel nightVisionModeViewModel = this.mViewModel;
        NightVisionModeViewModel nightVisionModeViewModel2 = null;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel = null;
        }
        nightVisionModeViewModel.k0().removeObservers(this);
        ActivityNightVisionModeBinding activityNightVisionModeBinding = this.mBinding;
        if (activityNightVisionModeBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityNightVisionModeBinding = null;
        }
        activityNightVisionModeBinding.f28420p1.setVisibility(0);
        ActivityNightVisionModeBinding activityNightVisionModeBinding2 = this.mBinding;
        if (activityNightVisionModeBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityNightVisionModeBinding2 = null;
        }
        activityNightVisionModeBinding2.f28435y1.setEnabled(false);
        NightVisionModeViewModel nightVisionModeViewModel3 = this.mViewModel;
        if (nightVisionModeViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            nightVisionModeViewModel2 = nightVisionModeViewModel3;
        }
        MediatorLiveData<Integer> mediatorLiveDataK0 = nightVisionModeViewModel2.k0();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.NightVisionModeActivity$loadConfigWhenPowerSaveModeOn$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                ActivityNightVisionModeBinding activityNightVisionModeBinding3 = this.this$0.mBinding;
                NightVisionModeViewModel nightVisionModeViewModel4 = null;
                if (activityNightVisionModeBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityNightVisionModeBinding3 = null;
                }
                SmoothSeekbar smoothSeekbar = activityNightVisionModeBinding3.f28435y1;
                NightVisionModeViewModel nightVisionModeViewModel5 = this.this$0.mViewModel;
                if (nightVisionModeViewModel5 == null) {
                    kotlin.jvm.internal.j.y("mViewModel");
                    nightVisionModeViewModel5 = null;
                }
                kotlin.jvm.internal.j.g(it, "it");
                smoothSeekbar.setVisibleProgress(nightVisionModeViewModel5.B0(Integer.valueOf(it.intValue() > 1 ? 3 : 1)));
                NightVisionModeViewModel nightVisionModeViewModel6 = this.this$0.mViewModel;
                if (nightVisionModeViewModel6 == null) {
                    kotlin.jvm.internal.j.y("mViewModel");
                } else {
                    nightVisionModeViewModel4 = nightVisionModeViewModel6;
                }
                nightVisionModeViewModel4.V0().postValue(Integer.valueOf(it.intValue() <= 1 ? 1 : 3));
            }
        };
        mediatorLiveDataK0.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.q8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NightVisionModeActivity.ii(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ii(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
        String str = this.mDeviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("mDeviceIdMD5");
            str = null;
        }
        NightVisionModeViewModel nightVisionModeViewModel = (NightVisionModeViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, str)).get(NightVisionModeViewModel.class);
        nightVisionModeViewModel.j1();
        this.mViewModel = nightVisionModeViewModel;
    }

    private final void initView() {
        setTitle(R.string.camera_setting_night_vision_mode);
        View viewFindViewById = findViewById(R.id.toolbar);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.toolbar)");
        ((Toolbar) viewFindViewById).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.c9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NightVisionModeActivity.ei(this.f54163a, view);
            }
        });
        NightVisionModeViewModel nightVisionModeViewModel = this.mViewModel;
        ActivityNightVisionModeBinding activityNightVisionModeBinding = null;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel = null;
        }
        if (nightVisionModeViewModel.r1()) {
            ActivityNightVisionModeBinding activityNightVisionModeBinding2 = this.mBinding;
            if (activityNightVisionModeBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityNightVisionModeBinding2 = null;
            }
            activityNightVisionModeBinding2.f28403a.setVisibility(0);
            ActivityNightVisionModeBinding activityNightVisionModeBinding3 = this.mBinding;
            if (activityNightVisionModeBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityNightVisionModeBinding = activityNightVisionModeBinding3;
            }
            activityNightVisionModeBinding.f28404b.setVisibility(0);
        }
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53552v;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_night_vision_mode);
        ActivityNightVisionModeBinding activityNightVisionModeBinding = (ActivityNightVisionModeBinding) contentView;
        activityNightVisionModeBinding.setLifecycleOwner(this);
        NightVisionModeViewModel nightVisionModeViewModel = this.mViewModel;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel = null;
        }
        activityNightVisionModeBinding.d(nightVisionModeViewModel);
        kotlin.jvm.internal.j.g(contentView, "setContentView<ActivityN…el = mViewModel\n        }");
        this.mBinding = activityNightVisionModeBinding;
        initView();
        Jh();
        Uh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.dispose();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        NightVisionModeViewModel nightVisionModeViewModel = this.mViewModel;
        NightVisionModeViewModel nightVisionModeViewModel2 = null;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel = null;
        }
        nightVisionModeViewModel.v1();
        NightVisionModeViewModel nightVisionModeViewModel3 = this.mViewModel;
        if (nightVisionModeViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            nightVisionModeViewModel3 = null;
        }
        nightVisionModeViewModel3.t1();
        NightVisionModeViewModel nightVisionModeViewModel4 = this.mViewModel;
        if (nightVisionModeViewModel4 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            nightVisionModeViewModel2 = nightVisionModeViewModel4;
        }
        if (nightVisionModeViewModel2.p1()) {
            hi();
        } else {
            fi();
        }
    }
}
