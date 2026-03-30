package com.tplink.iot.kasadevices.kasatrv.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ActivitySelectConcatSensorBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.iothub.exception.HubReachMaxLoadException;
import com.tplink.iot.devices.trv.viewmodel.TRVWindowOpenViewModel;
import com.tplink.iot.kasadevices.kasahub.view.KasaHubAddChildDeviceActivity;
import com.tplink.iot.kasadevices.kasatrv.adapter.PickerConcatSensorAdapter;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.kasahome.KasaDeviceOfflineTroubleshootingActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.WindowOpenDetectionBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: KasaTRVSelectDetectSensorActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u001eB\u0007¢\u0006\u0004\b?\u0010@J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0007H\u0002J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\u0012\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0018\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0007H\u0016J\u0012\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016R\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R&\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00150'j\b\u0012\u0004\u0012\u00020\u0015`(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001e\u00102\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010-R\u0018\u0010>\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006B"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSelectDetectSensorActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySelectConcatSensorBinding;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter$b;", "Landroid/view/View$OnClickListener;", "", "needToUpgrade", "Lpf0/j;", "Ah", "", "throwable", "zh", "Bh", "", "getLayoutId", "initData", "initView", "subscribeToViewModel", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "deciceId", "isSelected", "de", "y", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/devices/trv/viewmodel/TRVWindowOpenViewModel;", "a", "Lpf0/f;", "yh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVWindowOpenViewModel;", "mViewModel", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter;", "b", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerConcatSensorAdapter;", "pickerSensorAdapter", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "sensorList", "d", "Ljava/lang/String;", "mParentDeviceIdMd5", "", "e", "Ljava/util/List;", "mSelectedIdList", "f", "Ljava/lang/Boolean;", PreviewAudio.AUDIO_ENABLE, "Landroid/widget/TextView;", "g", "Landroid/widget/TextView;", "mSaveActionTv", "i", "detectedAction", "k", "Ljava/lang/Integer;", "delayTime", "<init>", "()V", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSelectDetectSensorActivity extends IoTMVVMBaseActivity<ActivitySelectConcatSensorBinding> implements PickerConcatSensorAdapter.b, View.OnClickListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private PickerConcatSensorAdapter pickerSensorAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<String> mSelectedIdList;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private TextView mSaveActionTv;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Integer delayTime;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f43389o = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVWindowOpenViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectDetectSensorActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVWindowOpenViewModel invoke() {
            KasaTRVSelectDetectSensorActivity kasaTRVSelectDetectSensorActivity = this.this$0;
            return (TRVWindowOpenViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVSelectDetectSensorActivity, new IoTViewModelFactory(kasaTRVSelectDetectSensorActivity, kasaTRVSelectDetectSensorActivity.getMDeviceIdMD5())).get(TRVWindowOpenViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ArrayList<String> sensorList = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mParentDeviceIdMd5 = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Boolean enable = Boolean.TRUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String detectedAction = WindowOpenDetectionBean.NOTIFICATION_ONLY;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectDetectSensorActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVSelectDetectSensorActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSelectDetectSensorActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "", "MAX_SENSOR_COUNT", "I", "PARENT_DEVICEID_MD5", "Ljava/lang/String;", "SELECTED_ID", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) KasaTRVSelectDetectSensorActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ah(boolean z11) {
        if (z11) {
            KasaIoTFirmwareUpdateActivity.Kh(this, this.mParentDeviceIdMd5, true);
        } else {
            KasaHubAddChildDeviceActivity.uh(this, this.mParentDeviceIdMd5, true, false, true, getMDeviceIdMD5());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bh() {
        boolean z11 = (this.sensorList.isEmpty() ^ true) && !kotlin.jvm.internal.j.c(this.mSelectedIdList, this.sensorList);
        TextView textView = this.mSaveActionTv;
        if (textView != null) {
            textView.setEnabled(z11);
            textView.setAlpha(z11 ? 1.0f : 0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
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
    public static final void Gh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(KasaTRVSelectDetectSensorActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.j();
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TRVWindowOpenViewModel yh() {
        return (TRVWindowOpenViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zh(Throwable th2) {
        if (th2 instanceof HubReachMaxLoadException) {
            com.tplink.iot.Utils.iot.v.m(this);
        } else {
            com.tplink.libbaseui.base.utils.f0.A(this, R.string.common_operation_failed);
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.adapter.PickerConcatSensorAdapter.b
    public void V(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            KasaDeviceOfflineTroubleshootingActivity.wh(this, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getDeviceHwVer(), baseALIoTDevice.getDeviceIdMD5());
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43389o.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43389o;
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

    @Override // com.tplink.iot.kasadevices.kasatrv.adapter.PickerConcatSensorAdapter.b
    public void de(String deciceId, boolean z11) {
        kotlin.jvm.internal.j.h(deciceId, "deciceId");
        if (z11) {
            this.sensorList.add(deciceId);
        } else {
            this.sensorList.remove(deciceId);
        }
        Bh();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_select_concat_sensor;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        BaseALIoTDevice mParentDevice = yh().getMParentDevice();
        String deviceIdMD5 = mParentDevice != null ? mParentDevice.getDeviceIdMD5() : null;
        if (deviceIdMD5 == null) {
            deviceIdMD5 = "";
        }
        this.mParentDeviceIdMd5 = deviceIdMD5;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        TextView textView = (TextView) findViewById(R.id.text_nav_action);
        this.mSaveActionTv = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        PickerConcatSensorAdapter pickerConcatSensorAdapter = new PickerConcatSensorAdapter(this);
        pickerConcatSensorAdapter.p(this);
        pickerConcatSensorAdapter.setHasStableIds(true);
        this.pickerSensorAdapter = pickerConcatSensorAdapter;
        RecyclerView recyclerView = getMBinding().f29626a;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        PickerConcatSensorAdapter pickerConcatSensorAdapter2 = this.pickerSensorAdapter;
        if (pickerConcatSensorAdapter2 == null) {
            kotlin.jvm.internal.j.y("pickerSensorAdapter");
            pickerConcatSensorAdapter2 = null;
        }
        recyclerView.setAdapter(pickerConcatSensorAdapter2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z11 = false;
        if (view != null && view.getId() == R.id.text_nav_action) {
            z11 = true;
        }
        if (z11) {
            if (CollectionsKt___CollectionsKt.J(this.sensorList).size() > 16) {
                com.tplink.iot.Utils.extension.l.s(this, R.string.ke110_bind_trv_reached_maximum_dialog, null, 2, null);
                return;
            }
            ze0.a aVarU = yh().T(new WindowOpenDetectionBean(this.enable, this.detectedAction, CollectionsKt___CollectionsKt.J(this.sensorList), this.delayTime)).u(bf0.a.a());
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectDetectSensorActivity.onClick.1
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
                    com.tplink.iot.Utils.extension.l.x(KasaTRVSelectDetectSensorActivity.this, null, 1, null);
                }
            };
            ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.b5
                @Override // df0.g
                public final void accept(Object obj) {
                    KasaTRVSelectDetectSensorActivity.Gh(lVar, obj);
                }
            }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.c5
                @Override // df0.a
                public final void run() {
                    KasaTRVSelectDetectSensorActivity.Hh(this.f43658a);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectDetectSensorActivity.onClick.3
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
                    com.tplink.iot.Utils.extension.l.l(KasaTRVSelectDetectSensorActivity.this, null, 1, null);
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.d5
                @Override // df0.g
                public final void accept(Object obj) {
                    KasaTRVSelectDetectSensorActivity.Fh(lVar2, obj);
                }
            }).C();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataF = yh().F();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectDetectSensorActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends BaseALIoTDevice> list) {
                PickerConcatSensorAdapter pickerConcatSensorAdapter = KasaTRVSelectDetectSensorActivity.this.pickerSensorAdapter;
                if (pickerConcatSensorAdapter == null) {
                    kotlin.jvm.internal.j.y("pickerSensorAdapter");
                    pickerConcatSensorAdapter = null;
                }
                pickerConcatSensorAdapter.o(list, KasaTRVSelectDetectSensorActivity.this.sensorList, KasaTRVSelectDetectSensorActivity.this.mParentDeviceIdMd5);
            }
        };
        mediatorLiveDataF.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.z4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSelectDetectSensorActivity.Ih(lVar, obj);
            }
        });
        LiveData<WindowOpenDetectionBean> liveDataN = yh().N();
        final yf0.l<WindowOpenDetectionBean, pf0.j> lVar2 = new yf0.l<WindowOpenDetectionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectDetectSensorActivity.subscribeToViewModel.2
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
                if (windowOpenDetectionBean != null) {
                    KasaTRVSelectDetectSensorActivity kasaTRVSelectDetectSensorActivity = KasaTRVSelectDetectSensorActivity.this;
                    kasaTRVSelectDetectSensorActivity.enable = windowOpenDetectionBean.getEnable();
                    kasaTRVSelectDetectSensorActivity.detectedAction = windowOpenDetectionBean.getDetectedAction();
                    kasaTRVSelectDetectSensorActivity.delayTime = windowOpenDetectionBean.getDelayTime();
                    List<String> contactSensorList = windowOpenDetectionBean.getContactSensorList();
                    if (contactSensorList != null) {
                        ArrayList arrayList = kasaTRVSelectDetectSensorActivity.sensorList;
                        List<String> list = contactSensorList;
                        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList2.add((String) it.next());
                        }
                        arrayList.addAll(arrayList2);
                    }
                    kasaTRVSelectDetectSensorActivity.mSelectedIdList = windowOpenDetectionBean.getContactSensorList();
                    PickerConcatSensorAdapter pickerConcatSensorAdapter = kasaTRVSelectDetectSensorActivity.pickerSensorAdapter;
                    if (pickerConcatSensorAdapter == null) {
                        kotlin.jvm.internal.j.y("pickerSensorAdapter");
                        pickerConcatSensorAdapter = null;
                    }
                    pickerConcatSensorAdapter.o(kasaTRVSelectDetectSensorActivity.yh().F().getValue(), kasaTRVSelectDetectSensorActivity.sensorList, kasaTRVSelectDetectSensorActivity.mParentDeviceIdMd5);
                    kasaTRVSelectDetectSensorActivity.Bh();
                }
            }
        };
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.a5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSelectDetectSensorActivity.Jh(lVar2, obj);
            }
        });
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.adapter.PickerConcatSensorAdapter.b
    public void y() {
        com.tplink.libbaseui.base.utils.f0.w(this);
        ze0.q<Boolean> qVarY = yh().y(false, DeviceLoadInfo.LoadType.IOT);
        final yf0.l<Boolean, ze0.t<? extends Boolean>> lVar = new yf0.l<Boolean, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectDetectSensorActivity$onAddNewClick$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(Boolean reached) {
                kotlin.jvm.internal.j.h(reached, "reached");
                return reached.booleanValue() ? ze0.q.L(new HubReachMaxLoadException()) : this.this$0.yh().B();
            }
        };
        ze0.q qVarO0 = qVarY.P(new df0.l() { // from class: com.tplink.iot.kasadevices.kasatrv.view.e5
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaTRVSelectDetectSensorActivity.Ch(lVar, obj);
            }
        }).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectDetectSensorActivity$onAddNewClick$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                com.tplink.libbaseui.base.utils.f0.j();
                KasaTRVSelectDetectSensorActivity kasaTRVSelectDetectSensorActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTRVSelectDetectSensorActivity.Ah(it.booleanValue());
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.f5
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSelectDetectSensorActivity.Dh(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectDetectSensorActivity$onAddNewClick$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                com.tplink.libbaseui.base.utils.f0.j();
                KasaTRVSelectDetectSensorActivity kasaTRVSelectDetectSensorActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTRVSelectDetectSensorActivity.zh(it);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.g5
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSelectDetectSensorActivity.Eh(lVar3, obj);
            }
        }).L0();
    }
}
