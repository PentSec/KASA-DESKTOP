package com.tplink.iot.view.group.trv;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.databinding.ActivityGroupSmartControlSyncBinding;
import com.tplink.iot.view.group.trv.GroupSmartControlSyncAdapter;
import com.tplink.iot.viewmodel.group.GroupDetailViewModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GroupSmartControlSyncBottomDialog.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupSmartControlSyncBottomDialog;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/ActivityGroupSmartControlSyncBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "Lcom/tplink/iot/view/group/trv/GroupSmartControlSyncAdapter;", "g", "Lcom/tplink/iot/view/group/trv/GroupSmartControlSyncAdapter;", "mAdapter", "Lcom/tplink/iot/view/group/trv/GroupSmartControlSyncAdapter$a;", "i", "Lcom/tplink/iot/view/group/trv/GroupSmartControlSyncAdapter$a;", "onItemSelected", "", "k", "Ljava/lang/String;", "mSelectedId", "o", "mGroupId", "Lcom/tplink/iot/viewmodel/group/GroupDetailViewModel;", "p", "Lpf0/f;", "sd", "()Lcom/tplink/iot/viewmodel/group/GroupDetailViewModel;", "mViewModel", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupSmartControlSyncBottomDialog extends BaseBottomSheetFragment<ActivityGroupSmartControlSyncBinding> {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private GroupSmartControlSyncAdapter mAdapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private GroupSmartControlSyncAdapter.a onItemSelected;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f50539q = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mSelectedId = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<GroupDetailViewModel>() { // from class: com.tplink.iot.view.group.trv.GroupSmartControlSyncBottomDialog$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupDetailViewModel invoke() {
            return (GroupDetailViewModel) new ViewModelProvider(this.this$0).get(GroupDetailViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.group.trv.GroupSmartControlSyncBottomDialog$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GroupSmartControlSyncBottomDialog.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupSmartControlSyncBottomDialog$a;", "", "", "groupId", "selectedDeviceId", "Lcom/tplink/iot/view/group/trv/GroupSmartControlSyncAdapter$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroidx/fragment/app/FragmentManager;", "fm", "Lpf0/j;", "a", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(String groupId, String selectedDeviceId, GroupSmartControlSyncAdapter.a listener, FragmentManager fm2) {
            kotlin.jvm.internal.j.h(groupId, "groupId");
            kotlin.jvm.internal.j.h(selectedDeviceId, "selectedDeviceId");
            kotlin.jvm.internal.j.h(listener, "listener");
            kotlin.jvm.internal.j.h(fm2, "fm");
            GroupSmartControlSyncBottomDialog groupSmartControlSyncBottomDialog = new GroupSmartControlSyncBottomDialog();
            groupSmartControlSyncBottomDialog.setArguments(new Bundle());
            Bundle arguments = groupSmartControlSyncBottomDialog.getArguments();
            if (arguments != null) {
                arguments.putString("device_id", selectedDeviceId);
            }
            Bundle arguments2 = groupSmartControlSyncBottomDialog.getArguments();
            if (arguments2 != null) {
                arguments2.putString(FirebaseAnalytics.Param.GROUP_ID, groupId);
            }
            groupSmartControlSyncBottomDialog.onItemSelected = listener;
            groupSmartControlSyncBottomDialog.show(fm2, "GroupSmartControlSyncBottomDialog");
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: GroupSmartControlSyncBottomDialog.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/view/group/trv/GroupSmartControlSyncBottomDialog$b", "Lcom/tplink/iot/view/group/trv/GroupSmartControlSyncAdapter$a;", "", "thingName", "Lpf0/j;", "G", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements GroupSmartControlSyncAdapter.a {
        b() {
        }

        @Override // com.tplink.iot.view.group.trv.GroupSmartControlSyncAdapter.a
        public void G(String thingName) {
            kotlin.jvm.internal.j.h(thingName, "thingName");
            GroupSmartControlSyncBottomDialog.this.mSelectedId = thingName;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupDetailViewModel sd() {
        return (GroupDetailViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(GroupSmartControlSyncBottomDialog this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f50539q.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.activity_group_smart_control_sync;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).draggable(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        Bundle arguments = getArguments();
        GroupSmartControlSyncAdapter groupSmartControlSyncAdapter = null;
        String string = arguments != null ? arguments.getString(FirebaseAnalytics.Param.GROUP_ID) : null;
        if (string == null) {
            string = "";
        }
        this.mGroupId = string;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("device_id") : null;
        this.mSelectedId = string2 != null ? string2 : "";
        getMBinding().f27048a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.group.trv.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupSmartControlSyncBottomDialog.td(this.f50575a, view);
            }
        });
        getMBinding().f27049b.setText(getString(R.string.sync_smart_control_subtitle) + "\n\n" + getString(R.string.sync_smart_control_subtitle_note));
        Context context = getContext();
        if (context != null) {
            GroupSmartControlSyncAdapter groupSmartControlSyncAdapter2 = new GroupSmartControlSyncAdapter(context);
            this.mAdapter = groupSmartControlSyncAdapter2;
            groupSmartControlSyncAdapter2.u(new b());
            RecyclerView recyclerView = getMBinding().f27050c;
            GroupSmartControlSyncAdapter groupSmartControlSyncAdapter3 = this.mAdapter;
            if (groupSmartControlSyncAdapter3 == null) {
                kotlin.jvm.internal.j.y("mAdapter");
            } else {
                groupSmartControlSyncAdapter = groupSmartControlSyncAdapter3;
            }
            recyclerView.setAdapter(groupSmartControlSyncAdapter);
            getMBinding().f27050c.setLayoutManager(new LinearLayoutManager(context, 1, false));
        }
        MediatorLiveData<List<GroupInfo>> mediatorLiveDataH = sd().H();
        final yf0.l<List<GroupInfo>, pf0.j> lVar = new yf0.l<List<GroupInfo>, pf0.j>() { // from class: com.tplink.iot.view.group.trv.GroupSmartControlSyncBottomDialog.initView.3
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
                List<BaseALIoTDevice> trvDeviceList = g80.e.p(GroupSmartControlSyncBottomDialog.this.sd().G(list, GroupSmartControlSyncBottomDialog.this.mGroupId));
                if ((GroupSmartControlSyncBottomDialog.this.mSelectedId.length() == 0) && trvDeviceList.size() > 0) {
                    GroupSmartControlSyncBottomDialog groupSmartControlSyncBottomDialog = GroupSmartControlSyncBottomDialog.this;
                    String deviceId = trvDeviceList.get(0).getDeviceId();
                    kotlin.jvm.internal.j.g(deviceId, "trvDeviceList[0].deviceId");
                    groupSmartControlSyncBottomDialog.mSelectedId = deviceId;
                }
                GroupSmartControlSyncAdapter groupSmartControlSyncAdapter4 = GroupSmartControlSyncBottomDialog.this.mAdapter;
                if (groupSmartControlSyncAdapter4 == null) {
                    kotlin.jvm.internal.j.y("mAdapter");
                    groupSmartControlSyncAdapter4 = null;
                }
                String str = GroupSmartControlSyncBottomDialog.this.mSelectedId;
                kotlin.jvm.internal.j.g(trvDeviceList, "trvDeviceList");
                groupSmartControlSyncAdapter4.t(str, trvDeviceList);
            }
        };
        mediatorLiveDataH.observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupSmartControlSyncBottomDialog.ud(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.j.h(dialog, "dialog");
        super.onDismiss(dialog);
        GroupSmartControlSyncAdapter.a aVar = this.onItemSelected;
        if (aVar != null) {
            aVar.G(this.mSelectedId);
        }
    }
}
