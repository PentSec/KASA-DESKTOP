package com.tplink.iot.robot.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.FragmentRobotMapSelectorBinding;
import com.tplink.iot.robot.mapmanage.view.RobotMapManageActivity;
import com.tplink.iot.robot.widget.RobotMapShortcutListView;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotMapSelectorBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001(B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J(\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001b¨\u0006)"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotMapSelectorBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotMapSelectorBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "cd", "gd", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "Landroidx/fragment/app/FragmentManager;", "fm", "", "Lcu/e;", "mapShortcutList", "Lcom/tplink/iot/robot/widget/RobotMapShortcutListView$c;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "jd", "Lcom/tplink/iot/robot/widget/RobotMapShortcutListView;", "g", "Lcom/tplink/iot/robot/widget/RobotMapShortcutListView;", "mRobotMapShortcutListView", "", "i", "Ljava/lang/String;", "mDeviceIdMd5", "k", "Ljava/util/List;", "mMapShortcutList", "o", "Lcom/tplink/iot/robot/widget/RobotMapShortcutListView$c;", "mRobotMapSelectorListener", "p", "mSelectedMapId", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMapSelectorBottomFragment extends BaseBottomSheetFragment<FragmentRobotMapSelectorBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private RobotMapShortcutListView mRobotMapShortcutListView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private List<cu.e> mMapShortcutList;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private RobotMapShortcutListView.c mRobotMapSelectorListener;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String mSelectedMapId;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f49053q = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMd5 = "";

    /* JADX INFO: renamed from: com.tplink.iot.robot.widget.RobotMapSelectorBottomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotMapSelectorBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotMapSelectorBottomFragment$a;", "", "", "deviceIdMd5", "Lcom/tplink/iot/robot/widget/RobotMapSelectorBottomFragment;", "a", "ARGUMENTS_DEVICE_ID_MD5", "Ljava/lang/String;", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotMapSelectorBottomFragment a(String deviceIdMd5) {
            kotlin.jvm.internal.j.h(deviceIdMd5, "deviceIdMd5");
            RobotMapSelectorBottomFragment robotMapSelectorBottomFragment = new RobotMapSelectorBottomFragment();
            Bundle bundle = new Bundle();
            bundle.putString("deviceIdMd5", deviceIdMd5);
            robotMapSelectorBottomFragment.setArguments(bundle);
            return robotMapSelectorBottomFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotMapSelectorBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/robot/widget/RobotMapSelectorBottomFragment$b", "Lcom/tplink/iot/robot/widget/RobotMapShortcutListView$c;", "", "mapId", "Lpf0/j;", "Ff", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RobotMapShortcutListView.c {
        b() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMapShortcutListView.c
        public void Ff(String mapId) {
            kotlin.jvm.internal.j.h(mapId, "mapId");
            RobotMapSelectorBottomFragment.this.mSelectedMapId = mapId;
        }
    }

    private final void cd() {
        Context context = getContext();
        if (context != null) {
            RobotMapManageActivity.INSTANCE.a(context, this.mDeviceIdMd5);
        }
    }

    private final void gd() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("deviceIdMd5") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceIdMd5 = string;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f49053q.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_map_selector;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        gd();
        FragmentRobotMapSelectorBinding mBinding = getMBinding();
        mBinding.setLifecycleOwner(this);
        mBinding.d(this);
        RobotMapShortcutListView robotMapShortcutListView = mBinding.f34383f;
        robotMapShortcutListView.b(this.mMapShortcutList);
        robotMapShortcutListView.setRobotMapSelectorListener(new b());
        this.mRobotMapShortcutListView = robotMapShortcutListView;
    }

    public final void jd(FragmentManager fm2, List<cu.e> mapShortcutList, RobotMapShortcutListView.c cVar) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        kotlin.jvm.internal.j.h(mapShortcutList, "mapShortcutList");
        showSingle(fm2);
        this.mMapShortcutList = mapShortcutList;
        this.mRobotMapSelectorListener = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RobotMapShortcutListView.c cVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_map_manager_title) {
            cd();
            dismissAllowingStateLoss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_map_Manager_panel_close) {
            dismissAllowingStateLoss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_map_select_done) {
            String str = this.mSelectedMapId;
            if (str != null && (cVar = this.mRobotMapSelectorListener) != null) {
                cVar.Ff(str);
            }
            dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
