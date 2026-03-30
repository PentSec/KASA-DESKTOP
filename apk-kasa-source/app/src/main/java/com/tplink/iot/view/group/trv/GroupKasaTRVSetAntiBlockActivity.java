package com.tplink.iot.view.group.trv;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.RadioGroup;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.databinding.ActivityGroupKasaTrvSetAntiBlockBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.group.trv.GroupKasaTRVSetAntiBlockActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: GroupKasaTRVSetAntiBlockActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0013B\u0007¢\u0006\u0004\b(\u0010)J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\bH\u0016R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$¨\u0006+"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupKasaTRVSetAntiBlockActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityGroupKasaTrvSetAntiBlockBinding;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "", "antiBlockEnable", "Lpf0/j;", "mh", "", "getLayoutId", "initData", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/widget/RadioGroup;", MigrationParams.Trait.GROUP, "checkedId", "onCheckedChanged", "", "a", "Ljava/lang/String;", "mGroupId", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "b", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "mShutdownModeInfo", "Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "c", "Lpf0/f;", "lh", "()Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "mViewModel", "d", "Ljava/lang/Boolean;", "lastAntiBlockEnable", "e", "Ljava/lang/Integer;", "antiBlockDay", "f", "antiBlockTime", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupKasaTRVSetAntiBlockActivity extends IoTMVVMBaseActivity<ActivityGroupKasaTrvSetAntiBlockBinding> implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ShutdownInfoBean mShutdownModeInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Boolean lastAntiBlockEnable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Integer antiBlockDay;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Integer antiBlockTime;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f50500g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<GroupSettingViewModel>() { // from class: com.tplink.iot.view.group.trv.GroupKasaTRVSetAntiBlockActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupSettingViewModel invoke() {
            return (GroupSettingViewModel) new ViewModelProvider(this.this$0).get(GroupSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.group.trv.GroupKasaTRVSetAntiBlockActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GroupKasaTRVSetAntiBlockActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupKasaTRVSetAntiBlockActivity$a;", "", "Landroid/app/Activity;", "activity", "", "groupId", "Lpf0/j;", "a", "", "DAY", "I", "TIME_MIN", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String groupId) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(groupId, "groupId");
            Intent intent = new Intent(activity, (Class<?>) GroupKasaTRVSetAntiBlockActivity.class);
            intent.putExtra("GROUP_ID", groupId);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.group.trv.GroupKasaTRVSetAntiBlockActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: GroupKasaTRVSetAntiBlockActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "", "syncFailedDeviceIds", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass2 extends Lambda implements yf0.l<List<String>, pf0.j> {
        AnonymousClass2() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(GroupKasaTRVSetAntiBlockActivity this$0, List list, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            f0.w(this$0);
            GroupSettingViewModel groupSettingViewModelLh = this$0.lh();
            ShutdownInfoBean shutdownInfoBean = this$0.mShutdownModeInfo;
            groupSettingViewModelLh.i0(list, new ShutdownInfoBean(true, shutdownInfoBean != null ? shutdownInfoBean.getMode() : null, this$0.lastAntiBlockEnable, this$0.antiBlockDay, this$0.antiBlockTime));
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<String> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final List<String> list) {
            f0.j();
            if (list.size() == 0) {
                TSnackbar.x(GroupKasaTRVSetAntiBlockActivity.this, R.string.settings_sync_to_group_device_success, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
            } else {
                final GroupKasaTRVSetAntiBlockActivity groupKasaTRVSetAntiBlockActivity = GroupKasaTRVSetAntiBlockActivity.this;
                com.tplink.iot.Utils.iot.t.k(groupKasaTRVSetAntiBlockActivity, list, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.view.group.trv.f
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        GroupKasaTRVSetAntiBlockActivity.AnonymousClass2.b(groupKasaTRVSetAntiBlockActivity, list, dialogInterface, i11);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupSettingViewModel lh() {
        return (GroupSettingViewModel) this.mViewModel.getValue();
    }

    private final void mh(boolean z11) {
        this.lastAntiBlockEnable = Boolean.valueOf(z11);
        ShutdownInfoBean shutdownInfoBean = this.mShutdownModeInfo;
        if ((shutdownInfoBean != null ? shutdownInfoBean.getAnti_clogging_enable() : null) != null) {
            ShutdownInfoBean shutdownInfoBean2 = this.mShutdownModeInfo;
            this.antiBlockDay = shutdownInfoBean2 != null ? shutdownInfoBean2.getAnti_clogging_day() : null;
            ShutdownInfoBean shutdownInfoBean3 = this.mShutdownModeInfo;
            this.antiBlockTime = shutdownInfoBean3 != null ? shutdownInfoBean3.getAnti_clogging_min() : null;
        } else {
            this.antiBlockDay = 1;
            this.antiBlockTime = 660;
        }
        ShutdownInfoBean shutdownInfoBean4 = this.mShutdownModeInfo;
        ShutdownInfoBean shutdownInfoBean5 = new ShutdownInfoBean(true, shutdownInfoBean4 != null ? shutdownInfoBean4.getMode() : null, Boolean.valueOf(z11), this.antiBlockDay, this.antiBlockTime);
        f0.w(this);
        lh().h0(this.mGroupId, shutdownInfoBean5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(GroupKasaTRVSetAntiBlockActivity this$0, ShutdownInfoBean shutdownInfoBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mShutdownModeInfo = shutdownInfoBean;
        this$0.getMBinding().f27007c.setOnCheckedChangeListener(null);
        Boolean anti_clogging_enable = shutdownInfoBean.getAnti_clogging_enable();
        if (kotlin.jvm.internal.j.c(anti_clogging_enable, Boolean.TRUE)) {
            this$0.getMBinding().f27007c.check(R.id.enable_rb);
        } else if (kotlin.jvm.internal.j.c(anti_clogging_enable, Boolean.FALSE)) {
            this$0.getMBinding().f27007c.check(R.id.disable_rb);
        } else {
            this$0.getMBinding().f27007c.clearCheck();
        }
        this$0.getMBinding().f27007c.setOnCheckedChangeListener(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f50500g.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f50500g;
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
        return R.layout.activity_group_kasa_trv_set_anti_block;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("GROUP_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mGroupId = stringExtra;
        lh().Y(this.mGroupId);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_anti_blocking_title);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        if (i11 == R.id.disable_rb) {
            mh(false);
        } else {
            if (i11 != R.id.enable_rb) {
                return;
            }
            mh(true);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().f27007c.clearCheck();
        getMBinding().f27007c.setOnCheckedChangeListener(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        lh().M().observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupKasaTRVSetAntiBlockActivity.nh(this.f50553a, (ShutdownInfoBean) obj);
            }
        });
        MediatorLiveData<List<String>> mediatorLiveDataN = lh().N();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        mediatorLiveDataN.observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupKasaTRVSetAntiBlockActivity.subscribeToViewModel$lambda$1(anonymousClass2, obj);
            }
        });
    }
}
