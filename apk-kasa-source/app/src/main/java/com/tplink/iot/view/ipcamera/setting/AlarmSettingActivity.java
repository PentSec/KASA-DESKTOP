package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.Observable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityAlarmSettingBinding;
import com.tplink.iot.view.ipcamera.setting.AlarmEventTypeSettingActivity;
import com.tplink.iot.view.ipcamera.setting.AlarmSoundActivity;
import com.tplink.iot.view.ipcamera.setting.AlarmTypeActivity;
import com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtapocameranetwork.model.BitwiseWeekDay;
import com.tplink.libtapocameranetwork.model.BitwiseWeekDayUtils;
import com.tplink.libtapocameranetwork.model.CommonSchedule;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AlarmSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 32\u00020\u00012\u00020\u0002:\u0001\u001bB\u0007¢\u0006\u0004\b2\u00100J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\u000f\u001a\u00020\u0003H\u0014J\b\u0010\u0010\u001a\u00020\u0003H\u0014J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u0006\u0010\u0014\u001a\u00020\u0003J\"\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014R\u0014\u0010\u001d\u001a\u00020\u00158\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u00101\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b.\u0010\u001c\u0012\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/AlarmSettingActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "nh", "initData", "jh", "", "switches", "", "Lcom/tplink/libtapocameranetwork/model/BitwiseWeekDay;", "ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onRestart", "onResume", "Landroid/view/View;", "v", "onClick", "oh", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "a", "I", "REQ_CODE_ALARM_PLAN", "Lcom/tplink/iot/databinding/ActivityAlarmSettingBinding;", "b", "Lcom/tplink/iot/databinding/ActivityAlarmSettingBinding;", "binding", "Lcom/tplink/iot/viewmodel/ipcamera/setting/AlarmSettingViewModel;", "c", "Lcom/tplink/iot/viewmodel/ipcamera/setting/AlarmSettingViewModel;", "viewModel", "", "d", "Ljava/lang/String;", "deviceIdMD5", "", "e", "Z", "isJustRestart", "f", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "<init>", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AlarmSettingActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivityAlarmSettingBinding binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private AlarmSettingViewModel viewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isJustRestart;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f53219g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int REQ_CODE_ALARM_PLAN = 10001;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.AlarmSettingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AlarmSettingActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/AlarmSettingActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) AlarmSettingActivity.class);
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
        AlarmSettingViewModel alarmSettingViewModel = null;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        this.viewModel = (AlarmSettingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(AlarmSettingViewModel.class);
        ActivityAlarmSettingBinding activityAlarmSettingBinding = this.binding;
        if (activityAlarmSettingBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            activityAlarmSettingBinding = null;
        }
        AlarmSettingViewModel alarmSettingViewModel2 = this.viewModel;
        if (alarmSettingViewModel2 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSettingViewModel2 = null;
        }
        activityAlarmSettingBinding.e(alarmSettingViewModel2);
        ActivityAlarmSettingBinding activityAlarmSettingBinding2 = this.binding;
        if (activityAlarmSettingBinding2 == null) {
            kotlin.jvm.internal.j.y("binding");
            activityAlarmSettingBinding2 = null;
        }
        activityAlarmSettingBinding2.d(this);
        AlarmSettingViewModel alarmSettingViewModel3 = this.viewModel;
        if (alarmSettingViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            alarmSettingViewModel = alarmSettingViewModel3;
        }
        alarmSettingViewModel.Q(this.homeAwayStatus);
    }

    private final void jh() {
        AlarmSettingViewModel alarmSettingViewModel = this.viewModel;
        AlarmSettingViewModel alarmSettingViewModel2 = null;
        if (alarmSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSettingViewModel = null;
        }
        alarmSettingViewModel.f59745a.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmSettingActivity.kh(this.f54438a, (Boolean) obj);
            }
        });
        AlarmSettingViewModel alarmSettingViewModel3 = this.viewModel;
        if (alarmSettingViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSettingViewModel3 = null;
        }
        alarmSettingViewModel3.f59746b.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmSettingActivity.lh(this.f54451a, (Boolean) obj);
            }
        });
        AlarmSettingViewModel alarmSettingViewModel4 = this.viewModel;
        if (alarmSettingViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSettingViewModel4 = null;
        }
        MutableLiveData<CommonSchedule> mutableLiveData = alarmSettingViewModel4.f59748c;
        final yf0.l<CommonSchedule, pf0.j> lVar = new yf0.l<CommonSchedule, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.AlarmSettingActivity$initObserver$3

            /* JADX INFO: compiled from: AlarmSettingActivity.kt */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            public /* synthetic */ class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f53220a;

                static {
                    int[] iArr = new int[CommonSchedule.values().length];
                    try {
                        iArr[CommonSchedule.ALWAYS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CommonSchedule.DAY.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[CommonSchedule.NIGHT.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[CommonSchedule.CUSTOM.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f53220a = iArr;
                }
            }

            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CommonSchedule commonSchedule) {
                invoke2(commonSchedule);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CommonSchedule commonSchedule) {
                if (commonSchedule != null) {
                    int i11 = a.f53220a[commonSchedule.ordinal()];
                    ActivityAlarmSettingBinding activityAlarmSettingBinding = null;
                    if (i11 == 1) {
                        ActivityAlarmSettingBinding activityAlarmSettingBinding2 = this.this$0.binding;
                        if (activityAlarmSettingBinding2 == null) {
                            kotlin.jvm.internal.j.y("binding");
                            activityAlarmSettingBinding2 = null;
                        }
                        activityAlarmSettingBinding2.I.check(R.id.all_day_item);
                        ActivityAlarmSettingBinding activityAlarmSettingBinding3 = this.this$0.binding;
                        if (activityAlarmSettingBinding3 == null) {
                            kotlin.jvm.internal.j.y("binding");
                        } else {
                            activityAlarmSettingBinding = activityAlarmSettingBinding3;
                        }
                        activityAlarmSettingBinding.f25489w.setVisibility(8);
                        return;
                    }
                    if (i11 == 2) {
                        ActivityAlarmSettingBinding activityAlarmSettingBinding4 = this.this$0.binding;
                        if (activityAlarmSettingBinding4 == null) {
                            kotlin.jvm.internal.j.y("binding");
                            activityAlarmSettingBinding4 = null;
                        }
                        activityAlarmSettingBinding4.I.check(R.id.day_item);
                        ActivityAlarmSettingBinding activityAlarmSettingBinding5 = this.this$0.binding;
                        if (activityAlarmSettingBinding5 == null) {
                            kotlin.jvm.internal.j.y("binding");
                        } else {
                            activityAlarmSettingBinding = activityAlarmSettingBinding5;
                        }
                        activityAlarmSettingBinding.f25489w.setVisibility(8);
                        return;
                    }
                    if (i11 == 3) {
                        ActivityAlarmSettingBinding activityAlarmSettingBinding6 = this.this$0.binding;
                        if (activityAlarmSettingBinding6 == null) {
                            kotlin.jvm.internal.j.y("binding");
                            activityAlarmSettingBinding6 = null;
                        }
                        activityAlarmSettingBinding6.I.check(R.id.night_item);
                        ActivityAlarmSettingBinding activityAlarmSettingBinding7 = this.this$0.binding;
                        if (activityAlarmSettingBinding7 == null) {
                            kotlin.jvm.internal.j.y("binding");
                        } else {
                            activityAlarmSettingBinding = activityAlarmSettingBinding7;
                        }
                        activityAlarmSettingBinding.f25489w.setVisibility(8);
                        return;
                    }
                    if (i11 != 4) {
                        return;
                    }
                    ActivityAlarmSettingBinding activityAlarmSettingBinding8 = this.this$0.binding;
                    if (activityAlarmSettingBinding8 == null) {
                        kotlin.jvm.internal.j.y("binding");
                        activityAlarmSettingBinding8 = null;
                    }
                    activityAlarmSettingBinding8.I.check(R.id.custom_item);
                    ActivityAlarmSettingBinding activityAlarmSettingBinding9 = this.this$0.binding;
                    if (activityAlarmSettingBinding9 == null) {
                        kotlin.jvm.internal.j.y("binding");
                    } else {
                        activityAlarmSettingBinding = activityAlarmSettingBinding9;
                    }
                    activityAlarmSettingBinding.f25489w.setVisibility(0);
                }
            }
        };
        mutableLiveData.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmSettingActivity.mh(lVar, obj);
            }
        });
        AlarmSettingViewModel alarmSettingViewModel5 = this.viewModel;
        if (alarmSettingViewModel5 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            alarmSettingViewModel2 = alarmSettingViewModel5;
        }
        alarmSettingViewModel2.f59760s.addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() { // from class: com.tplink.iot.view.ipcamera.setting.AlarmSettingActivity$initObserver$4
            @Override // androidx.databinding.Observable.OnPropertyChangedCallback
            public void onPropertyChanged(Observable observable, int i11) {
                AlarmSettingViewModel alarmSettingViewModel6 = this.f53221a.viewModel;
                ActivityAlarmSettingBinding activityAlarmSettingBinding = null;
                if (alarmSettingViewModel6 == null) {
                    kotlin.jvm.internal.j.y("viewModel");
                    alarmSettingViewModel6 = null;
                }
                String str = alarmSettingViewModel6.f59760s.get();
                kotlin.jvm.internal.j.e(str);
                if (kotlin.text.t.C(str, "0", false, 2, null)) {
                    ActivityAlarmSettingBinding activityAlarmSettingBinding2 = this.f53221a.binding;
                    if (activityAlarmSettingBinding2 == null) {
                        kotlin.jvm.internal.j.y("binding");
                        activityAlarmSettingBinding2 = null;
                    }
                    activityAlarmSettingBinding2.f25473d.setVisibility(8);
                    ActivityAlarmSettingBinding activityAlarmSettingBinding3 = this.f53221a.binding;
                    if (activityAlarmSettingBinding3 == null) {
                        kotlin.jvm.internal.j.y("binding");
                    } else {
                        activityAlarmSettingBinding = activityAlarmSettingBinding3;
                    }
                    ViewGroup.LayoutParams layoutParams = activityAlarmSettingBinding.f25474e.getLayoutParams();
                    kotlin.jvm.internal.j.f(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    ((RelativeLayout.LayoutParams) layoutParams).addRule(15, -1);
                    return;
                }
                ActivityAlarmSettingBinding activityAlarmSettingBinding4 = this.f53221a.binding;
                if (activityAlarmSettingBinding4 == null) {
                    kotlin.jvm.internal.j.y("binding");
                    activityAlarmSettingBinding4 = null;
                }
                activityAlarmSettingBinding4.f25473d.setVisibility(0);
                ActivityAlarmSettingBinding activityAlarmSettingBinding5 = this.f53221a.binding;
                if (activityAlarmSettingBinding5 == null) {
                    kotlin.jvm.internal.j.y("binding");
                } else {
                    activityAlarmSettingBinding = activityAlarmSettingBinding5;
                }
                ViewGroup.LayoutParams layoutParams2 = activityAlarmSettingBinding.f25474e.getLayoutParams();
                kotlin.jvm.internal.j.f(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                ((RelativeLayout.LayoutParams) layoutParams2).removeRule(15);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(AlarmSettingActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            com.tplink.libbaseui.base.utils.f0.w(this$0);
        } else {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(AlarmSettingActivity this$0, Boolean it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.g(it, "it");
        if (it.booleanValue()) {
            TSnackbar.y(this$0, this$0.getString(R.string.general_failed), -1).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void nh() {
        setToolbarTitle(R.string.camera_alarm_new);
    }

    private final List<BitwiseWeekDay> ph(boolean[] switches) {
        ArrayList arrayList = new ArrayList();
        List<BitwiseWeekDay> allDays = BitwiseWeekDayUtils.getAllDays();
        if (switches.length == allDays.size()) {
            int length = switches.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (switches[i11]) {
                    arrayList.add(allDays.get(i11));
                }
            }
        }
        return arrayList;
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53219g;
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

    public final void oh() {
        Intent intent = new Intent(this, (Class<?>) ScheduleEditActivity.class);
        intent.putExtra("canPastMidnight", true);
        intent.putExtra(RtspHeaders.Values.MODE, "modify");
        intent.putExtra("deletable", false);
        AlarmSettingViewModel alarmSettingViewModel = this.viewModel;
        AlarmSettingViewModel alarmSettingViewModel2 = null;
        if (alarmSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSettingViewModel = null;
        }
        intent.putExtra("startTime", alarmSettingViewModel.f59761v);
        AlarmSettingViewModel alarmSettingViewModel3 = this.viewModel;
        if (alarmSettingViewModel3 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSettingViewModel3 = null;
        }
        intent.putExtra("endTime", alarmSettingViewModel3.f59762w);
        String str = this.deviceIdMD5;
        if (str == null) {
            kotlin.jvm.internal.j.y("deviceIdMD5");
            str = null;
        }
        intent.putExtra("device_id_md5", str);
        AlarmSettingViewModel alarmSettingViewModel4 = this.viewModel;
        if (alarmSettingViewModel4 == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSettingViewModel4 = null;
        }
        n20.b bVarM = alarmSettingViewModel4.M();
        kotlin.jvm.internal.j.g(bVarM, "viewModel.alarmSchedule");
        int type = bVarM.b().getType();
        AlarmSettingViewModel alarmSettingViewModel5 = this.viewModel;
        if (alarmSettingViewModel5 == null) {
            kotlin.jvm.internal.j.y("viewModel");
        } else {
            alarmSettingViewModel2 = alarmSettingViewModel5;
        }
        intent.putExtra("weekDayArr", alarmSettingViewModel2.s0(type));
        startActivityForResult(intent, this.REQ_CODE_ALARM_PLAN);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (intent == null || i12 != 101) {
            return;
        }
        int intExtra = intent.getIntExtra("startTime", 0);
        int intExtra2 = intent.getIntExtra("endTime", 0);
        Object serializableExtra = intent.getSerializableExtra("weekDayArr");
        kotlin.jvm.internal.j.f(serializableExtra, "null cannot be cast to non-null type kotlin.BooleanArray");
        boolean[] zArr = (boolean[]) serializableExtra;
        AlarmSettingViewModel alarmSettingViewModel = this.viewModel;
        if (alarmSettingViewModel == null) {
            kotlin.jvm.internal.j.y("viewModel");
            alarmSettingViewModel = null;
        }
        alarmSettingViewModel.w0(true, intExtra, intExtra2, ph(zArr));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i11 = oo.a.alarm_switch;
        AlarmSettingViewModel alarmSettingViewModel = null;
        AlarmSettingViewModel alarmSettingViewModel2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        AlarmSettingViewModel alarmSettingViewModel3 = null;
        AlarmSettingViewModel alarmSettingViewModel4 = null;
        AlarmSettingViewModel alarmSettingViewModel5 = null;
        if (kotlin.jvm.internal.j.c(view, (CheckBox) _$_findCachedViewById(i11))) {
            AlarmSettingViewModel alarmSettingViewModel6 = this.viewModel;
            if (alarmSettingViewModel6 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                alarmSettingViewModel2 = alarmSettingViewModel6;
            }
            alarmSettingViewModel2.u0(((CheckBox) _$_findCachedViewById(i11)).isChecked());
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (RelativeLayout) _$_findCachedViewById(oo.a.alert_type_v1)) ? true : kotlin.jvm.internal.j.c(view, (RelativeLayout) _$_findCachedViewById(oo.a.alert_type_v2))) {
            AlarmTypeActivity.Companion companion = AlarmTypeActivity.INSTANCE;
            String str6 = this.deviceIdMD5;
            if (str6 == null) {
                kotlin.jvm.internal.j.y("deviceIdMD5");
            } else {
                str = str6;
            }
            companion.a(this, str, this.homeAwayStatus);
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (RelativeLayout) _$_findCachedViewById(oo.a.sound_type_v1))) {
            AlarmSoundActivity.Companion companion2 = AlarmSoundActivity.INSTANCE;
            String str7 = this.deviceIdMD5;
            if (str7 == null) {
                kotlin.jvm.internal.j.y("deviceIdMD5");
            } else {
                str2 = str7;
            }
            companion2.a(this, str2, this.homeAwayStatus);
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (RelativeLayout) _$_findCachedViewById(oo.a.ring_tone_setting))) {
            String str8 = this.deviceIdMD5;
            if (str8 == null) {
                kotlin.jvm.internal.j.y("deviceIdMD5");
            } else {
                str3 = str8;
            }
            AlarmSoundV2Activity.Ch(this, str3, this.homeAwayStatus);
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (RelativeLayout) _$_findCachedViewById(oo.a.alarm_duration))) {
            AlarmDurationActivity.Companion companion3 = AlarmDurationActivity.INSTANCE;
            String str9 = this.deviceIdMD5;
            if (str9 == null) {
                kotlin.jvm.internal.j.y("deviceIdMD5");
            } else {
                str4 = str9;
            }
            companion3.a(this, str4, this.homeAwayStatus);
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (RelativeLayout) _$_findCachedViewById(oo.a.alarm_event_type))) {
            AlarmEventTypeSettingActivity.Companion companion4 = AlarmEventTypeSettingActivity.INSTANCE;
            String str10 = this.deviceIdMD5;
            if (str10 == null) {
                kotlin.jvm.internal.j.y("deviceIdMD5");
            } else {
                str5 = str10;
            }
            companion4.a(this, str5, this.homeAwayStatus);
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (RadioButton) _$_findCachedViewById(oo.a.all_day_item))) {
            AlarmSettingViewModel alarmSettingViewModel7 = this.viewModel;
            if (alarmSettingViewModel7 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                alarmSettingViewModel3 = alarmSettingViewModel7;
            }
            alarmSettingViewModel3.o0();
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (RadioButton) _$_findCachedViewById(oo.a.day_item))) {
            AlarmSettingViewModel alarmSettingViewModel8 = this.viewModel;
            if (alarmSettingViewModel8 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                alarmSettingViewModel4 = alarmSettingViewModel8;
            }
            alarmSettingViewModel4.p0();
            return;
        }
        if (kotlin.jvm.internal.j.c(view, (RadioButton) _$_findCachedViewById(oo.a.night_item))) {
            AlarmSettingViewModel alarmSettingViewModel9 = this.viewModel;
            if (alarmSettingViewModel9 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                alarmSettingViewModel5 = alarmSettingViewModel9;
            }
            alarmSettingViewModel5.q0();
            return;
        }
        if (!kotlin.jvm.internal.j.c(view, (RadioButton) _$_findCachedViewById(oo.a.custom_item))) {
            if (kotlin.jvm.internal.j.c(view, (RelativeLayout) _$_findCachedViewById(oo.a.item_schedule_container))) {
                oh();
            }
        } else {
            AlarmSettingViewModel alarmSettingViewModel10 = this.viewModel;
            if (alarmSettingViewModel10 == null) {
                kotlin.jvm.internal.j.y("viewModel");
            } else {
                alarmSettingViewModel = alarmSettingViewModel10;
            }
            alarmSettingViewModel.r0();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_alarm_setting);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…t.activity_alarm_setting)");
        this.binding = (ActivityAlarmSettingBinding) contentView;
        nh();
        initData();
        jh();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.isJustRestart = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.isJustRestart) {
            AlarmSettingViewModel alarmSettingViewModel = this.viewModel;
            if (alarmSettingViewModel == null) {
                kotlin.jvm.internal.j.y("viewModel");
                alarmSettingViewModel = null;
            }
            alarmSettingViewModel.n0();
        }
        this.isJustRestart = false;
    }
}
