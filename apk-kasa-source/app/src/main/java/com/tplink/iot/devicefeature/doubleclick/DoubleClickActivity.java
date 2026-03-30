package com.tplink.iot.devicefeature.doubleclick;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.SeekBar;
import androidx.annotation.LayoutRes;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.extension.p;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.databinding.ActivityDoubleClickBinding;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusUtils;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import pf0.f;
import pf0.j;
import uo.x;
import yf0.l;

/* JADX INFO: compiled from: DoubleClickActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u001a\u0010\u0010\u001a\u00020\u00052\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rH\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0017J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/iot/devicefeature/doubleclick/DoubleClickActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityDoubleClickBinding;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DoubleClickInfoBean;", "info", "Lpf0/j;", "Ah", "rh", "xh", "", "enabledChanged", "vh", "oh", "Lp20/a;", "", NotificationCompat.CATEGORY_EVENT, "sh", "wh", "qh", "uh", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "loadData", "Lcom/tplink/iot/devicefeature/doubleclick/DoubleClickViewModel;", "a", "Lpf0/f;", "ph", "()Lcom/tplink/iot/devicefeature/doubleclick/DoubleClickViewModel;", "mViewModel", "b", "Z", "mEnabledChangedToSave", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DoubleClickActivity extends IoTMVVMBaseActivity<ActivityDoubleClickBinding> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean mEnabledChangedToSave;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f39369c = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel = kotlin.b.b(new yf0.a<DoubleClickViewModel>() { // from class: com.tplink.iot.devicefeature.doubleclick.DoubleClickActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final DoubleClickViewModel invoke() {
            DoubleClickActivity doubleClickActivity = this.this$0;
            return (DoubleClickViewModel) ((AndroidViewModel) new ViewModelProvider(doubleClickActivity, new IoTViewModelFactory(doubleClickActivity, doubleClickActivity.getMDeviceIdMD5())).get(DoubleClickViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.doubleclick.DoubleClickActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: DoubleClickActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements l<p20.a<Integer>, j> {
        AnonymousClass2(Object obj) {
            super(1, obj, RxJavaTransformersKt.class, "showDialogForRequestEvent", "showDialogForRequestEvent(Landroid/app/Activity;Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", 1);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ j invoke(p20.a<Integer> aVar) {
            invoke2(aVar);
            return j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Integer> aVar) {
            RxJavaTransformersKt.t((DoubleClickActivity) this.receiver, aVar, null, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devicefeature.doubleclick.DoubleClickActivity$subscribeToViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: DoubleClickActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements l<p20.a<Integer>, j> {
        AnonymousClass3(Object obj) {
            super(1, obj, DoubleClickActivity.class, "handleSaveInfoEvent", "handleSaveInfoEvent(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ j invoke(p20.a<Integer> aVar) {
            invoke2(aVar);
            return j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Integer> aVar) {
            ((DoubleClickActivity) this.receiver).sh(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ah(DoubleClickInfoBean doubleClickInfoBean) {
        ph().getIsDoubleClickEnabled().set(doubleClickInfoBean.getEnable());
        if (ph().getIsDoubleClickIntervalOpen().get() && doubleClickInfoBean.getEnable()) {
            ph().getIntervalProgress().set((doubleClickInfoBean.getInterval() != null ? r3.intValue() : 500) - 100);
        }
    }

    private final DoubleClickInfoBean oh() {
        boolean z11 = ph().getIsDoubleClickEnabled().get();
        return ph().getIsIntervalEnabled().get() ? new DoubleClickInfoBean(z11, Integer.valueOf(ph().getIntervalProgress().get() + 100)) : new DoubleClickInfoBean(z11, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DoubleClickViewModel ph() {
        return (DoubleClickViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qh() {
        SmartActionDetailActivity.INSTANCE.a(this, 2, ph().o());
    }

    private final void rh() {
        this.mEnabledChangedToSave = true;
        if (ph().getIsDoubleClickEnabled().get()) {
            vh(true);
        } else {
            xh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sh(p20.a<Integer> aVar) {
        if (aVar == null) {
            com.tplink.iot.Utils.extension.l.j();
            return;
        }
        Integer numA = aVar.a();
        if (numA == null) {
            return;
        }
        int iIntValue = numA.intValue();
        if (iIntValue == -1) {
            com.tplink.iot.Utils.extension.l.l(this, null, 1, null);
            return;
        }
        if (iIntValue != 0) {
            if (iIntValue != 10) {
                return;
            }
            com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
        } else {
            com.tplink.iot.Utils.extension.l.j();
            if (ph().getIsDoubleClickEnabled().get() && this.mEnabledChangedToSave) {
                wh();
            }
            uh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(DoubleClickActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            this$0.ph().getIsDoubleClickEnabled().set(z11);
            this$0.rh();
        }
    }

    private final void uh() {
        if (a0.s(ph().getBaseALIoTDevice())) {
            x.a(getMDeviceIdMD5(), ph().getIsDoubleClickEnabled().get());
            return;
        }
        BaseALIoTDevice baseALIoTDevice = ph().getBaseALIoTDevice();
        boolean z11 = false;
        if (baseALIoTDevice != null && baseALIoTDevice.isTapoProtocolSwitch()) {
            z11 = true;
        }
        if (z11) {
            x.G(getMDeviceIdMD5(), ph().q().getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vh(boolean z11) {
        this.mEnabledChangedToSave = z11;
        DoubleClickInfoBean doubleClickInfoBeanOh = oh();
        if (ph().z()) {
            FirmwareErrorStatusUtils.e(this, ph().getBaseALIoTDevice(), null, null, 12, null);
        } else {
            ph().B(doubleClickInfoBeanOh);
        }
    }

    private final void wh() {
        BaseALIoTDevice baseALIoTDevice = ph().getBaseALIoTDevice();
        if ((baseALIoTDevice != null && baseALIoTDevice.isSupportIoTCloud()) && !w10.c.Z()) {
            w10.c.w0(true);
            com.tplink.iot.Utils.extension.l.h(this, new l<p, j>() { // from class: com.tplink.iot.devicefeature.doubleclick.DoubleClickActivity$showCreateSmartRemindDialog$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(p pVar) {
                    invoke2(pVar);
                    return j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(p customTPLongMaterialDialogV2) {
                    kotlin.jvm.internal.j.h(customTPLongMaterialDialogV2, "$this$customTPLongMaterialDialogV2");
                    customTPLongMaterialDialogV2.l(R.string.double_click_enable_remind);
                    p.h(customTPLongMaterialDialogV2, R.string.rate_positive_dialog_negative_btn_text, customTPLongMaterialDialogV2.getBtnColorBlack(), null, 4, null);
                    int btnColorBlue = customTPLongMaterialDialogV2.getBtnColorBlue();
                    final DoubleClickActivity doubleClickActivity = this.this$0;
                    customTPLongMaterialDialogV2.j(R.string.smart_create_smart_action, btnColorBlue, new yf0.a<j>() { // from class: com.tplink.iot.devicefeature.doubleclick.DoubleClickActivity$showCreateSmartRemindDialog$1.1
                        {
                            super(0);
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ j invoke() {
                            invoke2();
                            return j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            doubleClickActivity.qh();
                        }
                    });
                }
            }).setCancelable(false).c(false).show();
        }
    }

    private final void xh() {
        com.tplink.iot.Utils.extension.l.h(this, new l<p, j>() { // from class: com.tplink.iot.devicefeature.doubleclick.DoubleClickActivity$showRemindDialogForDisabled$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(p pVar) {
                invoke2(pVar);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p customTPLongMaterialDialogV2) {
                kotlin.jvm.internal.j.h(customTPLongMaterialDialogV2, "$this$customTPLongMaterialDialogV2");
                customTPLongMaterialDialogV2.l(R.string.double_click_disable_remind);
                int btnColorBlack = customTPLongMaterialDialogV2.getBtnColorBlack();
                final DoubleClickActivity doubleClickActivity = this.this$0;
                customTPLongMaterialDialogV2.g(R.string.common_cancel, btnColorBlack, new yf0.a<j>() { // from class: com.tplink.iot.devicefeature.doubleclick.DoubleClickActivity$showRemindDialogForDisabled$1.1
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ j invoke() {
                        invoke2();
                        return j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        doubleClickActivity.ph().getIsDoubleClickEnabled().set(true);
                    }
                });
                int btnColorRed = customTPLongMaterialDialogV2.getBtnColorRed();
                final DoubleClickActivity doubleClickActivity2 = this.this$0;
                customTPLongMaterialDialogV2.j(R.string.smart_action_device_turn_off, btnColorRed, new yf0.a<j>() { // from class: com.tplink.iot.devicefeature.doubleclick.DoubleClickActivity$showRemindDialogForDisabled$1.2
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ j invoke() {
                        invoke2();
                        return j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        doubleClickActivity2.vh(true);
                    }
                });
            }
        }).setCancelable(false).c(false).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f39369c.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f39369c;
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
    @LayoutRes
    public int getLayoutId() {
        return R.layout.activity_double_click;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.smart_trigger_double_tap);
        getMBinding().f26643b.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.devicefeature.doubleclick.d
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                DoubleClickActivity.th(this.f39390a, compoundButton, z11, z12);
            }
        });
        getMBinding().f26642a.setOnSeekBarChangeListener(new a());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        ph().p();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().d(ph());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<DoubleClickInfoBean> liveDataQ = ph().q();
        final l<DoubleClickInfoBean, j> lVar = new l<DoubleClickInfoBean, j>() { // from class: com.tplink.iot.devicefeature.doubleclick.DoubleClickActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(DoubleClickInfoBean doubleClickInfoBean) {
                invoke2(doubleClickInfoBean);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DoubleClickInfoBean doubleClickInfoBean) {
                if (doubleClickInfoBean != null) {
                    DoubleClickActivity.this.Ah(doubleClickInfoBean);
                }
            }
        };
        liveDataQ.observe(this, new Observer() { // from class: com.tplink.iot.devicefeature.doubleclick.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DoubleClickActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        LiveData<p20.a<Integer>> liveDataS = ph().s();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        liveDataS.observe(this, new Observer() { // from class: com.tplink.iot.devicefeature.doubleclick.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DoubleClickActivity.yh(anonymousClass2, obj);
            }
        });
        LiveData<p20.a<Integer>> liveDataR = ph().r();
        final AnonymousClass3 anonymousClass3 = new AnonymousClass3(this);
        liveDataR.observe(this, new Observer() { // from class: com.tplink.iot.devicefeature.doubleclick.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DoubleClickActivity.zh(anonymousClass3, obj);
            }
        });
    }

    /* JADX INFO: compiled from: DoubleClickActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/devicefeature/doubleclick/DoubleClickActivity$a", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/SeekBar;", "seekBar", "", NotificationCompat.CATEGORY_PROGRESS, "", "fromUser", "Lpf0/j;", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            DoubleClickActivity.this.ph().getIntervalProgress().set(i11);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            DoubleClickActivity.this.vh(false);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }
}
