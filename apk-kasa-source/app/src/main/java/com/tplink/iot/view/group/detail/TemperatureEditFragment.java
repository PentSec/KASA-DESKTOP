package com.tplink.iot.view.group.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.viewmodel.group.GroupDetailViewModel;
import com.tplink.iot.widget.trv.TempCircleSlidePicker;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupSyncResult;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import yf0.l;

/* JADX INFO: compiled from: TemperatureEditFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00017B\u0007¢\u0006\u0004\b4\u00105J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J&\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010)\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00068"}, d2 = {"Lcom/tplink/iot/view/group/detail/TemperatureEditFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lcom/tplink/iot/widget/trv/TempCircleSlidePicker$a;", "Lpf0/j;", "ud", "Landroid/view/View;", "root", "sd", "", "temp", "", "lastFromUser", "td", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "Q3", "na", "B", "r0", "onDestroy", "", "c", "Ljava/lang/String;", "groupId", "Lcom/tplink/iot/widget/trv/TempCircleSlidePicker;", "d", "Lcom/tplink/iot/widget/trv/TempCircleSlidePicker;", "tempPicker", "", "e", "I", "lastTemp", "f", "lastRequestSeq", "g", "Z", "sycToastHasShown", "Lcom/tplink/iot/viewmodel/group/GroupDetailViewModel;", "i", "Lpf0/f;", "rd", "()Lcom/tplink/iot/viewmodel/group/GroupDetailViewModel;", "mViewModel", "Ljava/lang/Runnable;", "k", "Ljava/lang/Runnable;", "synRunnable", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TemperatureEditFragment extends BaseFragment implements TempCircleSlidePicker.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TempCircleSlidePicker tempPicker;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int lastRequestSeq;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean sycToastHasShown;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f50405o = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String groupId = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int lastTemp = 25;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<GroupDetailViewModel>() { // from class: com.tplink.iot.view.group.detail.TemperatureEditFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupDetailViewModel invoke() {
            return (GroupDetailViewModel) new ViewModelProvider(this.this$0).get(GroupDetailViewModel.class);
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Runnable synRunnable = new Runnable() { // from class: com.tplink.iot.view.group.detail.i
        @Override // java.lang.Runnable
        public final void run() {
            TemperatureEditFragment.Cd(this.f50416a);
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.view.group.detail.TemperatureEditFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TemperatureEditFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/group/detail/TemperatureEditFragment$a;", "", "", "groupId", "Lcom/tplink/iot/view/group/detail/TemperatureEditFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final TemperatureEditFragment a(String groupId) {
            TemperatureEditFragment temperatureEditFragment = new TemperatureEditFragment();
            Bundle bundle = new Bundle();
            bundle.putString(FirebaseAnalytics.Param.GROUP_ID, groupId);
            temperatureEditFragment.setArguments(bundle);
            return temperatureEditFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(TemperatureEditFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.sycToastHasShown = false;
        this$0.rd().b0(this$0.groupId, this$0.lastTemp, this$0.lastRequestSeq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupDetailViewModel rd() {
        return (GroupDetailViewModel) this.mViewModel.getValue();
    }

    private final void sd(View view) {
        View viewFindViewById = view.findViewById(R.id.tempPicker);
        kotlin.jvm.internal.j.g(viewFindViewById, "root.findViewById(R.id.tempPicker)");
        TempCircleSlidePicker tempCircleSlidePicker = (TempCircleSlidePicker) viewFindViewById;
        this.tempPicker = tempCircleSlidePicker;
        TempCircleSlidePicker tempCircleSlidePicker2 = null;
        if (tempCircleSlidePicker == null) {
            kotlin.jvm.internal.j.y("tempPicker");
            tempCircleSlidePicker = null;
        }
        tempCircleSlidePicker.setShowCurrentTempText(false);
        TempCircleSlidePicker tempCircleSlidePicker3 = this.tempPicker;
        if (tempCircleSlidePicker3 == null) {
            kotlin.jvm.internal.j.y("tempPicker");
        } else {
            tempCircleSlidePicker2 = tempCircleSlidePicker3;
        }
        tempCircleSlidePicker2.setTempChangeListener(this);
    }

    private final void td(float f11, boolean z11) {
        if (z11) {
            this.lastTemp = ag0.c.b(f11);
            this.lastRequestSeq++;
            if (getActivity() instanceof GroupDetailActivity) {
                FragmentActivity activity = getActivity();
                kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.view.group.detail.GroupDetailActivity");
                ((GroupDetailActivity) activity).Ah();
            }
            this.f64105a.removeCallbacks(this.synRunnable);
            this.f64105a.postDelayed(this.synRunnable, 500L);
        }
    }

    private final void ud() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(FirebaseAnalytics.Param.GROUP_ID) : null;
        if (string == null) {
            string = "";
        }
        this.groupId = string;
        rd().a0(this.groupId);
        MediatorLiveData<GroupSyncResult> mediatorLiveDataM = rd().M();
        final TemperatureEditFragment$subscribeViewModel$1 temperatureEditFragment$subscribeViewModel$1 = new TemperatureEditFragment$subscribeViewModel$1(this);
        mediatorLiveDataM.observe(this, new Observer() { // from class: com.tplink.iot.view.group.detail.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TemperatureEditFragment.yd(temperatureEditFragment$subscribeViewModel$1, obj);
            }
        });
        MediatorLiveData<List<GroupInfo>> mediatorLiveDataH = rd().H();
        final l<List<GroupInfo>, pf0.j> lVar = new l<List<GroupInfo>, pf0.j>() { // from class: com.tplink.iot.view.group.detail.TemperatureEditFragment$subscribeViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<GroupInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<GroupInfo> list) {
                GroupInfo groupInfoG = this.this$0.rd().G(list, this.this$0.groupId);
                if (groupInfoG != null) {
                    int minControlTemp = 5;
                    int maxControlTemp = 30;
                    int targetTemp = 25;
                    boolean z11 = false;
                    boolean z12 = true;
                    for (BaseALIoTDevice baseALIoTDevice : g80.e.p(groupInfoG)) {
                        if (baseALIoTDevice.isOnline()) {
                            Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
                            kotlin.jvm.internal.j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
                            IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTDevice;
                            if (minControlTemp > ioTSubDevice.getMinControlTemp()) {
                                minControlTemp = ioTSubDevice.getMinControlTemp();
                            }
                            if (maxControlTemp < ioTSubDevice.getMaxControlTemp()) {
                                maxControlTemp = ioTSubDevice.getMaxControlTemp();
                            }
                            if (ioTSubDevice.getTargetTemp() != targetTemp) {
                                if (z11) {
                                    z12 = false;
                                } else {
                                    targetTemp = ioTSubDevice.getTargetTemp();
                                }
                            }
                            z11 = true;
                        }
                    }
                    TempCircleSlidePicker tempCircleSlidePicker = null;
                    if (z12) {
                        TempCircleSlidePicker tempCircleSlidePicker2 = this.this$0.tempPicker;
                        if (tempCircleSlidePicker2 == null) {
                            kotlin.jvm.internal.j.y("tempPicker");
                        } else {
                            tempCircleSlidePicker = tempCircleSlidePicker2;
                        }
                        tempCircleSlidePicker.setTemp(targetTemp, minControlTemp, maxControlTemp);
                        return;
                    }
                    TempCircleSlidePicker tempCircleSlidePicker3 = this.this$0.tempPicker;
                    if (tempCircleSlidePicker3 == null) {
                        kotlin.jvm.internal.j.y("tempPicker");
                    } else {
                        tempCircleSlidePicker = tempCircleSlidePicker3;
                    }
                    tempCircleSlidePicker.setTemp(minControlTemp, maxControlTemp);
                }
            }
        };
        mediatorLiveDataH.observe(this, new Observer() { // from class: com.tplink.iot.view.group.detail.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TemperatureEditFragment.Ad(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.widget.trv.TempCircleSlidePicker.a
    public void Q3(float f11, boolean z11) {
        td(f11, z11);
    }

    public void _$_clearFindViewByIdCache() {
        this.f50405o.clear();
    }

    @Override // com.tplink.iot.widget.trv.TempCircleSlidePicker.a
    public void na(float f11, boolean z11) {
        td(f11, z11);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        View root = inflater.inflate(R.layout.view_container_temp_circle_slide_picker, container, false);
        ud();
        kotlin.jvm.internal.j.g(root, "root");
        sd(root);
        return root;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f64105a.removeCallbacks(this.synRunnable);
        rd().P();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.widget.trv.TempCircleSlidePicker.a, com.tplink.iot.kasadevices.kasatrv.widget.CountDownProgressBar.b
    public void B() {
    }

    @Override // com.tplink.iot.widget.trv.TempCircleSlidePicker.a
    public void r0() {
    }
}
