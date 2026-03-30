package com.tplink.iot.kasadevices.kasahub.view.alarm;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.FragmentKasaHubAlarmSoundSettingsBinding;
import com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmConfigure;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s;
import yf0.l;

/* JADX INFO: compiled from: KasaHubAlarmSoundSettingsFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00013B\u0007¢\u0006\u0004\b0\u00101J\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0011H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00064"}, d2 = {"Lcom/tplink/iot/kasadevices/kasahub/view/alarm/KasaHubAlarmSoundSettingsFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaHubAlarmSoundSettingsBinding;", "Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter$a;", "", "", "ringtoneTypeList", "Lpf0/j;", "Gd", "volume", "Od", "ringtoneType", "Ld", "Lar/a;", "item", "Lze0/a;", "Cd", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmVolume;", "Ad", "", "td", "yd", "getLayoutId", "initView", "Zc", "Landroid/content/Context;", "context", "onAttach", "", "onBackPressed", "Ea", "Rb", "Lcom/tplink/iot/devices/iothub/view/alarm/f;", "i", "Lcom/tplink/iot/devices/iothub/view/alarm/f;", "mHost", "Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter;", "k", "Lpf0/f;", "ud", "()Lcom/tplink/iot/devices/iothub/adapter/AlarmTypeAdapter;", "mRingtoneTypeAdapter", "o", "Z", "mRingtoneTypeListLoaded", "p", "Ljava/lang/String;", "mPendingSelectRingtoneType", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaHubAlarmSoundSettingsFragment extends IoTMVVMBaseFragment<FragmentKasaHubAlarmSoundSettingsBinding> implements AlarmTypeAdapter.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private com.tplink.iot.devices.iothub.view.alarm.f mHost;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mRingtoneTypeListLoaded;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String mPendingSelectRingtoneType;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f42568q = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mRingtoneTypeAdapter = kotlin.b.b(new yf0.a<AlarmTypeAdapter>() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.KasaHubAlarmSoundSettingsFragment$mRingtoneTypeAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final AlarmTypeAdapter invoke() {
            Context contextRequireContext = this.this$0.requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
            return new AlarmTypeAdapter(contextRequireContext);
        }
    });

    /* JADX INFO: compiled from: KasaHubAlarmSoundSettingsFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42569a;

        static {
            int[] iArr = new int[AlarmVolume.values().length];
            try {
                iArr[AlarmVolume.MUTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlarmVolume.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AlarmVolume.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AlarmVolume.HIGH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f42569a = iArr;
        }
    }

    /* JADX INFO: compiled from: KasaHubAlarmSoundSettingsFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/kasadevices/kasahub/view/alarm/KasaHubAlarmSoundSettingsFragment$c", "Lcom/tplink/iot/widget/SmoothSeekbar$b;", "", "visibleProgress", "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SmoothSeekbar.b {
        c() {
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void a(int i11) {
            KasaHubAlarmSoundSettingsFragment.jd(KasaHubAlarmSoundSettingsFragment.this).d(Integer.valueOf(i11));
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void b(int i11) {
            KasaHubAlarmSoundSettingsFragment kasaHubAlarmSoundSettingsFragment = KasaHubAlarmSoundSettingsFragment.this;
            kasaHubAlarmSoundSettingsFragment.Ad(kasaHubAlarmSoundSettingsFragment.yd());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ad(AlarmVolume alarmVolume) {
        AlarmConfigure alarmConfigureXf;
        AlarmConfigure alarmConfigureXf2;
        com.tplink.iot.devices.iothub.view.alarm.f fVar = this.mHost;
        String type = null;
        if (!kotlin.jvm.internal.j.c((fVar == null || (alarmConfigureXf2 = fVar.xf()) == null) ? null : alarmConfigureXf2.getVolume(), alarmVolume.getValue())) {
            com.tplink.iot.devices.iothub.view.alarm.f fVar2 = this.mHost;
            if (fVar2 != null) {
                fVar2.U1(alarmVolume.getValue());
            }
            String strT = ud().t();
            if (strT == null) {
                com.tplink.iot.devices.iothub.view.alarm.f fVar3 = this.mHost;
                if (fVar3 != null && (alarmConfigureXf = fVar3.xf()) != null) {
                    type = alarmConfigureXf.getType();
                }
                strT = type == null ? "" : type;
            }
            com.tplink.iot.devices.iothub.view.alarm.f fVar4 = this.mHost;
            if (fVar4 != null) {
                fVar4.A4(strT, alarmVolume.getValue()).C();
            }
        }
    }

    private final ze0.a Cd(ar.a item) {
        ze0.a aVarA4;
        String value = yd().getValue();
        com.tplink.iot.devices.iothub.view.alarm.f fVar = this.mHost;
        if (fVar != null && (aVarA4 = fVar.A4(item.getTypeName(), value)) != null) {
            return aVarA4;
        }
        ze0.a aVarE = ze0.a.e();
        kotlin.jvm.internal.j.g(aVarE, "complete()");
        return aVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Gd(List<String> list) {
        this.mRingtoneTypeListLoaded = true;
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(s.s(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new ar.a((String) it.next()));
        }
        ud().E(arrayList);
        String str = this.mPendingSelectRingtoneType;
        if (str != null) {
            ud().y(str);
            this.mPendingSelectRingtoneType = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ld(String str) {
        if (!this.mRingtoneTypeListLoaded) {
            this.mPendingSelectRingtoneType = str;
        } else {
            this.mPendingSelectRingtoneType = null;
            ud().y(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Od(String str) {
        int iTd = td(AlarmVolume.INSTANCE.fromStringOrHigh(str));
        getMBinding().f32950b.setVisibleProgress(iTd);
        getMBinding().d(Integer.valueOf(iTd));
    }

    public static final /* synthetic */ FragmentKasaHubAlarmSoundSettingsBinding jd(KasaHubAlarmSoundSettingsFragment kasaHubAlarmSoundSettingsFragment) {
        return kasaHubAlarmSoundSettingsFragment.getMBinding();
    }

    private final int td(AlarmVolume volume) {
        int i11 = b.f42569a[volume.ordinal()];
        if (i11 == 1 || i11 == 2) {
            return 1;
        }
        if (i11 == 3) {
            return 2;
        }
        if (i11 == 4) {
            return 3;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final AlarmTypeAdapter ud() {
        return (AlarmTypeAdapter) this.mRingtoneTypeAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AlarmVolume yd() {
        int visibleProgress = getMBinding().f32950b.getVisibleProgress();
        return visibleProgress != 1 ? visibleProgress != 2 ? visibleProgress != 3 ? AlarmVolume.HIGH : AlarmVolume.HIGH : AlarmVolume.NORMAL : AlarmVolume.LOW;
    }

    @Override // com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter.a
    public void Ea(ar.a item) {
        kotlin.jvm.internal.j.h(item, "item");
        Cd(item).C();
    }

    @Override // com.tplink.iot.devices.iothub.adapter.AlarmTypeAdapter.a
    public void Rb(ar.a item) {
        ze0.a aVarQ9;
        kotlin.jvm.internal.j.h(item, "item");
        com.tplink.iot.devices.iothub.view.alarm.f fVar = this.mHost;
        if (fVar != null) {
            fVar.We(item.getTypeName());
        }
        com.tplink.iot.devices.iothub.view.alarm.f fVar2 = this.mHost;
        if (fVar2 == null || (aVarQ9 = fVar2.q9()) == null) {
            return;
        }
        aVarQ9.C();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        LiveData<AlarmConfigure> liveDataZg;
        LiveData<List<String>> liveDataW8;
        com.tplink.iot.devices.iothub.view.alarm.f fVar = this.mHost;
        if (fVar != null && (liveDataW8 = fVar.w8()) != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            final l<List<? extends String>, pf0.j> lVar = new l<List<? extends String>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.KasaHubAlarmSoundSettingsFragment$subscribeToViewModel$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends String> list) {
                    invoke2((List<String>) list);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(List<String> list) {
                    if (list != null) {
                        this.this$0.Gd(list);
                    }
                }
            };
            liveDataW8.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.j
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    KasaHubAlarmSoundSettingsFragment.Dd(lVar, obj);
                }
            });
        }
        com.tplink.iot.devices.iothub.view.alarm.f fVar2 = this.mHost;
        if (fVar2 == null || (liveDataZg = fVar2.Zg()) == null) {
            return;
        }
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final l<AlarmConfigure, pf0.j> lVar2 = new l<AlarmConfigure, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.KasaHubAlarmSoundSettingsFragment$subscribeToViewModel$2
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
                if (alarmConfigure != null) {
                    KasaHubAlarmSoundSettingsFragment kasaHubAlarmSoundSettingsFragment = this.this$0;
                    kasaHubAlarmSoundSettingsFragment.Od(alarmConfigure.getVolume());
                    kasaHubAlarmSoundSettingsFragment.Ld(alarmConfigure.getType());
                }
            }
        };
        liveDataZg.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.kasahub.view.alarm.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaHubAlarmSoundSettingsFragment.Ed(lVar2, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f42568q.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_hub_alarm_sound_settings;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        ud().A(this);
        getMBinding().f32949a.setAdapter(ud());
        getMBinding().f32950b.setVisibleProgressListener(new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        super.onAttach(context);
        com.tplink.iot.devices.iothub.view.alarm.f fVar = null;
        com.tplink.iot.devices.iothub.view.alarm.f fVar2 = context instanceof com.tplink.iot.devices.iothub.view.alarm.f ? (com.tplink.iot.devices.iothub.view.alarm.f) context : null;
        if (fVar2 == null) {
            LifecycleOwner parentFragment = getParentFragment();
            if (parentFragment instanceof com.tplink.iot.devices.iothub.view.alarm.f) {
                fVar = (com.tplink.iot.devices.iothub.view.alarm.f) parentFragment;
            }
        } else {
            fVar = fVar2;
        }
        this.mHost = fVar;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        ze0.a aVarQ9;
        com.tplink.iot.devices.iothub.view.alarm.f fVar = this.mHost;
        if (fVar != null && (aVarQ9 = fVar.q9()) != null) {
            aVarQ9.C();
        }
        return super.onBackPressed();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
