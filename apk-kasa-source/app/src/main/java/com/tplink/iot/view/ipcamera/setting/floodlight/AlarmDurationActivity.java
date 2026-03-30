package com.tplink.iot.view.ipcamera.setting.floodlight;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ActivityCameraAlarmDurationBinding;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.camerahub.adapter.AlarmDurationAdapter;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.AlarmDurationViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: AlarmDurationActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b2\u0010,J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003H\u0002J\u001a\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\rH\u0002J\b\u0010\u0018\u001a\u00020\u0005H\u0002J\u0018\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\rH\u0002J\b\u0010\u001b\u001a\u00020\u0005H\u0002J\b\u0010\u001c\u001a\u00020\u0005H\u0002R\u001b\u0010\"\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010-\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b*\u0010(\u0012\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u00038\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010(R\u0016\u00101\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(¨\u00064"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/floodlight/AlarmDurationActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityCameraAlarmDurationBinding;", "", "getLayoutId", "Lpf0/j;", "initData", "initView", "subscribeToViewModel", "loadData", "onBackPressed", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "", "alarmDuration", "th", "Dh", "Ch", "timeInSec", "rh", "smoothScroll", "Ah", "qh", "sec", "zh", "Gh", "yh", "Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/AlarmDurationViewModel;", "a", "Lpf0/f;", "sh", "()Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/AlarmDurationViewModel;", "mViewModel", "Lcom/tplink/iot/devices/camerahub/adapter/AlarmDurationAdapter;", "b", "Lcom/tplink/iot/devices/camerahub/adapter/AlarmDurationAdapter;", "mDurationAdapter", "c", "I", "mSecPickerScrollState", "d", "getHomeAwayStatus$annotations", "()V", "homeAwayStatus", "e", "DEFAULT_TIME_ZERO", "f", "mCustomDurationTime", "<init>", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AlarmDurationActivity extends IoTMVVMBaseActivity<ActivityCameraAlarmDurationBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AlarmDurationAdapter mDurationAdapter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mSecPickerScrollState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int DEFAULT_TIME_ZERO;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f54246g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<AlarmDurationViewModel>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final AlarmDurationViewModel invoke() {
            AlarmDurationActivity alarmDurationActivity = this.this$0;
            return (AlarmDurationViewModel) ((AndroidViewModel) new ViewModelProvider(alarmDurationActivity, new CameraViewModelFactory(alarmDurationActivity, alarmDurationActivity.getMDeviceIdMD5())).get(AlarmDurationViewModel.class));
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int homeAwayStatus = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mCustomDurationTime = 5;

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AlarmDurationActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/floodlight/AlarmDurationActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", "homeAwayStatus", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, int i11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) AlarmDurationActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("detection_home_mode", i11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AlarmDurationActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f54247a;

        static {
            int[] iArr = new int[AlarmDurationAdapter.AlarmDurationType.values().length];
            try {
                iArr[AlarmDurationAdapter.AlarmDurationType.PRESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlarmDurationAdapter.AlarmDurationType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AlarmDurationAdapter.AlarmDurationType.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f54247a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: AlarmDurationActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements yf0.l<String, pf0.j> {
        AnonymousClass1(Object obj) {
            super(1, obj, AlarmDurationActivity.class, "handleAlarmConfig", "handleAlarmConfig(Ljava/lang/String;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
            invoke2(str);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p02) {
            kotlin.jvm.internal.j.h(p02, "p0");
            ((AlarmDurationActivity) this.receiver).th(p02);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: AlarmDurationActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements yf0.l<p20.a<Integer>, pf0.j> {
        AnonymousClass2(Object obj) {
            super(1, obj, RxJavaTransformersKt.class, "showDialogForRequestEvent", "showDialogForRequestEvent(Landroid/app/Activity;Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", 1);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Integer> aVar) {
            RxJavaTransformersKt.t((AlarmDurationActivity) this.receiver, aVar, null, null, 6, null);
        }
    }

    private final void Ah(int i11, boolean z11) {
        int i12 = i11 / 60;
        int i13 = i11 % 60;
        zh(i13, z11);
        qb0.a.q("CameraHub", "selectTimePickerValue min: " + i12 + " sec: " + i13);
    }

    static /* synthetic */ void Bh(AlarmDurationActivity alarmDurationActivity, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        alarmDurationActivity.Ah(i11, z11);
    }

    private final void Ch() {
        getMBinding().f26006b.setVisibility(8);
        getMBinding().f26005a.setVisibility(0);
        getMBinding().f26012i.setVisibility(0);
        getMBinding().f26015p.setVisibility(0);
        AlarmDurationAdapter alarmDurationAdapter = this.mDurationAdapter;
        if (alarmDurationAdapter == null) {
            kotlin.jvm.internal.j.y("mDurationAdapter");
            alarmDurationAdapter = null;
        }
        if (alarmDurationAdapter.s().getItemType() == AlarmDurationAdapter.AlarmDurationType.CUSTOM) {
            getMBinding().f26009e.setVisibility(0);
        }
    }

    private final void Dh() {
        getMBinding().f26006b.setVisibility(0);
        getMBinding().f26005a.setVisibility(8);
        getMBinding().f26012i.setVisibility(8);
        getMBinding().f26015p.setVisibility(8);
        getMBinding().f26009e.setVisibility(8);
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

    private final void Gh() {
        String contentByCurrValue = getMBinding().f26010f.getContentByCurrValue();
        kotlin.jvm.internal.j.g(contentByCurrValue, "mBinding.npvDurationSec.contentByCurrValue");
        Integer numK = kotlin.text.s.k(contentByCurrValue);
        if (numK != null) {
            int iIntValue = numK.intValue();
            if (iIntValue < 5) {
                Ah(5, true);
                iIntValue = 5;
            }
            this.mCustomDurationTime = iIntValue;
            qb0.a.q("CameraHub", "setCustomAlarmTime time: " + this.mCustomDurationTime + " seconds");
        }
    }

    private final void qh() {
        if (this.mSecPickerScrollState == 0) {
            Gh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int rh(int timeInSec) {
        if (timeInSec < 5) {
            return 5;
        }
        return timeInSec;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void th(String str) {
        if (Integer.parseInt(str) == 0) {
            Dh();
            return;
        }
        Ch();
        AlarmDurationAdapter alarmDurationAdapter = this.mDurationAdapter;
        if (alarmDurationAdapter == null) {
            kotlin.jvm.internal.j.y("mDurationAdapter");
            alarmDurationAdapter = null;
        }
        alarmDurationAdapter.B(Integer.parseInt(str), new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$handleAlarmConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                AlarmDurationActivity alarmDurationActivity = this.this$0;
                alarmDurationActivity.mCustomDurationTime = alarmDurationActivity.rh(i11);
                AlarmDurationActivity alarmDurationActivity2 = this.this$0;
                AlarmDurationActivity.Bh(alarmDurationActivity2, alarmDurationActivity2.mCustomDurationTime, false, 2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(AlarmDurationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(AlarmDurationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(AlarmDurationActivity this$0, NumberPickerView numberPickerView, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSecPickerScrollState = i11;
        this$0.qh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(AlarmDurationActivity this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Gh();
    }

    private final void yh() {
        AlarmDurationAdapter.AlarmDurationType itemType;
        AlarmDurationAdapter alarmDurationAdapter = null;
        if (getMBinding().f26006b.getVisibility() == 0) {
            itemType = AlarmDurationAdapter.AlarmDurationType.DEFAULT;
        } else {
            AlarmDurationAdapter alarmDurationAdapter2 = this.mDurationAdapter;
            if (alarmDurationAdapter2 == null) {
                kotlin.jvm.internal.j.y("mDurationAdapter");
                alarmDurationAdapter2 = null;
            }
            itemType = alarmDurationAdapter2.s().getItemType();
        }
        int i11 = b.f54247a[itemType.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                sh().z(this.mCustomDurationTime, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$saveAlarmDuration$3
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
                }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$saveAlarmDuration$4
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
                return;
            } else {
                if (i11 != 3) {
                    return;
                }
                sh().z(this.DEFAULT_TIME_ZERO, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$saveAlarmDuration$5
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
                }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$saveAlarmDuration$6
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
                return;
            }
        }
        AlarmDurationViewModel alarmDurationViewModelSh = sh();
        AlarmDurationAdapter alarmDurationAdapter3 = this.mDurationAdapter;
        if (alarmDurationAdapter3 == null) {
            kotlin.jvm.internal.j.y("mDurationAdapter");
        } else {
            alarmDurationAdapter = alarmDurationAdapter3;
        }
        alarmDurationViewModelSh.z(alarmDurationAdapter.s().getTime(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$saveAlarmDuration$1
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
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$saveAlarmDuration$2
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
                final AlarmDurationActivity alarmDurationActivity = this.this$0;
                com.tplink.iot.Utils.extension.l.k(alarmDurationActivity, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$saveAlarmDuration$2.1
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
                        alarmDurationActivity.finish();
                    }
                });
            }
        });
    }

    private final void zh(int i11, boolean z11) {
        Integer numValueOf = Integer.valueOf(AlarmDurationAdapter.INSTANCE.a().indexOf(Integer.valueOf(i11)));
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 1;
        NumberPickerView numberPickerView = getMBinding().f26010f;
        if (z11) {
            numberPickerView.a0(iIntValue, true);
        } else {
            numberPickerView.setValue(iIntValue);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f54246g.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f54246g;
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
        return R.layout.activity_camera_alarm_duration;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        this.homeAwayStatus = getIntent().getIntExtra("detection_home_mode", 3);
        sh().u(this.homeAwayStatus);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.gm_config_alarm_time));
        AlarmDurationAdapter alarmDurationAdapter = new AlarmDurationAdapter(this);
        alarmDurationAdapter.x(new yf0.q<AlarmDurationAdapter.DurationItem, Integer, Boolean, pf0.j>() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.AlarmDurationActivity$initView$1$1
            {
                super(3);
            }

            @Override // yf0.q
            public /* bridge */ /* synthetic */ pf0.j invoke(AlarmDurationAdapter.DurationItem durationItem, Integer num, Boolean bool) {
                invoke(durationItem, num.intValue(), bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(AlarmDurationAdapter.DurationItem data, int i11, boolean z11) {
                kotlin.jvm.internal.j.h(data, "data");
                LinearLayout linearLayout = this.this$0.getMBinding().f26009e;
                kotlin.jvm.internal.j.g(linearLayout, "mBinding.llTimePicker");
                linearLayout.setVisibility(data.getItemType() == AlarmDurationAdapter.AlarmDurationType.CUSTOM ? 0 : 8);
            }
        });
        this.mDurationAdapter = alarmDurationAdapter;
        getMBinding().f26008d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlarmDurationActivity.uh(this.f54310a, view);
            }
        });
        getMBinding().f26007c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlarmDurationActivity.vh(this.f54312a, view);
            }
        });
        RecyclerView recyclerView = getMBinding().f26012i;
        AlarmDurationAdapter alarmDurationAdapter2 = this.mDurationAdapter;
        if (alarmDurationAdapter2 == null) {
            kotlin.jvm.internal.j.y("mDurationAdapter");
            alarmDurationAdapter2 = null;
        }
        recyclerView.setAdapter(alarmDurationAdapter2);
        NumberPickerView numberPickerView = getMBinding().f26010f;
        List<Integer> listA = AlarmDurationAdapter.INSTANCE.a();
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        numberPickerView.S((String[]) arrayList.toArray(new String[0]));
        numberPickerView.setOnScrollListener(new NumberPickerView.c() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.e
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView2, int i11) {
                AlarmDurationActivity.wh(this.f54314a, numberPickerView2, i11);
            }
        });
        numberPickerView.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.f
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView2, int i11, int i12) {
                AlarmDurationActivity.xh(this.f54316a, numberPickerView2, i11, i12);
            }
        });
        Bh(this, 5, false, 2, null);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        super.loadData();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        yh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return true;
        }
        yh();
        return true;
    }

    public final AlarmDurationViewModel sh() {
        return (AlarmDurationViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MutableLiveData<String> mutableLiveDataS = sh().s();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        mutableLiveDataS.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmDurationActivity.Eh(anonymousClass1, obj);
            }
        });
        MutableLiveData<p20.a<Integer>> requestEvent = sh().getRequestEvent();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        requestEvent.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.floodlight.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlarmDurationActivity.Fh(anonymousClass2, obj);
            }
        });
    }
}
