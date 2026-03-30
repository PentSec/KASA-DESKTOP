package com.tplink.iot.devices.sensor.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.databinding.LayoutSelectReportIntervalBinding;
import com.tplink.iot.devices.sensor.viewmodel.SensorSetReportIntervalViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: SelectReportIntervalFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u000e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006*"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SelectReportIntervalFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/LayoutSelectReportIntervalBinding;", "Lpf0/j;", "ud", "", "interval", "td", "Ad", "kd", "Landroid/content/Context;", "context", "onAttach", "getLayoutId", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "initView", "Lcom/tplink/iot/devices/sensor/view/SelectReportIntervalFragment$a;", "callback", "sd", "", "g", "Ljava/util/List;", "mIntervalList", "", "i", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorSetReportIntervalViewModel;", "k", "Lpf0/f;", "pd", "()Lcom/tplink/iot/devices/sensor/viewmodel/SensorSetReportIntervalViewModel;", "mViewModel", "o", "Lcom/tplink/iot/devices/sensor/view/SelectReportIntervalFragment$a;", "mCallback", "<init>", "()V", "q", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SelectReportIntervalFragment extends BaseBottomSheetFragment<LayoutSelectReportIntervalBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> mIntervalList;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private a mCallback;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f40876p = new LinkedHashMap();

    /* JADX INFO: compiled from: SelectReportIntervalFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SelectReportIntervalFragment$a;", "", "", "interval", "Lpf0/j;", "Lg", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void Lg(int i11);
    }

    /* JADX INFO: renamed from: com.tplink.iot.devices.sensor.view.SelectReportIntervalFragment$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SelectReportIntervalFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SelectReportIntervalFragment$b;", "", "", "deviceIdMD5", "Lcom/tplink/iot/devices/sensor/view/SelectReportIntervalFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SelectReportIntervalFragment a(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            SelectReportIntervalFragment selectReportIntervalFragment = new SelectReportIntervalFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            selectReportIntervalFragment.setArguments(bundle);
            return selectReportIntervalFragment;
        }

        private Companion() {
        }
    }

    public SelectReportIntervalFragment() {
        eg0.d dVar = new eg0.d(1, 15);
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(dVar, 10));
        Iterator<Integer> it = dVar.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((kotlin.collections.d0) it).nextInt() * 4));
        }
        this.mIntervalList = arrayList;
        this.mDeviceIdMD5 = "";
        this.mViewModel = kotlin.b.b(new yf0.a<SensorSetReportIntervalViewModel>() { // from class: com.tplink.iot.devices.sensor.view.SelectReportIntervalFragment$mViewModel$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final SensorSetReportIntervalViewModel invoke() {
                SelectReportIntervalFragment selectReportIntervalFragment = this.this$0;
                String str = selectReportIntervalFragment.mDeviceIdMD5;
                FragmentActivity fragmentActivityRequireActivity = selectReportIntervalFragment.requireActivity();
                kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
                return (SensorSetReportIntervalViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(selectReportIntervalFragment.requireActivity(), str)).get(SensorSetReportIntervalViewModel.class));
            }
        });
    }

    private final void Ad(int i11) {
        a aVar = this.mCallback;
        if (aVar != null) {
            aVar.Lg(i11);
        }
    }

    private final int kd() {
        int iIndexOf = this.mIntervalList.indexOf(8);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        return 1;
    }

    private final SensorSetReportIntervalViewModel pd() {
        return (SensorSetReportIntervalViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(SelectReportIntervalFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Integer num = (Integer) CollectionsKt___CollectionsKt.O(this$0.mIntervalList, this$0.getMBinding().f38057a.getValue());
        if (num != null) {
            this$0.Ad(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(SelectReportIntervalFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    private final void td(int i11) {
        int iIndexOf = this.mIntervalList.indexOf(Integer.valueOf(i11));
        NumberPickerView numberPickerView = getMBinding().f38057a;
        if (iIndexOf == -1) {
            iIndexOf = kd();
        }
        numberPickerView.setValue(iIndexOf);
    }

    private final void ud() {
        pd().s().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.devices.sensor.view.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SelectReportIntervalFragment.yd(this.f40988a, (Integer) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(SelectReportIntervalFragment this$0, Integer num) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (num != null) {
            this$0.td(num.intValue());
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f40876p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.layout_select_report_interval;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(false).topRoundCorner(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        NumberPickerView numberPickerView = getMBinding().f38057a;
        List<Integer> list = this.mIntervalList;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            arrayList.add(str);
        }
        numberPickerView.setDisplayedValues((String[]) arrayList.toArray(new String[0]));
        numberPickerView.setMinValue(0);
        numberPickerView.setMaxValue(this.mIntervalList.size() - 1);
        numberPickerView.setValue(kd());
        getMBinding().f38059c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectReportIntervalFragment.qd(this.f40982a, view);
            }
        });
        getMBinding().f38058b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectReportIntervalFragment.rd(this.f40985a, view);
            }
        });
        getMBinding().f38060d.setText(getString(R.string.plug_time_unit_sec));
        ud();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void sd(a callback) {
        kotlin.jvm.internal.j.h(callback, "callback");
        this.mCallback = callback;
    }
}
