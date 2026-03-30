package com.tplink.iot.kasadevices.kasatrv.view;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.databinding.ActivityKasaTrvScreenSettingBinding;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVScreenSettingActivity;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ScreenSettingBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: KasaTRVScreenSettingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001.B\u0007¢\u0006\u0004\b+\u0010,J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u0012\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0017R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006/"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVScreenSettingActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvScreenSettingBinding;", "Landroid/view/View$OnClickListener;", "", "vh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ScreenSettingBean;", "setting", "Lpf0/j;", "Fh", "ledRotation", "zh", "", "getLayoutId", "initData", "initView", "loadData", "setupDataBinding", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "b", "Lpf0/f;", "uh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "c", "th", "()Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "mGroupSettingViewModel", "", "d", "Ljava/lang/String;", "mGroupId", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ScreenSettingBean;", "screenSetting", "f", "Z", "lastLedRotation", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVScreenSettingActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvScreenSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ScreenSettingBean screenSetting;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f43362g = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVScreenSettingActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVScreenSettingActivity kasaTRVScreenSettingActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVScreenSettingActivity, new IoTViewModelFactory(kasaTRVScreenSettingActivity, kasaTRVScreenSettingActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGroupSettingViewModel = kotlin.b.b(new yf0.a<GroupSettingViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVScreenSettingActivity$mGroupSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupSettingViewModel invoke() {
            return (GroupSettingViewModel) new ViewModelProvider(this.this$0).get(GroupSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean lastLedRotation = true;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVScreenSettingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVScreenSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVScreenSettingActivity$a;", "", "Landroid/app/Activity;", "activity", "", "groupId", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String groupId) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(groupId, "groupId");
            Intent intent = new Intent(activity, (Class<?>) KasaTRVScreenSettingActivity.class);
            intent.putExtra("GROUP_ID", groupId);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVScreenSettingActivity$subscribeToViewModel$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: KasaTRVScreenSettingActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "", "syncFailedDeviceIds", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class C08993 extends Lambda implements yf0.l<List<String>, pf0.j> {
        C08993() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(KasaTRVScreenSettingActivity this$0, List list, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            com.tplink.libbaseui.base.utils.f0.w(this$0);
            this$0.th().g0(list, new ScreenSettingBean(Boolean.valueOf(this$0.lastLedRotation)));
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
                TSnackbar.x(KasaTRVScreenSettingActivity.this, R.string.settings_sync_to_group_device_success, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
            } else {
                final KasaTRVScreenSettingActivity kasaTRVScreenSettingActivity = KasaTRVScreenSettingActivity.this;
                com.tplink.iot.Utils.iot.t.k(kasaTRVScreenSettingActivity, list, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.i4
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        KasaTRVScreenSettingActivity.C08993.b(kasaTRVScreenSettingActivity, list, dialogInterface, i11);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(KasaTRVScreenSettingActivity this$0, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.o(this$0, null, 1, null);
        f00.g.i(this$0.getMDeviceIdMD5(), z11);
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
    /* JADX WARN: Multi-variable type inference failed */
    public final void Fh(ScreenSettingBean screenSettingBean) {
        Boolean ledRotation = screenSettingBean.getLedRotation();
        if (ledRotation != null) {
            if (ledRotation.booleanValue()) {
                ((ActivityKasaTrvScreenSettingBinding) getMBinding()).f27737a.setImageResource(R.drawable.ic_24_select);
                ((ActivityKasaTrvScreenSettingBinding) getMBinding()).f27743g.setImageResource(R.drawable.ic_24_unselect);
            } else {
                ((ActivityKasaTrvScreenSettingBinding) getMBinding()).f27737a.setImageResource(R.drawable.ic_24_unselect);
                ((ActivityKasaTrvScreenSettingBinding) getMBinding()).f27743g.setImageResource(R.drawable.ic_24_select);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean vh() {
        return this.mGroupId.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void zh(final boolean z11) {
        this.lastLedRotation = z11;
        if (vh()) {
            com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
            th().f0(this.mGroupId, new ScreenSettingBean(Boolean.valueOf(z11)));
            return;
        }
        ze0.a aVarU = uh().J2(z11).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVScreenSettingActivity$setScreenSettingInfo$1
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
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.z3
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVScreenSettingActivity.Ch(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.a4
            @Override // df0.a
            public final void run() {
                KasaTRVScreenSettingActivity.Ah(this.f43528a, z11);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVScreenSettingActivity$setScreenSettingInfo$3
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
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.b4
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVScreenSettingActivity.Bh(lVar2, obj);
            }
        }).C();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43362g.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43362g;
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
        return R.layout.activity_kasa_trv_screen_setting;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("GROUP_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mGroupId = stringExtra;
        if (vh()) {
            th().Y(this.mGroupId);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_display_settings_title);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        if (vh()) {
            return;
        }
        ze0.a aVarU = uh().O1().u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVScreenSettingActivity.loadData.1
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
                com.tplink.iot.Utils.extension.l.x(KasaTRVScreenSettingActivity.this, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.f4
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVScreenSettingActivity.wh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.g4
            @Override // df0.a
            public final void run() {
                KasaTRVScreenSettingActivity.xh();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVScreenSettingActivity.loadData.3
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
                com.tplink.iot.Utils.extension.l.l(KasaTRVScreenSettingActivity.this, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.h4
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVScreenSettingActivity.yh(lVar2, obj);
            }
        }).C();
    }

    @Override // android.view.View.OnClickListener
    @CallSuper
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        boolean z11 = true;
        if (((numValueOf != null && numValueOf.intValue() == R.id.horizontal_select_iv) || (numValueOf != null && numValueOf.intValue() == R.id.install_horizontal_iv)) || (numValueOf != null && numValueOf.intValue() == R.id.install_horizontal_tv)) {
            if (!vh()) {
                ScreenSettingBean value = uh().P1().getValue();
                if (value != null ? kotlin.jvm.internal.j.c(value.getLedRotation(), Boolean.TRUE) : false) {
                    return;
                }
            }
            if (vh()) {
                ScreenSettingBean value2 = th().L().getValue();
                if (value2 != null ? kotlin.jvm.internal.j.c(value2.getLedRotation(), Boolean.TRUE) : false) {
                    return;
                }
            }
            zh(true);
            return;
        }
        if (!((numValueOf != null && numValueOf.intValue() == R.id.vertical_select_iv) || (numValueOf != null && numValueOf.intValue() == R.id.install_vertical_iv)) && (numValueOf == null || numValueOf.intValue() != R.id.install_vertical_tv)) {
            z11 = false;
        }
        if (z11) {
            if (!vh()) {
                ScreenSettingBean value3 = uh().P1().getValue();
                if (value3 != null ? kotlin.jvm.internal.j.c(value3.getLedRotation(), Boolean.FALSE) : false) {
                    return;
                }
            }
            if (vh()) {
                ScreenSettingBean value4 = th().L().getValue();
                if (value4 != null ? kotlin.jvm.internal.j.c(value4.getLedRotation(), Boolean.FALSE) : false) {
                    return;
                }
            }
            zh(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ((ActivityKasaTrvScreenSettingBinding) getMBinding()).setVariable(BR.onClickListener, this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<ScreenSettingBean> liveDataP1 = uh().P1();
        final yf0.l<ScreenSettingBean, pf0.j> lVar = new yf0.l<ScreenSettingBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVScreenSettingActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ScreenSettingBean screenSettingBean) {
                invoke2(screenSettingBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ScreenSettingBean screenSettingBean) {
                if (KasaTRVScreenSettingActivity.this.vh()) {
                    return;
                }
                KasaTRVScreenSettingActivity.this.screenSetting = screenSettingBean;
                if (screenSettingBean != null) {
                    KasaTRVScreenSettingActivity.this.Fh(screenSettingBean);
                }
            }
        };
        liveDataP1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.c4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVScreenSettingActivity.subscribeToViewModel$lambda$5(lVar, obj);
            }
        });
        MediatorLiveData<ScreenSettingBean> mediatorLiveDataL = th().L();
        final yf0.l<ScreenSettingBean, pf0.j> lVar2 = new yf0.l<ScreenSettingBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVScreenSettingActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ScreenSettingBean screenSettingBean) {
                invoke2(screenSettingBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ScreenSettingBean screenSettingBean) {
                if (KasaTRVScreenSettingActivity.this.vh()) {
                    KasaTRVScreenSettingActivity.this.screenSetting = screenSettingBean;
                    if (screenSettingBean != null) {
                        KasaTRVScreenSettingActivity.this.Fh(screenSettingBean);
                    }
                }
            }
        };
        mediatorLiveDataL.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.d4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVScreenSettingActivity.Dh(lVar2, obj);
            }
        });
        MediatorLiveData<List<String>> mediatorLiveDataN = th().N();
        final C08993 c08993 = new C08993();
        mediatorLiveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.e4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVScreenSettingActivity.Eh(c08993, obj);
            }
        });
    }
}
