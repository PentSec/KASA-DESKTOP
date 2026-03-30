package com.tplink.iot.view.group.trv;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.group.common.SyncSmartControl;
import com.tplink.iot.databinding.ActivityGroupSmartControlSyncRecordBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.group.trv.GroupSmartControlSyncAdapter;
import com.tplink.iot.view.group.trv.GroupSmartControlSyncBottomDialog;
import com.tplink.iot.view.group.trv.GroupSmartControlSyncRecordActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.group.GroupDetailViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: GroupSmartControlSyncRecordActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u0016B\u0007¢\u0006\u0004\b+\u0010,J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0017J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0012\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0007H\u0016R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010%\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0017R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006."}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupSmartControlSyncRecordActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityGroupSmartControlSyncRecordBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/view/group/trv/GroupSmartControlSyncAdapter$a;", "", "lastSyncTimestamp", "", "uh", "thingName", "", "th", "", "getLayoutId", "Lpf0/j;", "initData", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "G", "a", "Ljava/lang/String;", "mGroupId", "Lcom/tplink/iot/viewmodel/group/GroupDetailViewModel;", "b", "Lpf0/f;", "vh", "()Lcom/tplink/iot/viewmodel/group/GroupDetailViewModel;", "mViewModel", "c", "I", "syncSum", "d", "syncFinished", "e", "lastSyncThingName", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "f", "Ljava/util/List;", "trvDeviceList", "<init>", "()V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupSmartControlSyncRecordActivity extends IoTMVVMBaseActivity<ActivityGroupSmartControlSyncRecordBinding> implements View.OnClickListener, GroupSmartControlSyncAdapter.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int syncSum;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int syncFinished;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f50548g = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<GroupDetailViewModel>() { // from class: com.tplink.iot.view.group.trv.GroupSmartControlSyncRecordActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupDetailViewModel invoke() {
            return (GroupDetailViewModel) new ViewModelProvider(this.this$0).get(GroupDetailViewModel.class);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String lastSyncThingName = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private List<BaseALIoTDevice> trvDeviceList = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.iot.view.group.trv.GroupSmartControlSyncRecordActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GroupSmartControlSyncRecordActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupSmartControlSyncRecordActivity$a;", "", "Landroid/app/Activity;", "activity", "", "groupId", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String groupId) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(groupId, "groupId");
            Intent intent = new Intent(activity, (Class<?>) GroupSmartControlSyncRecordActivity.class);
            intent.putExtra(FirebaseAnalytics.Param.GROUP_ID, groupId);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.group.trv.GroupSmartControlSyncRecordActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: GroupSmartControlSyncRecordActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "", "it", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<List<String>, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(GroupSmartControlSyncRecordActivity this$0, List list, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            this$0.syncSum = list.size();
            this$0.syncFinished = 0;
            this$0.vh().f0(this$0.mGroupId, list, this$0.lastSyncThingName);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<String> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final List<String> list) {
            f0.j();
            if (list == null || list.size() == 0) {
                TSnackbar.x(GroupSmartControlSyncRecordActivity.this, R.string.wss_success, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
            } else {
                final GroupSmartControlSyncRecordActivity groupSmartControlSyncRecordActivity = GroupSmartControlSyncRecordActivity.this;
                com.tplink.iot.Utils.iot.t.k(groupSmartControlSyncRecordActivity, list, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.view.group.trv.y
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        GroupSmartControlSyncRecordActivity.AnonymousClass1.b(groupSmartControlSyncRecordActivity, list, dialogInterface, i11);
                    }
                });
            }
        }
    }

    public static final /* synthetic */ ActivityGroupSmartControlSyncRecordBinding jh(GroupSmartControlSyncRecordActivity groupSmartControlSyncRecordActivity) {
        return groupSmartControlSyncRecordActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean th(String thingName) {
        Iterator<BaseALIoTDevice> it = this.trvDeviceList.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.j.c(it.next().getDeviceId(), thingName)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String uh(long lastSyncTimestamp) {
        String str = new SimpleDateFormat(com.tplink.libbaseui.base.utils.y.u(this) ? "yyyy/MM/dd HH:mm" : "yyyy/MM/dd hh:mm a", Locale.getDefault()).format(Long.valueOf(lastSyncTimestamp));
        kotlin.jvm.internal.j.g(str, "SimpleDateFormat(if (Tim…format(lastSyncTimestamp)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupDetailViewModel vh() {
        return (GroupDetailViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.view.group.trv.GroupSmartControlSyncAdapter.a
    public void G(String thingName) {
        kotlin.jvm.internal.j.h(thingName, "thingName");
        if (th(thingName)) {
            this.lastSyncThingName = thingName;
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(thingName));
            com.tplink.iot.Utils.iot.q.t(this, baseALIoTDeviceW0, getMBinding().f27058d);
            getMBinding().f27058d.setActivated(true);
            getMBinding().f27064o.setText(com.tplink.iot.Utils.iot.q.f(getMBinding().getRoot().getContext(), baseALIoTDeviceW0));
            getMBinding().f27065p.setText(com.tplink.iot.Utils.iot.q.e(getMBinding().getRoot().getContext(), baseALIoTDeviceW0));
            getMBinding().f27065p.setVisibility(0);
            getMBinding().f27056b.setEnabled((this.lastSyncThingName.length() > 0) && this.trvDeviceList.size() > 1);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f50548g.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f50548g;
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
        return R.layout.activity_group_smart_control_sync_record;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra(FirebaseAnalytics.Param.GROUP_ID);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mGroupId = stringExtra;
        vh().a0(this.mGroupId);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    @SuppressLint({"SetTextI18n"})
    public void initView() {
        setToolbarTitle(R.string.sync_smart_control);
        getMBinding().f27063k.setText(getString(R.string.trv_sync_smart_control_top_tips1) + "\n\n" + getString(R.string.trv_sync_smart_control_top_tips2));
        getMBinding().f27059e.setOnClickListener(this);
        getMBinding().f27056b.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_bottom) {
            this.syncSum = this.trvDeviceList.size() - 1;
            this.syncFinished = 0;
            vh().e0(this.mGroupId, this.lastSyncThingName);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.last_sync_device) {
            GroupSmartControlSyncBottomDialog.Companion aVar = GroupSmartControlSyncBottomDialog.INSTANCE;
            String str = this.mGroupId;
            String str2 = this.lastSyncThingName;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            aVar.a(str, str2, this, supportFragmentManager);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MediatorLiveData<List<String>> mediatorLiveDataD = vh().D();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        mediatorLiveDataD.observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupSmartControlSyncRecordActivity.wh(anonymousClass1, obj);
            }
        });
        MediatorLiveData<Boolean> mediatorLiveDataL = vh().L();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.group.trv.GroupSmartControlSyncRecordActivity.subscribeToViewModel.2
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
                GroupSmartControlSyncRecordActivity.this.syncFinished++;
                GroupSmartControlSyncRecordActivity groupSmartControlSyncRecordActivity = GroupSmartControlSyncRecordActivity.this;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(GroupSmartControlSyncRecordActivity.this.syncFinished);
                sb2.append('/');
                sb2.append(GroupSmartControlSyncRecordActivity.this.syncSum);
                f0.y(groupSmartControlSyncRecordActivity, groupSmartControlSyncRecordActivity.getString(R.string.syncing_process, sb2.toString()));
            }
        };
        mediatorLiveDataL.observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupSmartControlSyncRecordActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
        MediatorLiveData<List<GroupInfo>> mediatorLiveDataH = vh().H();
        final yf0.l<List<GroupInfo>, pf0.j> lVar2 = new yf0.l<List<GroupInfo>, pf0.j>() { // from class: com.tplink.iot.view.group.trv.GroupSmartControlSyncRecordActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<GroupInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<GroupInfo> list) {
                String lastSyncThingName;
                GroupInfo groupInfoG = GroupSmartControlSyncRecordActivity.this.vh().G(list, GroupSmartControlSyncRecordActivity.this.mGroupId);
                GroupSmartControlSyncRecordActivity groupSmartControlSyncRecordActivity = GroupSmartControlSyncRecordActivity.this;
                List<BaseALIoTDevice> listP = g80.e.p(groupInfoG);
                kotlin.jvm.internal.j.g(listP, "getTrvDeviceList(groupInfo)");
                groupSmartControlSyncRecordActivity.trvDeviceList = listP;
                SyncSmartControl syncSmartControl = groupInfoG.getSyncSmartControl();
                if (syncSmartControl != null && (lastSyncThingName = syncSmartControl.getLastSyncThingName()) != null) {
                    GroupSmartControlSyncRecordActivity groupSmartControlSyncRecordActivity2 = GroupSmartControlSyncRecordActivity.this;
                    if (g80.e.o(groupInfoG).contains(lastSyncThingName)) {
                        groupSmartControlSyncRecordActivity2.lastSyncThingName = lastSyncThingName;
                    }
                }
                GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).f27056b.setEnabled((GroupSmartControlSyncRecordActivity.this.lastSyncThingName.length() > 0) && GroupSmartControlSyncRecordActivity.this.trvDeviceList.size() > 1);
                if (groupInfoG.getSyncSmartControl() == null || groupInfoG.getSyncSmartControl().getLastSyncTimestamp() == null) {
                    GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).f27060f.setText(GroupSmartControlSyncRecordActivity.this.getString(R.string.last_sync_time, "--"));
                } else {
                    TextViewPlus textViewPlus = GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).f27060f;
                    GroupSmartControlSyncRecordActivity groupSmartControlSyncRecordActivity3 = GroupSmartControlSyncRecordActivity.this;
                    Long lastSyncTimestamp = groupInfoG.getSyncSmartControl().getLastSyncTimestamp();
                    kotlin.jvm.internal.j.g(lastSyncTimestamp, "groupInfo.syncSmartControl.lastSyncTimestamp");
                    textViewPlus.setText(groupSmartControlSyncRecordActivity3.getString(R.string.last_sync_time, groupSmartControlSyncRecordActivity3.uh(lastSyncTimestamp.longValue())));
                }
                BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(GroupSmartControlSyncRecordActivity.this.lastSyncThingName));
                if (!GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).f27056b.isEnabled()) {
                    GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).f27058d.setImageResource(R.drawable.kasa_iot_icon_ke100_on);
                    GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).f27064o.setText(GroupSmartControlSyncRecordActivity.this.getString(R.string.smart_action_settings_select_device));
                    GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).f27065p.setVisibility(8);
                } else {
                    GroupSmartControlSyncRecordActivity groupSmartControlSyncRecordActivity4 = GroupSmartControlSyncRecordActivity.this;
                    com.tplink.iot.Utils.iot.q.t(groupSmartControlSyncRecordActivity4, baseALIoTDeviceW0, GroupSmartControlSyncRecordActivity.jh(groupSmartControlSyncRecordActivity4).f27058d);
                    GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).f27058d.setActivated(true);
                    GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).f27064o.setText(com.tplink.iot.Utils.iot.q.f(GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).getRoot().getContext(), baseALIoTDeviceW0));
                    GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).f27065p.setText(com.tplink.iot.Utils.iot.q.e(GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).getRoot().getContext(), baseALIoTDeviceW0));
                    GroupSmartControlSyncRecordActivity.jh(GroupSmartControlSyncRecordActivity.this).f27065p.setVisibility(0);
                }
            }
        };
        mediatorLiveDataH.observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupSmartControlSyncRecordActivity.xh(lVar2, obj);
            }
        });
    }
}
