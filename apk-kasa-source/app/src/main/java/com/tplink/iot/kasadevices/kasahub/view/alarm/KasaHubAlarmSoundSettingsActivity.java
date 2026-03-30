package com.tplink.iot.kasadevices.kasahub.view.alarm;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityKasaHubAlarmSoundSettingsBinding;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.iothub.viewmodel.alarm.HubAlarmSoundSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmConfigure;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.params.PlayAlarmParams;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import yf0.l;

/* JADX INFO: compiled from: KasaHubAlarmSoundSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0016B\u0007¢\u0006\u0004\b/\u00100J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006H\u0016R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0%0$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0016\u0010,\u001a\u0004\u0018\u00010)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010'¨\u00062"}, d2 = {"Lcom/tplink/iot/kasadevices/kasahub/view/alarm/KasaHubAlarmSoundSettingsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaHubAlarmSoundSettingsBinding;", "Lcom/tplink/iot/devices/iothub/view/alarm/f;", "Lpf0/j;", "qh", "", "getLayoutId", "initView", "subscribeToViewModel", "loadData", "", "ringtoneType", "volume", "Lze0/a;", "A4", "q9", "U1", "We", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Pb", "Lcom/tplink/iot/devices/iothub/viewmodel/alarm/HubAlarmSoundSettingsViewModel;", "a", "Lpf0/f;", "mh", "()Lcom/tplink/iot/devices/iothub/viewmodel/alarm/HubAlarmSoundSettingsViewModel;", "mViewModel", "Landroid/widget/TextView;", "b", "lh", "()Landroid/widget/TextView;", "mSaveTextView", "Lcom/tplink/iot/kasadevices/kasahub/view/alarm/KasaHubAlarmSoundSettingsFragment;", "c", "Lcom/tplink/iot/kasadevices/kasahub/view/alarm/KasaHubAlarmSoundSettingsFragment;", "mHubAlarmSoundSettingsFragment", "Landroidx/lifecycle/LiveData;", "", "w8", "()Landroidx/lifecycle/LiveData;", "supportAlarmTypeListLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "xf", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "cachedAlarmConfigure", "Zg", "alarmConfigureLiveData", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaHubAlarmSoundSettingsActivity extends IoTMVVMBaseActivity<ActivityKasaHubAlarmSoundSettingsBinding> implements com.tplink.iot.devices.iothub.view.alarm.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private KasaHubAlarmSoundSettingsFragment mHubAlarmSoundSettingsFragment;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f42562d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<HubAlarmSoundSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.KasaHubAlarmSoundSettingsActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final HubAlarmSoundSettingsViewModel invoke() {
            KasaHubAlarmSoundSettingsActivity kasaHubAlarmSoundSettingsActivity = this.this$0;
            return (HubAlarmSoundSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaHubAlarmSoundSettingsActivity, new IoTViewModelFactory(kasaHubAlarmSoundSettingsActivity, kasaHubAlarmSoundSettingsActivity.getMDeviceIdMD5())).get(HubAlarmSoundSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSaveTextView = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.KasaHubAlarmSoundSettingsActivity$mSaveTextView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            return (TextView) this.this$0.getMBinding().f27279b.findViewById(R.id.text_nav_action);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasahub.view.alarm.KasaHubAlarmSoundSettingsActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: KasaHubAlarmSoundSettingsActivity.kt */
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
            RxJavaTransformersKt.t((KasaHubAlarmSoundSettingsActivity) this.receiver, aVar, null, null, 6, null);
        }
    }

    private final TextView lh() {
        return (TextView) this.mSaveTextView.getValue();
    }

    private final HubAlarmSoundSettingsViewModel mh() {
        return (HubAlarmSoundSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(KasaHubAlarmSoundSettingsActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mh().D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qh() {
        boolean z11 = !kotlin.jvm.internal.j.c(mh().getAlarmConfigure(), mh().w());
        TextView textViewLh = lh();
        if (textViewLh != null) {
            textViewLh.setEnabled(z11);
            textViewLh.setAlpha(z11 ? 1.0f : 0.5f);
        }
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
        return mh().C(new PlayAlarmParams(ringtoneType, volume, 0));
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public void Pb(int i11) {
        AlarmConfigure alarmConfigure = mh().getAlarmConfigure();
        if (alarmConfigure != null) {
            alarmConfigure.setDuration(i11);
        }
        qh();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public void U1(String volume) {
        kotlin.jvm.internal.j.h(volume, "volume");
        AlarmConfigure alarmConfigure = mh().getAlarmConfigure();
        if (alarmConfigure != null) {
            alarmConfigure.setVolume(volume);
        }
        qh();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public void We(String ringtoneType) {
        kotlin.jvm.internal.j.h(ringtoneType, "ringtoneType");
        AlarmConfigure alarmConfigure = mh().getAlarmConfigure();
        if (alarmConfigure != null) {
            alarmConfigure.setType(ringtoneType);
        }
        qh();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public LiveData<AlarmConfigure> Zg() {
        return mh().v();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f42562d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f42562d;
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
        return R.layout.activity_kasa_hub_alarm_sound_settings;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        StatusBarUtils.m(this, R.color.kasa_common_background);
        TextView textViewLh = lh();
        if (textViewLh != null) {
            textViewLh.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaHubAlarmSoundSettingsActivity.nh(this.f42576a, view);
                }
            });
        }
        this.mHubAlarmSoundSettingsFragment = new KasaHubAlarmSoundSettingsFragment();
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        KasaHubAlarmSoundSettingsFragment kasaHubAlarmSoundSettingsFragment = this.mHubAlarmSoundSettingsFragment;
        if (kasaHubAlarmSoundSettingsFragment == null) {
            kotlin.jvm.internal.j.y("mHubAlarmSoundSettingsFragment");
            kasaHubAlarmSoundSettingsFragment = null;
        }
        fragmentTransactionBeginTransaction.add(R.id.fragment_container, kasaHubAlarmSoundSettingsFragment, "KasaHubAlarmSoundSettingsFragment").commit();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        mh().A();
        mh().s();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public ze0.a q9() {
        return mh().F();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MutableLiveData<p20.a<Integer>> requestEvent = mh().getRequestEvent();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        requestEvent.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubAlarmSoundSettingsActivity.subscribeToViewModel$lambda$1(anonymousClass1, obj);
            }
        });
        MutableLiveData<p20.a<Integer>> mutableLiveDataZ = mh().z();
        final l<p20.a<Integer>, pf0.j> lVar = new l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.KasaHubAlarmSoundSettingsActivity.subscribeToViewModel.2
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
                final KasaHubAlarmSoundSettingsActivity kasaHubAlarmSoundSettingsActivity = KasaHubAlarmSoundSettingsActivity.this;
                RxJavaTransformersKt.t(kasaHubAlarmSoundSettingsActivity, aVar, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.KasaHubAlarmSoundSettingsActivity.subscribeToViewModel.2.1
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
                        kasaHubAlarmSoundSettingsActivity.q9().C();
                        kasaHubAlarmSoundSettingsActivity.finish();
                    }
                }, null, 4, null);
            }
        };
        mutableLiveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubAlarmSoundSettingsActivity.oh(lVar, obj);
            }
        });
        LiveData<AlarmConfigure> liveDataV = mh().v();
        final l<AlarmConfigure, pf0.j> lVar2 = new l<AlarmConfigure, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.KasaHubAlarmSoundSettingsActivity.subscribeToViewModel.3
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
                KasaHubAlarmSoundSettingsActivity.this.qh();
            }
        };
        liveDataV.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubAlarmSoundSettingsActivity.ph(lVar2, obj);
            }
        });
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public LiveData<List<String>> w8() {
        return mh().B();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public AlarmConfigure xf() {
        return mh().getAlarmConfigure();
    }
}
