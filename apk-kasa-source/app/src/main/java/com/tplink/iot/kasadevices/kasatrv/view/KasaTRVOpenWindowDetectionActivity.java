package com.tplink.iot.kasadevices.kasatrv.view;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.ActivityKasaTrvOpenWindowDetectionBinding;
import com.tplink.iot.devices.trv.viewmodel.TRVWindowOpenViewModel;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.WindowOpenDetectionBean;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: KasaTRVOpenWindowDetectionActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001BB\u0007¢\u0006\u0004\b?\u0010@J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0017\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0015\u0010\u0013\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082\u0004J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u00042\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\b\u0010\u001d\u001a\u00020\u0004H\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0014H\u0002J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0012H\u0002J\b\u0010\"\u001a\u00020\nH\u0016J\b\u0010#\u001a\u00020\u0004H\u0016J\b\u0010$\u001a\u00020\u0004H\u0016J\b\u0010%\u001a\u00020\u0004H\u0016J\"\u0010*\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nH\u0016J\u0012\u0010-\u001a\u00020\u00122\b\u0010,\u001a\u0004\u0018\u00010+H\u0016J\u0010\u00100\u001a\u00020\u00122\u0006\u0010/\u001a\u00020.H\u0016J\b\u00101\u001a\u00020\u0004H\u0016J\b\u00102\u001a\u00020\u0004H\u0016R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006C"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVOpenWindowDetectionActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvOpenWindowDetectionBinding;", "Lcom/tplink/libbaseui/base/widget/NumberPickerView$e;", "Lpf0/j;", "Nh", "", "", "zh", "()[Ljava/lang/String;", "", "time", "Ph", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "trvDevice", "Vh", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "enumState", "", "Bh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/WindowOpenDetectionBean;", "windowOpenInfo", "Yh", "Mh", "(Ljava/lang/Integer;)V", "", "sensorList", "Qh", "Lh", "Hh", "info", "yh", "isSleepMode", "Zh", "getLayoutId", "setupDataBinding", "loadData", "initView", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "picker", "oldVal", "newVal", "ag", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "subscribeToViewModel", "onBackPressed", "Lcom/tplink/iot/devices/trv/viewmodel/TRVWindowOpenViewModel;", "b", "Lpf0/f;", "Ah", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVWindowOpenViewModel;", "mViewModel", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/WindowOpenDetectionBean;", "mWindowOpenDetectionInfo", "d", "Z", "isSleepModeOn", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVOpenWindowDetectionActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvOpenWindowDetectionBinding> implements NumberPickerView.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private WindowOpenDetectionBean mWindowOpenDetectionInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isSleepModeOn;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f43342e = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVWindowOpenViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVWindowOpenViewModel invoke() {
            KasaTRVOpenWindowDetectionActivity kasaTRVOpenWindowDetectionActivity = this.this$0;
            return (TRVWindowOpenViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVOpenWindowDetectionActivity, new IoTViewModelFactory(kasaTRVOpenWindowDetectionActivity, kasaTRVOpenWindowDetectionActivity.getMDeviceIdMD5())).get(TRVWindowOpenViewModel.class));
        }
    });

    private final TRVWindowOpenViewModel Ah() {
        return (TRVWindowOpenViewModel) this.mViewModel.getValue();
    }

    private final boolean Bh(IoTSubDevice ioTSubDevice, EnumTRVState enumTRVState) {
        List<EnumTRVState> trvStates = ioTSubDevice.getTrvStates();
        if (trvStates != null) {
            return trvStates.contains(enumTRVState);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(KasaTRVOpenWindowDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaTRVSelectDetectSensorActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [T, com.tplink.libtpnetwork.IoTNetwork.bean.trv.WindowOpenDetectionBean] */
    private final void Hh() {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        WindowOpenDetectionBean windowOpenDetectionBean = this.mWindowOpenDetectionInfo;
        T tCopy$default = windowOpenDetectionBean != null ? WindowOpenDetectionBean.copy$default(windowOpenDetectionBean, null, null, null, null, 15, null) : 0;
        ref$ObjectRef.element = tCopy$default;
        if (tCopy$default == 0) {
            ref$ObjectRef.element = new WindowOpenDetectionBean(Boolean.FALSE, WindowOpenDetectionBean.NOTIFICATION_ONLY, new ArrayList(), Ah().S() ? 0 : null);
        }
        yh((WindowOpenDetectionBean) ref$ObjectRef.element);
        ze0.a aVarU = Ah().T((WindowOpenDetectionBean) ref$ObjectRef.element).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity$saveWindowOpenDetectionInfo$1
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
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.d3
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVOpenWindowDetectionActivity.Ih(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.j3
            @Override // df0.a
            public final void run() {
                KasaTRVOpenWindowDetectionActivity.Jh(ref$ObjectRef, this);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity$saveWindowOpenDetectionInfo$3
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
                final KasaTRVOpenWindowDetectionActivity kasaTRVOpenWindowDetectionActivity = this.this$0;
                com.tplink.iot.Utils.extension.l.k(kasaTRVOpenWindowDetectionActivity, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity$saveWindowOpenDetectionInfo$3.1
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
                        kasaTRVOpenWindowDetectionActivity.finish();
                    }
                });
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.k3
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVOpenWindowDetectionActivity.Kh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void Jh(Ref$ObjectRef info, KasaTRVOpenWindowDetectionActivity this$0) {
        kotlin.jvm.internal.j.h(info, "$info");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.j();
        Boolean enable = ((WindowOpenDetectionBean) info.element).getEnable();
        Boolean bool = Boolean.FALSE;
        if (kotlin.jvm.internal.j.c(enable, bool)) {
            r10.d.H0().s(this$0.getMDeviceIdMD5(), bool);
            r10.d.H0().r(this$0.getMDeviceIdMD5(), Boolean.TRUE);
        }
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Lh() {
        WindowOpenDetectionBean windowOpenDetectionBean = this.mWindowOpenDetectionInfo;
        if (windowOpenDetectionBean != null ? kotlin.jvm.internal.j.c(windowOpenDetectionBean.getEnable(), Boolean.TRUE) : false) {
            WindowOpenDetectionBean windowOpenDetectionBean2 = this.mWindowOpenDetectionInfo;
            List<String> contactSensorList = windowOpenDetectionBean2 != null ? windowOpenDetectionBean2.getContactSensorList() : null;
            if (contactSensorList == null || contactSensorList.isEmpty()) {
                com.tplink.iot.Utils.extension.l.H(this, new yf0.l<com.tplink.iot.Utils.extension.p, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity$saveWindowOpenInfo$1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(com.tplink.iot.Utils.extension.p pVar) {
                        invoke2(pVar);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(com.tplink.iot.Utils.extension.p showTPLongMaterialDialogV2) {
                        kotlin.jvm.internal.j.h(showTPLongMaterialDialogV2, "$this$showTPLongMaterialDialogV2");
                        showTPLongMaterialDialogV2.n(R.string.title_sensor_not_set);
                        showTPLongMaterialDialogV2.l(R.string.tip_sensor_not_set_to_go_back);
                        showTPLongMaterialDialogV2.g(R.string.modify_settings, showTPLongMaterialDialogV2.getBtnColorBlue(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity$saveWindowOpenInfo$1.1
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                            }

                            @Override // yf0.a
                            public /* bridge */ /* synthetic */ pf0.j invoke() {
                                invoke2();
                                return pf0.j.f86523a;
                            }
                        });
                        int btnColorBlue = showTPLongMaterialDialogV2.getBtnColorBlue();
                        final KasaTRVOpenWindowDetectionActivity kasaTRVOpenWindowDetectionActivity = this.this$0;
                        showTPLongMaterialDialogV2.j(R.string.text_disable, btnColorBlue, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity$saveWindowOpenInfo$1.2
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
                                kasaTRVOpenWindowDetectionActivity.finish();
                            }
                        });
                    }
                });
                return;
            }
        }
        if (this.isSleepModeOn) {
            finish();
        } else {
            Hh();
            f00.g.J(getMDeviceIdMD5(), this.mWindowOpenDetectionInfo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Mh(Integer time) {
        int iIntValue = (time != null ? time.intValue() : 0) / 60;
        Ph(iIntValue);
        ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27732w.setValue(iIntValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Nh() {
        final ActivityKasaTrvOpenWindowDetectionBinding activityKasaTrvOpenWindowDetectionBinding = (ActivityKasaTrvOpenWindowDetectionBinding) getMBinding();
        LinearLayout llActionBuffer = activityKasaTrvOpenWindowDetectionBinding.f27725k;
        kotlin.jvm.internal.j.g(llActionBuffer, "llActionBuffer");
        llActionBuffer.setVisibility(Ah().S() ? 0 : 8);
        ConstraintLayout viewTimePicker = activityKasaTrvOpenWindowDetectionBinding.P;
        kotlin.jvm.internal.j.g(viewTimePicker, "viewTimePicker");
        viewTimePicker.setVisibility(8);
        activityKasaTrvOpenWindowDetectionBinding.f27722f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.i3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVOpenWindowDetectionActivity.Oh(activityKasaTrvOpenWindowDetectionBinding, view);
            }
        });
        NumberPickerView numberPickerView = activityKasaTrvOpenWindowDetectionBinding.f27732w;
        numberPickerView.setDisplayedValues(zh());
        numberPickerView.setMinValue(0);
        numberPickerView.setMaxValue(60);
        numberPickerView.setOnValueChangeListenerInScrolling(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(ActivityKasaTrvOpenWindowDetectionBinding this_apply, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        ConstraintLayout viewTimePicker = this_apply.P;
        kotlin.jvm.internal.j.g(viewTimePicker, "viewTimePicker");
        boolean z11 = viewTimePicker.getVisibility() == 0;
        ConstraintLayout viewTimePicker2 = this_apply.P;
        kotlin.jvm.internal.j.g(viewTimePicker2, "viewTimePicker");
        viewTimePicker2.setVisibility(z11 ^ true ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ph(int i11) {
        String string = i11 == 0 ? getString(R.string.hint_no_buffer) : getString(R.string.time_min, Integer.valueOf(i11));
        kotlin.jvm.internal.j.g(string, "if(time == MIN_DELAY_TIM…(R.string.time_min, time)");
        WindowOpenDetectionBean windowOpenDetectionBean = this.mWindowOpenDetectionInfo;
        String detectedAction = windowOpenDetectionBean != null ? windowOpenDetectionBean.getDetectedAction() : null;
        String string2 = kotlin.jvm.internal.j.c(detectedAction, WindowOpenDetectionBean.NOTIFICATION_SHUTOFF) ? getString(R.string.trv_notify_me_and_turn_off_heating) : kotlin.jvm.internal.j.c(detectedAction, WindowOpenDetectionBean.SHUTOFF_ONLY) ? getString(R.string.trv_turn_off_heating) : getString(R.string.trv_only_notify_me);
        kotlin.jvm.internal.j.g(string2, "when(mWindowOpenDetectio…only_notify_me)\n        }");
        ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27719c.setText(string);
        String string3 = getString(e00.a.j(Integer.valueOf(i11)), Integer.valueOf(i11));
        kotlin.jvm.internal.j.g(string3, "getString(getMinutesStringRes(time), time)");
        ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).H.setText(i11 == 0 ? getString(R.string.window_open_set_no_buffer_tips, string2) : getString(R.string.window_open_set_buffer_tips, string2, string3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void Qh(java.util.List<java.lang.String> r7) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity.Qh(java.util.List):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void Rh(KasaTRVOpenWindowDetectionActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            TPSwitchCompat tPSwitchCompat = ((ActivityKasaTrvOpenWindowDetectionBinding) this$0.getMBinding()).A;
            kotlin.jvm.internal.j.g(tPSwitchCompat, "mBinding.switchButton");
            com.tplink.iot.Utils.extension.z.f(tPSwitchCompat, 0L, 1, null);
            WindowOpenDetectionBean windowOpenDetectionBean = this$0.mWindowOpenDetectionInfo;
            if (windowOpenDetectionBean != null) {
                windowOpenDetectionBean.setEnable(Boolean.valueOf(z11));
            }
        }
        LinearLayout linearLayout = ((ActivityKasaTrvOpenWindowDetectionBinding) this$0.getMBinding()).f27727p;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.llNotification");
        linearLayout.setVisibility(z11 ? 0 : 8);
        ConstraintLayout constraintLayout = ((ActivityKasaTrvOpenWindowDetectionBinding) this$0.getMBinding()).f27723g;
        kotlin.jvm.internal.j.g(constraintLayout, "mBinding.itemDetectionSensorList");
        constraintLayout.setVisibility(z11 ? 0 : 8);
        LinearLayout linearLayout2 = ((ActivityKasaTrvOpenWindowDetectionBinding) this$0.getMBinding()).f27726o;
        kotlin.jvm.internal.j.g(linearLayout2, "mBinding.llDetectionSensorErrorTips");
        linearLayout2.setVisibility(z11 ? 0 : 8);
        WindowOpenDetectionBean windowOpenDetectionBean2 = this$0.mWindowOpenDetectionInfo;
        if (windowOpenDetectionBean2 != null) {
            this$0.Yh(windowOpenDetectionBean2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(KasaTRVOpenWindowDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WindowOpenDetectionBean windowOpenDetectionBean = this$0.mWindowOpenDetectionInfo;
        if (windowOpenDetectionBean != null) {
            windowOpenDetectionBean.setDetectedAction(WindowOpenDetectionBean.NOTIFICATION_ONLY);
        }
        WindowOpenDetectionBean windowOpenDetectionBean2 = this$0.mWindowOpenDetectionInfo;
        if (windowOpenDetectionBean2 != null) {
            this$0.Yh(windowOpenDetectionBean2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Th(KasaTRVOpenWindowDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WindowOpenDetectionBean windowOpenDetectionBean = this$0.mWindowOpenDetectionInfo;
        if (windowOpenDetectionBean != null) {
            windowOpenDetectionBean.setDetectedAction(WindowOpenDetectionBean.SHUTOFF_ONLY);
        }
        WindowOpenDetectionBean windowOpenDetectionBean2 = this$0.mWindowOpenDetectionInfo;
        if (windowOpenDetectionBean2 != null) {
            this$0.Yh(windowOpenDetectionBean2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uh(KasaTRVOpenWindowDetectionActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WindowOpenDetectionBean windowOpenDetectionBean = this$0.mWindowOpenDetectionInfo;
        if (windowOpenDetectionBean != null) {
            windowOpenDetectionBean.setDetectedAction(WindowOpenDetectionBean.NOTIFICATION_SHUTOFF);
        }
        WindowOpenDetectionBean windowOpenDetectionBean2 = this$0.mWindowOpenDetectionInfo;
        if (windowOpenDetectionBean2 != null) {
            this$0.Yh(windowOpenDetectionBean2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Vh(IoTSubDevice ioTSubDevice) {
        this.isSleepModeOn = false;
        if (Bh(ioTSubDevice, EnumTRVState.SHUTDOWN)) {
            this.isSleepModeOn = true;
        }
        Zh(this.isSleepModeOn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Yh(WindowOpenDetectionBean windowOpenDetectionBean) {
        Boolean enable = windowOpenDetectionBean.getEnable();
        boolean zBooleanValue = enable != null ? enable.booleanValue() : false;
        ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).A.setChecked(zBooleanValue);
        LinearLayout linearLayout = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27727p;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.llNotification");
        linearLayout.setVisibility(zBooleanValue ? 0 : 8);
        ConstraintLayout constraintLayout = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27723g;
        kotlin.jvm.internal.j.g(constraintLayout, "mBinding.itemDetectionSensorList");
        constraintLayout.setVisibility(zBooleanValue ? 0 : 8);
        LinearLayout linearLayout2 = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27726o;
        kotlin.jvm.internal.j.g(linearLayout2, "mBinding.llDetectionSensorErrorTips");
        linearLayout2.setVisibility(zBooleanValue ? 0 : 8);
        if (zBooleanValue) {
            String detectedAction = windowOpenDetectionBean.getDetectedAction();
            if (kotlin.jvm.internal.j.c(detectedAction, WindowOpenDetectionBean.NOTIFICATION_SHUTOFF)) {
                ImageView imageView = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27731v.f37311a;
                if (imageView != null) {
                    imageView.setVisibility(4);
                }
                ImageView imageView2 = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).B.f37311a;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                }
                ImageView imageView3 = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27730s.f37311a;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27729r.setVisibility(0);
            } else if (kotlin.jvm.internal.j.c(detectedAction, WindowOpenDetectionBean.SHUTOFF_ONLY)) {
                ImageView imageView4 = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27731v.f37311a;
                if (imageView4 != null) {
                    imageView4.setVisibility(4);
                }
                ImageView imageView5 = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).B.f37311a;
                if (imageView5 != null) {
                    imageView5.setVisibility(0);
                }
                ImageView imageView6 = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27730s.f37311a;
                if (imageView6 != null) {
                    imageView6.setVisibility(4);
                }
                ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27729r.setVisibility(0);
            } else {
                ImageView imageView7 = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27731v.f37311a;
                if (imageView7 != null) {
                    imageView7.setVisibility(0);
                }
                ImageView imageView8 = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).B.f37311a;
                if (imageView8 != null) {
                    imageView8.setVisibility(4);
                }
                ImageView imageView9 = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27730s.f37311a;
                if (imageView9 != null) {
                    imageView9.setVisibility(4);
                }
                ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27729r.setVisibility(8);
            }
            Qh(windowOpenDetectionBean.getContactSensorList());
            Mh(windowOpenDetectionBean.getDelayTime());
        }
        Zh(this.isSleepModeOn);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Zh(boolean z11) {
        if (z11) {
            ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).A.setChecked(false);
            LinearLayout linearLayout = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27727p;
            kotlin.jvm.internal.j.g(linearLayout, "mBinding.llNotification");
            linearLayout.setVisibility(8);
            ConstraintLayout constraintLayout = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27723g;
            kotlin.jvm.internal.j.g(constraintLayout, "mBinding.itemDetectionSensorList");
            constraintLayout.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityKasaTrvOpenWindowDetectionBinding th(KasaTRVOpenWindowDetectionActivity kasaTRVOpenWindowDetectionActivity) {
        return (ActivityKasaTrvOpenWindowDetectionBinding) kasaTRVOpenWindowDetectionActivity.getMBinding();
    }

    private final void yh(WindowOpenDetectionBean windowOpenDetectionBean) {
        if (windowOpenDetectionBean.getEnable() == null) {
            windowOpenDetectionBean.setEnable(Boolean.FALSE);
        }
        if (windowOpenDetectionBean.getDetectedAction() == null) {
            windowOpenDetectionBean.setDetectedAction(WindowOpenDetectionBean.NOTIFICATION_ONLY);
        }
    }

    private final String[] zh() {
        String[] strArr = new String[61];
        strArr[0] = getString(R.string.hint_no_buffer);
        for (int i11 = 1; i11 < 61; i11++) {
            strArr[i11] = getString(R.string.time_min, Integer.valueOf(i11));
        }
        return strArr;
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43342e.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43342e;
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

    @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
    public void ag(NumberPickerView numberPickerView, int i11, int i12) {
        Ph(i12);
        WindowOpenDetectionBean windowOpenDetectionBean = this.mWindowOpenDetectionInfo;
        if (windowOpenDetectionBean == null) {
            return;
        }
        windowOpenDetectionBean.setDelayTime(Integer.valueOf(i12 * 60));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_kasa_trv_open_window_detection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_window_open_title);
        if (so.a.a(getMDeviceIdMD5(), EnumIoTComponent.WINDOW_OPEN_DETECT) < 3) {
            ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).B.getRoot().setVisibility(8);
        }
        TextViewPlus textViewPlus = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27731v.f37312b;
        if (textViewPlus != null) {
            textViewPlus.setText(getString(R.string.trv_only_notify_me));
        }
        TextViewPlus textViewPlus2 = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).B.f37312b;
        if (textViewPlus2 != null) {
            textViewPlus2.setText(getString(R.string.trv_turn_off_heating));
        }
        TextViewPlus textViewPlus3 = ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27730s.f37312b;
        if (textViewPlus3 != null) {
            textViewPlus3.setText(getString(R.string.trv_notify_me_and_turn_off_heating));
        }
        ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27723g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.o3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVOpenWindowDetectionActivity.Ch(this.f43972a, view);
            }
        });
        Nh();
        LiveData<BaseALIoTDevice> liveDataE = Ah().E();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity.initView.2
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
                if (es.g.c(baseALIoTDevice)) {
                    KasaTRVOpenWindowDetectionActivity.th(KasaTRVOpenWindowDetectionActivity.this).L.setText(KasaTRVOpenWindowDetectionActivity.this.getString(R.string.ke110_window_open_hint_1));
                }
            }
        };
        liveDataE.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.p3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVOpenWindowDetectionActivity.Dh(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        ze0.a aVarU = Ah().M().u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity.loadData.1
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
                com.tplink.iot.Utils.extension.l.x(KasaTRVOpenWindowDetectionActivity.this, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.l3
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVOpenWindowDetectionActivity.Fh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.m3
            @Override // df0.a
            public final void run() {
                KasaTRVOpenWindowDetectionActivity.Gh();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity.loadData.3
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
                com.tplink.iot.Utils.extension.l.l(KasaTRVOpenWindowDetectionActivity.this, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.n3
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVOpenWindowDetectionActivity.Eh(lVar2, obj);
            }
        }).C();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Lh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_question, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            Lh();
            return true;
        }
        if (itemId == R.id.action_question) {
            OpenWindowDetectionTipsFragment openWindowDetectionTipsFragment = new OpenWindowDetectionTipsFragment();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            openWindowDetectionTipsFragment.showSingle(supportFragmentManager);
        }
        return super.onOptionsItemSelected(item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).d(Ah());
        ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).A.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.q3
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                KasaTRVOpenWindowDetectionActivity.Rh(this.f43991a, compoundButton, z11, z12);
            }
        });
        ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27731v.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.r3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVOpenWindowDetectionActivity.Sh(this.f44002a, view);
            }
        });
        ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).B.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.e3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVOpenWindowDetectionActivity.Th(this.f43859a, view);
            }
        });
        ((ActivityKasaTrvOpenWindowDetectionBinding) getMBinding()).f27730s.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.f3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVOpenWindowDetectionActivity.Uh(this.f43870a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<WindowOpenDetectionBean> liveDataN = Ah().N();
        final yf0.l<WindowOpenDetectionBean, pf0.j> lVar = new yf0.l<WindowOpenDetectionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(WindowOpenDetectionBean windowOpenDetectionBean) {
                invoke2(windowOpenDetectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WindowOpenDetectionBean windowOpenDetectionBean) {
                KasaTRVOpenWindowDetectionActivity.this.mWindowOpenDetectionInfo = windowOpenDetectionBean;
                if (windowOpenDetectionBean != null) {
                    KasaTRVOpenWindowDetectionActivity.this.Yh(windowOpenDetectionBean);
                }
            }
        };
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.g3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVOpenWindowDetectionActivity.Wh(lVar, obj);
            }
        });
        LiveData<IoTSubDevice> liveDataL = Ah().L();
        final yf0.l<IoTSubDevice, pf0.j> lVar2 = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVOpenWindowDetectionActivity.subscribeToViewModel.2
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
                    KasaTRVOpenWindowDetectionActivity.this.Vh(ioTSubDevice);
                }
            }
        };
        liveDataL.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.h3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVOpenWindowDetectionActivity.Xh(lVar2, obj);
            }
        });
    }
}
