package com.tplink.iot.view.group.trv;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.databinding.ActivityGroupReportChooseTrvListBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.group.GroupDetailViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GroupReportChooseTrvListActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/group/report", priority = 100)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupReportChooseTrvListActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityGroupReportChooseTrvListBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "subscribeToViewModel", "loadData", "", "a", "Ljava/lang/String;", "mGroupId", "Lcom/tplink/iot/viewmodel/group/GroupDetailViewModel;", "b", "Lpf0/f;", "ih", "()Lcom/tplink/iot/viewmodel/group/GroupDetailViewModel;", "mViewModel", "Lcom/tplink/iot/view/group/trv/GroupReportChooseTrvListAdapter;", "c", "Lcom/tplink/iot/view/group/trv/GroupReportChooseTrvListAdapter;", "mAdapter", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupReportChooseTrvListActivity extends IoTMVVMBaseActivity<ActivityGroupReportChooseTrvListBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private GroupReportChooseTrvListAdapter mAdapter;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f50520d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<GroupDetailViewModel>() { // from class: com.tplink.iot.view.group.trv.GroupReportChooseTrvListActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupDetailViewModel invoke() {
            return (GroupDetailViewModel) new ViewModelProvider(this.this$0).get(GroupDetailViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.group.trv.GroupReportChooseTrvListActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GroupReportChooseTrvListActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupReportChooseTrvListActivity$a;", "", "Landroid/app/Activity;", "activity", "", "groupId", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String groupId) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(groupId, "groupId");
            Intent intent = new Intent(activity, (Class<?>) GroupReportChooseTrvListActivity.class);
            intent.putExtra("GROUP_ID", groupId);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupDetailViewModel ih() {
        return (GroupDetailViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f50520d.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f50520d;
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
        return R.layout.activity_group_report_choose_trv_list;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.smart_action_settings_select_device);
        this.mAdapter = new GroupReportChooseTrvListAdapter(this);
        RecyclerView recyclerView = getMBinding().f27043a;
        GroupReportChooseTrvListAdapter groupReportChooseTrvListAdapter = this.mAdapter;
        if (groupReportChooseTrvListAdapter == null) {
            kotlin.jvm.internal.j.y("mAdapter");
            groupReportChooseTrvListAdapter = null;
        }
        recyclerView.setAdapter(groupReportChooseTrvListAdapter);
        getMBinding().f27043a.setLayoutManager(new LinearLayoutManager(this, 1, false));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        super.loadData();
        String stringExtra = getIntent().getStringExtra("GROUP_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mGroupId = stringExtra;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        MediatorLiveData<List<GroupInfo>> mediatorLiveDataH = ih().H();
        final yf0.l<List<GroupInfo>, pf0.j> lVar = new yf0.l<List<GroupInfo>, pf0.j>() { // from class: com.tplink.iot.view.group.trv.GroupReportChooseTrvListActivity.subscribeToViewModel.1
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
                GroupInfo groupInfoG = GroupReportChooseTrvListActivity.this.ih().G(list, GroupReportChooseTrvListActivity.this.mGroupId);
                GroupReportChooseTrvListAdapter groupReportChooseTrvListAdapter = GroupReportChooseTrvListActivity.this.mAdapter;
                if (groupReportChooseTrvListAdapter == null) {
                    kotlin.jvm.internal.j.y("mAdapter");
                    groupReportChooseTrvListAdapter = null;
                }
                List<BaseALIoTDevice> listP = g80.e.p(groupInfoG);
                kotlin.jvm.internal.j.g(listP, "getTrvDeviceList(groupInfo)");
                groupReportChooseTrvListAdapter.q(listP);
            }
        };
        mediatorLiveDataH.observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupReportChooseTrvListActivity.jh(lVar, obj);
            }
        });
    }
}
