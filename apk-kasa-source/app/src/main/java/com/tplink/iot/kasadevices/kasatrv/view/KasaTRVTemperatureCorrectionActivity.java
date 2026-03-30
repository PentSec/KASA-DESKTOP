package com.tplink.iot.kasadevices.kasatrv.view;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityKasaTrvTemperatureCorrectionBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVTemperatureCorrectionViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.BottomScrollPickerFragment2;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: KasaTRVTemperatureCorrectionActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001-B\u0007¢\u0006\u0004\b]\u0010^J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0015\u0010\u000f\u001a\u00020\u0007*\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0082\u0004J\u0012\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u000bH\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\b\u0010\u0014\u001a\u00020\u000bH\u0002J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u000bH\u0016J\u0012\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020\u000bH\u0016J\b\u0010!\u001a\u00020\u000bH\u0016J\b\u0010\"\u001a\u00020\u000bH\u0016J\"\u0010'\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0016J\u0012\u0010*\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016J\u0006\u0010+\u001a\u00020\u000bR\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001b\u00104\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00100R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010.\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010.\u001a\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010H\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010J\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010GR\u0016\u0010L\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010DR\u0018\u0010O\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00150Y8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[¨\u0006_"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVTemperatureCorrectionActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvTemperatureCorrectionBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/libtpcontrols/materialnormalcompat/radio/TPRadioButton$a;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TemperatureCorrectionBean;", "Ch", "", "Kh", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "trvDevice", "Lpf0/j;", "Th", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "enumState", "Ih", "info", "Wh", "Yh", "Xh", "Rh", "", "id", "Oh", "getLayoutId", "initView", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "loadData", "setupDataBinding", "subscribeToViewModel", "Landroid/widget/CompoundButton;", "button", "isChecked", "fromUser", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/View;", "v", "onClick", "Sh", "Lcom/tplink/libtpcontrols/materialnormalcompat/radio/TPRadioButton;", "a", "Lpf0/f;", "Dh", "()Lcom/tplink/libtpcontrols/materialnormalcompat/radio/TPRadioButton;", "innerSenor", "b", "Gh", "outerSensor", "Landroid/widget/RadioGroup;", "c", "Hh", "()Landroid/widget/RadioGroup;", "radioGroup", "Lcom/tplink/iot/devices/trv/viewmodel/TRVTemperatureCorrectionViewModel;", "d", "Fh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVTemperatureCorrectionViewModel;", "mViewModel", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "e", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "f", "I", "mSetOffset", "g", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TemperatureCorrectionBean;", "mSaveTemperatureCorrectionBean", "i", "mTempCorrectionInfo", "k", "mTempOffset", "o", "Landroid/view/MenuItem;", "mSaveMenu", "Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2;", "p", "Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2;", "mOffsetPickerFragment", "q", "Z", "useTRV", "r", "isSleepModeOn", "", "Eh", "()Ljava/util/List;", "mTempRange", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVTemperatureCorrectionActivity extends IoTMVVMBaseActivity<ActivityKasaTrvTemperatureCorrectionBinding> implements View.OnClickListener, TPRadioButton.a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final List<Integer> f43492w = CollectionsKt___CollectionsKt.o0(new eg0.d(-10, 10));

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List<Integer> f43493x = CollectionsKt___CollectionsKt.o0(new eg0.d(-14, 14));

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mSetOffset;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TemperatureCorrectionBean mTempCorrectionInfo;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mTempOffset;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private MenuItem mSaveMenu;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private BottomScrollPickerFragment2 mOffsetPickerFragment;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean useTRV;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isSleepModeOn;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f43507s = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f innerSenor = kotlin.b.b(new yf0.a<TPRadioButton>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTemperatureCorrectionActivity$innerSenor$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TPRadioButton invoke() {
            return this.this$0.getMBinding().f27924e;
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f outerSensor = kotlin.b.b(new yf0.a<TPRadioButton>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTemperatureCorrectionActivity$outerSensor$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TPRadioButton invoke() {
            return this.this$0.getMBinding().f27926g;
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f radioGroup = kotlin.b.b(new yf0.a<RadioGroup>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTemperatureCorrectionActivity$radioGroup$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final RadioGroup invoke() {
            return this.this$0.getMBinding().f27927i;
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVTemperatureCorrectionViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTemperatureCorrectionActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVTemperatureCorrectionViewModel invoke() {
            KasaTRVTemperatureCorrectionActivity kasaTRVTemperatureCorrectionActivity = this.this$0;
            return (TRVTemperatureCorrectionViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVTemperatureCorrectionActivity, new IoTViewModelFactory(kasaTRVTemperatureCorrectionActivity, kasaTRVTemperatureCorrectionActivity.getMDeviceIdMD5())).get(TRVTemperatureCorrectionViewModel.class));
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private TemperatureCorrectionBean mSaveTemperatureCorrectionBean = new TemperatureCorrectionBean(false, 0, "", true);

    /* JADX INFO: compiled from: KasaTRVTemperatureCorrectionActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43508a;

        static {
            int[] iArr = new int[EnumTemperatureUnit.values().length];
            try {
                iArr[EnumTemperatureUnit.CELSIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumTemperatureUnit.FAHRENHEIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f43508a = iArr;
        }
    }

    /* JADX INFO: compiled from: KasaTRVTemperatureCorrectionActivity.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/KasaTRVTemperatureCorrectionActivity$c", "Lcom/tplink/iot/widget/trv/BottomScrollPickerFragment2$b;", "", "value", "Lpf0/j;", "g", "", "k", "d", "e", "", "f", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends BottomScrollPickerFragment2.b {
        c() {
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.b, com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public boolean a() {
            return true;
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public String d() {
            return KasaTRVTemperatureCorrectionActivity.this.mTempUnit.getUnitText();
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public int e() {
            return 0;
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public List<Integer> f() {
            return KasaTRVTemperatureCorrectionActivity.this.Eh();
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public void g(int i11) {
            KasaTRVTemperatureCorrectionActivity.this.mSetOffset = i11;
            KasaTRVTemperatureCorrectionActivity.this.Yh();
            KasaTRVTemperatureCorrectionActivity.this.mSaveTemperatureCorrectionBean.setOffset(KasaTRVTemperatureCorrectionActivity.this.mSetOffset);
            KasaTRVTemperatureCorrectionActivity.this.mSaveTemperatureCorrectionBean.setUseOtherTempSensor(false);
            MenuItem menuItem = KasaTRVTemperatureCorrectionActivity.this.mSaveMenu;
            if (menuItem == null) {
                return;
            }
            menuItem.setEnabled(KasaTRVTemperatureCorrectionActivity.this.Kh());
        }

        @Override // com.tplink.iot.widget.trv.BottomScrollPickerFragment2.b, com.tplink.iot.widget.trv.BottomScrollPickerFragment2.c
        public String k() {
            String string = KasaTRVTemperatureCorrectionActivity.this.getString(R.string.common_done);
            kotlin.jvm.internal.j.g(string, "getString(R.string.common_done)");
            return string;
        }
    }

    private final TemperatureCorrectionBean Ch() {
        if (!this.useTRV) {
            TemperatureCorrectionBean temperatureCorrectionBean = this.mTempCorrectionInfo;
            return temperatureCorrectionBean != null ? new TemperatureCorrectionBean(true, this.mTempOffset, temperatureCorrectionBean.getTempSensorID(), true) : this.mSaveTemperatureCorrectionBean;
        }
        TemperatureCorrectionBean temperatureCorrectionBean2 = this.mTempCorrectionInfo;
        if (temperatureCorrectionBean2 != null) {
            return new TemperatureCorrectionBean(false, this.mSetOffset, temperatureCorrectionBean2.getTempSensorID(), false, 8, null);
        }
        int i11 = this.mSetOffset;
        BaseALIoTDevice mBaseALIoTDevice = Fh().getMBaseALIoTDevice();
        String deviceId = mBaseALIoTDevice != null ? mBaseALIoTDevice.getDeviceId() : null;
        if (deviceId == null) {
            deviceId = "";
        }
        return new TemperatureCorrectionBean(false, i11, deviceId, false, 8, null);
    }

    private final TPRadioButton Dh() {
        return (TPRadioButton) this.innerSenor.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Integer> Eh() {
        int i11 = b.f43508a[this.mTempUnit.ordinal()];
        if (i11 == 1) {
            return f43492w;
        }
        if (i11 == 2) {
            return f43493x;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final TRVTemperatureCorrectionViewModel Fh() {
        return (TRVTemperatureCorrectionViewModel) this.mViewModel.getValue();
    }

    private final TPRadioButton Gh() {
        return (TPRadioButton) this.outerSensor.getValue();
    }

    private final RadioGroup Hh() {
        return (RadioGroup) this.radioGroup.getValue();
    }

    private final boolean Ih(IoTSubDevice ioTSubDevice, EnumTRVState enumTRVState) {
        List<EnumTRVState> trvStates = ioTSubDevice.getTrvStates();
        if (trvStates != null) {
            return trvStates.contains(enumTRVState);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(KasaTRVTemperatureCorrectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.useTRV) {
            this$0.Sh();
            return;
        }
        BaseALIoTDevice mParentDevice = this$0.Fh().getMParentDevice();
        if (mParentDevice != null) {
            mParentDevice.getDeviceIdMD5();
        }
        if (this$0.mTempCorrectionInfo != null) {
            KasaTRVSelectAlterSensorActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean Kh() {
        /*
            r5 = this;
            com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean r0 = r5.mSaveTemperatureCorrectionBean
            com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean r1 = r5.mTempCorrectionInfo
            boolean r0 = r0.equals(r1)
            boolean r1 = r5.useTRV
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L35
            com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean r1 = r5.mSaveTemperatureCorrectionBean
            java.lang.String r1 = r1.getTempSensorID()
            int r1 = r1.length()
            if (r1 != 0) goto L1c
            r1 = r2
            goto L1d
        L1c:
            r1 = r3
        L1d:
            if (r1 != 0) goto L33
            com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean r1 = r5.mSaveTemperatureCorrectionBean
            java.lang.String r1 = r1.getTempSensorID()
            java.lang.String r1 = ac0.a.h(r1)
            java.lang.String r4 = r5.getMDeviceIdMD5()
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L35
        L33:
            r1 = r2
            goto L36
        L35:
            r1 = r3
        L36:
            if (r0 != 0) goto L3f
            if (r1 != 0) goto L3f
            com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean r0 = r5.mTempCorrectionInfo
            if (r0 == 0) goto L3f
            goto L40
        L3f:
            r2 = r3
        L40:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTemperatureCorrectionActivity.Kh():boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Oh(int i11) {
        boolean z11 = i11 == Dh().getId();
        this.useTRV = z11;
        this.mSaveTemperatureCorrectionBean.setUseOtherTempSensor(!z11);
        MenuItem menuItem = this.mSaveMenu;
        if (menuItem != null) {
            menuItem.setEnabled(Kh());
        }
        if (i11 == Dh().getId()) {
            Yh();
        } else {
            Xh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(KasaTRVTemperatureCorrectionActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.j();
        this$0.finish();
        f00.g.I(this$0.getMDeviceIdMD5(), !this$0.useTRV, this$0.mSetOffset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Rh() {
        Dh().setOnCheckedChangeListener(this);
        Gh().setOnCheckedChangeListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Th(IoTSubDevice ioTSubDevice) {
        this.isSleepModeOn = false;
        if (Ih(ioTSubDevice, EnumTRVState.SHUTDOWN)) {
            this.isSleepModeOn = true;
            Hh().check(Dh().getId());
            Yh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Wh(TemperatureCorrectionBean temperatureCorrectionBean) {
        if (temperatureCorrectionBean != null) {
            this.mSaveTemperatureCorrectionBean = TemperatureCorrectionBean.copy$default(temperatureCorrectionBean, false, 0, null, false, 15, null);
            this.useTRV = !temperatureCorrectionBean.getUseOtherTempSensor();
            getMBinding().f27920a.setVisibility((!temperatureCorrectionBean.getUseOtherTempSensor() || temperatureCorrectionBean.getUsingOtherTempSensor()) ? 8 : 0);
            if (temperatureCorrectionBean.getUseOtherTempSensor() && !temperatureCorrectionBean.getUsingOtherTempSensor() && this.isSleepModeOn) {
                getMBinding().f27920a.setVisibility(8);
                Hh().check(Dh().getId());
                Yh();
            } else if (temperatureCorrectionBean.getUseOtherTempSensor()) {
                Hh().check(Gh().getId());
                Xh();
            } else {
                Hh().check(Dh().getId());
                Yh();
            }
        }
    }

    private final void Xh() {
        String string;
        ((ActivityKasaTrvTemperatureCorrectionBinding) getMBinding()).f27925f.setRightAnnotationTvStartDrawable(0);
        ((ActivityKasaTrvTemperatureCorrectionBinding) getMBinding()).f27925f.setItemTitleHint(getString(R.string.temp_correction_other_sensor));
        TemperatureCorrectionBean temperatureCorrectionBean = this.mTempCorrectionInfo;
        if (temperatureCorrectionBean != null) {
            if ((temperatureCorrectionBean.getTempSensorID().length() == 0) || ac0.a.h(temperatureCorrectionBean.getTempSensorID()).equals(getMDeviceIdMD5())) {
                ((ActivityKasaTrvTemperatureCorrectionBinding) getMBinding()).f27920a.setVisibility(8);
                ((ActivityKasaTrvTemperatureCorrectionBinding) getMBinding()).f27928k.setText(R.string.temp_correction_not_set_note);
                ItemSettingLayout2 itemSettingLayout2 = ((ActivityKasaTrvTemperatureCorrectionBinding) getMBinding()).f27925f;
                itemSettingLayout2.setRightAnnotationTv(getString(R.string.temp_correction_not_set));
                itemSettingLayout2.setRightAnnotationTvStartDrawable(R.drawable.ic_warning_icon);
                return;
            }
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(temperatureCorrectionBean.getTempSensorID()));
            String strB = cs.a.b(this, temperatureCorrectionBean.getTempSensorID());
            ((ActivityKasaTrvTemperatureCorrectionBinding) getMBinding()).f27925f.setRightAnnotationTv(strB);
            if (baseALIoTDeviceW0 != null) {
                TextView textView = ((ActivityKasaTrvTemperatureCorrectionBinding) getMBinding()).f27928k;
                if (baseALIoTDeviceW0.isOnline()) {
                    string = getString(R.string.temp_correction_outer_sensor_note, strB);
                } else {
                    ((ActivityKasaTrvTemperatureCorrectionBinding) getMBinding()).f27920a.setVisibility(8);
                    string = getString(R.string.temp_correction_outer_sensor_offline_note, strB, strB);
                }
                textView.setText(string);
                if (baseALIoTDeviceW0.isOnline()) {
                    return;
                }
                ((ActivityKasaTrvTemperatureCorrectionBinding) getMBinding()).f27925f.setRightAnnotationTvStartDrawable(R.drawable.ic_warning_icon);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Yh() {
        getMBinding().f27925f.setRightAnnotationTvStartDrawable(0);
        getMBinding().f27920a.setVisibility(8);
        getMBinding().f27928k.setText(R.string.trv_temperature_offset_hint);
        String strD = tr.a.d(this.mSetOffset, this.mTempUnit);
        if (this.mSetOffset > 0) {
            strD = '+' + strD;
        }
        ItemSettingLayout2 itemSettingLayout2 = getMBinding().f27925f;
        itemSettingLayout2.setRightAnnotationColor(ContextCompat.getColor(this, R.color.color_4F4F4F));
        itemSettingLayout2.setRightAnnotationTv(strD);
        itemSettingLayout2.setItemTitleHint(getString(R.string.temperature_offset));
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12 && z11 && compoundButton != null) {
            Oh(compoundButton.getId());
        }
    }

    public final void Sh() {
        BottomScrollPickerFragment2 bottomScrollPickerFragment2A = BottomScrollPickerFragment2.INSTANCE.a(new c(), Integer.valueOf(this.mSetOffset));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        bottomScrollPickerFragment2A.jd(supportFragmentManager);
        this.mOffsetPickerFragment = bottomScrollPickerFragment2A;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43507s.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43507s;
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
        return R.layout.activity_kasa_trv_temperature_correction;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.temp_correction);
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.toolbar));
        Rh();
        getMBinding().f27925f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.w8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVTemperatureCorrectionActivity.Jh(this.f44115a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        super.loadData();
        ze0.a aVarU = Fh().M().u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTemperatureCorrectionActivity.loadData.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                com.tplink.iot.Utils.extension.l.x(KasaTRVTemperatureCorrectionActivity.this, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.z8
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVTemperatureCorrectionActivity.Lh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.a9
            @Override // df0.a
            public final void run() {
                KasaTRVTemperatureCorrectionActivity.Mh();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTemperatureCorrectionActivity.loadData.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(KasaTRVTemperatureCorrectionActivity.this, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.b9
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVTemperatureCorrectionActivity.Nh(lVar2, obj);
            }
        }).C();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_save, menu);
        MenuItem menuItemFindItem = menu != null ? menu.findItem(R.id.common_save) : null;
        this.mSaveMenu = menuItemFindItem;
        if (menuItemFindItem != null) {
            menuItemFindItem.setEnabled(Kh());
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.common_save) {
            com.tplink.libbaseui.base.utils.f0.w(this);
            ze0.a aVarL = Fh().T(Ch()).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.c9
                @Override // df0.a
                public final void run() {
                    KasaTRVTemperatureCorrectionActivity.Ph(this.f43661a);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTemperatureCorrectionActivity.onOptionsItemSelected.2
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    com.tplink.libbaseui.base.utils.f0.A(KasaTRVTemperatureCorrectionActivity.this, R.string.operation_failed_try_again);
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.d9
                @Override // df0.g
                public final void accept(Object obj) {
                    KasaTRVTemperatureCorrectionActivity.Qh(lVar, obj);
                }
            }).C();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().d(Fh());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<TemperatureCorrectionBean> liveDataN = Fh().N();
        final yf0.l<TemperatureCorrectionBean, pf0.j> lVar = new yf0.l<TemperatureCorrectionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTemperatureCorrectionActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TemperatureCorrectionBean temperatureCorrectionBean) {
                invoke2(temperatureCorrectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TemperatureCorrectionBean temperatureCorrectionBean) {
                KasaTRVTemperatureCorrectionActivity.this.mTempCorrectionInfo = temperatureCorrectionBean;
                if (temperatureCorrectionBean != null) {
                    KasaTRVTemperatureCorrectionActivity kasaTRVTemperatureCorrectionActivity = KasaTRVTemperatureCorrectionActivity.this;
                    kasaTRVTemperatureCorrectionActivity.mTempOffset = temperatureCorrectionBean.getOffset();
                    kasaTRVTemperatureCorrectionActivity.mSetOffset = temperatureCorrectionBean.getOffset();
                }
                KasaTRVTemperatureCorrectionActivity.this.Wh(temperatureCorrectionBean);
            }
        };
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.x8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVTemperatureCorrectionActivity.Vh(lVar, obj);
            }
        });
        LiveData<IoTSubDevice> liveDataO = Fh().O();
        final yf0.l<IoTSubDevice, pf0.j> lVar2 = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTemperatureCorrectionActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTSubDevice ioTSubDevice) {
                invoke2(ioTSubDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTSubDevice ioTSubDevice) {
                if (ioTSubDevice != null) {
                    KasaTRVTemperatureCorrectionActivity kasaTRVTemperatureCorrectionActivity = KasaTRVTemperatureCorrectionActivity.this;
                    EnumTemperatureUnit enumTempUnit = ioTSubDevice.getEnumTempUnit();
                    kotlin.jvm.internal.j.g(enumTempUnit, "enumTempUnit");
                    kasaTRVTemperatureCorrectionActivity.mTempUnit = enumTempUnit;
                    kasaTRVTemperatureCorrectionActivity.Th(ioTSubDevice);
                }
                KasaTRVTemperatureCorrectionActivity kasaTRVTemperatureCorrectionActivity2 = KasaTRVTemperatureCorrectionActivity.this;
                kasaTRVTemperatureCorrectionActivity2.Wh(kasaTRVTemperatureCorrectionActivity2.mTempCorrectionInfo);
            }
        };
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.y8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVTemperatureCorrectionActivity.Uh(lVar2, obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
