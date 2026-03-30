package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.camera.EventTypeListAdapter;
import com.tplink.iot.databinding.ActivityAlarmEventSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.AlarmEventTypeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.AlarmType;
import com.tplink.libtapocameranetwork.model.Switch;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AlarmEventTypeSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u001e\u0010\u001cJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001d\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/AlarmEventTypeSettingActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityAlarmEventSettingBinding;", "Lpf0/j;", "ih", "", "getLayoutId", "initData", "setupDataBinding", "subscribeToViewModel", "loadData", "initView", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "onBackPressed", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/AlarmEventTypeViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/AlarmEventTypeViewModel;", "mViewModel", "Lcom/tplink/iot/adapter/camera/EventTypeListAdapter;", "b", "Lcom/tplink/iot/adapter/camera/EventTypeListAdapter;", "mTypeAdapter", "c", "I", "getMHomeAwayStatus$annotations", "()V", "mHomeAwayStatus", "<init>", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AlarmEventTypeSettingActivity extends IoTMVVMBaseActivity<ActivityAlarmEventSettingBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private AlarmEventTypeViewModel mViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private EventTypeListAdapter mTypeAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f53210d = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mHomeAwayStatus = 3;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.AlarmEventTypeSettingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AlarmEventTypeSettingActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/AlarmEventTypeSettingActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) AlarmEventTypeSettingActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("detection_home_mode", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AlarmEventTypeSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/ipcamera/setting/AlarmEventTypeSettingActivity$b", "Lcom/tplink/iot/adapter/camera/EventTypeListAdapter$a;", "", "checked", "", "eventType", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements EventTypeListAdapter.a {
        b() {
        }

        @Override // com.tplink.iot.adapter.camera.EventTypeListAdapter.a
        public void a(boolean z11, String eventType) {
            kotlin.jvm.internal.j.h(eventType, "eventType");
            EventTypeListAdapter eventTypeListAdapter = AlarmEventTypeSettingActivity.this.mTypeAdapter;
            if (eventTypeListAdapter == null) {
                kotlin.jvm.internal.j.y("mTypeAdapter");
                eventTypeListAdapter = null;
            }
            eventTypeListAdapter.n(eventType, (z11 ? Switch.ON : Switch.OFF).getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ih() {
        AlarmEventTypeViewModel alarmEventTypeViewModel = this.mViewModel;
        EventTypeListAdapter eventTypeListAdapter = null;
        if (alarmEventTypeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            alarmEventTypeViewModel = null;
        }
        EventTypeListAdapter eventTypeListAdapter2 = this.mTypeAdapter;
        if (eventTypeListAdapter2 == null) {
            kotlin.jvm.internal.j.y("mTypeAdapter");
        } else {
            eventTypeListAdapter = eventTypeListAdapter2;
        }
        alarmEventTypeViewModel.K(eventTypeListAdapter.p(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.AlarmEventTypeSettingActivity$saveAlarmEventTypeSetting$1
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.finish();
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.AlarmEventTypeSettingActivity$saveAlarmEventTypeSetting$2
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                final AlarmEventTypeSettingActivity alarmEventTypeSettingActivity = this.this$0;
                com.tplink.iot.Utils.extension.l.k(alarmEventTypeSettingActivity, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.AlarmEventTypeSettingActivity$saveAlarmEventTypeSetting$2.1
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        alarmEventTypeSettingActivity.finish();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f53210d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53210d;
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

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_alarm_event_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        this.mViewModel = (AlarmEventTypeViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(AlarmEventTypeViewModel.class);
        this.mHomeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.camera_alarm_event_type);
        AlarmEventTypeViewModel alarmEventTypeViewModel = null;
        EventTypeListAdapter eventTypeListAdapter = new EventTypeListAdapter(this, null, 2, null);
        this.mTypeAdapter = eventTypeListAdapter;
        eventTypeListAdapter.v(getMDeviceIdMD5());
        RecyclerView recyclerView = getMBinding().f25461b;
        EventTypeListAdapter eventTypeListAdapter2 = this.mTypeAdapter;
        if (eventTypeListAdapter2 == null) {
            kotlin.jvm.internal.j.y("mTypeAdapter");
            eventTypeListAdapter2 = null;
        }
        recyclerView.setAdapter(eventTypeListAdapter2);
        EventTypeListAdapter eventTypeListAdapter3 = this.mTypeAdapter;
        if (eventTypeListAdapter3 == null) {
            kotlin.jvm.internal.j.y("mTypeAdapter");
            eventTypeListAdapter3 = null;
        }
        eventTypeListAdapter3.w(new b());
        AlarmEventTypeViewModel alarmEventTypeViewModel2 = this.mViewModel;
        if (alarmEventTypeViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            alarmEventTypeViewModel = alarmEventTypeViewModel2;
        }
        MutableLiveData<String> mutableLiveDataZ = alarmEventTypeViewModel.z();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.AlarmEventTypeSettingActivity.initView.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                TSnackbar.y(AlarmEventTypeSettingActivity.this, str, 0).O();
            }
        };
        mutableLiveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmEventTypeSettingActivity.hh(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        super.loadData();
        AlarmEventTypeViewModel alarmEventTypeViewModel = this.mViewModel;
        if (alarmEventTypeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            alarmEventTypeViewModel = null;
        }
        alarmEventTypeViewModel.B(this.mHomeAwayStatus);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ih();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return false;
        }
        ih();
        return false;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityAlarmEventSettingBinding mBinding = getMBinding();
        AlarmEventTypeViewModel alarmEventTypeViewModel = this.mViewModel;
        if (alarmEventTypeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            alarmEventTypeViewModel = null;
        }
        mBinding.d(alarmEventTypeViewModel);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        AlarmEventTypeViewModel alarmEventTypeViewModel = this.mViewModel;
        if (alarmEventTypeViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            alarmEventTypeViewModel = null;
        }
        MutableLiveData<ArrayList<AlarmType>> mutableLiveDataA = alarmEventTypeViewModel.A();
        final yf0.l<ArrayList<AlarmType>, pf0.j> lVar = new yf0.l<ArrayList<AlarmType>, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.AlarmEventTypeSettingActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ArrayList<AlarmType> arrayList) {
                invoke2(arrayList);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ArrayList<AlarmType> arrayList) {
                if (arrayList != null) {
                    EventTypeListAdapter eventTypeListAdapter = AlarmEventTypeSettingActivity.this.mTypeAdapter;
                    if (eventTypeListAdapter == null) {
                        kotlin.jvm.internal.j.y("mTypeAdapter");
                        eventTypeListAdapter = null;
                    }
                    eventTypeListAdapter.u(arrayList);
                }
            }
        };
        mutableLiveDataA.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmEventTypeSettingActivity.jh(lVar, obj);
            }
        });
    }
}
