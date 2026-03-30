package com.tplink.iot.kasadevices.powerstrip.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.databinding.ActivityPowerStripDetailKasauiBinding;
import com.tplink.iot.databinding.LayoutDeviceOverheatTipsKasaStyleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripDetailViewModel;
import com.tplink.iot.kasadevices.common.OverheatProtectionFragmentKasaStyle;
import com.tplink.iot.kasadevices.powerstrip.adapter.PowerStripDetailAdapterKasaUi;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.powerstrip.IoTPowerStripDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumOverheatStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: PowerStripDetailActivityKasaUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001)B\u0007¢\u0006\u0004\bG\u0010HJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0014J\b\u0010\t\u001a\u00020\u0004H\u0014J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\u0018\u0010\u0014\u001a\u00020\u00042\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002J\u0012\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0004H\u0002J\b\u0010\u0018\u001a\u00020\u0004H\u0002J\b\u0010\u0019\u001a\u00020\u0004H\u0002J\b\u0010\u001a\u001a\u00020\u0004H\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u001a\u0010#\u001a\u00020\u00042\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010 H\u0002J\u0018\u0010&\u001a\u00020\u00042\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010$H\u0002J\b\u0010'\u001a\u00020\u001dH\u0002R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0012088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00102R\u0016\u0010@\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010?¨\u0006J"}, d2 = {"Lcom/tplink/iot/kasadevices/powerstrip/view/PowerStripDetailActivityKasaUi;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityPowerStripDetailKasauiBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initData", "", "getLayoutId", "onResume", "onPause", "initView", "subscribeToViewModel", "setupDataBinding", "Landroid/view/View;", "v", "onClick", "Uh", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "powerStripDevices", "Th", "baseALIoTDevice", "Kh", "Lh", "Hh", "Dh", "Ih", "Gh", "Jh", "", "cloudConnected", "Sh", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "dataWrapper", "Fh", "Lp20/a;", NotificationCompat.CATEGORY_EVENT, "Bh", "Ch", "Lcom/tplink/iot/devices/powerstrip/viewmodel/PowerStripDetailViewModel;", "a", "Lpf0/f;", "Ah", "()Lcom/tplink/iot/devices/powerstrip/viewmodel/PowerStripDetailViewModel;", "mViewModel", "b", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mBaseALIoTDevice", "c", "I", "currentPosition", "Lcom/tplink/iot/kasadevices/powerstrip/adapter/PowerStripDetailAdapterKasaUi;", "d", "Lcom/tplink/iot/kasadevices/powerstrip/adapter/PowerStripDetailAdapterKasaUi;", "adapter", "", "e", "Ljava/util/List;", "childDeviceList", "f", "startPosition", "g", "Z", "firstPageSelected", "", "i", "Ljava/lang/String;", "currentChildDeviceIdMD5", "k", "mIsFirstIn", "<init>", "()V", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerStripDetailActivityKasaUi extends IoTMVVMBaseActivity<ActivityPowerStripDetailKasauiBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int currentPosition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private PowerStripDetailAdapterKasaUi adapter;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f44775o = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PowerStripDetailViewModel>() { // from class: com.tplink.iot.kasadevices.powerstrip.view.PowerStripDetailActivityKasaUi$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PowerStripDetailViewModel invoke() {
            PowerStripDetailActivityKasaUi powerStripDetailActivityKasaUi = this.this$0;
            PowerStripDetailActivityKasaUi powerStripDetailActivityKasaUi2 = this.this$0;
            return (PowerStripDetailViewModel) new ViewModelProvider(powerStripDetailActivityKasaUi, new IoTViewModelFactory(powerStripDetailActivityKasaUi2, powerStripDetailActivityKasaUi2.getMDeviceIdMD5())).get(PowerStripDetailViewModel.class);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<BaseALIoTDevice> childDeviceList = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int startPosition = z.f23542a;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean firstPageSelected = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String currentChildDeviceIdMD5 = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFirstIn = true;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.powerstrip.view.PowerStripDetailActivityKasaUi$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PowerStripDetailActivityKasaUi.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/powerstrip/view/PowerStripDetailActivityKasaUi$a;", "", "Landroid/content/Context;", "context", "", "parentDeviceIdMD5", "", "position", "Lpf0/j;", "a", "EXTRA_POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String str, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            Intent intent = new Intent(context, (Class<?>) PowerStripDetailActivityKasaUi.class);
            intent.putExtra("device_id_md5", str);
            intent.putExtra("ExtraPosition", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.powerstrip.view.PowerStripDetailActivityKasaUi$subscribeToViewModel$5, reason: invalid class name */
    /* JADX INFO: compiled from: PowerStripDetailActivityKasaUi.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements yf0.l<zy.n<CloudConnectStateResult>, pf0.j> {
        AnonymousClass5(Object obj) {
            super(1, obj, PowerStripDetailActivityKasaUi.class, "parseCloudConnectStateResult", "parseCloudConnectStateResult(Lcom/tplink/iot/viewmodel/quicksetup/TMPDataWrapper;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<CloudConnectStateResult> nVar) {
            invoke2(nVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(zy.n<CloudConnectStateResult> nVar) {
            ((PowerStripDetailActivityKasaUi) this.receiver).Fh(nVar);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.powerstrip.view.PowerStripDetailActivityKasaUi$subscribeToViewModel$6, reason: invalid class name */
    /* JADX INFO: compiled from: PowerStripDetailActivityKasaUi.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass6(Object obj) {
            super(1, obj, PowerStripDetailActivityKasaUi.class, "handleCloudConnectSuccessEvent", "handleCloudConnectSuccessEvent(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Boolean> aVar) {
            ((PowerStripDetailActivityKasaUi) this.receiver).Bh(aVar);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.powerstrip.view.PowerStripDetailActivityKasaUi$subscribeToViewModel$7, reason: invalid class name */
    /* JADX INFO: compiled from: PowerStripDetailActivityKasaUi.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements yf0.l<BaseALIoTDevice, pf0.j> {
        AnonymousClass7(Object obj) {
            super(1, obj, PowerStripDetailActivityKasaUi.class, "showOverHeatTips", "showOverHeatTips(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
            invoke2(baseALIoTDevice);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
            ((PowerStripDetailActivityKasaUi) this.receiver).Kh(baseALIoTDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PowerStripDetailViewModel Ah() {
        return (PowerStripDetailViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bh(p20.a<Boolean> aVar) {
        Boolean boolA;
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        Sh(boolA.booleanValue());
    }

    private final boolean Ch() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        return (baseALIoTDevice == null || baseALIoTDevice.isThingOnline()) ? false : true;
    }

    private final void Dh() {
        getMBinding().f28810a.f37079a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.powerstrip.view.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PowerStripDetailActivityKasaUi.Eh(this.f44804a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(PowerStripDetailActivityKasaUi this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        OverheatProtectionFragmentKasaStyle overheatProtectionFragmentKasaStyle = new OverheatProtectionFragmentKasaStyle();
        p pVar = p.f81172a;
        String string = this$0.getString(R.string.overheat_120_protection_explanation);
        kotlin.jvm.internal.j.g(string, "getString(R.string.overh…0_protection_explanation)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"120"}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        OverheatProtectionFragmentKasaStyle overheatProtectionFragmentKasaStyleTc = overheatProtectionFragmentKasaStyle.Tc(str);
        String string2 = this$0.getString(R.string.use_overheat_device_again_100_explanation);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.use_o…ce_again_100_explanation)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{"100"}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        overheatProtectionFragmentKasaStyleTc.Pc(str2).Rc(1).show(this$0.getSupportFragmentManager(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fh(zy.n<CloudConnectStateResult> nVar) {
        if (nVar == null) {
            return;
        }
        CloudConnectStateResult cloudConnectStateResultA = nVar.a();
        boolean z11 = false;
        if (cloudConnectStateResultA != null && cloudConnectStateResultA.getStatus() == 0) {
            z11 = true;
        }
        Sh(z11);
    }

    private final void Gh() {
        CardView cardView = getMBinding().f28811b;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            Jh();
        }
    }

    private final void Hh() {
        LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding = getMBinding().f28810a;
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setCardBackgroundColor(ContextCompat.getColor(this, R.color.color_FAEFE6));
        layoutDeviceOverheatTipsKasaStyleBinding.f37081c.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setText(R.string.overheat_detail_cool_down);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setTextColor(ContextCompat.getColor(this, R.color.color_FF9A3D));
        layoutDeviceOverheatTipsKasaStyleBinding.f37080b.setImageResource(2131231837);
        Dh();
    }

    private final void Ih() {
        if (Ah().getIsUserRoleTypeDevice()) {
            getMBinding().f28812c.setVisibility(0);
        } else {
            getMBinding().f28812c.setVisibility(8);
            Jh();
        }
    }

    private final void Jh() {
        boolean zP0 = Ah().p0();
        ImageView imageView = getMBinding().f28815f;
        kotlin.jvm.internal.j.g(imageView, "mBinding.imgMoreLocal");
        imageView.setVisibility(zP0 ? 0 : 8);
        if (zP0 && Ah().j0()) {
            Ah().G();
        } else {
            getMBinding().f28811b.setVisibility(8);
        }
        if (Ch()) {
            CardView cardView = getMBinding().f28811b;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
            cardView.setVisibility(0);
            getMBinding().f28822r.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Kh(BaseALIoTDevice baseALIoTDevice) {
        View root = getMBinding().f28810a.getRoot();
        kotlin.jvm.internal.j.g(root, "mBinding.cardDeviceOverheat.root");
        root.setVisibility(8);
        if (z.a(baseALIoTDevice, EnumOverheatStatus.OVERHEATED)) {
            Lh();
        } else if (z.a(baseALIoTDevice, EnumOverheatStatus.COOL_DOWN)) {
            Hh();
        } else {
            root.setVisibility(8);
        }
    }

    private final void Lh() {
        LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding = getMBinding().f28810a;
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37079a.setCardBackgroundColor(ContextCompat.getColor(this, R.color.color_FAEFE6));
        layoutDeviceOverheatTipsKasaStyleBinding.f37081c.setVisibility(0);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setText(R.string.overheat_detail_warning);
        layoutDeviceOverheatTipsKasaStyleBinding.f37082d.setTextColor(ContextCompat.getColor(this, R.color.color_FF9A3D));
        Dh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Sh(boolean z11) {
        if (Ch()) {
            CardView cardView = getMBinding().f28811b;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
            cardView.setVisibility(0);
            getMBinding().f28822r.setVisibility(8);
            return;
        }
        if (!z11) {
            boolean zJ0 = Ah().j0();
            CardView cardView2 = getMBinding().f28811b;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.cardLocalOnly");
            cardView2.setVisibility(zJ0 ? 0 : 8);
            return;
        }
        if (!kotlin.jvm.internal.j.c(Ah().q0().getValue(), Boolean.TRUE)) {
            CardView cardView3 = getMBinding().f28811b;
            kotlin.jvm.internal.j.g(cardView3, "mBinding.cardLocalOnly");
            cardView3.setVisibility(8);
        } else {
            boolean zK0 = Ah().k0();
            CardView cardView4 = getMBinding().f28811b;
            kotlin.jvm.internal.j.g(cardView4, "mBinding.cardLocalOnly");
            cardView4.setVisibility(zK0 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Th(List<? extends BaseALIoTDevice> list) {
        List<? extends BaseALIoTDevice> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            PowerStripDetailAdapterKasaUi powerStripDetailAdapterKasaUi = this.adapter;
            if (powerStripDetailAdapterKasaUi != null) {
                powerStripDetailAdapterKasaUi.m(r.i());
            }
            getMBinding().f28821q.setDotsNum(0);
            return;
        }
        getMBinding().f28821q.setDotsNum(list.size());
        getMBinding().f28821q.c(this.currentPosition);
        PowerStripDetailAdapterKasaUi powerStripDetailAdapterKasaUi2 = this.adapter;
        if (powerStripDetailAdapterKasaUi2 != null) {
            powerStripDetailAdapterKasaUi2.m(list);
        }
        if (this.firstPageSelected) {
            this.firstPageSelected = false;
            getMBinding().f28824v.setCurrentItem(this.startPosition - 1, false);
            getMBinding().f28820p.setText(z.g(EnumDeviceType.TAPO_REMODEL_KASA_PLUG.getDeviceType(), this.startPosition));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Uh() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        if (baseALIoTDevice != null) {
            ActivityPowerStripDetailKasauiBinding mBinding = getMBinding();
            String strO = q.o(baseALIoTDevice);
            if (strO == null || strO.length() == 0) {
                mBinding.f28822r.setVisibility(8);
            } else {
                mBinding.f28822r.setVisibility(0);
                mBinding.f28822r.setText(strO);
            }
        }
        if (Ch()) {
            getMBinding().f28811b.setVisibility(0);
            getMBinding().f28822r.setVisibility(8);
        }
    }

    public static final /* synthetic */ ActivityPowerStripDetailKasauiBinding oh(PowerStripDetailActivityKasaUi powerStripDetailActivityKasaUi) {
        return powerStripDetailActivityKasaUi.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f44775o.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f44775o;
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
        return R.layout.activity_power_strip_detail_kasaui;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.startPosition = intent != null ? intent.getIntExtra("ExtraPosition", z.f23542a) : z.f23542a;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, getMBinding().f28819o);
        Ih();
        this.adapter = new PowerStripDetailAdapterKasaUi(this);
        getMBinding().f28824v.setAdapter(this.adapter);
        getMBinding().f28824v.setOffscreenPageLimit(2);
        getMBinding().f28824v.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tplink.iot.kasadevices.powerstrip.view.PowerStripDetailActivityKasaUi.initView.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i11) {
                boolean z11 = false;
                if (i11 >= 0 && i11 < PowerStripDetailActivityKasaUi.this.childDeviceList.size()) {
                    z11 = true;
                }
                if (z11) {
                    PowerStripDetailActivityKasaUi.oh(PowerStripDetailActivityKasaUi.this).f28821q.c(i11);
                    PowerStripDetailActivityKasaUi.this.currentPosition = i11;
                    PowerStripDetailActivityKasaUi powerStripDetailActivityKasaUi = PowerStripDetailActivityKasaUi.this;
                    String deviceIdMD5 = ((BaseALIoTDevice) powerStripDetailActivityKasaUi.childDeviceList.get(i11)).getDeviceIdMD5();
                    kotlin.jvm.internal.j.g(deviceIdMD5, "childDeviceList[position].deviceIdMD5");
                    powerStripDetailActivityKasaUi.currentChildDeviceIdMD5 = deviceIdMD5;
                    PowerStripDetailActivityKasaUi.this.Ah().T0().setValue(PowerStripDetailActivityKasaUi.this.childDeviceList.get(i11));
                    PowerStripDetailActivityKasaUi.oh(PowerStripDetailActivityKasaUi.this).f28820p.setText(z.g(EnumDeviceType.TAPO_REMODEL_KASA_PLUG.getDeviceType(), i11 + 1));
                    super.onPageSelected(i11);
                }
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = getMBinding().f28816g.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            onBackPressed();
            return;
        }
        int id3 = getMBinding().f28813d.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            PowerStripSettingsKasaStyleActivity.INSTANCE.a(this, getMDeviceIdMD5(), Ah().getStartPosition());
            return;
        }
        int id4 = getMBinding().f28811b.getId();
        if (numValueOf != null && numValueOf.intValue() == id4 && Ah().p0()) {
            CloudConnectGetStateActivity.qh(this, getMDeviceIdMD5());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        Ah().A0();
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Ah().y0();
        Gh();
        if (!this.childDeviceList.isEmpty()) {
            Ah().T0().setValue(CollectionsKt___CollectionsKt.O(this.childDeviceList, this.currentPosition));
        }
        if (this.mIsFirstIn) {
            this.mIsFirstIn = false;
            Ah().R();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().d(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<List<BaseALIoTDevice>> liveDataS0 = Ah().S0();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.powerstrip.view.PowerStripDetailActivityKasaUi.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> devices) {
                List<? extends BaseALIoTDevice> list = devices;
                if (!(list == null || list.isEmpty())) {
                    PowerStripDetailActivityKasaUi.this.childDeviceList.clear();
                    if (PowerStripDetailActivityKasaUi.this.Ah().getIsUserRoleTypeDevice()) {
                        Iterator<? extends BaseALIoTDevice> it = devices.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            BaseALIoTDevice next = it.next();
                            Object localIoTDevice = next.getLocalIoTDevice();
                            if (localIoTDevice instanceof IoTPowerStripDevice) {
                                Integer position = ((IoTPowerStripDevice) localIoTDevice).getPosition();
                                int i11 = PowerStripDetailActivityKasaUi.this.startPosition;
                                if (position != null && position.intValue() == i11) {
                                    PowerStripDetailActivityKasaUi.this.childDeviceList.add(next);
                                    break;
                                }
                            }
                        }
                    } else {
                        List list2 = PowerStripDetailActivityKasaUi.this.childDeviceList;
                        kotlin.jvm.internal.j.g(devices, "devices");
                        list2.addAll(list);
                    }
                } else {
                    PowerStripDetailActivityKasaUi.this.childDeviceList.clear();
                }
                PowerStripDetailActivityKasaUi.this.Th(devices);
                PowerStripDetailActivityKasaUi powerStripDetailActivityKasaUi = PowerStripDetailActivityKasaUi.this;
                powerStripDetailActivityKasaUi.Kh(powerStripDetailActivityKasaUi.Ah().T0().getValue());
            }
        };
        liveDataS0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.powerstrip.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailActivityKasaUi.Mh(lVar, obj);
            }
        });
        LiveData<String> liveDataY = Ah().Y();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.kasadevices.powerstrip.view.PowerStripDetailActivityKasaUi.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                PowerStripDetailActivityKasaUi.oh(PowerStripDetailActivityKasaUi.this).f28823s.setText(str);
            }
        };
        liveDataY.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.powerstrip.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailActivityKasaUi.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
        MutableLiveData<Boolean> mutableLiveDataX0 = Ah().X0();
        final AnonymousClass3 anonymousClass3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.powerstrip.view.PowerStripDetailActivityKasaUi.subscribeToViewModel.3
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }
        };
        mutableLiveDataX0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.powerstrip.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailActivityKasaUi.Nh(anonymousClass3, obj);
            }
        });
        LiveData<BaseALIoTDevice> liveDataM = Ah().M();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar3 = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.powerstrip.view.PowerStripDetailActivityKasaUi.subscribeToViewModel.4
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
                PowerStripDetailActivityKasaUi.this.mBaseALIoTDevice = baseALIoTDevice;
                PowerStripDetailActivityKasaUi.this.Uh();
            }
        };
        liveDataM.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.powerstrip.view.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailActivityKasaUi.Oh(lVar3, obj);
            }
        });
        LiveData<zy.n<CloudConnectStateResult>> liveDataN = Ah().N();
        final AnonymousClass5 anonymousClass5 = new AnonymousClass5(this);
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.powerstrip.view.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailActivityKasaUi.Ph(anonymousClass5, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataO = Ah().O();
        final AnonymousClass6 anonymousClass6 = new AnonymousClass6(this);
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.powerstrip.view.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailActivityKasaUi.subscribeToViewModel$lambda$5(anonymousClass6, obj);
            }
        });
        MutableLiveData<BaseALIoTDevice> mutableLiveDataT0 = Ah().T0();
        final AnonymousClass7 anonymousClass7 = new AnonymousClass7(this);
        mutableLiveDataT0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.powerstrip.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailActivityKasaUi.Qh(anonymousClass7, obj);
            }
        });
        LiveData<Boolean> liveDataA0 = Ah().a0();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.powerstrip.view.PowerStripDetailActivityKasaUi.subscribeToViewModel.8
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool != null) {
                    PowerStripDetailActivityKasaUi.oh(PowerStripDetailActivityKasaUi.this).f28817i.setVisibility(bool.booleanValue() ? 0 : 8);
                }
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.powerstrip.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerStripDetailActivityKasaUi.Rh(lVar4, obj);
            }
        });
    }
}
