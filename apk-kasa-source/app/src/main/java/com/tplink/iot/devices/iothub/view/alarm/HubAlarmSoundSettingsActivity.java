package com.tplink.iot.devices.iothub.view.alarm;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityHubAlarmSoundSettingsBinding;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.iothub.viewmodel.alarm.HubAlarmSoundSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmConfigure;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.params.PlayAlarmParams;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import uo.o;
import yf0.l;

/* JADX INFO: compiled from: HubAlarmSoundSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001dB\u0007¢\u0006\u0004\b4\u00105J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0006H\u0016R\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120*0)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0016\u00101\u001a\u0004\u0018\u00010.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010,¨\u00067"}, d2 = {"Lcom/tplink/iot/devices/iothub/view/alarm/HubAlarmSoundSettingsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityHubAlarmSoundSettingsBinding;", "Lcom/tplink/iot/devices/iothub/view/alarm/f;", "Lpf0/j;", "mh", "", "getLayoutId", "initView", "subscribeToViewModel", "loadData", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "", "ringtoneType", "volume", "Lze0/a;", "A4", "q9", "U1", "We", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Pb", "Lcom/tplink/iot/devices/iothub/viewmodel/alarm/HubAlarmSoundSettingsViewModel;", "a", "Lpf0/f;", "jh", "()Lcom/tplink/iot/devices/iothub/viewmodel/alarm/HubAlarmSoundSettingsViewModel;", "mViewModel", "b", "Landroid/view/MenuItem;", "mSaveBtn", "Lcom/tplink/iot/devices/iothub/view/alarm/HubAlarmSoundSettingsFragment;", "c", "Lcom/tplink/iot/devices/iothub/view/alarm/HubAlarmSoundSettingsFragment;", "mHubAlarmSoundSettingsFragment", "Landroidx/lifecycle/LiveData;", "", "w8", "()Landroidx/lifecycle/LiveData;", "supportAlarmTypeListLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "xf", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "cachedAlarmConfigure", "Zg", "alarmConfigureLiveData", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubAlarmSoundSettingsActivity extends IoTMVVMBaseActivity<ActivityHubAlarmSoundSettingsBinding> implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MenuItem mSaveBtn;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private HubAlarmSoundSettingsFragment mHubAlarmSoundSettingsFragment;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f40109d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<HubAlarmSoundSettingsViewModel>() { // from class: com.tplink.iot.devices.iothub.view.alarm.HubAlarmSoundSettingsActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final HubAlarmSoundSettingsViewModel invoke() {
            HubAlarmSoundSettingsActivity hubAlarmSoundSettingsActivity = this.this$0;
            return (HubAlarmSoundSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(hubAlarmSoundSettingsActivity, new IoTViewModelFactory(hubAlarmSoundSettingsActivity, hubAlarmSoundSettingsActivity.getMDeviceIdMD5())).get(HubAlarmSoundSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.iothub.view.alarm.HubAlarmSoundSettingsActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: HubAlarmSoundSettingsActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements l<p20.a<Integer>, pf0.j> {
        AnonymousClass1(Object obj) {
            super(1, obj, RxJavaTransformersKt.class, "showDialogForRequestEvent", "showDialogForRequestEvent(Landroid/app/Activity;Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", 1);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Integer> aVar) {
            RxJavaTransformersKt.t((HubAlarmSoundSettingsActivity) this.receiver, aVar, null, null, 6, null);
        }
    }

    private final HubAlarmSoundSettingsViewModel jh() {
        return (HubAlarmSoundSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mh() {
        boolean z11 = !kotlin.jvm.internal.j.c(jh().getAlarmConfigure(), jh().w());
        MenuItem menuItem = this.mSaveBtn;
        if (menuItem == null) {
            return;
        }
        menuItem.setEnabled(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public ze0.a A4(String ringtoneType, String volume) {
        kotlin.jvm.internal.j.h(ringtoneType, "ringtoneType");
        kotlin.jvm.internal.j.h(volume, "volume");
        return jh().C(new PlayAlarmParams(ringtoneType, volume, 0));
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public void Pb(int i11) {
        AlarmConfigure alarmConfigure = jh().getAlarmConfigure();
        if (alarmConfigure != null) {
            alarmConfigure.setDuration(i11);
        }
        mh();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public void U1(String volume) {
        kotlin.jvm.internal.j.h(volume, "volume");
        AlarmConfigure alarmConfigure = jh().getAlarmConfigure();
        if (alarmConfigure != null) {
            alarmConfigure.setVolume(volume);
        }
        mh();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public void We(String ringtoneType) {
        kotlin.jvm.internal.j.h(ringtoneType, "ringtoneType");
        AlarmConfigure alarmConfigure = jh().getAlarmConfigure();
        if (alarmConfigure != null) {
            alarmConfigure.setType(ringtoneType);
        }
        mh();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public LiveData<AlarmConfigure> Zg() {
        return jh().v();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40109d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40109d;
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
        return R.layout.activity_hub_alarm_sound_settings;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.camera_hub_siren_sound_settings);
        this.mHubAlarmSoundSettingsFragment = new HubAlarmSoundSettingsFragment();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        HubAlarmSoundSettingsFragment hubAlarmSoundSettingsFragment = this.mHubAlarmSoundSettingsFragment;
        if (hubAlarmSoundSettingsFragment == null) {
            kotlin.jvm.internal.j.y("mHubAlarmSoundSettingsFragment");
            hubAlarmSoundSettingsFragment = null;
        }
        fragmentTransactionBeginTransaction.add(R.id.fragment_container, hubAlarmSoundSettingsFragment, "HubAlarmSoundSettingsSimpleFragment").commit();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        jh().A();
        jh().s();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.mSaveBtn = menu != null ? menu.findItem(R.id.common_save) : null;
        mh();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId != R.id.common_save) {
            return super.onOptionsItemSelected(item);
        }
        o.k(getMDeviceIdMD5(), jh().getAlarmConfigure());
        jh().D();
        return true;
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public ze0.a q9() {
        return jh().F();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MutableLiveData<p20.a<Integer>> requestEvent = jh().getRequestEvent();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        requestEvent.observe(this, new Observer() { // from class: com.tplink.iot.devices.iothub.view.alarm.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubAlarmSoundSettingsActivity.kh(anonymousClass1, obj);
            }
        });
        MutableLiveData<p20.a<Integer>> mutableLiveDataZ = jh().z();
        final l<p20.a<Integer>, pf0.j> lVar = new l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.alarm.HubAlarmSoundSettingsActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                final HubAlarmSoundSettingsActivity hubAlarmSoundSettingsActivity = HubAlarmSoundSettingsActivity.this;
                RxJavaTransformersKt.t(hubAlarmSoundSettingsActivity, aVar, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.alarm.HubAlarmSoundSettingsActivity.subscribeToViewModel.2.1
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
                        hubAlarmSoundSettingsActivity.q9().C();
                        hubAlarmSoundSettingsActivity.finish();
                    }
                }, null, 4, null);
            }
        };
        mutableLiveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.devices.iothub.view.alarm.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubAlarmSoundSettingsActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        LiveData<AlarmConfigure> liveDataV = jh().v();
        final l<AlarmConfigure, pf0.j> lVar2 = new l<AlarmConfigure, pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.alarm.HubAlarmSoundSettingsActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AlarmConfigure alarmConfigure) {
                invoke2(alarmConfigure);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AlarmConfigure alarmConfigure) {
                HubAlarmSoundSettingsActivity.this.mh();
            }
        };
        liveDataV.observe(this, new Observer() { // from class: com.tplink.iot.devices.iothub.view.alarm.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubAlarmSoundSettingsActivity.lh(lVar2, obj);
            }
        });
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public LiveData<List<String>> w8() {
        return jh().B();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public AlarmConfigure xf() {
        return jh().getAlarmConfigure();
    }
}
