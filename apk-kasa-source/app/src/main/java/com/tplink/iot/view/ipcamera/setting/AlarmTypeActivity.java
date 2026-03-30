package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityAlarmTypeBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmTypeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.business.model.AlertOption;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: AlarmTypeActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001\u0012B\u0007¢\u0006\u0004\b#\u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J \u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\"\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/AlarmTypeActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "ih", "", "soundClickable", "lightClickable", "soundLightClickable", "hh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/databinding/ActivityAlarmTypeBinding;", "a", "Lcom/tplink/iot/databinding/ActivityAlarmTypeBinding;", "binding", "Lcom/tplink/iot/viewmodel/ipcamera/setting/AlarmTypeViewModel;", "b", "Lcom/tplink/iot/viewmodel/ipcamera/setting/AlarmTypeViewModel;", "viewModel", "", "c", "Ljava/lang/String;", "deviceIdMD5", "", "d", "I", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "<init>", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AlarmTypeActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityAlarmTypeBinding binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AlarmTypeViewModel viewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f53253e = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.AlarmTypeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AlarmTypeActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/AlarmTypeActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) AlarmTypeActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("detection_home_mode", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AlarmTypeActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f53254a;

        static {
            int[] iArr = new int[AlertOption.values().length];
            try {
                iArr[AlertOption.SOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlertOption.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AlertOption.BOTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f53254a = iArr;
        }
    }

    private final void hh(boolean z11, boolean z12, boolean z13) {
        ActivityAlarmTypeBinding activityAlarmTypeBinding = this.binding;
        ActivityAlarmTypeBinding activityAlarmTypeBinding2 = null;
        if (activityAlarmTypeBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityAlarmTypeBinding = null;
        }
        activityAlarmTypeBinding.f25529c.setClickable(z11);
        ActivityAlarmTypeBinding activityAlarmTypeBinding3 = this.binding;
        if (activityAlarmTypeBinding3 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityAlarmTypeBinding3 = null;
        }
        activityAlarmTypeBinding3.f25527a.setClickable(z12);
        ActivityAlarmTypeBinding activityAlarmTypeBinding4 = this.binding;
        if (activityAlarmTypeBinding4 == null) {
            kotlin.jvm.internal.j.y("binding");
        } else {
            activityAlarmTypeBinding2 = activityAlarmTypeBinding4;
        }
        activityAlarmTypeBinding2.f25530d.setClickable(z13);
    }

    private final void ih() {
        AlarmTypeViewModel alarmTypeViewModel = this.viewModel;
        AlarmTypeViewModel alarmTypeViewModel2 = null;
        if (alarmTypeViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmTypeViewModel = null;
        }
        alarmTypeViewModel.f59790c.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmTypeActivity.jh(this.f54154a, (AlertOption) obj);
            }
        });
        AlarmTypeViewModel alarmTypeViewModel3 = this.viewModel;
        if (alarmTypeViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmTypeViewModel3 = null;
        }
        alarmTypeViewModel3.f59788a.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmTypeActivity.kh(this.f54168a, (Boolean) obj);
            }
        });
        AlarmTypeViewModel alarmTypeViewModel4 = this.viewModel;
        if (alarmTypeViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            alarmTypeViewModel2 = alarmTypeViewModel4;
        }
        alarmTypeViewModel2.f59789b.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmTypeActivity.lh(this.f54187a, (Boolean) obj);
            }
        });
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceIdMD5 = stringExtra;
        this.homeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
        String str = this.deviceIdMD5;
        AlarmTypeViewModel alarmTypeViewModel = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        this.viewModel = (AlarmTypeViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(AlarmTypeViewModel.class);
        ActivityAlarmTypeBinding activityAlarmTypeBinding = this.binding;
        if (activityAlarmTypeBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityAlarmTypeBinding = null;
        }
        AlarmTypeViewModel alarmTypeViewModel2 = this.viewModel;
        if (alarmTypeViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmTypeViewModel2 = null;
        }
        activityAlarmTypeBinding.e(alarmTypeViewModel2);
        ActivityAlarmTypeBinding activityAlarmTypeBinding2 = this.binding;
        if (activityAlarmTypeBinding2 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityAlarmTypeBinding2 = null;
        }
        activityAlarmTypeBinding2.d(this);
        AlarmTypeViewModel alarmTypeViewModel3 = this.viewModel;
        if (alarmTypeViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            alarmTypeViewModel = alarmTypeViewModel3;
        }
        alarmTypeViewModel.v(this.homeAwayStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(AlarmTypeActivity this$0, AlertOption alertOption) {
        int i11;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (alertOption != null) {
            int i12 = b.f53254a[alertOption.ordinal()];
            if (i12 == 1) {
                i11 = R.id.sound;
            } else if (i12 == 2) {
                i11 = R.id.light;
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i11 = R.id.sound_light;
            }
            ActivityAlarmTypeBinding activityAlarmTypeBinding = this$0.binding;
            if (activityAlarmTypeBinding == null) {
                kotlin.jvm.internal.j.y("binding");
                activityAlarmTypeBinding = null;
            }
            activityAlarmTypeBinding.f25528b.check(i11);
            this$0.hh(alertOption != AlertOption.SOUND, alertOption != AlertOption.LIGHT, alertOption != AlertOption.BOTH);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(AlarmTypeActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(this$0);
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(AlarmTypeActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            TSnackbar.y(this$0, this$0.getString(R.string.general_failed), -1).O();
        }
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53253e;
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

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AlarmTypeViewModel alarmTypeViewModel = null;
        if (kotlin.jvm.internal.j.c(view, (RadioButton) _$_findCachedViewById(oo.a.sound))) {
            AlarmTypeViewModel alarmTypeViewModel2 = this.viewModel;
            if (alarmTypeViewModel2 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                alarmTypeViewModel = alarmTypeViewModel2;
            }
            alarmTypeViewModel.G(AlertOption.SOUND);
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (RadioButton) _$_findCachedViewById(oo.a.light))) {
            AlarmTypeViewModel alarmTypeViewModel3 = this.viewModel;
            if (alarmTypeViewModel3 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                alarmTypeViewModel = alarmTypeViewModel3;
            }
            alarmTypeViewModel.G(AlertOption.LIGHT);
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (RadioButton) _$_findCachedViewById(oo.a.sound_light))) {
            AlarmTypeViewModel alarmTypeViewModel4 = this.viewModel;
            if (alarmTypeViewModel4 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                alarmTypeViewModel = alarmTypeViewModel4;
            }
            alarmTypeViewModel.G(AlertOption.BOTH);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_alarm_type);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.layout.activity_alarm_type)");
        this.binding = (ActivityAlarmTypeBinding) contentView;
        initData();
        ih();
    }
}
