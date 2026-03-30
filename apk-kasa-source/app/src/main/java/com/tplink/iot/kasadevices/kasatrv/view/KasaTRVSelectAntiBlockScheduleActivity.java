package com.tplink.iot.kasadevices.kasatrv.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.CompoundButton;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.databinding.ActivityKasaTrvSelectAntiBlockingScheduleBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAntiBlockScheduleActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.InnerTimePicker;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: KasaTRVSelectAntiBlockScheduleActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u001dB\u0007¢\u0006\u0004\b6\u00107J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J \u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J\u0012\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0019\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102¨\u00069"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSelectAntiBlockScheduleActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvSelectAntiBlockingScheduleBinding;", "Lcom/tplink/libtpcontrols/materialnormalcompat/radio/TPRadioButton$a;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initData", "loadData", "subscribeToViewModel", "initView", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/View;", "view", "onClick", "xh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "info", "Dh", "day", "vh", "(Ljava/lang/Integer;)I", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "uh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "b", "th", "()Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "mGroupSettingViewModel", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "mShutdownModeInfo", "d", "Z", "mFromDetailPage", "", "e", "Ljava/lang/String;", "mGroupId", "f", "I", "timeDay", "g", "timeMin", "<init>", "()V", "k", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSelectAntiBlockScheduleActivity extends IoTMVVMBaseActivity<ActivityKasaTrvSelectAntiBlockingScheduleBinding> implements TPRadioButton.a, View.OnClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ShutdownInfoBean mShutdownModeInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mFromDetailPage;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f43378i = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAntiBlockScheduleActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVSelectAntiBlockScheduleActivity kasaTRVSelectAntiBlockScheduleActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVSelectAntiBlockScheduleActivity, new IoTViewModelFactory(kasaTRVSelectAntiBlockScheduleActivity, kasaTRVSelectAntiBlockScheduleActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGroupSettingViewModel = kotlin.b.b(new yf0.a<GroupSettingViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAntiBlockScheduleActivity$mGroupSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupSettingViewModel invoke() {
            return (GroupSettingViewModel) new ViewModelProvider(this.this$0).get(GroupSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int timeDay = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int timeMin = 660;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAntiBlockScheduleActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVSelectAntiBlockScheduleActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSelectAntiBlockScheduleActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIDMD5", "", "fromDetailPage", "groupId", "Lpf0/j;", "a", "", "DAY", "I", "EXTRA_FROM_DETAIL", "Ljava/lang/String;", "TIME_MIN", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIDMD5, boolean z11, String str) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIDMD5, "deviceIDMD5");
            Intent intent = new Intent(context, (Class<?>) KasaTRVSelectAntiBlockScheduleActivity.class);
            intent.putExtra("device_id_md5", deviceIDMD5);
            intent.putExtra("FromDetailPageExtra", z11);
            intent.putExtra("GROUP_ID", str);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAntiBlockScheduleActivity$subscribeToViewModel$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KasaTRVSelectAntiBlockScheduleActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "", "syncFailedDeviceIds", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class C09003 extends Lambda implements yf0.l<List<String>, pf0.j> {
        C09003() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(KasaTRVSelectAntiBlockScheduleActivity this$0, List list, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            com.tplink.libbaseui.base.utils.f0.w(this$0);
            GroupSettingViewModel groupSettingViewModelTh = this$0.th();
            ShutdownInfoBean shutdownInfoBean = this$0.mShutdownModeInfo;
            groupSettingViewModelTh.i0(list, new ShutdownInfoBean(true, shutdownInfoBean != null ? shutdownInfoBean.getMode() : null, Boolean.TRUE, Integer.valueOf(this$0.timeDay), Integer.valueOf(this$0.timeMin)));
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<String> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final List<String> list) {
            com.tplink.libbaseui.base.utils.f0.j();
            if (list.size() == 0) {
                TSnackbar.x(KasaTRVSelectAntiBlockScheduleActivity.this, R.string.settings_sync_to_group_device_success, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
            } else {
                final KasaTRVSelectAntiBlockScheduleActivity kasaTRVSelectAntiBlockScheduleActivity = KasaTRVSelectAntiBlockScheduleActivity.this;
                com.tplink.iot.Utils.iot.t.k(kasaTRVSelectAntiBlockScheduleActivity, list, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.y4
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        KasaTRVSelectAntiBlockScheduleActivity.C09003.b(kasaTRVSelectAntiBlockScheduleActivity, list, dialogInterface, i11);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(KasaTRVSelectAntiBlockScheduleActivity this$0, ShutdownInfoBean shutdownInfoBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.xh()) {
            return;
        }
        this$0.mShutdownModeInfo = shutdownInfoBean;
        if (shutdownInfoBean != null) {
            this$0.Dh(shutdownInfoBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dh(ShutdownInfoBean shutdownInfoBean) {
        Integer anti_clogging_day = shutdownInfoBean.getAnti_clogging_day();
        this.timeDay = anti_clogging_day != null ? anti_clogging_day.intValue() : 1;
        Integer anti_clogging_min = shutdownInfoBean.getAnti_clogging_min();
        this.timeMin = anti_clogging_min != null ? anti_clogging_min.intValue() : 660;
        TextViewPlus textViewPlus = getMBinding().f27760p;
        Integer anti_clogging_min2 = shutdownInfoBean.getAnti_clogging_min();
        textViewPlus.setText(com.tplink.libbaseui.base.utils.y.a(this, anti_clogging_min2 != null ? anti_clogging_min2.intValue() : 660));
        InnerTimePicker innerTimePicker = getMBinding().f27758k;
        Integer anti_clogging_min3 = shutdownInfoBean.getAnti_clogging_min();
        innerTimePicker.setMinuteOfDay(anti_clogging_min3 != null ? anti_clogging_min3.intValue() : 660);
        getMBinding().f27757i.check(vh(shutdownInfoBean.getAnti_clogging_day()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupSettingViewModel th() {
        return (GroupSettingViewModel) this.mGroupSettingViewModel.getValue();
    }

    private final TRVSettingsViewModel uh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    private final int vh(Integer day) {
        return (day != null && day.intValue() == 0) ? R.id.rb_sunday : (day != null && day.intValue() == 2) ? R.id.rb_tuseday : (day != null && day.intValue() == 3) ? R.id.rb_wednesday : (day != null && day.intValue() == 4) ? R.id.rb_thursday : (day != null && day.intValue() == 5) ? R.id.rb_friday : (day != null && day.intValue() == 6) ? R.id.rb_saturday : R.id.rb_monday;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(KasaTRVSelectAntiBlockScheduleActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.timeMin = this$0.getMBinding().f27758k.getMinutesOfDay();
        this$0.getMBinding().f27760p.setText(com.tplink.libbaseui.base.utils.y.a(this$0, this$0.timeMin));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean xh() {
        return this.mGroupId.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(KasaTRVSelectAntiBlockScheduleActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.j();
        this$0.finish();
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton button, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(button, "button");
        if (z12) {
            for (int i11 = 0; i11 < 7; i11++) {
                if (vh(Integer.valueOf(i11)) == button.getId()) {
                    this.timeDay = i11;
                }
            }
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43378i.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43378i;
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
        return R.layout.activity_kasa_trv_select_anti_blocking_schedule;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.mFromDetailPage = intent != null ? intent.getBooleanExtra("FromDetailPageExtra", false) : false;
        Intent intent2 = getIntent();
        String stringExtra = intent2 != null ? intent2.getStringExtra("GROUP_ID") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mGroupId = stringExtra;
        if (xh()) {
            th().Y(this.mGroupId);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_anti_blocking_schedule_title);
        getMBinding().f27759o.f38328b.setOnClickListener(this);
        getMBinding().f27758k.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        getMBinding().f27758k.setOnTimePickerChangeListener(new InnerTimePicker.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.r4
            @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
            public final void R1() {
                KasaTRVSelectAntiBlockScheduleActivity.wh(this.f44003a);
            }
        });
        getMBinding().f27751b.setOnCheckedChangeListener(this);
        getMBinding().f27755f.setOnCheckedChangeListener(this);
        getMBinding().f27756g.setOnCheckedChangeListener(this);
        getMBinding().f27754e.setOnCheckedChangeListener(this);
        getMBinding().f27750a.setOnCheckedChangeListener(this);
        getMBinding().f27752c.setOnCheckedChangeListener(this);
        getMBinding().f27753d.setOnCheckedChangeListener(this);
        getMBinding().f27758k.setMinuteOfDay(this.timeMin);
        getMBinding().f27757i.check(vh(1));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        if (!this.mFromDetailPage) {
            if (!(this.mGroupId.length() == 0) || uh().S1().getValue() != null) {
                return;
            }
        }
        uh().R1();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null && view.getId() == R.id.toolbar_right_save_tv) {
            ShutdownInfoBean shutdownInfoBean = this.mShutdownModeInfo;
            ShutdownInfoBean shutdownInfoBean2 = new ShutdownInfoBean(true, shutdownInfoBean != null ? shutdownInfoBean.getMode() : null, Boolean.TRUE, Integer.valueOf(this.timeDay), Integer.valueOf(this.timeMin));
            if (!(this.mGroupId.length() == 0)) {
                com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
                th().h0(this.mGroupId, shutdownInfoBean2);
                return;
            }
            ze0.a aVarU = uh().K2(shutdownInfoBean2).u(bf0.a.a());
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAntiBlockScheduleActivity.onClick.1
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
                    com.tplink.iot.Utils.extension.l.x(KasaTRVSelectAntiBlockScheduleActivity.this, null, 1, null);
                }
            };
            ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.s4
                @Override // df0.g
                public final void accept(Object obj) {
                    KasaTRVSelectAntiBlockScheduleActivity.yh(lVar, obj);
                }
            }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.t4
                @Override // df0.a
                public final void run() {
                    KasaTRVSelectAntiBlockScheduleActivity.zh(this.f44077a);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAntiBlockScheduleActivity.onClick.3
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
                    com.tplink.iot.Utils.extension.l.l(KasaTRVSelectAntiBlockScheduleActivity.this, null, 1, null);
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.u4
                @Override // df0.g
                public final void accept(Object obj) {
                    KasaTRVSelectAntiBlockScheduleActivity.Ah(lVar2, obj);
                }
            }).C();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        uh().S1().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.v4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSelectAntiBlockScheduleActivity.Bh(this.f44099a, (ShutdownInfoBean) obj);
            }
        });
        MediatorLiveData<ShutdownInfoBean> mediatorLiveDataM = th().M();
        final yf0.l<ShutdownInfoBean, pf0.j> lVar = new yf0.l<ShutdownInfoBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAntiBlockScheduleActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ShutdownInfoBean shutdownInfoBean) {
                invoke2(shutdownInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ShutdownInfoBean shutdownInfoBean) {
                if (KasaTRVSelectAntiBlockScheduleActivity.this.xh()) {
                    KasaTRVSelectAntiBlockScheduleActivity.this.mShutdownModeInfo = shutdownInfoBean;
                    if (shutdownInfoBean != null) {
                        KasaTRVSelectAntiBlockScheduleActivity.this.Dh(shutdownInfoBean);
                    }
                }
            }
        };
        mediatorLiveDataM.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.w4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSelectAntiBlockScheduleActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        MediatorLiveData<List<String>> mediatorLiveDataN = th().N();
        final C09003 c09003 = new C09003();
        mediatorLiveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.x4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSelectAntiBlockScheduleActivity.Ch(c09003, obj);
            }
        });
    }
}
