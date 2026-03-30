package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;
import androidx.core.app.NotificationCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.databinding.ActivityWhiteLampConfigBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.NightVisionModeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WhiteLampConfigActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b+\u0010,J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\u000f\u001a\u00020\u0002H\u0014R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/WhiteLampConfigActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initData", "initView", "lh", "", FirebaseAnalytics.Param.LEVEL, "ph", "Landroid/widget/SeekBar;", "seekBar", "rh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onDestroy", "a", "I", "PROGRESS_LEVEL5", "b", "PROGRESS_LEVEL4", "c", "PROGRESS_LEVEL3", "d", "PROGRESS_LEVEL2", "e", "PROGRESS_LEVEL1", "", "f", "Ljava/lang/String;", "deviceIdMD5", "Lcom/tplink/iot/viewmodel/ipcamera/setting/NightVisionModeViewModel;", "g", "Lcom/tplink/iot/viewmodel/ipcamera/setting/NightVisionModeViewModel;", "viewModel", "Lcom/tplink/iot/databinding/ActivityWhiteLampConfigBinding;", "i", "Lcom/tplink/iot/databinding/ActivityWhiteLampConfigBinding;", "binding", "Ljava/lang/Runnable;", "k", "Ljava/lang/Runnable;", "updateSensitivity", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WhiteLampConfigActivity extends BaseActivity {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int PROGRESS_LEVEL1;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private NightVisionModeViewModel viewModel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ActivityWhiteLampConfigBinding binding;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f53787o = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int PROGRESS_LEVEL5 = 40;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int PROGRESS_LEVEL4 = 30;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int PROGRESS_LEVEL3 = 20;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int PROGRESS_LEVEL2 = 10;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Runnable updateSensitivity = new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.pc
        @Override // java.lang.Runnable
        public final void run() {
            WhiteLampConfigActivity.qh(this.f54569a);
        }
    };

    /* JADX INFO: compiled from: WhiteLampConfigActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/view/ipcamera/setting/WhiteLampConfigActivity$a", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "seekBar", "", NotificationCompat.CATEGORY_PROGRESS, "", "fromUser", "Lpf0/j;", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SeekBar.OnSeekBarChangeListener {
        a() {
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
            ((BaseActivity) WhiteLampConfigActivity.this).mHandler.removeCallbacks(WhiteLampConfigActivity.this.updateSensitivity);
            WhiteLampConfigActivity.this.rh(seekBar);
            ((BaseActivity) WhiteLampConfigActivity.this).mHandler.postDelayed(WhiteLampConfigActivity.this.updateSensitivity, 3L);
        }
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        String str = this.deviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        this.viewModel = (NightVisionModeViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(NightVisionModeViewModel.class);
    }

    private final void initView() {
        setToolbarTitle(R.string.camera_setting_night_vision_white_lamp_config);
        ActivityWhiteLampConfigBinding activityWhiteLampConfigBinding = this.binding;
        if (activityWhiteLampConfigBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityWhiteLampConfigBinding = null;
        }
        activityWhiteLampConfigBinding.f30592a.setOnSeekBarChangeListener(new a());
    }

    private final void lh() {
        NightVisionModeViewModel nightVisionModeViewModel = this.viewModel;
        NightVisionModeViewModel nightVisionModeViewModel2 = null;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            nightVisionModeViewModel = null;
        }
        nightVisionModeViewModel.i1().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.qc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WhiteLampConfigActivity.mh(this.f54622a, (Integer) obj);
            }
        });
        NightVisionModeViewModel nightVisionModeViewModel3 = this.viewModel;
        if (nightVisionModeViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            nightVisionModeViewModel3 = null;
        }
        nightVisionModeViewModel3.q1().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.rc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WhiteLampConfigActivity.nh(this.f54673a, (Boolean) obj);
            }
        });
        NightVisionModeViewModel nightVisionModeViewModel4 = this.viewModel;
        if (nightVisionModeViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            nightVisionModeViewModel2 = nightVisionModeViewModel4;
        }
        nightVisionModeViewModel2.x0().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.sc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WhiteLampConfigActivity.oh(this.f54688a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e A[PHI: r0
  0x000e: PHI (r0v8 int) = (r0v1 int), (r0v2 int) binds: [B:5:0x000c, B:8:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void mh(com.tplink.iot.view.ipcamera.setting.WhiteLampConfigActivity r2, java.lang.Integer r3) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.j.h(r2, r0)
            if (r3 == 0) goto L2a
            int r3 = r3.intValue()
            r0 = 1
            if (r3 >= r0) goto L10
        Le:
            r3 = r0
            goto L14
        L10:
            r0 = 5
            if (r3 <= r0) goto L14
            goto Le
        L14:
            com.tplink.iot.databinding.ActivityWhiteLampConfigBinding r0 = r2.binding
            if (r0 != 0) goto L1e
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.j.y(r0)
            r0 = 0
        L1e:
            android.widget.SeekBar r0 = r0.f30592a
            int r1 = r3 + (-1)
            int r1 = r1 * 10
            r0.setProgress(r1)
            r2.ph(r3)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.setting.WhiteLampConfigActivity.mh(com.tplink.iot.view.ipcamera.setting.WhiteLampConfigActivity, java.lang.Integer):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(WhiteLampConfigActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        ActivityWhiteLampConfigBinding activityWhiteLampConfigBinding = null;
        if (it.booleanValue()) {
            ActivityWhiteLampConfigBinding activityWhiteLampConfigBinding2 = this$0.binding;
            if (activityWhiteLampConfigBinding2 == null) {
                kotlin.jvm.internal.j.y("binding");
            } else {
                activityWhiteLampConfigBinding = activityWhiteLampConfigBinding2;
            }
            activityWhiteLampConfigBinding.f30598g.b();
            return;
        }
        ActivityWhiteLampConfigBinding activityWhiteLampConfigBinding3 = this$0.binding;
        if (activityWhiteLampConfigBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityWhiteLampConfigBinding = activityWhiteLampConfigBinding3;
        }
        activityWhiteLampConfigBinding.f30598g.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(WhiteLampConfigActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            TSnackbar.x(this$0, R.string.general_failed, 0).O();
        }
    }

    private final void ph(int i11) {
        ActivityWhiteLampConfigBinding activityWhiteLampConfigBinding = this.binding;
        ActivityWhiteLampConfigBinding activityWhiteLampConfigBinding2 = null;
        if (activityWhiteLampConfigBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityWhiteLampConfigBinding = null;
        }
        activityWhiteLampConfigBinding.f30595d.setTextColor(i11 == 1 ? getResources().getColor(R.color.common_iot_dark_black) : getResources().getColor(R.color.transparent_grey));
        ActivityWhiteLampConfigBinding activityWhiteLampConfigBinding3 = this.binding;
        if (activityWhiteLampConfigBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityWhiteLampConfigBinding3 = null;
        }
        activityWhiteLampConfigBinding3.f30597f.setTextColor(i11 == 2 ? getResources().getColor(R.color.common_iot_dark_black) : getResources().getColor(R.color.transparent_grey));
        ActivityWhiteLampConfigBinding activityWhiteLampConfigBinding4 = this.binding;
        if (activityWhiteLampConfigBinding4 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityWhiteLampConfigBinding4 = null;
        }
        activityWhiteLampConfigBinding4.f30596e.setTextColor(i11 == 3 ? getResources().getColor(R.color.common_iot_dark_black) : getResources().getColor(R.color.transparent_grey));
        ActivityWhiteLampConfigBinding activityWhiteLampConfigBinding5 = this.binding;
        if (activityWhiteLampConfigBinding5 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityWhiteLampConfigBinding5 = null;
        }
        activityWhiteLampConfigBinding5.f30594c.setTextColor(i11 == 4 ? getResources().getColor(R.color.common_iot_dark_black) : getResources().getColor(R.color.transparent_grey));
        ActivityWhiteLampConfigBinding activityWhiteLampConfigBinding6 = this.binding;
        if (activityWhiteLampConfigBinding6 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityWhiteLampConfigBinding2 = activityWhiteLampConfigBinding6;
        }
        activityWhiteLampConfigBinding2.f30593b.setTextColor(i11 == 5 ? getResources().getColor(R.color.common_iot_dark_black) : getResources().getColor(R.color.transparent_grey));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(WhiteLampConfigActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ActivityWhiteLampConfigBinding activityWhiteLampConfigBinding = this$0.binding;
        NightVisionModeViewModel nightVisionModeViewModel = null;
        if (activityWhiteLampConfigBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityWhiteLampConfigBinding = null;
        }
        int progress = activityWhiteLampConfigBinding.f30592a.getProgress();
        int i11 = progress == this$0.PROGRESS_LEVEL1 ? 1 : progress == this$0.PROGRESS_LEVEL2 ? 2 : progress == this$0.PROGRESS_LEVEL3 ? 3 : progress == this$0.PROGRESS_LEVEL4 ? 4 : 5;
        this$0.ph(i11);
        NightVisionModeViewModel nightVisionModeViewModel2 = this$0.viewModel;
        if (nightVisionModeViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            nightVisionModeViewModel = nightVisionModeViewModel2;
        }
        nightVisionModeViewModel.T1(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rh(SeekBar seekBar) {
        int progress = seekBar.getProgress();
        if (progress >= 0 && progress < 6) {
            seekBar.setProgress(this.PROGRESS_LEVEL1);
            return;
        }
        if (5 <= progress && progress < 16) {
            seekBar.setProgress(this.PROGRESS_LEVEL2);
            return;
        }
        if (15 <= progress && progress < 26) {
            seekBar.setProgress(this.PROGRESS_LEVEL3);
            return;
        }
        if (25 <= progress && progress < 36) {
            seekBar.setProgress(this.PROGRESS_LEVEL4);
        } else {
            seekBar.setProgress(this.PROGRESS_LEVEL5);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_white_lamp_config);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…tivity_white_lamp_config)");
        this.binding = (ActivityWhiteLampConfigBinding) contentView;
        initData();
        initView();
        lh();
        NightVisionModeViewModel nightVisionModeViewModel = this.viewModel;
        if (nightVisionModeViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            nightVisionModeViewModel = null;
        }
        nightVisionModeViewModel.x1();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mHandler.removeCallbacksAndMessages(null);
    }
}
