package com.tplink.iot.kasadevices.kasaswitch.view;

import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivitySwitchSetDelayOffKasaStyleBinding;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.devices.switches.viewmodel.SwitchSetDelayOffViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.BottomSecScrollPickerFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DelayActionStateBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.EnumDelayTrigger;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SwitchSetDelayOffKasaStyleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\b*\u00012\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b6\u00107J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0018\u0010\u0012\u001a\u00020\u00052\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\tH\u0002J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0016J\b\u0010\u001e\u001a\u00020\tH\u0016R\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00069"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/view/SwitchSetDelayOffKasaStyleActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySwitchSetDelayOffKasaStyleBinding;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "info", "Lpf0/j;", "Dh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/EnumDelayTrigger;", RtspHeaders.Values.MODE, "", "th", "yh", "delayActionInfo", "sh", "rh", "Lp20/a;", "", NotificationCompat.CATEGORY_EVENT, "vh", "xh", "delayTime", "zh", "setupDataBinding", "initView", "subscribeToViewModel", "loadData", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onBackPressed", "getLayoutId", "Lcom/tplink/iot/devices/switches/viewmodel/SwitchSetDelayOffViewModel;", "a", "Lpf0/f;", "uh", "()Lcom/tplink/iot/devices/switches/viewmodel/SwitchSetDelayOffViewModel;", "mViewModel", "b", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DelayActionInfoBean;", "mOriginInfo", "Lhq/a;", "c", "Lhq/a;", "mApplyOnceData", "d", "I", "mPickTime", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/EnumDelayTrigger;", "trigger", "com/tplink/iot/kasadevices/kasaswitch/view/SwitchSetDelayOffKasaStyleActivity$c", "f", "Lcom/tplink/iot/kasadevices/kasaswitch/view/SwitchSetDelayOffKasaStyleActivity$c;", "onCheckedChangeListener", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchSetDelayOffKasaStyleActivity extends IoTMVVMBaseActivity<ActivitySwitchSetDelayOffKasaStyleBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final List<Integer> f42966k = kotlin.collections.r.l(60, 30, 20, 10, 5);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private DelayActionInfoBean mOriginInfo;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private EnumDelayTrigger trigger;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f42973g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<SwitchSetDelayOffViewModel>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchSetDelayOffKasaStyleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SwitchSetDelayOffViewModel invoke() {
            SwitchSetDelayOffKasaStyleActivity switchSetDelayOffKasaStyleActivity = this.this$0;
            return (SwitchSetDelayOffViewModel) ((AndroidViewModel) new ViewModelProvider(switchSetDelayOffKasaStyleActivity, new IoTViewModelFactory(switchSetDelayOffKasaStyleActivity, switchSetDelayOffKasaStyleActivity.getMDeviceIdMD5())).get(SwitchSetDelayOffViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final hq.a<DelayActionInfoBean> mApplyOnceData = new hq.a<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mPickTime = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final c onCheckedChangeListener = new c();

    /* JADX INFO: compiled from: SwitchSetDelayOffKasaStyleActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42974a;

        static {
            int[] iArr = new int[EnumDelayTrigger.values().length];
            try {
                iArr[EnumDelayTrigger.LONG_PRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumDelayTrigger.DOUBLE_CLICK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f42974a = iArr;
        }
    }

    /* JADX INFO: compiled from: SwitchSetDelayOffKasaStyleActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/kasadevices/kasaswitch/view/SwitchSetDelayOffKasaStyleActivity$c", "Lcom/tplink/libtpcontrols/materialnormalcompat/radio/TPRadioButton$a;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TPRadioButton.a {
        c() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                SwitchSetDelayOffKasaStyleActivity switchSetDelayOffKasaStyleActivity = SwitchSetDelayOffKasaStyleActivity.this;
                EnumDelayTrigger enumDelayTrigger = null;
                Integer numValueOf = compoundButton != null ? Integer.valueOf(compoundButton.getId()) : null;
                int id2 = SwitchSetDelayOffKasaStyleActivity.kh(SwitchSetDelayOffKasaStyleActivity.this).f29996b.getId();
                if (numValueOf != null && numValueOf.intValue() == id2) {
                    enumDelayTrigger = EnumDelayTrigger.DOUBLE_CLICK;
                } else {
                    int id3 = SwitchSetDelayOffKasaStyleActivity.kh(SwitchSetDelayOffKasaStyleActivity.this).f29998d.getId();
                    if (numValueOf != null && numValueOf.intValue() == id3) {
                        enumDelayTrigger = EnumDelayTrigger.LONG_PRESS;
                    }
                }
                switchSetDelayOffKasaStyleActivity.trigger = enumDelayTrigger;
            }
        }
    }

    /* JADX INFO: compiled from: SwitchSetDelayOffKasaStyleActivity.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"com/tplink/iot/kasadevices/kasaswitch/view/SwitchSetDelayOffKasaStyleActivity$d", "Lcom/tplink/iot/widget/BottomSecScrollPickerFragment$b;", "", "value", "Lpf0/j;", "g", "", "d", "e", "", "f", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends BottomSecScrollPickerFragment.b {
        d() {
        }

        @Override // com.tplink.iot.widget.BottomSecScrollPickerFragment.c
        public boolean a() {
            return true;
        }

        @Override // com.tplink.iot.widget.BottomSecScrollPickerFragment.c
        public String d() {
            String string = SwitchSetDelayOffKasaStyleActivity.this.getString(R.string.text_short_for_second);
            kotlin.jvm.internal.j.g(string, "getString(R.string.text_short_for_second)");
            return string;
        }

        @Override // com.tplink.iot.widget.BottomSecScrollPickerFragment.c
        public int e() {
            return 5;
        }

        @Override // com.tplink.iot.widget.BottomSecScrollPickerFragment.c
        public List<Integer> f() {
            return SwitchSetDelayOffKasaStyleActivity.f42966k;
        }

        @Override // com.tplink.iot.widget.BottomSecScrollPickerFragment.c
        public void g(int i11) {
            SwitchSetDelayOffKasaStyleActivity.this.mPickTime = i11;
            TextView rightAnnotationTv = SwitchSetDelayOffKasaStyleActivity.kh(SwitchSetDelayOffKasaStyleActivity.this).f30000f.getRightAnnotationTv();
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String string = SwitchSetDelayOffKasaStyleActivity.this.getString(R.string.int_x_seconds);
            kotlin.jvm.internal.j.g(string, "getString(R.string.int_x_seconds)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            rightAnnotationTv.setText(str);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasaswitch.view.SwitchSetDelayOffKasaStyleActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: SwitchSetDelayOffKasaStyleActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements yf0.l<p20.a<Integer>, pf0.j> {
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
            RxJavaTransformersKt.t((SwitchSetDelayOffKasaStyleActivity) this.receiver, aVar, null, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasaswitch.view.SwitchSetDelayOffKasaStyleActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: SwitchSetDelayOffKasaStyleActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass2(Object obj) {
            super(1, obj, SwitchSetDelayOffKasaStyleActivity.class, "handleSetInfoResult", "handleSetInfoResult(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Boolean> aVar) {
            ((SwitchSetDelayOffKasaStyleActivity) this.receiver).vh(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dh(DelayActionInfoBean delayActionInfoBean) {
        uh().getIsSwitchChecked().set(delayActionInfoBean.getEnabled());
        TextView rightAnnotationTv = getMBinding().f30000f.getRightAnnotationTv();
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = getString(R.string.int_x_seconds);
        kotlin.jvm.internal.j.g(string, "getString(R.string.int_x_seconds)");
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(delayActionInfoBean.getTime() == 0 ? 5 : delayActionInfoBean.getTime());
        String str = String.format(string, Arrays.copyOf(objArr, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        rightAnnotationTv.setText(str);
        this.trigger = EnumDelayTrigger.INSTANCE.fromString(delayActionInfoBean.getDelayTrigger());
        getMBinding().f29999e.check(th(this.trigger));
    }

    public static final /* synthetic */ ActivitySwitchSetDelayOffKasaStyleBinding kh(SwitchSetDelayOffKasaStyleActivity switchSetDelayOffKasaStyleActivity) {
        return switchSetDelayOffKasaStyleActivity.getMBinding();
    }

    private final DelayActionInfoBean rh() {
        String value;
        int iIntValue;
        boolean z11 = uh().getIsSwitchChecked().get();
        EnumDelayTrigger enumDelayTrigger = this.trigger;
        if (enumDelayTrigger == null || (value = enumDelayTrigger.getValue()) == null) {
            value = EnumDelayTrigger.DOUBLE_CLICK.getValue();
        }
        if (z11) {
            iIntValue = this.mPickTime;
        } else {
            DelayActionInfoBean value2 = uh().s().getValue();
            Integer numValueOf = value2 != null ? Integer.valueOf(value2.getTime()) : null;
            iIntValue = (numValueOf == null || numValueOf.intValue() == 0) ? this.mPickTime : numValueOf.intValue();
        }
        return new DelayActionInfoBean(new DelayActionStateBean(false), z11, iIntValue, value);
    }

    private final void sh(DelayActionInfoBean delayActionInfoBean) {
        if (uh().v()) {
            FirmwareErrorStatusUtils.e(this, uh().getBaseALIoTDevice(), null, null, 12, null);
        } else {
            com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
            uh().z(delayActionInfoBean);
        }
    }

    private final int th(EnumDelayTrigger mode) {
        int i11 = mode == null ? -1 : b.f42974a[mode.ordinal()];
        return i11 != 1 ? i11 != 2 ? getMBinding().f29996b.getId() : getMBinding().f29996b.getId() : getMBinding().f29998d.getId();
    }

    private final SwitchSetDelayOffViewModel uh() {
        return (SwitchSetDelayOffViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vh(p20.a<Boolean> aVar) {
        Boolean boolA;
        com.tplink.iot.Utils.extension.l.j();
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        if (!boolA.booleanValue()) {
            com.tplink.iot.Utils.extension.l.k(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchSetDelayOffKasaStyleActivity$handleSetInfoResult$1$1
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
                    this.this$0.finish();
                }
            });
        } else {
            uo.x.E(getMDeviceIdMD5(), uh().s().getValue());
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(SwitchSetDelayOffKasaStyleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.zh(this$0.mPickTime);
    }

    private final boolean xh(DelayActionInfoBean info) {
        DelayActionInfoBean delayActionInfoBean = this.mOriginInfo;
        if (delayActionInfoBean == null) {
            return false;
        }
        return !(delayActionInfoBean.getEnabled() || info.getEnabled()) || (delayActionInfoBean.getEnabled() == info.getEnabled() && delayActionInfoBean.getTime() == info.getTime() && kotlin.jvm.internal.j.c(info.getDelayTrigger(), delayActionInfoBean.getDelayTrigger()));
    }

    private final void yh() {
        DelayActionInfoBean delayActionInfoBeanRh = rh();
        pf0.j jVar = null;
        if (xh(delayActionInfoBeanRh)) {
            delayActionInfoBeanRh = null;
        }
        if (delayActionInfoBeanRh != null) {
            sh(delayActionInfoBeanRh);
            jVar = pf0.j.f86523a;
        }
        if (jVar == null) {
            finish();
        }
    }

    private final void zh(int i11) {
        BottomSecScrollPickerFragment bottomSecScrollPickerFragmentA = BottomSecScrollPickerFragment.INSTANCE.a(new d(), Integer.valueOf(i11));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        bottomSecScrollPickerFragmentA.cd(supportFragmentManager);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f42973g.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f42973g;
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
        return R.layout.activity_switch_set_delay_off_kasa_style;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.switch_delay_off_title_v2);
        getMBinding().f30000f.getRightAnnotationTv().setTextColor(getResources().getColor(R.color.common_iot_main_blue));
        getMBinding().f30000f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SwitchSetDelayOffKasaStyleActivity.wh(this.f43108a, view);
            }
        });
        DelayActionInfoBean value = uh().s().getValue();
        Integer numValueOf = value != null ? Integer.valueOf(value.getTime()) : null;
        this.mPickTime = (numValueOf == null || numValueOf.intValue() == 0) ? 5 : numValueOf.intValue();
        ActivitySwitchSetDelayOffKasaStyleBinding mBinding = getMBinding();
        mBinding.f29996b.setOnCheckedChangeListener(this.onCheckedChangeListener);
        mBinding.f29998d.setOnCheckedChangeListener(this.onCheckedChangeListener);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        uh().r();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        yh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().d(uh());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<p20.a<Integer>> liveDataU = uh().u();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        liveDataU.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.z0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchSetDelayOffKasaStyleActivity.Ah(anonymousClass1, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataT = uh().t();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        liveDataT.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.a1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchSetDelayOffKasaStyleActivity.Bh(anonymousClass2, obj);
            }
        });
        LiveData<DelayActionInfoBean> liveDataS = uh().s();
        final yf0.l<DelayActionInfoBean, pf0.j> lVar = new yf0.l<DelayActionInfoBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchSetDelayOffKasaStyleActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DelayActionInfoBean delayActionInfoBean) {
                invoke2(delayActionInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DelayActionInfoBean delayActionInfoBean) {
                hq.a aVar = SwitchSetDelayOffKasaStyleActivity.this.mApplyOnceData;
                final SwitchSetDelayOffKasaStyleActivity switchSetDelayOffKasaStyleActivity = SwitchSetDelayOffKasaStyleActivity.this;
                aVar.a(delayActionInfoBean, new yf0.l<DelayActionInfoBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.SwitchSetDelayOffKasaStyleActivity.subscribeToViewModel.3.1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(DelayActionInfoBean delayActionInfoBean2) {
                        invoke2(delayActionInfoBean2);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(DelayActionInfoBean it) {
                        kotlin.jvm.internal.j.h(it, "it");
                        switchSetDelayOffKasaStyleActivity.mOriginInfo = it;
                        switchSetDelayOffKasaStyleActivity.Dh(it);
                    }
                });
            }
        };
        liveDataS.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasaswitch.view.b1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SwitchSetDelayOffKasaStyleActivity.Ch(lVar, obj);
            }
        });
    }
}
