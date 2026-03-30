package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.VideoTamperingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: VideoTamperingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 +2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b*\u0010$J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\u000e\u001a\u00020\u0002H\u0014R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010%\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\"\u0010\u0018\u0012\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/VideoTamperingActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initView", "initData", "wh", "Landroid/widget/SeekBar;", "seekBar", "Ih", "", "vh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onRestart", "Lcom/tplink/iot/viewmodel/ipcamera/setting/VideoTamperingViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/VideoTamperingViewModel;", "viewModel", "", "b", "Ljava/lang/String;", "deviceIdMD5", "c", "I", "PROGRESS_HIGH", "d", "PROGRESS_MEDIUM", "e", "PROGRESS_LOW", "", "f", "J", "DELAY_TIME", "g", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "Ljava/lang/Runnable;", "i", "Ljava/lang/Runnable;", "updateSensitivity", "<init>", "o", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VideoTamperingActivity extends BaseActivity {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private VideoTamperingViewModel viewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int PROGRESS_LOW;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f53717k = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int PROGRESS_HIGH = 100;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int PROGRESS_MEDIUM = 50;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final long DELAY_TIME = 300;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Runnable updateSensitivity = new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.bc
        @Override // java.lang.Runnable
        public final void run() {
            VideoTamperingActivity.Hh(this.f54152a);
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.VideoTamperingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VideoTamperingActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/VideoTamperingActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) VideoTamperingActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("detection_home_mode", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: VideoTamperingActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f53718a;

        static {
            int[] iArr = new int[DeviceModel.values().length];
            try {
                iArr[DeviceModel.CAMERA_C720.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceModel.CAMERA_C500.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceModel.CAMERA_C225.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeviceModel.CAMERA_C310.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f53718a = iArr;
        }
    }

    /* JADX INFO: compiled from: VideoTamperingActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/view/ipcamera/setting/VideoTamperingActivity$c", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "seekBar", "", NotificationCompat.CATEGORY_PROGRESS, "", "fromUser", "Lpf0/j;", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SeekBar.OnSeekBarChangeListener {
        c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            kotlin.jvm.internal.j.h(seekBar, "seekBar");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            kotlin.jvm.internal.j.h(seekBar, "seekBar");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            kotlin.jvm.internal.j.h(seekBar, "seekBar");
            ((BaseActivity) VideoTamperingActivity.this).mHandler.removeCallbacks(VideoTamperingActivity.this.updateSensitivity);
            VideoTamperingActivity.this.Ih(seekBar);
            ((BaseActivity) VideoTamperingActivity.this).mHandler.postDelayed(VideoTamperingActivity.this.updateSensitivity, VideoTamperingActivity.this.DELAY_TIME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(VideoTamperingActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(this$0);
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(VideoTamperingActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            TSnackbar.y(this$0, this$0.getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(VideoTamperingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(VideoTamperingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        VideoTamperingViewModel videoTamperingViewModel = this$0.viewModel;
        if (videoTamperingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            videoTamperingViewModel = null;
        }
        videoTamperingViewModel.U(((CheckBox) this$0._$_findCachedViewById(oo.a.video_tampering_switch)).isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(VideoTamperingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int i11 = oo.a.sensitivity_bar;
        ((SeekBar) this$0._$_findCachedViewById(i11)).setProgress(this$0.PROGRESS_LOW);
        SeekBar sensitivity_bar = (SeekBar) this$0._$_findCachedViewById(i11);
        kotlin.jvm.internal.j.g(sensitivity_bar, "sensitivity_bar");
        this$0.Ih(sensitivity_bar);
        this$0.mHandler.postDelayed(this$0.updateSensitivity, this$0.DELAY_TIME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(VideoTamperingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int i11 = oo.a.sensitivity_bar;
        ((SeekBar) this$0._$_findCachedViewById(i11)).setProgress(this$0.PROGRESS_MEDIUM);
        SeekBar sensitivity_bar = (SeekBar) this$0._$_findCachedViewById(i11);
        kotlin.jvm.internal.j.g(sensitivity_bar, "sensitivity_bar");
        this$0.Ih(sensitivity_bar);
        this$0.mHandler.postDelayed(this$0.updateSensitivity, this$0.DELAY_TIME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(VideoTamperingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int i11 = oo.a.sensitivity_bar;
        ((SeekBar) this$0._$_findCachedViewById(i11)).setProgress(this$0.PROGRESS_HIGH);
        SeekBar sensitivity_bar = (SeekBar) this$0._$_findCachedViewById(i11);
        kotlin.jvm.internal.j.g(sensitivity_bar, "sensitivity_bar");
        this$0.Ih(sensitivity_bar);
        this$0.mHandler.postDelayed(this$0.updateSensitivity, this$0.DELAY_TIME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(VideoTamperingActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int progress = ((SeekBar) this$0._$_findCachedViewById(oo.a.sensitivity_bar)).getProgress();
        String str = progress == this$0.PROGRESS_LOW ? "low" : progress == this$0.PROGRESS_MEDIUM ? "medium" : "high";
        VideoTamperingViewModel videoTamperingViewModel = this$0.viewModel;
        if (videoTamperingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            videoTamperingViewModel = null;
        }
        videoTamperingViewModel.W(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ih(SeekBar seekBar) {
        int progress = seekBar.getProgress();
        if (progress >= 0 && progress < 26) {
            seekBar.setProgress(this.PROGRESS_LOW);
            ((TextView) _$_findCachedViewById(oo.a.sensitivity_low_btn)).setTextColor(ContextCompat.getColor(this, R.color.common_iot_dark_black));
            ((TextView) _$_findCachedViewById(oo.a.sensitivity_normal_btn)).setTextColor(ContextCompat.getColor(this, R.color.transparent_grey));
            ((TextView) _$_findCachedViewById(oo.a.sensitivity_high_btn)).setTextColor(ContextCompat.getColor(this, R.color.transparent_grey));
            return;
        }
        if (25 <= progress && progress < 76) {
            seekBar.setProgress(this.PROGRESS_MEDIUM);
            ((TextView) _$_findCachedViewById(oo.a.sensitivity_low_btn)).setTextColor(ContextCompat.getColor(this, R.color.transparent_grey));
            ((TextView) _$_findCachedViewById(oo.a.sensitivity_normal_btn)).setTextColor(ContextCompat.getColor(this, R.color.common_iot_dark_black));
            ((TextView) _$_findCachedViewById(oo.a.sensitivity_high_btn)).setTextColor(ContextCompat.getColor(this, R.color.transparent_grey));
            return;
        }
        seekBar.setProgress(this.PROGRESS_HIGH);
        ((TextView) _$_findCachedViewById(oo.a.sensitivity_low_btn)).setTextColor(ContextCompat.getColor(this, R.color.transparent_grey));
        ((TextView) _$_findCachedViewById(oo.a.sensitivity_normal_btn)).setTextColor(ContextCompat.getColor(this, R.color.transparent_grey));
        ((TextView) _$_findCachedViewById(oo.a.sensitivity_high_btn)).setTextColor(ContextCompat.getColor(this, R.color.common_iot_dark_black));
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        this.homeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.deviceIdMD5;
        VideoTamperingViewModel videoTamperingViewModel = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        VideoTamperingViewModel videoTamperingViewModel2 = (VideoTamperingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(VideoTamperingViewModel.class);
        this.viewModel = videoTamperingViewModel2;
        if (videoTamperingViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            videoTamperingViewModel = videoTamperingViewModel2;
        }
        videoTamperingViewModel.D(this.homeAwayStatus);
    }

    private final void initView() {
        setContentView(R.layout.activity_video_tampering);
        int i11 = oo.a.mtb;
        setSupportActionBar((Toolbar) _$_findCachedViewById(i11));
        ((Toolbar) _$_findCachedViewById(i11)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.gc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoTamperingActivity.Ch(this.f54350a, view);
            }
        });
        ((CheckBox) _$_findCachedViewById(oo.a.video_tampering_switch)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.hc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoTamperingActivity.Dh(this.f54364a, view);
            }
        });
        ((TextView) _$_findCachedViewById(oo.a.sensitivity_low_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.ic
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoTamperingActivity.Eh(this.f54423a, view);
            }
        });
        ((TextView) _$_findCachedViewById(oo.a.sensitivity_normal_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.jc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoTamperingActivity.Fh(this.f54437a, view);
            }
        });
        ((TextView) _$_findCachedViewById(oo.a.sensitivity_high_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.kc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoTamperingActivity.Gh(this.f54450a, view);
            }
        });
        ((SeekBar) _$_findCachedViewById(oo.a.sensitivity_bar)).setOnSeekBarChangeListener(new c());
        ((ImageView) _$_findCachedViewById(oo.a.iv_tamper)).setBackgroundResource(vh());
    }

    private final int vh() {
        String str = this.deviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        ALCameraDevice cameraDevice = TPIoTClientManager.Y0(str).getCameraDevice();
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(cameraDevice != null ? cameraDevice.getModel() : null);
        int i11 = deviceModelFromValue == null ? -1 : b.f53718a[deviceModelFromValue.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? R.drawable.camera_tamper_icon : R.drawable.camera_tamper_icon_c220 : R.drawable.camera_tamper_icon_c500 : R.drawable.camera_tamper_icon_c720;
    }

    private final void wh() {
        VideoTamperingViewModel videoTamperingViewModel = this.viewModel;
        VideoTamperingViewModel videoTamperingViewModel2 = null;
        if (videoTamperingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            videoTamperingViewModel = null;
        }
        videoTamperingViewModel.B().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.ac
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VideoTamperingActivity.yh(this.f53809a, (String) obj);
            }
        });
        VideoTamperingViewModel videoTamperingViewModel3 = this.viewModel;
        if (videoTamperingViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            videoTamperingViewModel3 = null;
        }
        videoTamperingViewModel3.C().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.cc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VideoTamperingActivity.zh(this.f54166a, (Boolean) obj);
            }
        });
        VideoTamperingViewModel videoTamperingViewModel4 = this.viewModel;
        if (videoTamperingViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            videoTamperingViewModel4 = null;
        }
        videoTamperingViewModel4.A().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.dc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VideoTamperingActivity.Ah(this.f54179a, (Boolean) obj);
            }
        });
        VideoTamperingViewModel videoTamperingViewModel5 = this.viewModel;
        if (videoTamperingViewModel5 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            videoTamperingViewModel5 = null;
        }
        videoTamperingViewModel5.z().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.ec
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VideoTamperingActivity.Bh(this.f54201a, (Boolean) obj);
            }
        });
        VideoTamperingViewModel videoTamperingViewModel6 = this.viewModel;
        if (videoTamperingViewModel6 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            videoTamperingViewModel2 = videoTamperingViewModel6;
        }
        MutableLiveData<Boolean> mutableLiveData = videoTamperingViewModel2.f60347f;
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.VideoTamperingActivity$initObserver$5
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
                if (it.booleanValue() && this.this$0.homeAwayStatus == 3) {
                    VideoTamperingActivity videoTamperingActivity = this.this$0;
                    String str = videoTamperingActivity.deviceIdMD5;
                    if (str == null) {
                        kotlin.jvm.internal.j.y("deviceIdMD5");
                        str = null;
                    }
                    com.tplink.iot.Utils.iot.d.j(videoTamperingActivity, str);
                }
            }
        };
        mutableLiveData.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.fc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VideoTamperingActivity.xh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(VideoTamperingActivity this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (kotlin.jvm.internal.j.c(str, "high")) {
            int i11 = oo.a.sensitivity_bar;
            ((SeekBar) this$0._$_findCachedViewById(i11)).setProgress(this$0.PROGRESS_HIGH);
            ((TextView) this$0._$_findCachedViewById(oo.a.tv_sensitivity_title)).setText(this$0.getString(R.string.setting_sensitivity_prefix, this$0.getString(R.string.mode_sound_sensitive_high)));
            SeekBar sensitivity_bar = (SeekBar) this$0._$_findCachedViewById(i11);
            kotlin.jvm.internal.j.g(sensitivity_bar, "sensitivity_bar");
            this$0.Ih(sensitivity_bar);
            return;
        }
        if (kotlin.jvm.internal.j.c(str, "medium")) {
            int i12 = oo.a.sensitivity_bar;
            ((SeekBar) this$0._$_findCachedViewById(i12)).setProgress(this$0.PROGRESS_MEDIUM);
            ((TextView) this$0._$_findCachedViewById(oo.a.tv_sensitivity_title)).setText(this$0.getString(R.string.setting_sensitivity_prefix, this$0.getString(R.string.mode_sound_sensitive_normal)));
            SeekBar sensitivity_bar2 = (SeekBar) this$0._$_findCachedViewById(i12);
            kotlin.jvm.internal.j.g(sensitivity_bar2, "sensitivity_bar");
            this$0.Ih(sensitivity_bar2);
            return;
        }
        int i13 = oo.a.sensitivity_bar;
        ((SeekBar) this$0._$_findCachedViewById(i13)).setProgress(this$0.PROGRESS_LOW);
        ((TextView) this$0._$_findCachedViewById(oo.a.tv_sensitivity_title)).setText(this$0.getString(R.string.setting_sensitivity_prefix, this$0.getString(R.string.mode_sound_sensitive_low)));
        SeekBar sensitivity_bar3 = (SeekBar) this$0._$_findCachedViewById(i13);
        kotlin.jvm.internal.j.g(sensitivity_bar3, "sensitivity_bar");
        this$0.Ih(sensitivity_bar3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(VideoTamperingActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CheckBox checkBox = (CheckBox) this$0._$_findCachedViewById(oo.a.video_tampering_switch);
        kotlin.jvm.internal.j.g(it, "it");
        checkBox.setChecked(it.booleanValue());
        ((ConstraintLayout) this$0._$_findCachedViewById(oo.a.layout_sensitivity)).setVisibility(it.booleanValue() ? 0 : 8);
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53717k;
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
        initView();
        wh();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        VideoTamperingViewModel videoTamperingViewModel = null;
        if (this.homeAwayStatus == 3) {
            VideoTamperingViewModel videoTamperingViewModel2 = this.viewModel;
            if (videoTamperingViewModel2 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                videoTamperingViewModel = videoTamperingViewModel2;
            }
            videoTamperingViewModel.O();
            return;
        }
        VideoTamperingViewModel videoTamperingViewModel3 = this.viewModel;
        if (videoTamperingViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            videoTamperingViewModel = videoTamperingViewModel3;
        }
        videoTamperingViewModel.P();
    }
}
