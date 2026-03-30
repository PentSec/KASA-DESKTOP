package com.tplink.iot.view.ipcamera.setting;

import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.notification.NotificationPushListAdapter;
import com.tplink.iot.databinding.ActivityMsgPushEventSettingBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.MsgPushEventSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.PushEventItem;
import com.tplink.libtapocameranetwork.model.Switch;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MsgPushEventSettingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001f\u0010\u001dJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001e\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/MsgPushEventSettingActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityMsgPushEventSettingBinding;", "Lpf0/j;", "ih", "", "getLayoutId", "initView", "initData", "loadData", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "subscribeToViewModel", "onBackPressed", "Lcom/tplink/iot/adapter/notification/NotificationPushListAdapter;", "a", "Lcom/tplink/iot/adapter/notification/NotificationPushListAdapter;", "mNotificationAdapter", "Lcom/tplink/iot/viewmodel/ipcamera/setting/MsgPushEventSettingViewModel;", "b", "Lpf0/f;", "hh", "()Lcom/tplink/iot/viewmodel/ipcamera/setting/MsgPushEventSettingViewModel;", "mViewModel", "c", "I", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MsgPushEventSettingActivity extends IoTMVVMBaseActivity<ActivityMsgPushEventSettingBinding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private NotificationPushListAdapter mNotificationAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f53535d = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<MsgPushEventSettingViewModel>() { // from class: com.tplink.iot.view.ipcamera.setting.MsgPushEventSettingActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final MsgPushEventSettingViewModel invoke() {
            MsgPushEventSettingActivity msgPushEventSettingActivity = this.this$0;
            return (MsgPushEventSettingViewModel) ((AndroidViewModel) new ViewModelProvider(msgPushEventSettingActivity, new CameraViewModelFactory(msgPushEventSettingActivity, msgPushEventSettingActivity.getMDeviceIdMD5())).get(MsgPushEventSettingViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: compiled from: MsgPushEventSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/ipcamera/setting/MsgPushEventSettingActivity$a", "Lcom/tplink/iot/adapter/notification/NotificationPushListAdapter$a;", "", "checked", "", "pushType", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements NotificationPushListAdapter.a {
        a() {
        }

        @Override // com.tplink.iot.adapter.notification.NotificationPushListAdapter.a
        public void a(boolean z11, String pushType) {
            kotlin.jvm.internal.j.h(pushType, "pushType");
            NotificationPushListAdapter notificationPushListAdapter = MsgPushEventSettingActivity.this.mNotificationAdapter;
            if (notificationPushListAdapter == null) {
                kotlin.jvm.internal.j.y("mNotificationAdapter");
                notificationPushListAdapter = null;
            }
            notificationPushListAdapter.n(pushType, (z11 ? Switch.ON : Switch.OFF).getValue());
        }
    }

    private final void ih() {
        MsgPushEventSettingViewModel msgPushEventSettingViewModelHh = hh();
        NotificationPushListAdapter notificationPushListAdapter = this.mNotificationAdapter;
        if (notificationPushListAdapter == null) {
            kotlin.jvm.internal.j.y("mNotificationAdapter");
            notificationPushListAdapter = null;
        }
        msgPushEventSettingViewModelHh.N(notificationPushListAdapter.o(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.MsgPushEventSettingActivity$savePushEventSetting$1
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
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.MsgPushEventSettingActivity$savePushEventSetting$2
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
                final MsgPushEventSettingActivity msgPushEventSettingActivity = this.this$0;
                com.tplink.iot.Utils.extension.l.k(msgPushEventSettingActivity, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.MsgPushEventSettingActivity$savePushEventSetting$2.1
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
                        msgPushEventSettingActivity.finish();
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
        this.f53535d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53535d;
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
        return R.layout.activity_msg_push_event_setting;
    }

    public final MsgPushEventSettingViewModel hh() {
        return (MsgPushEventSettingViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        this.homeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.notification_type);
        NotificationPushListAdapter notificationPushListAdapter = null;
        NotificationPushListAdapter notificationPushListAdapter2 = new NotificationPushListAdapter(this, null, 2, null);
        this.mNotificationAdapter = notificationPushListAdapter2;
        notificationPushListAdapter2.t(getMDeviceIdMD5());
        RecyclerView recyclerView = getMBinding().f28395b;
        NotificationPushListAdapter notificationPushListAdapter3 = this.mNotificationAdapter;
        if (notificationPushListAdapter3 == null) {
            kotlin.jvm.internal.j.y("mNotificationAdapter");
            notificationPushListAdapter3 = null;
        }
        recyclerView.setAdapter(notificationPushListAdapter3);
        NotificationPushListAdapter notificationPushListAdapter4 = this.mNotificationAdapter;
        if (notificationPushListAdapter4 == null) {
            kotlin.jvm.internal.j.y("mNotificationAdapter");
        } else {
            notificationPushListAdapter = notificationPushListAdapter4;
        }
        notificationPushListAdapter.u(new a());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        super.loadData();
        hh().C(this.homeAwayStatus);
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
    public void subscribeToViewModel() {
        getMBinding().d(hh());
        MutableLiveData<List<PushEventItem>> mutableLiveDataB = hh().B();
        final yf0.l<List<? extends PushEventItem>, pf0.j> lVar = new yf0.l<List<? extends PushEventItem>, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.MsgPushEventSettingActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends PushEventItem> list) {
                invoke2((List<PushEventItem>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PushEventItem> list) {
                if (list != null) {
                    NotificationPushListAdapter notificationPushListAdapter = MsgPushEventSettingActivity.this.mNotificationAdapter;
                    if (notificationPushListAdapter == null) {
                        kotlin.jvm.internal.j.y("mNotificationAdapter");
                        notificationPushListAdapter = null;
                    }
                    notificationPushListAdapter.v(list);
                }
            }
        };
        mutableLiveDataB.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.o8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MsgPushEventSettingActivity.jh(lVar, obj);
            }
        });
    }
}
