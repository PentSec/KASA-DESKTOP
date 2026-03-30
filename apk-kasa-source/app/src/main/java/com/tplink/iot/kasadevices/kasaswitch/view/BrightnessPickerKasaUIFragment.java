package com.tplink.iot.kasadevices.kasaswitch.view;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessPicker;
import com.tplink.iot.databinding.FragmentBrightnessPickerViewBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BrightnessPickerKasaUIFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001,B\u0007¢\u0006\u0004\b)\u0010*J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0016\u0010(\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/BrightnessPickerKasaUIFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentBrightnessPickerViewBinding;", "Lcom/tplink/hellotp/features/device/detail/light/picker/compositepicker/brightness/BrightnessPicker$a;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "pd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", "getLayoutId", "initView", DefaultStatesBean.KEY_BRIGHTNESS, "", "lastFromUser", "p", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroid/view/View;", "v", "onClick", "", "g", "Ljava/lang/String;", "mDeviceIdMD5", "i", "I", "mBrightness", "k", "mPosition", "", "o", "Ljava/util/List;", "mPresetList", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "Lcom/tplink/iot/devices/wifiswitch/viewmodel/WiFiSwitchSettingsViewModel;", "mViewModel", "q", "Z", "isAdd", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BrightnessPickerKasaUIFragment extends BaseBottomSheetFragment<FragmentBrightnessPickerViewBinding> implements BrightnessPicker.a, View.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private WiFiSwitchSettingsViewModel mViewModel;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isAdd;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f42891r = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mBrightness = 50;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private List<Integer> mPresetList = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasaswitch.view.BrightnessPickerKasaUIFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BrightnessPickerKasaUIFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J.\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0007R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/BrightnessPickerKasaUIFragment$a;", "", "", "deviceIdMD5", "", DefaultStatesBean.KEY_BRIGHTNESS, "position", "Lcom/tplink/iot/kasadevices/kasaswitch/view/BrightnessPickerKasaUIFragment;", "a", "", "presetList", "b", "INIT_BRIGHTNESS", "Ljava/lang/String;", "INIT_POSITION", "IS_ADD", "PRESET_LIST", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final BrightnessPickerKasaUIFragment a(String deviceIdMD5, int brightness, int position) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            BrightnessPickerKasaUIFragment brightnessPickerKasaUIFragment = new BrightnessPickerKasaUIFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putInt("50", brightness);
            bundle.putInt("1", position);
            brightnessPickerKasaUIFragment.setArguments(bundle);
            return brightnessPickerKasaUIFragment;
        }

        public final BrightnessPickerKasaUIFragment b(String deviceIdMD5, int brightness, int position, List<Integer> presetList) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(presetList, "presetList");
            BrightnessPickerKasaUIFragment brightnessPickerKasaUIFragment = new BrightnessPickerKasaUIFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putInt("50", brightness);
            bundle.putInt("1", position);
            bundle.putBoolean("IS_ADD", true);
            bundle.putString("PRESET_LIST", g80.l.k(presetList));
            brightnessPickerKasaUIFragment.setArguments(bundle);
            return brightnessPickerKasaUIFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(BrightnessPickerKasaUIFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMBinding().f31510a.setEnabledText(true);
        this$0.getMBinding().f31510a.setBrightness(this$0.mBrightness);
    }

    private final void pd() {
        LiveData<List<Integer>> liveDataB0;
        WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModel = this.mViewModel;
        if (wiFiSwitchSettingsViewModel == null || (liveDataB0 = wiFiSwitchSettingsViewModel.B0()) == null) {
            return;
        }
        final yf0.l<List<? extends Integer>, pf0.j> lVar = new yf0.l<List<? extends Integer>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.BrightnessPickerKasaUIFragment$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends Integer> list) {
                invoke2((List<Integer>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<Integer> list) {
                if (this.this$0.isAdd) {
                    return;
                }
                BrightnessPickerKasaUIFragment brightnessPickerKasaUIFragment = this.this$0;
                kotlin.jvm.internal.j.f(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Int>");
                brightnessPickerKasaUIFragment.mPresetList = kotlin.jvm.internal.q.c(list);
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                BrightnessPickerKasaUIFragment.qd(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f42891r.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_brightness_picker_view;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topSpacedPixels(wb0.a.a(getContext(), 44.0f)).cancelable(true).skipCollapsed(true).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().f31513d.setText(getString(R.string.text_preset));
        TextView textView = getMBinding().f31514e;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format("%d%%", Arrays.copyOf(new Object[]{Integer.valueOf(this.mBrightness)}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        textView.setText(str);
        getMBinding().f31510a.setEnabled(true);
        getMBinding().f31510a.setEnabledText(false);
        getMBinding().f31510a.setBrightnessChangeListener(this);
        getMBinding().f31510a.postDelayed(new Runnable() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.c
            @Override // java.lang.Runnable
            public final void run() {
                BrightnessPickerKasaUIFragment.kd(this.f43028a);
            }
        }, 300L);
        getMBinding().f31511b.setOnClickListener(this);
        getMBinding().f31512c.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == R.id.image_nav_icon) {
            dismissAllowingStateLoss();
            return;
        }
        if (id2 != R.id.text_nav_action) {
            return;
        }
        int size = this.mPresetList.size();
        int i11 = this.mPosition;
        boolean z11 = false;
        if (i11 >= 0 && i11 < size) {
            z11 = true;
        }
        if (z11 && (!this.mPresetList.isEmpty())) {
            this.mPresetList.set(this.mPosition, Integer.valueOf(this.mBrightness));
            WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModel = this.mViewModel;
            if (wiFiSwitchSettingsViewModel != null) {
                wiFiSwitchSettingsViewModel.e1(this.mPresetList);
            }
        }
        dismissAllowingStateLoss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_md5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMD5 = string;
        this.mViewModel = (WiFiSwitchSettingsViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.mDeviceIdMD5)).get(WiFiSwitchSettingsViewModel.class);
        Bundle arguments2 = getArguments();
        this.mBrightness = arguments2 != null ? arguments2.getInt("50") : 50;
        Bundle arguments3 = getArguments();
        this.mPosition = arguments3 != null ? arguments3.getInt("1") : 0;
        Bundle arguments4 = getArguments();
        boolean z11 = arguments4 != null ? arguments4.getBoolean("IS_ADD") : false;
        this.isAdd = z11;
        if (z11) {
            Bundle arguments5 = getArguments();
            String string2 = arguments5 != null ? arguments5.getString("PRESET_LIST", "") : null;
            List<Integer> listE = xc0.b.e(string2 != null ? string2 : "", Integer.TYPE);
            kotlin.jvm.internal.j.g(listE, "jsonToList(presetListString, Int::class.java)");
            this.mPresetList = listE;
        }
        pd();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessPicker.a
    public void p(int i11, boolean z11) {
        TextView textView = getMBinding().f31514e;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format("%d%%", Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        textView.setText(str);
        if (!z11 || i11 == this.mBrightness) {
            return;
        }
        this.mBrightness = i11;
    }
}
