package com.tplink.iot.kasadevices.kasatrv.view.setting;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.TPMaterialDialog;
import com.tplink.iot.databinding.ActivityKasaKe110CopyScheduleBinding;
import com.tplink.iot.databinding.LayoutBubbleTipBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.adapter.SmartControlListAdapter;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.viewgroup.BubbleTipLayout;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaKe110CopyScheduleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u0012\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0017\u001a\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/setting/KasaKe110CopyScheduleActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaKe110CopyScheduleBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "xh", "wh", "", "position", "vh", "sh", "yh", "Dh", "Ah", "rh", "getLayoutId", "initView", "subscribeToViewModel", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "a", "Lpf0/f;", "uh", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "viewModel", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "mSaveActionTv", "", "c", "Ljava/lang/String;", "currentSelectedDeviceIdMD5", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/SmartControlListAdapter;", "d", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/SmartControlListAdapter;", "trvListAdapter", "Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout;", "e", "th", "()Lcom/tplink/iot/widget/viewgroup/BubbleTipLayout;", "guideBubbleLayout", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKe110CopyScheduleActivity extends IoTMVVMBaseActivity<ActivityKasaKe110CopyScheduleBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TextView mSaveActionTv;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private SmartControlListAdapter trvListAdapter;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f44034f = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f viewModel = kotlin.b.b(new yf0.a<TRVSmartControlScheduleViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110CopyScheduleActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSmartControlScheduleViewModel invoke() {
            KasaKe110CopyScheduleActivity kasaKe110CopyScheduleActivity = this.this$0;
            return (TRVSmartControlScheduleViewModel) ((AndroidViewModel) new ViewModelProvider(kasaKe110CopyScheduleActivity, new IoTViewModelFactory(kasaKe110CopyScheduleActivity, kasaKe110CopyScheduleActivity.getMDeviceIdMD5())).get(TRVSmartControlScheduleViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String currentSelectedDeviceIdMD5 = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f guideBubbleLayout = kotlin.b.b(new yf0.a<BubbleTipLayout>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110CopyScheduleActivity$guideBubbleLayout$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final BubbleTipLayout invoke() {
            BubbleTipLayout bubbleTipLayout = new BubbleTipLayout(this.this$0);
            KasaKe110CopyScheduleActivity kasaKe110CopyScheduleActivity = this.this$0;
            bubbleTipLayout.h(new yf0.l<LayoutBubbleTipBinding, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110CopyScheduleActivity$guideBubbleLayout$2$1$1
                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(LayoutBubbleTipBinding layoutBubbleTipBinding) {
                    invoke2(layoutBubbleTipBinding);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(LayoutBubbleTipBinding customizeLayout) {
                    kotlin.jvm.internal.j.h(customizeLayout, "$this$customizeLayout");
                    customizeLayout.f36870c.setText(R.string.camera_check_preview);
                    TextView tvHint = customizeLayout.f36870c;
                    kotlin.jvm.internal.j.g(tvHint, "tvHint");
                    ViewGroup.LayoutParams layoutParams = tvHint.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, 0);
                    tvHint.setLayoutParams(marginLayoutParams);
                }
            });
            bubbleTipLayout.n(com.tplink.iot.view.quicksetup.base.j.E(kasaKe110CopyScheduleActivity));
            return bubbleTipLayout;
        }
    });

    /* JADX INFO: compiled from: KasaKe110CopyScheduleActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/setting/KasaKe110CopyScheduleActivity$a", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/SmartControlListAdapter$a;", "", "deviceIdMD5", "Lpf0/j;", "G", "", "position", "H", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements SmartControlListAdapter.a {
        a() {
        }

        @Override // com.tplink.iot.kasadevices.kasatrv.adapter.SmartControlListAdapter.a
        public void G(String deviceIdMD5) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            KasaKe110CopyScheduleActivity.this.currentSelectedDeviceIdMD5 = deviceIdMD5;
            KasaKe110CopyScheduleActivity.this.sh();
        }

        @Override // com.tplink.iot.kasadevices.kasatrv.adapter.SmartControlListAdapter.a
        public void H(int i11) {
            KasaKe110CopyScheduleActivity.this.vh(i11);
        }
    }

    private final void Ah() {
        TPMaterialDialog.Builder builder = new TPMaterialDialog.Builder(this);
        builder.setCancelable(true);
        builder.c(false);
        builder.setMessage(R.string.copy_schedule_secondary_confirmation);
        builder.i(R.string.common_cancel, R.color.common_iot_light_black, new TPMaterialDialog.c() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.o
            @Override // com.tplink.iot.Utils.TPMaterialDialog.c
            public final void onClick(View view) {
                KasaKe110CopyScheduleActivity.Bh(view);
            }
        });
        builder.k(R.string.action_copy, R.color.common_iot_main_blue, new TPMaterialDialog.c() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.p
            @Override // com.tplink.iot.Utils.TPMaterialDialog.c
            public final void onClick(View view) {
                KasaKe110CopyScheduleActivity.Ch(this.f44065a, view);
            }
        });
        TPMaterialDialog tPMaterialDialogCreate = builder.create();
        kotlin.jvm.internal.j.g(tPMaterialDialogCreate, "Builder(this)\n          …  }\n            .create()");
        tPMaterialDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(KasaKe110CopyScheduleActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.rh();
    }

    private final void Dh() {
        Boolean boolF = w10.c.F();
        kotlin.jvm.internal.j.g(boolF, "getPreviewScheduleTipShown()");
        if (boolF.booleanValue()) {
            return;
        }
        getMBinding().f27341a.post(new Runnable() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.m
            @Override // java.lang.Runnable
            public final void run() {
                KasaKe110CopyScheduleActivity.Eh(this.f44063a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Eh(KasaKe110CopyScheduleActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this$0.getMBinding().f27341a.findViewHolderForAdapterPosition(0);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            View iconView = viewHolderFindViewHolderForAdapterPosition.itemView.findViewById(R.id.iv_detail);
            BubbleTipLayout bubbleTipLayoutTh = this$0.th();
            bubbleTipLayoutTh.n(com.tplink.iot.view.quicksetup.base.j.E(this$0));
            kotlin.jvm.internal.j.g(iconView, "iconView");
            bubbleTipLayoutTh.o(iconView, iconView);
            w10.c.j0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void rh() {
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new KasaKe110CopyScheduleActivity$copyScheduleRules$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sh() {
        TextView textView = this.mSaveActionTv;
        if (textView != null) {
            textView.setEnabled(true);
            textView.setAlpha(1.0f);
        }
    }

    private final BubbleTipLayout th() {
        return (BubbleTipLayout) this.guideBubbleLayout.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TRVSmartControlScheduleViewModel uh() {
        return (TRVSmartControlScheduleViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vh(int i11) {
        SmartControlListAdapter smartControlListAdapter = this.trvListAdapter;
        if (smartControlListAdapter == null) {
            kotlin.jvm.internal.j.y("trvListAdapter");
            smartControlListAdapter = null;
        }
        kotlinx.coroutines.l.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new KasaKe110CopyScheduleActivity$handleItemDetailClicked$1(this, smartControlListAdapter.p().get(i11), null), 3, null);
    }

    private final void wh() {
        SmartControlListAdapter smartControlListAdapter = new SmartControlListAdapter(this);
        smartControlListAdapter.v(new a());
        this.trvListAdapter = smartControlListAdapter;
        RecyclerView recyclerView = getMBinding().f27341a;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        SmartControlListAdapter smartControlListAdapter2 = this.trvListAdapter;
        if (smartControlListAdapter2 == null) {
            kotlin.jvm.internal.j.y("trvListAdapter");
            smartControlListAdapter2 = null;
        }
        recyclerView.setAdapter(smartControlListAdapter2);
    }

    private final void xh() {
        TextView textView = (TextView) findViewById(R.id.text_nav_action);
        this.mSaveActionTv = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
            textView.setEnabled(false);
            textView.setAlpha(0.5f);
        }
    }

    private final void yh() {
        final ToastTipBarView toastTipBarView = getMBinding().f27343c;
        toastTipBarView.setArrowLeftColor(-1);
        toastTipBarView.setOnTipBarClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaKe110CopyScheduleActivity.zh(toastTipBarView, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(ToastTipBarView this_apply, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        this_apply.c();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f44034f.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f44034f;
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
        return R.layout.activity_kasa_ke110_copy_schedule;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        xh();
        wh();
        yh();
        Dh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z11 = false;
        if (view != null && view.getId() == R.id.text_nav_action) {
            z11 = true;
        }
        if (z11) {
            Ah();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataD = uh().D();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.KasaKe110CopyScheduleActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> it) {
                SmartControlListAdapter smartControlListAdapter = KasaKe110CopyScheduleActivity.this.trvListAdapter;
                if (smartControlListAdapter == null) {
                    kotlin.jvm.internal.j.y("trvListAdapter");
                    smartControlListAdapter = null;
                }
                String str = KasaKe110CopyScheduleActivity.this.currentSelectedDeviceIdMD5;
                kotlin.jvm.internal.j.g(it, "it");
                smartControlListAdapter.u(str, it);
            }
        };
        mutableLiveDataD.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.setting.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaKe110CopyScheduleActivity.Fh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(View view) {
    }
}
