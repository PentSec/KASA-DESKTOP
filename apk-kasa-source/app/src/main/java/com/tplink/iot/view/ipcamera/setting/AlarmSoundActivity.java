package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityAlarmSoundBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmSoundViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.model.AlarmSoundType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AlarmSoundActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000  2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u001f\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001e\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/AlarmSoundActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "oh", "initData", "kh", "", "alarmClickable", "noticeClickable", "jh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Lcom/tplink/iot/databinding/ActivityAlarmSoundBinding;", "a", "Lcom/tplink/iot/databinding/ActivityAlarmSoundBinding;", "binding", "Lcom/tplink/iot/viewmodel/ipcamera/setting/AlarmSoundViewModel;", "b", "Lcom/tplink/iot/viewmodel/ipcamera/setting/AlarmSoundViewModel;", "viewModel", "", "c", "Ljava/lang/String;", "deviceIdMD5", "", "d", "I", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "<init>", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AlarmSoundActivity extends BaseActivity {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityAlarmSoundBinding binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AlarmSoundViewModel viewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f53227e = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.AlarmSoundActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AlarmSoundActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/AlarmSoundActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) AlarmSoundActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("detection_home_mode", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        this.homeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.deviceIdMD5;
        AlarmSoundViewModel alarmSoundViewModel = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        this.viewModel = (AlarmSoundViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(AlarmSoundViewModel.class);
        ActivityAlarmSoundBinding activityAlarmSoundBinding = this.binding;
        if (activityAlarmSoundBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityAlarmSoundBinding = null;
        }
        AlarmSoundViewModel alarmSoundViewModel2 = this.viewModel;
        if (alarmSoundViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSoundViewModel2 = null;
        }
        activityAlarmSoundBinding.d(alarmSoundViewModel2);
        AlarmSoundViewModel alarmSoundViewModel3 = this.viewModel;
        if (alarmSoundViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            alarmSoundViewModel = alarmSoundViewModel3;
        }
        alarmSoundViewModel.V(this.homeAwayStatus);
    }

    private final void jh(boolean z11, boolean z12) {
        ActivityAlarmSoundBinding activityAlarmSoundBinding = this.binding;
        ActivityAlarmSoundBinding activityAlarmSoundBinding2 = null;
        if (activityAlarmSoundBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityAlarmSoundBinding = null;
        }
        activityAlarmSoundBinding.f25499a.setClickable(z11);
        ActivityAlarmSoundBinding activityAlarmSoundBinding3 = this.binding;
        if (activityAlarmSoundBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityAlarmSoundBinding2 = activityAlarmSoundBinding3;
        }
        activityAlarmSoundBinding2.f25500b.setClickable(z12);
    }

    private final void kh() {
        AlarmSoundViewModel alarmSoundViewModel = this.viewModel;
        AlarmSoundViewModel alarmSoundViewModel2 = null;
        if (alarmSoundViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSoundViewModel = null;
        }
        alarmSoundViewModel.f59770c.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmSoundActivity.lh(this.f54506a, (String) obj);
            }
        });
        AlarmSoundViewModel alarmSoundViewModel3 = this.viewModel;
        if (alarmSoundViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSoundViewModel3 = null;
        }
        alarmSoundViewModel3.f59768a.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmSoundActivity.mh(this.f54609a, (Boolean) obj);
            }
        });
        AlarmSoundViewModel alarmSoundViewModel4 = this.viewModel;
        if (alarmSoundViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            alarmSoundViewModel2 = alarmSoundViewModel4;
        }
        alarmSoundViewModel2.f59769b.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmSoundActivity.nh(this.f54623a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(AlarmSoundActivity this$0, String str) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int i11 = R.id.alarm;
        if (str != null && !str.equals(AlarmSoundType.ALARM.getRaw()) && str.equals(AlarmSoundType.NOTICE.getRaw())) {
            i11 = R.id.notice;
        }
        ActivityAlarmSoundBinding activityAlarmSoundBinding = this$0.binding;
        if (activityAlarmSoundBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityAlarmSoundBinding = null;
        }
        activityAlarmSoundBinding.f25501c.check(i11);
        if (str != null) {
            this$0.jh(!str.equals(AlarmSoundType.ALARM.getRaw()), !str.equals(AlarmSoundType.NOTICE.getRaw()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(AlarmSoundActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(this$0);
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(AlarmSoundActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            TSnackbar.y(this$0, this$0.getString(R.string.general_failed), -1).O();
        }
    }

    private final void oh() {
        ActivityAlarmSoundBinding activityAlarmSoundBinding = this.binding;
        ActivityAlarmSoundBinding activityAlarmSoundBinding2 = null;
        if (activityAlarmSoundBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityAlarmSoundBinding = null;
        }
        activityAlarmSoundBinding.f25499a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlarmSoundActivity.ph(this.f54479a, view);
            }
        });
        ActivityAlarmSoundBinding activityAlarmSoundBinding3 = this.binding;
        if (activityAlarmSoundBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityAlarmSoundBinding2 = activityAlarmSoundBinding3;
        }
        activityAlarmSoundBinding2.f25500b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlarmSoundActivity.qh(this.f54492a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(AlarmSoundActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        AlarmSoundViewModel alarmSoundViewModel = this$0.viewModel;
        if (alarmSoundViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSoundViewModel = null;
        }
        alarmSoundViewModel.I0(AlarmSoundType.ALARM.getRaw());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(AlarmSoundActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        AlarmSoundViewModel alarmSoundViewModel = this$0.viewModel;
        if (alarmSoundViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSoundViewModel = null;
        }
        alarmSoundViewModel.I0(AlarmSoundType.NOTICE.getRaw());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_alarm_sound);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…out.activity_alarm_sound)");
        this.binding = (ActivityAlarmSoundBinding) contentView;
        oh();
        initData();
        kh();
    }
}
