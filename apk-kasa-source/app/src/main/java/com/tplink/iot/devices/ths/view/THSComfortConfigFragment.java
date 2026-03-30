package com.tplink.iot.devices.ths.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentThsComfortConfigBinding;
import com.tplink.iot.devices.ths.view.NumberWithUnitPickerDialog;
import com.tplink.iot.devices.ths.viewmodel.THSSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.ths.THSComfortRangeControlView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortHumidityConfigParams;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.ComfortTempConfigParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: THSComfortConfigFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t*\u0002SW\u0018\u0000 c2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\ba\u0010bJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0002H\u0002J\b\u0010\u000f\u001a\u00020\u0002H\u0002J\b\u0010\u0010\u001a\u00020\u0002H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\b\u0010\u0017\u001a\u00020\u000bH\u0002J\b\u0010\u0018\u001a\u00020\u0002H\u0002J\b\u0010\u0019\u001a\u00020\u0002H\u0002J$\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\u0006\u0010%\u001a\u00020$R\u0016\u0010(\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010.\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010?\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>R\u0016\u0010C\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010>R\u0016\u0010E\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010'R\u0016\u0010G\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010'R\u0016\u0010J\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010R\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010OR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0011\u0010^\u001a\u00020[8F¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0011\u0010`\u001a\u00020[8F¢\u0006\u0006\u001a\u0004\b_\u0010]¨\u0006d"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSComfortConfigFragment;", "Landroidx/fragment/app/Fragment;", "Lpf0/j;", "ve", "initView", "", "str", "Landroid/text/SpannableString;", "ce", "nf", "Ye", "", "Ke", "Fe", "Wd", "ff", "Ff", "unit", "", "le", "ne", "unitStr", "pe", "De", "re", "Le", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lze0/a;", "Bf", "a", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/devices/ths/viewmodel/THSSettingsViewModel;", "b", "Lpf0/f;", "fe", "()Lcom/tplink/iot/devices/ths/viewmodel/THSSettingsViewModel;", "mViewModel", "Lcom/tplink/iot/databinding/FragmentThsComfortConfigBinding;", "c", "Lcom/tplink/iot/databinding/FragmentThsComfortConfigBinding;", "de", "()Lcom/tplink/iot/databinding/FragmentThsComfortConfigBinding;", "Ve", "(Lcom/tplink/iot/databinding/FragmentThsComfortConfigBinding;)V", "mBinding", "Lcom/tplink/iot/devices/ths/view/NumberWithUnitPickerDialog;", "d", "Lcom/tplink/iot/devices/ths/view/NumberWithUnitPickerDialog;", "maxPickerDialog", "e", "minPickerDialog", "f", "I", "mPosition", "g", "mMinValue", "i", "mMaxValue", "k", "mUnitStr", "o", "mUnitChar", "p", "Z", "isT310", "q", "hasEdit", "", "r", "F", "originalMaxTemp", "s", "originalMinTemp", "com/tplink/iot/devices/ths/view/THSComfortConfigFragment$b", "v", "Lcom/tplink/iot/devices/ths/view/THSComfortConfigFragment$b;", "maxControlViewListener", "com/tplink/iot/devices/ths/view/THSComfortConfigFragment$c", "w", "Lcom/tplink/iot/devices/ths/view/THSComfortConfigFragment$c;", "minControlViewListener", "Lcom/tplink/iot/widget/ths/THSComfortRangeControlView;", "je", "()Lcom/tplink/iot/widget/ths/THSComfortRangeControlView;", "maxControlView", "me", "minControlView", "<init>", "()V", "y", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSComfortConfigFragment extends Fragment {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public FragmentThsComfortConfigBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private NumberWithUnitPickerDialog maxPickerDialog;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private NumberWithUnitPickerDialog minPickerDialog;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean hasEdit;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private float originalMaxTemp;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private float originalMinTemp;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f41307x = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<THSSettingsViewModel>() { // from class: com.tplink.iot.devices.ths.view.THSComfortConfigFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final THSSettingsViewModel invoke() {
            THSComfortConfigFragment tHSComfortConfigFragment = this.this$0;
            String str = tHSComfortConfigFragment.mDeviceIdMD5;
            FragmentActivity fragmentActivityRequireActivity = tHSComfortConfigFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (THSSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(tHSComfortConfigFragment.requireActivity(), str)).get(THSSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mMinValue = -20;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mMaxValue = 60;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mUnitStr = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String mUnitChar = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isT310 = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final b maxControlViewListener = new b();

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final c minControlViewListener = new c();

    /* JADX INFO: renamed from: com.tplink.iot.devices.ths.view.THSComfortConfigFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: THSComfortConfigFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSComfortConfigFragment$a;", "", "", "position", "", "deviceIdMD5", "tempUnit", "Lcom/tplink/iot/devices/ths/view/THSComfortConfigFragment;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final THSComfortConfigFragment a(int position, String deviceIdMD5, String tempUnit) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(tempUnit, "tempUnit");
            Bundle bundle = new Bundle();
            bundle.putInt("position", position);
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putString("temp_unit", tempUnit);
            THSComfortConfigFragment tHSComfortConfigFragment = new THSComfortConfigFragment();
            tHSComfortConfigFragment.setArguments(bundle);
            return tHSComfortConfigFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: THSComfortConfigFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/devices/ths/view/THSComfortConfigFragment$b", "Lcom/tplink/iot/widget/ths/THSComfortRangeControlView$a;", "Lpf0/j;", "b", "a", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements THSComfortRangeControlView.a {
        b() {
        }

        @Override // com.tplink.iot.widget.ths.THSComfortRangeControlView.a
        public void a() {
            THSComfortConfigFragment.this.me().setMaxWithCheck(THSComfortConfigFragment.this.je().getValue() - 1);
            THSComfortConfigFragment.this.hasEdit = true;
            THSComfortConfigFragment.this.Ff();
            if (THSComfortConfigFragment.this.Fe()) {
                THSComfortConfigFragment.this.me().setMinWithCheck(THSComfortConfigFragment.this.mMinValue + 1);
            } else {
                THSComfortConfigFragment.this.me().setMinWithCheck(THSComfortConfigFragment.this.mMinValue);
            }
            THSComfortConfigFragment.this.Wd();
            THSComfortConfigFragment.this.Le();
        }

        @Override // com.tplink.iot.widget.ths.THSComfortRangeControlView.a
        public void b() {
            THSComfortConfigFragment.this.me().setMaxWithCheck(THSComfortConfigFragment.this.je().getValue() - 1);
            THSComfortConfigFragment.this.hasEdit = true;
            THSComfortConfigFragment.this.Ff();
            if (THSComfortConfigFragment.this.Fe()) {
                THSComfortConfigFragment.this.me().setMinWithCheck(THSComfortConfigFragment.this.mMinValue + 1);
            } else {
                THSComfortConfigFragment.this.me().setMinWithCheck(THSComfortConfigFragment.this.mMinValue);
            }
            THSComfortConfigFragment.this.Wd();
            THSComfortConfigFragment.this.Le();
        }

        @Override // com.tplink.iot.widget.ths.THSComfortRangeControlView.a
        public void c() {
            THSComfortConfigFragment.this.Ye();
        }
    }

    /* JADX INFO: compiled from: THSComfortConfigFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/devices/ths/view/THSComfortConfigFragment$c", "Lcom/tplink/iot/widget/ths/THSComfortRangeControlView$a;", "Lpf0/j;", "b", "a", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements THSComfortRangeControlView.a {
        c() {
        }

        @Override // com.tplink.iot.widget.ths.THSComfortRangeControlView.a
        public void a() {
            THSComfortConfigFragment.this.je().setMinWithCheck(THSComfortConfigFragment.this.me().getValue() + 1);
            THSComfortConfigFragment.this.hasEdit = true;
            THSComfortConfigFragment.this.Ff();
            if (THSComfortConfigFragment.this.Ke()) {
                THSComfortConfigFragment.this.je().setMaxWithCheck(THSComfortConfigFragment.this.mMaxValue - 1);
            } else {
                THSComfortConfigFragment.this.je().setMaxWithCheck(THSComfortConfigFragment.this.mMaxValue);
            }
            THSComfortConfigFragment.this.Wd();
            THSComfortConfigFragment.this.Le();
        }

        @Override // com.tplink.iot.widget.ths.THSComfortRangeControlView.a
        public void b() {
            THSComfortConfigFragment.this.je().setMinWithCheck(THSComfortConfigFragment.this.me().getValue() + 1);
            THSComfortConfigFragment.this.hasEdit = true;
            THSComfortConfigFragment.this.Ff();
            if (THSComfortConfigFragment.this.Ke()) {
                THSComfortConfigFragment.this.je().setMaxWithCheck(THSComfortConfigFragment.this.mMaxValue - 1);
            } else {
                THSComfortConfigFragment.this.je().setMaxWithCheck(THSComfortConfigFragment.this.mMaxValue);
            }
            THSComfortConfigFragment.this.Wd();
            THSComfortConfigFragment.this.Le();
        }

        @Override // com.tplink.iot.widget.ths.THSComfortRangeControlView.a
        public void c() {
            THSComfortConfigFragment.this.ff();
        }
    }

    /* JADX INFO: compiled from: THSComfortConfigFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/devices/ths/view/THSComfortConfigFragment$d", "Lcom/tplink/iot/devices/ths/view/NumberWithUnitPickerDialog$a;", "", "number", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements NumberWithUnitPickerDialog.a {
        d() {
        }

        @Override // com.tplink.iot.devices.ths.view.NumberWithUnitPickerDialog.a
        public void a(int i11) {
            if (i11 <= THSComfortConfigFragment.this.me().getValue()) {
                Context contextRequireContext = THSComfortConfigFragment.this.requireContext();
                THSComfortConfigFragment tHSComfortConfigFragment = THSComfortConfigFragment.this;
                Toast.makeText(contextRequireContext, tHSComfortConfigFragment.getString(tHSComfortConfigFragment.De() ? R.string.temp_max_cannot_be_lower_than_min : R.string.humidity_max_cannot_be_lower_than_min), 0).show();
                return;
            }
            THSComfortConfigFragment.this.hasEdit = true;
            THSComfortConfigFragment.this.je().setValueWithCheck(i11);
            THSComfortConfigFragment.this.Ff();
            THSComfortConfigFragment.this.me().setMaxWithCheck(THSComfortConfigFragment.this.je().getValue() - 1);
            if (THSComfortConfigFragment.this.Fe()) {
                THSComfortConfigFragment.this.me().setMinWithCheck(THSComfortConfigFragment.this.mMinValue + 1);
            } else {
                THSComfortConfigFragment.this.me().setMinWithCheck(THSComfortConfigFragment.this.mMinValue);
            }
            THSComfortConfigFragment.this.Wd();
            THSComfortConfigFragment.this.Le();
        }
    }

    /* JADX INFO: compiled from: THSComfortConfigFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/devices/ths/view/THSComfortConfigFragment$e", "Lcom/tplink/iot/devices/ths/view/NumberWithUnitPickerDialog$a;", "", "number", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements NumberWithUnitPickerDialog.a {
        e() {
        }

        @Override // com.tplink.iot.devices.ths.view.NumberWithUnitPickerDialog.a
        public void a(int i11) {
            if (i11 >= THSComfortConfigFragment.this.je().getValue()) {
                Context contextRequireContext = THSComfortConfigFragment.this.requireContext();
                THSComfortConfigFragment tHSComfortConfigFragment = THSComfortConfigFragment.this;
                Toast.makeText(contextRequireContext, tHSComfortConfigFragment.getString(tHSComfortConfigFragment.De() ? R.string.temp_min_cannot_be_higher_than_max : R.string.humidity_min_cannot_be_higher_than_max), 0).show();
                return;
            }
            THSComfortConfigFragment.this.hasEdit = true;
            THSComfortConfigFragment.this.me().setValueWithCheck(i11);
            THSComfortConfigFragment.this.Ff();
            THSComfortConfigFragment.this.je().setMinWithCheck(THSComfortConfigFragment.this.me().getValue() + 1);
            if (THSComfortConfigFragment.this.Ke()) {
                THSComfortConfigFragment.this.je().setMaxWithCheck(THSComfortConfigFragment.this.mMaxValue - 1);
            } else {
                THSComfortConfigFragment.this.je().setMaxWithCheck(THSComfortConfigFragment.this.mMaxValue);
            }
            THSComfortConfigFragment.this.Wd();
            THSComfortConfigFragment.this.Le();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean De() {
        return this.mPosition == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Fe() {
        FragmentThsComfortConfigBinding fragmentThsComfortConfigBindingDe = de();
        return fragmentThsComfortConfigBindingDe.f35834e.isChecked() && fragmentThsComfortConfigBindingDe.f35830a.getValue() == this.mMaxValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ff() {
        de().f35832c.setValue(this.mMinValue, this.mMaxValue, me().getValue(), je().getValue(), this.mUnitChar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Ke() {
        FragmentThsComfortConfigBinding fragmentThsComfortConfigBindingDe = de();
        return fragmentThsComfortConfigBindingDe.f35834e.isChecked() && fragmentThsComfortConfigBindingDe.f35831b.getValue() == this.mMinValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Le() {
        if (De()) {
            fe().U0(new ComfortTempConfigParams(this.mUnitStr, this.hasEdit ? me().getValue() : this.originalMinTemp, this.hasEdit ? je().getValue() : this.originalMaxTemp, de().f35834e.isChecked()));
        } else {
            fe().S0(new ComfortHumidityConfigParams(me().getValue(), je().getValue(), de().f35834e.isChecked()));
        }
        fe().z0().setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Wd() {
        boolean z11 = true;
        if (de().f35833d.getAlpha() == 0.4f) {
            return;
        }
        TPSwitchCompat tPSwitchCompat = de().f35834e;
        if (je().getValue() == this.mMaxValue && me().getValue() == this.mMinValue) {
            z11 = false;
        }
        tPSwitchCompat.setClickable(z11);
        de().f35834e.setAlpha(de().f35834e.isClickable() ? 1.0f : 0.4f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ye() {
        NumberWithUnitPickerDialog numberWithUnitPickerDialog = this.maxPickerDialog;
        if (numberWithUnitPickerDialog == null) {
            THSComfortRangeControlView tHSComfortRangeControlViewJe = je();
            NumberWithUnitPickerDialog numberWithUnitPickerDialog2 = new NumberWithUnitPickerDialog(this.mMinValue, Ke() ? this.mMaxValue - 1 : this.mMaxValue, tHSComfortRangeControlViewJe.getValue(), tHSComfortRangeControlViewJe.getUnit());
            this.maxPickerDialog = numberWithUnitPickerDialog2;
            numberWithUnitPickerDialog2.Pc(new d());
        } else if (numberWithUnitPickerDialog != null) {
            numberWithUnitPickerDialog.Rc(this.mMinValue, Ke() ? this.mMaxValue - 1 : this.mMaxValue, je().getValue(), je().getUnit());
        }
        de().getRoot().post(new Runnable() { // from class: com.tplink.iot.devices.ths.view.l
            @Override // java.lang.Runnable
            public final void run() {
                THSComfortConfigFragment.Ze(this.f41534a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ze(THSComfortConfigFragment this$0) {
        NumberWithUnitPickerDialog numberWithUnitPickerDialog;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        NumberWithUnitPickerDialog numberWithUnitPickerDialog2 = this$0.maxPickerDialog;
        boolean z11 = false;
        if (numberWithUnitPickerDialog2 != null && !numberWithUnitPickerDialog2.isAdded()) {
            z11 = true;
        }
        if (!z11 || (numberWithUnitPickerDialog = this$0.maxPickerDialog) == null) {
            return;
        }
        numberWithUnitPickerDialog.show(this$0.getParentFragmentManager(), (String) null);
    }

    private final SpannableString ce(String str) {
        try {
            SpannableString spannableString = new SpannableString(str);
            int iQ = StringsKt__StringsKt.Q(str, "^o^", 0, false, 6, null);
            int iQ2 = StringsKt__StringsKt.Q(str, "/(ToT)/", 0, false, 6, null);
            Drawable drawable = ContextCompat.getDrawable(requireContext(), R.mipmap.happy);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                spannableString.setSpan(new com.tplink.iot.view.quicksetup.camera.c720installguide.pages.k(drawable), iQ, iQ + 3, 17);
            }
            Drawable drawable2 = ContextCompat.getDrawable(requireContext(), R.mipmap.sad);
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                spannableString.setSpan(new com.tplink.iot.view.quicksetup.camera.c720installguide.pages.k(drawable2), iQ2, iQ2 + 7, 17);
            }
            return spannableString;
        } catch (Exception e11) {
            qb0.a.d("getEmojiString", "e:" + e11.getMessage());
            return new SpannableString("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ff() {
        NumberWithUnitPickerDialog numberWithUnitPickerDialog = this.minPickerDialog;
        if (numberWithUnitPickerDialog == null) {
            THSComfortRangeControlView tHSComfortRangeControlViewMe = me();
            NumberWithUnitPickerDialog numberWithUnitPickerDialog2 = new NumberWithUnitPickerDialog(Fe() ? this.mMinValue + 1 : this.mMinValue, this.mMaxValue, tHSComfortRangeControlViewMe.getValue(), tHSComfortRangeControlViewMe.getUnit());
            this.minPickerDialog = numberWithUnitPickerDialog2;
            numberWithUnitPickerDialog2.Pc(new e());
        } else if (numberWithUnitPickerDialog != null) {
            numberWithUnitPickerDialog.Rc(Fe() ? this.mMinValue + 1 : this.mMinValue, this.mMaxValue, me().getValue(), me().getUnit());
        }
        de().getRoot().post(new Runnable() { // from class: com.tplink.iot.devices.ths.view.m
            @Override // java.lang.Runnable
            public final void run() {
                THSComfortConfigFragment.jf(this.f41537a);
            }
        });
    }

    private final void initView() {
        de().f35830a.setOnClickListener(this.maxControlViewListener);
        de().f35831b.setOnClickListener(this.minControlViewListener);
        final FragmentThsComfortConfigBinding fragmentThsComfortConfigBindingDe = de();
        if (De()) {
            if (fe().getIsT310()) {
                fragmentThsComfortConfigBindingDe.f35838k.setText(R.string.comfort_temp_tip);
            } else {
                fragmentThsComfortConfigBindingDe.f35838k.setText(ce(getString(R.string.comfort_temp_tip) + ' ' + getString(R.string.emoji_inside_or_outside_comfort_zone)));
            }
            fragmentThsComfortConfigBindingDe.f35837i.setText(getString(R.string.temperature_reminder));
        } else {
            if (fe().getIsT310()) {
                fragmentThsComfortConfigBindingDe.f35838k.setText(R.string.comfort_humidity_tip);
            } else {
                fragmentThsComfortConfigBindingDe.f35838k.setText(ce(getString(R.string.comfort_humidity_tip) + ' ' + getString(R.string.emoji_inside_or_outside_comfort_zone)));
            }
            fragmentThsComfortConfigBindingDe.f35837i.setText(getString(R.string.humidity_reminder));
        }
        fragmentThsComfortConfigBindingDe.f35834e.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devices.ths.view.k
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                THSComfortConfigFragment.xe(this.f41531a, fragmentThsComfortConfigBindingDe, compoundButton, z11, z12);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jf(THSComfortConfigFragment this$0) {
        NumberWithUnitPickerDialog numberWithUnitPickerDialog;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        NumberWithUnitPickerDialog numberWithUnitPickerDialog2 = this$0.minPickerDialog;
        boolean z11 = false;
        if (numberWithUnitPickerDialog2 != null && !numberWithUnitPickerDialog2.isAdded()) {
            z11 = true;
        }
        if (!z11 || (numberWithUnitPickerDialog = this$0.minPickerDialog) == null) {
            return;
        }
        numberWithUnitPickerDialog.show(this$0.getParentFragmentManager(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int le(String unit) {
        if (!this.isT310) {
            return kotlin.jvm.internal.j.c(unit, EnumTemperatureUnit.CELSIUS.getValue()) ? 50 : 122;
        }
        if (kotlin.jvm.internal.j.c(unit, EnumTemperatureUnit.CELSIUS.getValue())) {
            return 60;
        }
        return BR.maybeLater;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int ne(String unit) {
        return this.isT310 ? kotlin.jvm.internal.j.c(unit, EnumTemperatureUnit.CELSIUS.getValue()) ? -20 : -4 : kotlin.jvm.internal.j.c(unit, EnumTemperatureUnit.CELSIUS.getValue()) ? 0 : 32;
    }

    private final void nf() {
        if (De()) {
            LiveData<ComfortTempConfigParams> liveDataC0 = fe().C0();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            final THSComfortConfigFragment$subscribeToViewModel$1 tHSComfortConfigFragment$subscribeToViewModel$1 = new THSComfortConfigFragment$subscribeToViewModel$1(this);
            liveDataC0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.devices.ths.view.h
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    THSComfortConfigFragment.qf(tHSComfortConfigFragment$subscribeToViewModel$1, obj);
                }
            });
        } else {
            this.mMinValue = 0;
            this.mMaxValue = 100;
            this.mUnitChar = "%";
            LiveData<ComfortHumidityConfigParams> liveDataB0 = fe().B0();
            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
            final THSComfortConfigFragment$subscribeToViewModel$2 tHSComfortConfigFragment$subscribeToViewModel$2 = new THSComfortConfigFragment$subscribeToViewModel$2(this);
            liveDataB0.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.devices.ths.view.i
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    THSComfortConfigFragment.tf(tHSComfortConfigFragment$subscribeToViewModel$2, obj);
                }
            });
        }
        LiveData<BaseALIoTDevice> liveDataJ = fe().J();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSComfortConfigFragment$subscribeToViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                if (baseALIoTDevice != null) {
                    THSComfortConfigFragment tHSComfortConfigFragment = this.this$0;
                    tHSComfortConfigFragment.de().f35833d.setAlpha(baseALIoTDevice.isSupportIoTCloud() ? 1.0f : 0.5f);
                    tHSComfortConfigFragment.de().f35834e.setClickable(baseALIoTDevice.isSupportIoTCloud());
                }
            }
        };
        liveDataJ.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.devices.ths.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                THSComfortConfigFragment.wf(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String pe(String unitStr) {
        return kotlin.jvm.internal.j.c(unitStr, EnumTemperatureUnit.CELSIUS.getValue()) ? "℃" : "℉";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void re() {
        if (De() && fe().C0().getValue() == null) {
            String str = this.mUnitStr;
            EnumTemperatureUnit enumTemperatureUnit = EnumTemperatureUnit.CELSIUS;
            fe().K0(new ComfortTempConfigParams(this.mUnitStr, kotlin.jvm.internal.j.c(str, enumTemperatureUnit.getValue()) ? 20.0f : 68.0f, kotlin.jvm.internal.j.c(this.mUnitStr, enumTemperatureUnit.getValue()) ? 26.0f : 78.8f, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void ve() {
        Bundle arguments = getArguments();
        this.mPosition = arguments != null ? arguments.getInt("position", 0) : 0;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("device_id_md5", "") : null;
        this.mDeviceIdMD5 = string != null ? string : "";
        this.isT310 = fe().getIsT310();
        Bundle arguments3 = getArguments();
        String string2 = arguments3 != null ? arguments3.getString("temp_unit", EnumTemperatureUnit.CELSIUS.getValue()) : null;
        if (string2 == null) {
            string2 = EnumTemperatureUnit.CELSIUS.getValue();
        }
        this.mUnitStr = string2;
        this.mUnitChar = pe(string2);
        re();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xe(THSComfortConfigFragment this$0, FragmentThsComfortConfigBinding this_apply, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        if (z12) {
            this$0.Le();
            if (this$0.Ke()) {
                this_apply.f35830a.setMaxWithCheck(this$0.mMaxValue - 1);
            } else {
                this_apply.f35830a.setMaxWithCheck(this$0.mMaxValue);
            }
            if (this$0.Fe()) {
                this_apply.f35831b.setMinWithCheck(this$0.mMinValue + 1);
            } else {
                this_apply.f35831b.setMinWithCheck(this$0.mMinValue);
            }
        }
    }

    public final ze0.a Bf() {
        if (De()) {
            return fe().Y0(new ComfortTempConfigParams(this.mUnitStr, this.hasEdit ? me().getValue() : this.originalMinTemp, this.hasEdit ? je().getValue() : this.originalMaxTemp, de().f35834e.isChecked()));
        }
        return fe().W0(new ComfortHumidityConfigParams(me().getValue(), je().getValue(), de().f35834e.isChecked()));
    }

    public final void Ve(FragmentThsComfortConfigBinding fragmentThsComfortConfigBinding) {
        kotlin.jvm.internal.j.h(fragmentThsComfortConfigBinding, "<set-?>");
        this.mBinding = fragmentThsComfortConfigBinding;
    }

    public void _$_clearFindViewByIdCache() {
        this.f41307x.clear();
    }

    public final FragmentThsComfortConfigBinding de() {
        FragmentThsComfortConfigBinding fragmentThsComfortConfigBinding = this.mBinding;
        if (fragmentThsComfortConfigBinding != null) {
            return fragmentThsComfortConfigBinding;
        }
        kotlin.jvm.internal.j.y("mBinding");
        return null;
    }

    public final THSSettingsViewModel fe() {
        return (THSSettingsViewModel) this.mViewModel.getValue();
    }

    public final THSComfortRangeControlView je() {
        THSComfortRangeControlView tHSComfortRangeControlView = de().f35830a;
        kotlin.jvm.internal.j.g(tHSComfortRangeControlView, "mBinding.maxControlView");
        return tHSComfortRangeControlView;
    }

    public final THSComfortRangeControlView me() {
        THSComfortRangeControlView tHSComfortRangeControlView = de().f35831b;
        kotlin.jvm.internal.j.g(tHSComfortRangeControlView, "mBinding.minControlView");
        return tHSComfortRangeControlView;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(inflater, R.layout.fragment_ths_comfort_config, container, false);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(inflater,\n      …ainer,\n            false)");
        Ve((FragmentThsComfortConfigBinding) viewDataBindingInflate);
        View root = de().getRoot();
        kotlin.jvm.internal.j.g(root, "mBinding.root");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        ve();
        initView();
        nf();
    }
}
