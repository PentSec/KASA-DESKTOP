package com.tplink.iot.robot.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.FragmentRobotEditRoomInfoBinding;
import com.tplink.iot.robot.mapmanage.adapter.RobotRoomColorAdapter;
import com.tplink.iot.robot.mapmanage.adapter.RobotRoomNameAdapter;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtprobotmapcommon.enumclass.RobotRoomColor;
import com.tplink.libtprobotmapcommon.model.RobotRoomInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotEditRoomInfoBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002+,B\u0007¢\u0006\u0004\b(\u0010)J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0010\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016J\u001e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0018\u0010'\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006-"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotEditRoomInfoBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotEditRoomInfoBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "kd", "", "", "pd", "rd", "qd", "sd", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "dismissAllowingStateLoss", "Landroidx/fragment/app/FragmentManager;", "fm", "Lcom/tplink/libtprobotmapcommon/model/e;", "roomInfo", "Lcom/tplink/iot/robot/widget/RobotEditRoomInfoBottomFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "ud", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomNameAdapter;", "g", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomNameAdapter;", "mRoomNameAdapter", "i", "Lcom/tplink/libtprobotmapcommon/model/e;", "mOldEditRoomInfo", "k", "mEditRoomInfo", "o", "Lcom/tplink/iot/robot/widget/RobotEditRoomInfoBottomFragment$b;", "mEditRoomInfoListener", "<init>", "()V", "q", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotEditRoomInfoBottomFragment extends BaseBottomSheetFragment<FragmentRobotEditRoomInfoBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private RobotRoomNameAdapter mRoomNameAdapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RobotRoomInfo mOldEditRoomInfo;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private b mEditRoomInfoListener;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f48995p = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final RobotRoomInfo mEditRoomInfo = new RobotRoomInfo(null, null, null, 7, null);

    /* JADX INFO: renamed from: com.tplink.iot.robot.widget.RobotEditRoomInfoBottomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotEditRoomInfoBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotEditRoomInfoBottomFragment$a;", "", "Lcom/tplink/iot/robot/widget/RobotEditRoomInfoBottomFragment;", "a", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotEditRoomInfoBottomFragment a() {
            return new RobotEditRoomInfoBottomFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotEditRoomInfoBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotEditRoomInfoBottomFragment$b;", "", "Lcom/tplink/libtprobotmapcommon/model/e;", "roomInfo", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(RobotRoomInfo robotRoomInfo);
    }

    /* JADX INFO: compiled from: RobotEditRoomInfoBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/robot/widget/RobotEditRoomInfoBottomFragment$c", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomColorAdapter$a;", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;", "roomColor", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements RobotRoomColorAdapter.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentRobotEditRoomInfoBinding f48996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotEditRoomInfoBottomFragment f48997b;

        c(FragmentRobotEditRoomInfoBinding fragmentRobotEditRoomInfoBinding, RobotEditRoomInfoBottomFragment robotEditRoomInfoBottomFragment) {
            this.f48996a = fragmentRobotEditRoomInfoBinding;
            this.f48997b = robotEditRoomInfoBottomFragment;
        }

        @Override // com.tplink.iot.robot.mapmanage.adapter.RobotRoomColorAdapter.a
        public void a(RobotRoomColor roomColor) {
            kotlin.jvm.internal.j.h(roomColor, "roomColor");
            this.f48996a.f34195a.clearFocus();
            this.f48997b.sd();
            this.f48997b.mEditRoomInfo.d(roomColor);
            this.f48997b.kd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void kd() {
        /*
            r6 = this;
            androidx.databinding.ViewDataBinding r0 = r6.getMBinding()
            com.tplink.iot.databinding.FragmentRobotEditRoomInfoBinding r0 = (com.tplink.iot.databinding.FragmentRobotEditRoomInfoBinding) r0
            com.tplink.libtprobotmapcommon.model.e r1 = r6.mEditRoomInfo
            java.lang.String r1 = r1.getRoomName()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1d
            int r1 = r1.length()
            if (r1 <= 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r3
        L19:
            if (r1 != r2) goto L1d
            r1 = r2
            goto L1e
        L1d:
            r1 = r3
        L1e:
            if (r1 == 0) goto L48
            com.tplink.libtprobotmapcommon.model.e r1 = r6.mOldEditRoomInfo
            r4 = 0
            if (r1 == 0) goto L2a
            java.lang.String r1 = r1.getRoomName()
            goto L2b
        L2a:
            r1 = r4
        L2b:
            com.tplink.libtprobotmapcommon.model.e r5 = r6.mEditRoomInfo
            java.lang.String r5 = r5.getRoomName()
            boolean r1 = kotlin.jvm.internal.j.c(r1, r5)
            if (r1 == 0) goto L49
            com.tplink.libtprobotmapcommon.model.e r1 = r6.mOldEditRoomInfo
            if (r1 == 0) goto L3f
            com.tplink.libtprobotmapcommon.enumclass.RobotRoomColor r4 = r1.getRoomColor()
        L3f:
            com.tplink.libtprobotmapcommon.model.e r1 = r6.mEditRoomInfo
            com.tplink.libtprobotmapcommon.enumclass.RobotRoomColor r1 = r1.getRoomColor()
            if (r4 == r1) goto L48
            goto L49
        L48:
            r2 = r3
        L49:
            android.widget.TextView r0 = r0.f34200f
            r0.setEnabled(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.widget.RobotEditRoomInfoBottomFragment.kd():void");
    }

    private final List<String> pd() {
        ArrayList arrayList = new ArrayList();
        List<String> listRd = rd();
        if (listRd != null) {
            arrayList.addAll(listRd);
        }
        List<String> listQd = qd();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listQd) {
            String str = (String) obj;
            boolean z11 = true;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (kotlin.jvm.internal.j.c((String) it.next(), str)) {
                        z11 = false;
                        break;
                    }
                }
            }
            if (z11) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private final List<String> qd() {
        String[] stringArray = getResources().getStringArray(R.array.robot_room_name_pre);
        kotlin.jvm.internal.j.g(stringArray, "resources.getStringArray…rray.robot_room_name_pre)");
        return kotlin.collections.m.N(stringArray);
    }

    private final List<String> rd() {
        List<RoomInfo> rooms;
        FamilyInfo familyInfoI1 = ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).i1();
        if (familyInfoI1 == null || (rooms = familyInfoI1.getRooms()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = rooms.iterator();
        while (it.hasNext()) {
            String name = ((RoomInfo) it.next()).getName();
            if (name != null) {
                arrayList.add(name);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sd() {
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(requireActivity().getWindow().getDecorView().getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(FlowTagLayout this_run, FragmentRobotEditRoomInfoBinding this_run$1, String str) {
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        kotlin.jvm.internal.j.h(this_run$1, "$this_run$1");
        this_run.c();
        DrawableEditText drawableEditText = this_run$1.f34195a;
        drawableEditText.setText(str);
        drawableEditText.requestFocus();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f48995p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
        sd();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_edit_room_info;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).skipCollapsed(true).cancelable(false).hideable(false).draggable(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        final FragmentRobotEditRoomInfoBinding mBinding = getMBinding();
        mBinding.d(this);
        RecyclerView recyclerView = mBinding.f34198d;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 3));
        Context context = recyclerView.getContext();
        kotlin.jvm.internal.j.g(context, "context");
        RobotRoomNameAdapter robotRoomNameAdapter = new RobotRoomNameAdapter(context);
        this.mRoomNameAdapter = robotRoomNameAdapter;
        recyclerView.setAdapter(robotRoomNameAdapter);
        RecyclerView recyclerView2 = mBinding.f34197c;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView2.getContext(), 5);
        gridLayoutManager.setOrientation(1);
        recyclerView2.setLayoutManager(gridLayoutManager);
        Context context2 = recyclerView2.getContext();
        kotlin.jvm.internal.j.g(context2, "context");
        RobotRoomColorAdapter robotRoomColorAdapter = new RobotRoomColorAdapter(context2);
        robotRoomColorAdapter.t(this.mEditRoomInfo.getRoomColor());
        robotRoomColorAdapter.s(new c(mBinding, this));
        recyclerView2.setAdapter(robotRoomColorAdapter);
        DrawableEditText drawableEditText = mBinding.f34195a;
        String roomName = this.mEditRoomInfo.getRoomName();
        if (roomName == null) {
            roomName = "";
        }
        drawableEditText.setText(roomName);
        drawableEditText.f(new d(mBinding, this));
        final FlowTagLayout flowTagLayout = mBinding.f34196b;
        flowTagLayout.setFlowTagLayout(pd(), new FlowTagLayout.c() { // from class: com.tplink.iot.robot.widget.l
            @Override // com.tplink.iot.widget.FlowTagLayout.c
            public final void gc(String str) {
                RobotEditRoomInfoBottomFragment.td(flowTagLayout, mBinding, str);
            }
        });
        kd();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_robot_edit_partition_info_cancel) {
            dismissAllowingStateLoss();
        } else {
            if (numValueOf == null || numValueOf.intValue() != R.id.tv_robot_edit_partition_info_done || (bVar = this.mEditRoomInfoListener) == null) {
                return;
            }
            bVar.a(this.mEditRoomInfo);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void ud(FragmentManager fm2, RobotRoomInfo roomInfo, b listener) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        kotlin.jvm.internal.j.h(roomInfo, "roomInfo");
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mOldEditRoomInfo = roomInfo;
        RobotRoomInfo robotRoomInfo = this.mEditRoomInfo;
        robotRoomInfo.e(roomInfo.getRoomId());
        robotRoomInfo.f(roomInfo.getRoomName());
        RobotRoomColor roomColor = roomInfo.getRoomColor();
        if (roomColor == null) {
            roomColor = robotRoomInfo.getRoomColor();
        }
        robotRoomInfo.d(roomColor);
        this.mEditRoomInfoListener = listener;
        showSingle(fm2);
    }

    /* JADX INFO: compiled from: RobotEditRoomInfoBottomFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/robot/widget/RobotEditRoomInfoBottomFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentRobotEditRoomInfoBinding f48998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotEditRoomInfoBottomFragment f48999b;

        d(FragmentRobotEditRoomInfoBinding fragmentRobotEditRoomInfoBinding, RobotEditRoomInfoBottomFragment robotEditRoomInfoBottomFragment) {
            this.f48998a = fragmentRobotEditRoomInfoBinding;
            this.f48999b = robotEditRoomInfoBottomFragment;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.f48999b.mEditRoomInfo.f(this.f48998a.f34195a.getText().toString());
            this.f48999b.kd();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
