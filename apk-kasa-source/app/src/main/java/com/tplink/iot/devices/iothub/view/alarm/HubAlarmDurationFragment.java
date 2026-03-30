package com.tplink.iot.devices.iothub.view.alarm;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.databinding.FragmentAlarmDurationBinding;
import com.tplink.iot.devices.iothub.adapter.AlarmDurationAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmConfigure;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.p;
import kotlin.text.s;
import yf0.l;
import yf0.q;

/* JADX INFO: compiled from: HubAlarmDurationFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u001a\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u000bH\u0016R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0016\u0010+\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010&¨\u0006."}, d2 = {"Lcom/tplink/iot/devices/iothub/view/alarm/HubAlarmDurationFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentAlarmDurationBinding;", "Lpf0/j;", "Sd", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Wd", "yd", "me", "timeInSec", "", "smoothScroll", "fe", "min", "ce", "sec", "de", "Ad", "Cd", "getLayoutId", "initView", "Landroid/content/Context;", "context", "onAttach", "Zc", "onBackPressed", "Lcom/tplink/iot/devices/iothub/view/alarm/f;", "i", "Lcom/tplink/iot/devices/iothub/view/alarm/f;", "mHost", "Lcom/tplink/iot/devices/iothub/adapter/AlarmDurationAdapter;", "k", "Lpf0/f;", "Dd", "()Lcom/tplink/iot/devices/iothub/adapter/AlarmDurationAdapter;", "mDurationAdapter", "o", "I", "mCustomDurationTime", "p", "mMinPickerScrollState", "q", "mSecPickerScrollState", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubAlarmDurationFragment extends IoTMVVMBaseFragment<FragmentAlarmDurationBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private f mHost;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int mMinPickerScrollState;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int mSecPickerScrollState;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f40103r = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mDurationAdapter = kotlin.b.b(new yf0.a<AlarmDurationAdapter>() { // from class: com.tplink.iot.devices.iothub.view.alarm.HubAlarmDurationFragment$mDurationAdapter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final AlarmDurationAdapter invoke() {
            Context contextRequireContext = this.this$0.requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
            return new AlarmDurationAdapter(contextRequireContext);
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mCustomDurationTime = 300;

    /* JADX INFO: compiled from: HubAlarmDurationFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40104a;

        static {
            int[] iArr = new int[AlarmDurationAdapter.AlarmDurationType.values().length];
            try {
                iArr[AlarmDurationAdapter.AlarmDurationType.PRESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlarmDurationAdapter.AlarmDurationType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40104a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Ad(int timeInSec) {
        if (timeInSec < 1) {
            return 1;
        }
        return timeInSec;
    }

    private final int Cd() {
        AlarmDurationAdapter.DurationItem durationItemS = Dd().s();
        int i11 = a.f40104a[durationItemS.getItemType().ordinal()];
        if (i11 == 1) {
            return durationItemS.getTime();
        }
        if (i11 == 2) {
            return this.mCustomDurationTime;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final AlarmDurationAdapter Dd() {
        return (AlarmDurationAdapter) this.mDurationAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(HubAlarmDurationFragment this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mMinPickerScrollState = i11;
        this$0.yd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(HubAlarmDurationFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.me();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(HubAlarmDurationFragment this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSecPickerScrollState = i11;
        this$0.yd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(HubAlarmDurationFragment this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.me();
    }

    private final void Sd() {
        int iCd = Cd();
        f fVar = this.mHost;
        if (fVar != null) {
            fVar.Pb(iCd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Wd(int i11) {
        Dd().C(i11, new l<Integer, pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.alarm.HubAlarmDurationFragment$selectDuration$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i12) {
                HubAlarmDurationFragment hubAlarmDurationFragment = this.this$0;
                hubAlarmDurationFragment.mCustomDurationTime = hubAlarmDurationFragment.Ad(i12);
                HubAlarmDurationFragment hubAlarmDurationFragment2 = this.this$0;
                HubAlarmDurationFragment.je(hubAlarmDurationFragment2, hubAlarmDurationFragment2.mCustomDurationTime, false, 2, null);
            }
        });
    }

    private final void ce(int i11, boolean z11) {
        Integer numValueOf = Integer.valueOf(AlarmDurationAdapter.INSTANCE.a().indexOf(Integer.valueOf(i11)));
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        NumberPickerView numberPickerView = getMBinding().f31184b;
        if (z11) {
            numberPickerView.a0(iIntValue, true);
        } else {
            numberPickerView.setValue(iIntValue);
        }
    }

    private final void de(int i11, boolean z11) {
        Integer numValueOf = Integer.valueOf(AlarmDurationAdapter.INSTANCE.b().indexOf(Integer.valueOf(i11)));
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 1;
        NumberPickerView numberPickerView = getMBinding().f31185c;
        if (z11) {
            numberPickerView.a0(iIntValue, true);
        } else {
            numberPickerView.setValue(iIntValue);
        }
    }

    private final void fe(int i11, boolean z11) {
        ce(i11 / 60, z11);
        de(i11 % 60, z11);
    }

    static /* synthetic */ void je(HubAlarmDurationFragment hubAlarmDurationFragment, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        hubAlarmDurationFragment.fe(i11, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void me() {
        String contentByCurrValue = getMBinding().f31184b.getContentByCurrValue();
        kotlin.jvm.internal.j.g(contentByCurrValue, "mBinding.npvDurationMin.contentByCurrValue");
        Integer numK = s.k(contentByCurrValue);
        if (numK != null) {
            int iIntValue = numK.intValue();
            String contentByCurrValue2 = getMBinding().f31185c.getContentByCurrValue();
            kotlin.jvm.internal.j.g(contentByCurrValue2, "mBinding.npvDurationSec.contentByCurrValue");
            Integer numK2 = s.k(contentByCurrValue2);
            if (numK2 != null) {
                int iIntValue2 = (iIntValue * 60) + numK2.intValue();
                if (iIntValue2 < 1) {
                    fe(1, true);
                    iIntValue2 = 1;
                }
                this.mCustomDurationTime = iIntValue2;
            }
        }
    }

    private final void yd() {
        if (this.mMinPickerScrollState == 0 && this.mSecPickerScrollState == 0) {
            me();
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        LiveData<AlarmConfigure> liveDataZg;
        f fVar = this.mHost;
        if (fVar == null || (liveDataZg = fVar.Zg()) == null) {
            return;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final l<AlarmConfigure, pf0.j> lVar = new l<AlarmConfigure, pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.alarm.HubAlarmDurationFragment$subscribeToViewModel$1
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
                    this.this$0.Wd(alarmConfigure.getDuration());
                }
            }
        };
        liveDataZg.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.devices.iothub.view.alarm.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubAlarmDurationFragment.le(lVar, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f40103r.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_alarm_duration;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Dd().x(new q<AlarmDurationAdapter.DurationItem, Integer, Boolean, pf0.j>() { // from class: com.tplink.iot.devices.iothub.view.alarm.HubAlarmDurationFragment$initView$1$1
            {
                super(3);
            }

            @Override // yf0.q
            public /* bridge */ /* synthetic */ pf0.j invoke(AlarmDurationAdapter.DurationItem durationItem, Integer num, Boolean bool) {
                invoke(durationItem, num.intValue(), bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(AlarmDurationAdapter.DurationItem data, int i11, boolean z11) {
                kotlin.jvm.internal.j.h(data, "data");
                LinearLayout linearLayout = this.this$0.getMBinding().f31183a;
                kotlin.jvm.internal.j.g(linearLayout, "mBinding.llTimePicker");
                linearLayout.setVisibility(data.getItemType() == AlarmDurationAdapter.AlarmDurationType.CUSTOM ? 0 : 8);
            }
        });
        getMBinding().f31186d.setAdapter(Dd());
        NumberPickerView numberPickerView = getMBinding().f31184b;
        List<Integer> listA = AlarmDurationAdapter.INSTANCE.a();
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            p pVar = p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            arrayList.add(str);
        }
        numberPickerView.S((String[]) arrayList.toArray(new String[0]));
        numberPickerView.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.iot.devices.iothub.view.alarm.b
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView2, int i11) {
                HubAlarmDurationFragment.Ed(this.f40119a, numberPickerView2, i11);
            }
        });
        numberPickerView.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.devices.iothub.view.alarm.c
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView2, int i11, int i12) {
                HubAlarmDurationFragment.Gd(this.f40120a, numberPickerView2, i11, i12);
            }
        });
        NumberPickerView numberPickerView2 = getMBinding().f31185c;
        List<Integer> listB = AlarmDurationAdapter.INSTANCE.b();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(listB, 10));
        Iterator<T> it2 = listB.iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((Number) it2.next()).intValue();
            p pVar2 = p.f81172a;
            String str2 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue2)}, 1));
            kotlin.jvm.internal.j.g(str2, "format(format, *args)");
            arrayList2.add(str2);
        }
        numberPickerView2.S((String[]) arrayList2.toArray(new String[0]));
        numberPickerView2.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.iot.devices.iothub.view.alarm.d
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView3, int i11) {
                HubAlarmDurationFragment.Ld(this.f40121a, numberPickerView3, i11);
            }
        });
        numberPickerView2.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.devices.iothub.view.alarm.e
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView3, int i11, int i12) {
                HubAlarmDurationFragment.Od(this.f40122a, numberPickerView3, i11, i12);
            }
        });
        je(this, this.mCustomDurationTime, false, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        super.onAttach(context);
        f fVar = null;
        f fVar2 = context instanceof f ? (f) context : null;
        if (fVar2 == null) {
            LifecycleOwner parentFragment = getParentFragment();
            if (parentFragment instanceof f) {
                fVar = (f) parentFragment;
            }
        } else {
            fVar = fVar2;
        }
        this.mHost = fVar;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        Sd();
        return true;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
