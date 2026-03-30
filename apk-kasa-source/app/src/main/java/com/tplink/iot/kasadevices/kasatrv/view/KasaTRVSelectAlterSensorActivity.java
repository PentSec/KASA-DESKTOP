package com.tplink.iot.kasadevices.kasatrv.view;

import android.content.Context;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ActivitySelectAlterThSensorBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.iothub.exception.HubReachMaxLoadException;
import com.tplink.iot.devices.trv.viewmodel.TRVTemperatureCorrectionViewModel;
import com.tplink.iot.kasadevices.kasahub.view.KasaHubAddChildDeviceActivity;
import com.tplink.iot.kasadevices.kasatrv.adapter.PickerSensorAdapter;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.kasahome.KasaDeviceOfflineTroubleshootingActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVSelectAlterSensorActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001!B\u0007¢\u0006\u0004\b2\u00103J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\u0012\u0010\u0016\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u001f\u001a\u00020\u0006H\u0016R\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010+R\u0016\u00101\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00065"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSelectAlterSensorActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivitySelectAlterThSensorBinding;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter$b;", "", "deciceId", "Lpf0/j;", "Eh", "Ah", "", "needToUpgrade", "zh", "", "throwable", "yh", "", "getLayoutId", "initData", "initView", "subscribeToViewModel", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Uc", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "bg", "y", "Lcom/tplink/iot/devices/trv/viewmodel/TRVTemperatureCorrectionViewModel;", "a", "Lpf0/f;", "xh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVTemperatureCorrectionViewModel;", "mViewModel", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter;", "b", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/PickerSensorAdapter;", "pickerSensorAdapter", "c", "Ljava/lang/String;", "mSelectedId", "d", "mParentDeviceIdMd5", "e", "I", "mOffSet", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSelectAlterSensorActivity extends IoTMVVMBaseActivity<ActivitySelectAlterThSensorBinding> implements PickerSensorAdapter.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private PickerSensorAdapter pickerSensorAdapter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mOffSet;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f43369f = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVTemperatureCorrectionViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVTemperatureCorrectionViewModel invoke() {
            KasaTRVSelectAlterSensorActivity kasaTRVSelectAlterSensorActivity = this.this$0;
            return (TRVTemperatureCorrectionViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVSelectAlterSensorActivity, new IoTViewModelFactory(kasaTRVSelectAlterSensorActivity, kasaTRVSelectAlterSensorActivity.getMDeviceIdMD5())).get(TRVTemperatureCorrectionViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mSelectedId = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mParentDeviceIdMd5 = "";

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVSelectAlterSensorActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSelectAlterSensorActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "PARENT_DEVICEID_MD5", "Ljava/lang/String;", "SELECTED_ID", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) KasaTRVSelectAlterSensorActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ah() {
        PickerSensorAdapter pickerSensorAdapter = this.pickerSensorAdapter;
        if (pickerSensorAdapter == null) {
            kotlin.jvm.internal.j.y("pickerSensorAdapter");
            pickerSensorAdapter = null;
        }
        pickerSensorAdapter.w(pickerSensorAdapter.getLastSelectDeviceId());
        pickerSensorAdapter.u(xh().F().getValue(), pickerSensorAdapter.getLastSelectDeviceId(), this.mParentDeviceIdMd5);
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
    public static final ze0.t Dh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Eh(String str) {
        com.tplink.libbaseui.base.utils.f0.w(this);
        ze0.a aVarL = xh().T(new TemperatureCorrectionBean(true, this.mOffSet, str, true)).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.p4
            @Override // df0.a
            public final void run() {
                KasaTRVSelectAlterSensorActivity.Fh();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity$saveChange$2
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
                com.tplink.libbaseui.base.utils.f0.A(this.this$0, R.string.operation_failed_try_again);
                this.this$0.Ah();
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.q4
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSelectAlterSensorActivity.Gh(lVar, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh() {
        com.tplink.libbaseui.base.utils.f0.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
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
    public final TRVTemperatureCorrectionViewModel xh() {
        return (TRVTemperatureCorrectionViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yh(Throwable th2) {
        if (th2 instanceof HubReachMaxLoadException) {
            com.tplink.iot.Utils.iot.v.m(this);
        } else {
            com.tplink.libbaseui.base.utils.f0.A(this, R.string.common_operation_failed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zh(boolean z11) {
        if (z11) {
            KasaIoTFirmwareUpdateActivity.Kh(this, this.mParentDeviceIdMd5, true);
        } else {
            KasaHubAddChildDeviceActivity.th(this, this.mParentDeviceIdMd5, true, false, true, getMDeviceIdMD5());
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.adapter.PickerSensorAdapter.b
    public void Uc(String deciceId) {
        kotlin.jvm.internal.j.h(deciceId, "deciceId");
        Eh(deciceId);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.adapter.PickerSensorAdapter.b
    public void V(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null) {
            KasaDeviceOfflineTroubleshootingActivity.wh(this, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getDeviceHwVer(), baseALIoTDevice.getDeviceIdMD5());
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43369f.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43369f;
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

    @Override // com.tplink.iot.kasadevices.kasatrv.adapter.PickerSensorAdapter.b
    public void bg(final String deciceId) {
        kotlin.jvm.internal.j.h(deciceId, "deciceId");
        com.tplink.iot.Utils.extension.l.H(this, new yf0.l<com.tplink.iot.Utils.extension.p, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity$onUsefulItemClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                showTPLongMaterialDialogV2.l(R.string.temp_correction_change_sensor_not);
                int btnColorBlack = showTPLongMaterialDialogV2.getBtnColorBlack();
                final KasaTRVSelectAlterSensorActivity kasaTRVSelectAlterSensorActivity = this.this$0;
                showTPLongMaterialDialogV2.g(R.string.common_cancel, btnColorBlack, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity$onUsefulItemClick$1.1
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
                        kasaTRVSelectAlterSensorActivity.Ah();
                    }
                });
                int btnColorBlue = showTPLongMaterialDialogV2.getBtnColorBlue();
                final KasaTRVSelectAlterSensorActivity kasaTRVSelectAlterSensorActivity2 = this.this$0;
                final String str = deciceId;
                showTPLongMaterialDialogV2.j(R.string.setting_switch, btnColorBlue, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity$onUsefulItemClick$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        kasaTRVSelectAlterSensorActivity2.Eh(str);
                    }
                });
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_select_alter_th_sensor;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        BaseALIoTDevice mParentDevice = xh().getMParentDevice();
        String deviceIdMD5 = mParentDevice != null ? mParentDevice.getDeviceIdMD5() : null;
        if (deviceIdMD5 == null) {
            deviceIdMD5 = "";
        }
        this.mParentDeviceIdMd5 = deviceIdMD5;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.temp_correction_other_sensor));
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.toolbar));
        PickerSensorAdapter pickerSensorAdapter = new PickerSensorAdapter(this);
        pickerSensorAdapter.v(this);
        pickerSensorAdapter.w(this.mSelectedId);
        pickerSensorAdapter.setHasStableIds(true);
        this.pickerSensorAdapter = pickerSensorAdapter;
        RecyclerView recyclerView = getMBinding().f29602a;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        PickerSensorAdapter pickerSensorAdapter2 = this.pickerSensorAdapter;
        if (pickerSensorAdapter2 == null) {
            kotlin.jvm.internal.j.y("pickerSensorAdapter");
            pickerSensorAdapter2 = null;
        }
        recyclerView.setAdapter(pickerSensorAdapter2);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_question, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.action_question) {
            TempCorrectionTipsFragment tempCorrectionTipsFragmentA = TempCorrectionTipsFragment.INSTANCE.a();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            tempCorrectionTipsFragmentA.showSingle(supportFragmentManager);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MediatorLiveData<List<BaseALIoTDevice>> mediatorLiveDataF = xh().F();
        final yf0.l<List<? extends BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<? extends BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity.subscribeToViewModel.1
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
                PickerSensorAdapter pickerSensorAdapter = KasaTRVSelectAlterSensorActivity.this.pickerSensorAdapter;
                if (pickerSensorAdapter == null) {
                    kotlin.jvm.internal.j.y("pickerSensorAdapter");
                    pickerSensorAdapter = null;
                }
                pickerSensorAdapter.u(list, KasaTRVSelectAlterSensorActivity.this.mSelectedId, KasaTRVSelectAlterSensorActivity.this.mParentDeviceIdMd5);
            }
        };
        mediatorLiveDataF.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.j4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSelectAlterSensorActivity.Hh(lVar, obj);
            }
        });
        LiveData<IoTSubDevice> liveDataO = xh().O();
        final yf0.l<IoTSubDevice, pf0.j> lVar2 = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity.subscribeToViewModel.2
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
                    KasaTRVSelectAlterSensorActivity.this.mOffSet = ioTSubDevice.getTempOffset();
                }
            }
        };
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.k4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSelectAlterSensorActivity.Ih(lVar2, obj);
            }
        });
        LiveData<TemperatureCorrectionBean> liveDataN = xh().N();
        final yf0.l<TemperatureCorrectionBean, pf0.j> lVar3 = new yf0.l<TemperatureCorrectionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity.subscribeToViewModel.3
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
                if (temperatureCorrectionBean != null) {
                    KasaTRVSelectAlterSensorActivity kasaTRVSelectAlterSensorActivity = KasaTRVSelectAlterSensorActivity.this;
                    kasaTRVSelectAlterSensorActivity.mSelectedId = temperatureCorrectionBean.getTempSensorID();
                    kasaTRVSelectAlterSensorActivity.mOffSet = temperatureCorrectionBean.getOffset();
                    PickerSensorAdapter pickerSensorAdapter = kasaTRVSelectAlterSensorActivity.pickerSensorAdapter;
                    PickerSensorAdapter pickerSensorAdapter2 = null;
                    if (pickerSensorAdapter == null) {
                        kotlin.jvm.internal.j.y("pickerSensorAdapter");
                        pickerSensorAdapter = null;
                    }
                    pickerSensorAdapter.w(kasaTRVSelectAlterSensorActivity.mSelectedId);
                    PickerSensorAdapter pickerSensorAdapter3 = kasaTRVSelectAlterSensorActivity.pickerSensorAdapter;
                    if (pickerSensorAdapter3 == null) {
                        kotlin.jvm.internal.j.y("pickerSensorAdapter");
                    } else {
                        pickerSensorAdapter2 = pickerSensorAdapter3;
                    }
                    pickerSensorAdapter2.u(kasaTRVSelectAlterSensorActivity.xh().F().getValue(), kasaTRVSelectAlterSensorActivity.mSelectedId, kasaTRVSelectAlterSensorActivity.mParentDeviceIdMd5);
                }
            }
        };
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.l4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSelectAlterSensorActivity.Jh(lVar3, obj);
            }
        });
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.adapter.PickerSensorAdapter.b
    public void y() {
        com.tplink.libbaseui.base.utils.f0.w(this);
        ze0.q<Boolean> qVarY = xh().y(false, DeviceLoadInfo.LoadType.IOT);
        final yf0.l<Boolean, ze0.t<? extends Boolean>> lVar = new yf0.l<Boolean, ze0.t<? extends Boolean>>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity$onAddNewClick$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends Boolean> invoke(Boolean reached) {
                kotlin.jvm.internal.j.h(reached, "reached");
                return reached.booleanValue() ? ze0.q.L(new HubReachMaxLoadException()) : this.this$0.xh().B();
            }
        };
        ze0.q qVarO0 = qVarY.P(new df0.l() { // from class: com.tplink.iot.kasadevices.kasatrv.view.m4
            @Override // df0.l
            public final Object apply(Object obj) {
                return KasaTRVSelectAlterSensorActivity.Dh(lVar, obj);
            }
        }).o0(bf0.a.a());
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity$onAddNewClick$2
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
                KasaTRVSelectAlterSensorActivity kasaTRVSelectAlterSensorActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTRVSelectAlterSensorActivity.zh(it.booleanValue());
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.n4
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSelectAlterSensorActivity.Bh(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity$onAddNewClick$3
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
                KasaTRVSelectAlterSensorActivity kasaTRVSelectAlterSensorActivity = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTRVSelectAlterSensorActivity.yh(it);
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.o4
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSelectAlterSensorActivity.Ch(lVar3, obj);
            }
        }).L0();
    }
}
