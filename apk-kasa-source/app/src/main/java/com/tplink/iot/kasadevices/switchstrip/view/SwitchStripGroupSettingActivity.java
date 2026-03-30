package com.tplink.iot.kasadevices.switchstrip.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.databinding.ActivitySwitchStripGroupSettingKasauiBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripSettingsViewModel;
import com.tplink.iot.kasadevices.switchstrip.adapter.SwitchStripGroupSettingAdapter;
import com.tplink.iot.view.group.device.DeviceShowGroupListActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchStripGroupSettingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b#\u0010$J&\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\u0006\u0010\r\u001a\u00020\u0007R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001e¨\u0006&"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/view/SwitchStripGroupSettingActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySwitchStripGroupSettingKasauiBinding;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "list", "Lpf0/j;", "kh", "", "getLayoutId", "initView", "subscribeToViewModel", "ph", "Lcom/tplink/iot/devices/switchstrip/viewmodel/SwitchStripSettingsViewModel;", "a", "Lpf0/f;", "mh", "()Lcom/tplink/iot/devices/switchstrip/viewmodel/SwitchStripSettingsViewModel;", "mViewModel", "Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter;", "b", "Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter;", "lh", "()Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter;", "nh", "(Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter;)V", "mAdapter", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "c", "Ljava/util/List;", "mDeviceList", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", "d", "mGroupInfoList", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchStripGroupSettingActivity extends IoTMVVMBaseActivity<ActivitySwitchStripGroupSettingKasauiBinding> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public SwitchStripGroupSettingAdapter mAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f44858e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<SwitchStripSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripGroupSettingActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SwitchStripSettingsViewModel invoke() {
            SwitchStripGroupSettingActivity switchStripGroupSettingActivity = this.this$0;
            SwitchStripGroupSettingActivity switchStripGroupSettingActivity2 = this.this$0;
            return (SwitchStripSettingsViewModel) new ViewModelProvider(switchStripGroupSettingActivity, new IoTViewModelFactory(switchStripGroupSettingActivity2, switchStripGroupSettingActivity2.getMDeviceIdMD5())).get(SwitchStripSettingsViewModel.class);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<BaseALIoTDevice> mDeviceList = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<GroupInfo> mGroupInfoList = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripGroupSettingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchStripGroupSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/view/SwitchStripGroupSettingActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) SwitchStripGroupSettingActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SwitchStripGroupSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/switchstrip/view/SwitchStripGroupSettingActivity$b", "Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter$b;", "", "deviceId", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements SwitchStripGroupSettingAdapter.b {
        b() {
        }

        @Override // com.tplink.iot.kasadevices.switchstrip.adapter.SwitchStripGroupSettingAdapter.b
        public void a(String deviceId) {
            kotlin.jvm.internal.j.h(deviceId, "deviceId");
            DeviceShowGroupListActivity.sh(SwitchStripGroupSettingActivity.this, deviceId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void kh(List<T> list, List<? extends T> list2) {
        list.clear();
        list.addAll(list2);
    }

    private final SwitchStripSettingsViewModel mh() {
        return (SwitchStripSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f44858e.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f44858e;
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
        return R.layout.activity_switch_strip_group_setting_kasaui;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.groups);
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.toolbar));
        nh(new SwitchStripGroupSettingAdapter(this));
        lh().r(new b());
        getMBinding().f30017a.setLayoutManager(new LinearLayoutManager(this, 1, false));
        getMBinding().f30017a.setAdapter(lh());
    }

    public final SwitchStripGroupSettingAdapter lh() {
        SwitchStripGroupSettingAdapter switchStripGroupSettingAdapter = this.mAdapter;
        if (switchStripGroupSettingAdapter != null) {
            return switchStripGroupSettingAdapter;
        }
        kotlin.jvm.internal.j.y("mAdapter");
        return null;
    }

    public final void nh(SwitchStripGroupSettingAdapter switchStripGroupSettingAdapter) {
        kotlin.jvm.internal.j.h(switchStripGroupSettingAdapter, "<set-?>");
        this.mAdapter = switchStripGroupSettingAdapter;
    }

    public final void ph() {
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : this.mDeviceList) {
            arrayList.add(new SwitchStripGroupSettingAdapter.DeviceGroupInfo(baseALIoTDevice, mh().M(this.mGroupInfoList, baseALIoTDevice.getDeviceIdMD5())));
        }
        lh().q(arrayList);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<List<BaseALIoTDevice>> liveDataH0 = mh().H0();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripGroupSettingActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> list) {
                if (list != null) {
                    SwitchStripGroupSettingActivity switchStripGroupSettingActivity = SwitchStripGroupSettingActivity.this;
                    switchStripGroupSettingActivity.kh(switchStripGroupSettingActivity.mDeviceList, list);
                    switchStripGroupSettingActivity.ph();
                }
            }
        };
        liveDataH0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripGroupSettingActivity.oh(lVar, obj);
            }
        });
        LiveData<List<GroupInfo>> liveDataS = mh().S();
        final yf0.l<List<? extends GroupInfo>, pf0.j> lVar2 = new yf0.l<List<? extends GroupInfo>, pf0.j>() { // from class: com.tplink.iot.kasadevices.switchstrip.view.SwitchStripGroupSettingActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends GroupInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends GroupInfo> list) {
                if (list != null) {
                    SwitchStripGroupSettingActivity switchStripGroupSettingActivity = SwitchStripGroupSettingActivity.this;
                    switchStripGroupSettingActivity.kh(switchStripGroupSettingActivity.mGroupInfoList, list);
                    switchStripGroupSettingActivity.ph();
                }
            }
        };
        liveDataS.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.switchstrip.view.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchStripGroupSettingActivity.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
    }
}
