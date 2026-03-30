package com.tplink.hellotp.features.device.schedule.list;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.schedule.builder.base.DeviceScheduleBuilderActivity;
import com.tplink.hellotp.features.device.schedule.builder.camera.CameraAddScheduleBottomSheet;
import com.tplink.hellotp.features.device.schedule.builder.ui.a;
import com.tplink.hellotp.features.device.schedule.list.f;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.events.EventConstants;
import en.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.j;
import re.DeviceScheduleListViewModel;
import u7.h;
import u7.p;
import x7.i;
import yn.c;

/* JADX INFO: compiled from: DeviceScheduleListFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000§\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\t*\u0001W\u0018\u0000 ]2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u00042\u00020\u00052\u00020\u0006:\u0001^B\u0007¢\u0006\u0004\b[\u0010\\J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J\u001e\u0010\u001a\u001a\u00020\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\u0018\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\u0014\u0010\"\u001a\u00020\n2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030 H\u0016J\u0018\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\u0010\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u001dH\u0016J\u0010\u0010(\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u001dH\u0016J$\u0010,\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010+\u001a\u0004\u0018\u00010\u0010H\u0016J$\u0010-\u001a\u00020\u001d2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010+\u001a\u0004\u0018\u00010\u0010H\u0016J\"\u00102\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00182\b\u00101\u001a\u0004\u0018\u000100H\u0016J\b\u00103\u001a\u00020\nH\u0002J\b\u00104\u001a\u00020\nH\u0002J\b\u00105\u001a\u00020\nH\u0002J\u0010\u00106\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\u0012\u00107\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\u0018H\u0002J\b\u00108\u001a\u00020\nH\u0002R\u0018\u0010;\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010Q\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010PR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006_"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleListFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/device/schedule/list/c;", "Lcom/tplink/hellotp/features/device/schedule/list/b;", "Len/a$d;", "Len/a$e;", "Lre/b;", "Wd", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "ze", "", "Lcom/tplinkra/iot/devices/common/Schedule;", "scheduleList", "", "fwVersion", "r5", "position", "m6", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "t1", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "k0", "Lre/c;", "vm", "a8", "show", "Pd", "A7", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "v", "W9", "r6", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "de", "ce", "ne", "le", "me", "Sd", "i", "Landroidx/recyclerview/widget/RecyclerView;", "scheduleRecyclerView", "Landroid/widget/ImageView;", "k", "Landroid/widget/ImageView;", "emptyBackgroundImage", "Lcom/tplinkra/iot/devices/DeviceContext;", "o", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleListAdapter;", "p", "Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleListAdapter;", "scheduleListAdapter", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "q", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "swipeContainer", "r", "I", "scheduleFWVersion", "s", "Z", "isScheduledForNextDay", "isPatrolModeMinViewpointErrorShown", "Lcom/tplink/hellotp/ui/titlebar/TitleBarView;", "w", "Lcom/tplink/hellotp/ui/titlebar/TitleBarView;", "titleBarView", "com/tplink/hellotp/features/device/schedule/list/DeviceScheduleListFragment$b", "x", "Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleListFragment$b;", "cameraBottomSheetListener", "<init>", "()V", "z", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceScheduleListFragment extends AbstractMvpFragment<com.tplink.hellotp.features.device.schedule.list.c, com.tplink.hellotp.features.device.schedule.list.b> implements com.tplink.hellotp.features.device.schedule.list.c, a.d, a.e, re.b {
    private static final String A;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RecyclerView scheduleRecyclerView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ImageView emptyBackgroundImage;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private DeviceScheduleListAdapter scheduleListAdapter;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private SwipeRefreshLayout swipeContainer;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean isScheduledForNextDay;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean isPatrolModeMinViewpointErrorShown;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private TitleBarView titleBarView;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f15695y = new LinkedHashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int scheduleFWVersion = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final b cameraBottomSheetListener = new b();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.list.DeviceScheduleListFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceScheduleListFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleListFragment$a;", "", "", "deviceId", "Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleListFragment;", "a", "EXTRA_KEY_DEVICE_ID", "Ljava/lang/String;", "EXTRA_KEY_UPDATED_IS_DELETED", "EXTRA_KEY_UPDATED_SCHEDULE", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final DeviceScheduleListFragment a(String deviceId) {
            j.h(deviceId, "deviceId");
            DeviceScheduleListFragment deviceScheduleListFragment = new DeviceScheduleListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceId);
            deviceScheduleListFragment.setArguments(bundle);
            return deviceScheduleListFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DeviceScheduleListFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/hellotp/features/device/schedule/list/DeviceScheduleListFragment$b", "Lcom/tplink/hellotp/features/device/schedule/builder/camera/CameraAddScheduleBottomSheet$b;", "Lpf0/j;", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements CameraAddScheduleBottomSheet.b {
        b() {
        }

        @Override // com.tplink.hellotp.features.device.schedule.builder.camera.CameraAddScheduleBottomSheet.b
        public void a() {
            DeviceScheduleListFragment.this.startActivityForResult(DeviceScheduleBuilderActivity.th(DeviceScheduleListFragment.this.getActivity(), DeviceScheduleListFragment.this.deviceContext, Action.OFF, Integer.valueOf(DeviceScheduleListFragment.this.scheduleFWVersion)), DeviceScheduleBuilderActivity.f15501r);
        }

        @Override // com.tplink.hellotp.features.device.schedule.builder.camera.CameraAddScheduleBottomSheet.b
        public void b() {
            DeviceScheduleListFragment.this.startActivityForResult(DeviceScheduleBuilderActivity.th(DeviceScheduleListFragment.this.getActivity(), DeviceScheduleListFragment.this.deviceContext, Action.PATROL_OFF, Integer.valueOf(DeviceScheduleListFragment.this.scheduleFWVersion)), DeviceScheduleBuilderActivity.f15501r);
        }
    }

    /* JADX INFO: compiled from: DeviceScheduleListFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/device/schedule/list/DeviceScheduleListFragment$c", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements c.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f15698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f15699c;

        c(int i11, DeviceContext deviceContext) {
            this.f15698b = i11;
            this.f15699c = deviceContext;
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            DeviceScheduleListViewModel deviceScheduleListViewModelM;
            Schedule schedule;
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            DeviceScheduleListAdapter deviceScheduleListAdapter = DeviceScheduleListFragment.this.scheduleListAdapter;
            if (deviceScheduleListAdapter != null && (deviceScheduleListViewModelM = deviceScheduleListAdapter.m(this.f15698b)) != null && (schedule = deviceScheduleListViewModelM.getSchedule()) != null) {
                DeviceScheduleListFragment deviceScheduleListFragment = DeviceScheduleListFragment.this;
                DeviceContext deviceContext = this.f15699c;
                int i12 = this.f15698b;
                com.tplink.hellotp.features.device.schedule.list.b bVar = (com.tplink.hellotp.features.device.schedule.list.b) ((AbstractMvpFragment) deviceScheduleListFragment).f22611g;
                if (bVar != null) {
                    bVar.I5(deviceContext, schedule, i12, "deleteScheduledEvent");
                }
                deviceScheduleListFragment.A7(true);
            }
            snackbarDialogStyle.f();
        }
    }

    /* JADX INFO: compiled from: DeviceScheduleListFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/hellotp/features/device/schedule/list/DeviceScheduleListFragment$d", "Lyn/c$b;", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements c.b {
        d() {
        }

        @Override // yn.c.b
        public void a(View view, yn.c snackbarDialogStyle, int i11) {
            j.h(view, "view");
            j.h(snackbarDialogStyle, "snackbarDialogStyle");
            snackbarDialogStyle.f();
        }
    }

    static {
        String simpleName = DeviceScheduleListFragment.class.getSimpleName();
        j.g(simpleName, "DeviceScheduleListFragment::class.java.simpleName");
        A = simpleName;
    }

    private final void Sd() {
        f.Companion companion = f.INSTANCE;
        DeviceContext deviceContext = this.deviceContext;
        DeviceScheduleListAdapter deviceScheduleListAdapter = this.scheduleListAdapter;
        if (companion.e(deviceContext, deviceScheduleListAdapter != null ? deviceScheduleListAdapter.getItemCount() : 0)) {
            int iH = companion.h(this.deviceContext);
            View view = getView();
            if (view != null) {
                Snackbar.make(view, iH, 0).show();
                return;
            }
        }
        if (!td0.b.m(this.deviceContext, "traits.devices.PatrolMode")) {
            startActivityForResult(DeviceScheduleBuilderActivity.th(getActivity(), this.deviceContext, Action.OFF, Integer.valueOf(this.scheduleFWVersion)), DeviceScheduleBuilderActivity.f15501r);
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            CameraAddScheduleBottomSheet.Companion companion2 = CameraAddScheduleBottomSheet.INSTANCE;
            CameraAddScheduleBottomSheet cameraAddScheduleBottomSheetB = companion2.b();
            cameraAddScheduleBottomSheetB.Wc(this.cameraBottomSheetListener);
            cameraAddScheduleBottomSheetB.show(fragmentManager, companion2.a());
        }
    }

    private final void ce() {
        String string;
        AppManager appManagerC;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("EXTRA_KEY_DEVICE_ID")) == null || TextUtils.isEmpty(string)) {
            return;
        }
        i iVarU = i.u();
        this.deviceContext = (iVarU == null || (appManagerC = iVarU.c()) == null) ? null : appManagerC.z(string);
    }

    private final void de() {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            A7(true);
            com.tplink.hellotp.features.device.schedule.list.b bVar = (com.tplink.hellotp.features.device.schedule.list.b) this.f22611g;
            if (bVar != null) {
                bVar.q(deviceContext);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(DeviceScheduleListFragment this$0) {
        com.tplink.hellotp.features.device.schedule.list.b bVar;
        j.h(this$0, "this$0");
        DeviceContext deviceContext = this$0.deviceContext;
        if (deviceContext == null || (bVar = (com.tplink.hellotp.features.device.schedule.list.b) this$0.f22611g) == null) {
            return;
        }
        bVar.q(deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(DeviceScheduleListFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Sd();
    }

    private final void le(int i11) {
        List<DeviceScheduleListViewModel> listN;
        try {
            DeviceScheduleListAdapter deviceScheduleListAdapter = this.scheduleListAdapter;
            if (deviceScheduleListAdapter != null) {
                deviceScheduleListAdapter.q(i11);
            }
            DeviceScheduleListAdapter deviceScheduleListAdapter2 = this.scheduleListAdapter;
            boolean z11 = false;
            if (deviceScheduleListAdapter2 != null && (listN = deviceScheduleListAdapter2.n()) != null && listN.isEmpty()) {
                z11 = true;
            }
            if (z11) {
                ne();
            }
        } catch (IndexOutOfBoundsException e11) {
            r.b(A, e11.getMessage());
        }
    }

    private final void me(int i11) {
        DeviceContext deviceContext;
        View view = getView();
        if (view == null || (deviceContext = this.deviceContext) == null) {
            return;
        }
        String string = getResources().getString(p.event_delete_schedule);
        j.g(string, "resources.getString(R.st…ng.event_delete_schedule)");
        String string2 = getResources().getString(p.button_delete);
        j.g(string2, "resources.getString(R.string.button_delete)");
        new yn.c(string, string2, getResources().getString(p.button_cancel), u7.j.layout_snackbar_dialog_negative_style).i(new c(i11, deviceContext)).j(new d()).c(view).g();
    }

    private final void ne() {
        ((FrameLayout) _$_findCachedViewById(u7.i.empty_view_layout)).setVisibility(0);
        RecyclerView recyclerView = this.scheduleRecyclerView;
        if (recyclerView == null) {
            return;
        }
        recyclerView.setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.c
    public void A7(boolean z11) {
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG", true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG");
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.c
    public void Pd(boolean z11) {
        if (z11) {
            return;
        }
        SwipeRefreshLayout swipeRefreshLayout = this.swipeContainer;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        A7(false);
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        DeviceScheduleListViewModel deviceScheduleListViewModelM;
        DeviceScheduleListAdapter deviceScheduleListAdapter = this.scheduleListAdapter;
        Schedule schedule = (deviceScheduleListAdapter == null || (deviceScheduleListViewModelM = deviceScheduleListAdapter.m(i11)) == null) ? null : deviceScheduleListViewModelM.getSchedule();
        startActivityForResult(DeviceScheduleBuilderActivity.uh(getActivity(), this.deviceContext, schedule, schedule != null ? schedule.getAction() : null, Integer.valueOf(this.scheduleFWVersion)), DeviceScheduleBuilderActivity.f15501r);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Wd, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.schedule.list.b i1() {
        com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository = (com.tplink.hellotp.data.lightingeffects.b) i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class);
        com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor = (com.tplink.hellotp.domain.device.camera.preset.a) i.u().h().get(com.tplink.hellotp.domain.device.camera.preset.a.class);
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        j.g(lightingEffectsRepository, "lightingEffectsRepository");
        j.g(getCameraPresetsInteractor, "getCameraPresetsInteractor");
        return new DeviceScheduleListPresenter(aVarS, lightingEffectsRepository, getCameraPresetsInteractor);
    }

    public void _$_clearFindViewByIdCache() {
        this.f15695y.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f15695y;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // re.b
    public void a8(DeviceScheduleListViewModel vm2, boolean z11) {
        List<DeviceScheduleListViewModel> listN;
        j.h(vm2, "vm");
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            DeviceScheduleListAdapter deviceScheduleListAdapter = this.scheduleListAdapter;
            Integer numValueOf = (deviceScheduleListAdapter == null || (listN = deviceScheduleListAdapter.n()) == null) ? null : Integer.valueOf(listN.indexOf(vm2));
            if (numValueOf != null) {
                numValueOf.intValue();
                Context it = getContext();
                if (it != null) {
                    a.Companion companion = com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE;
                    Schedule schedule = vm2.getSchedule();
                    j.g(it, "it");
                    Pair<Schedule, Boolean> pairN = companion.n(schedule, it);
                    this.isScheduledForNextDay = pairN.getSecond().booleanValue();
                    ((com.tplink.hellotp.features.device.schedule.list.b) this.f22611g).T(deviceContext, pairN.getFirst(), numValueOf.intValue(), z11);
                }
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.c
    public void k0(IOTResponse<?> iotResponse) {
        String str;
        j.h(iotResponse, "iotResponse");
        View view = getView();
        if (view != null) {
            String msg = iotResponse.getMsg();
            if (msg == null) {
                msg = getResources().getString(p.error_try_again_later);
                str = "resources.getString(R.st…ng.error_try_again_later)";
            } else {
                str = "iotResponse.msg?: resour…ng.error_try_again_later)";
            }
            j.g(msg, str);
            a.Companion companion = com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE;
            if (companion.h(iotResponse)) {
                msg = getResources().getString(p.alert_device_unreachable_title);
                j.g(msg, "resources.getString(R.st…device_unreachable_title)");
            }
            DeviceContext deviceContext = this.deviceContext;
            if (deviceContext != null) {
                Integer errorCode = iotResponse.getErrorCode();
                int iL = companion.l(deviceContext);
                if (errorCode != null && errorCode.intValue() == iL) {
                    String string = getResources().getString(p.error_event_conflict_with_another_one_6_2_sdp52);
                    j.g(string, "resources.getString(R.st…th_another_one_6_2_sdp52)");
                    msg = string;
                }
            }
            Snackbar.make(view, msg, -1).show();
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.c
    public void m6(int i11) {
        le(i11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        DeviceScheduleListViewModel deviceScheduleListViewModelM;
        super.onActivityResult(i11, i12, intent);
        if (DeviceScheduleBuilderActivity.f15501r == i11 && -1 == i12 && intent != null && intent.hasExtra("EXTRA_KEY_UPDATED_SCHEDULE")) {
            Bundle extras = intent.getExtras();
            String string = extras != null ? extras.getString("EXTRA_KEY_UPDATED_SCHEDULE") : null;
            Bundle extras2 = intent.getExtras();
            Boolean boolValueOf = extras2 != null ? Boolean.valueOf(extras2.getBoolean("EXTRA_KEY_UPDATED_IS_DELETED")) : null;
            Schedule schedule = (Schedule) JsonUtils.c(string, Schedule.class);
            DeviceScheduleListAdapter deviceScheduleListAdapter = this.scheduleListAdapter;
            int itemCount = deviceScheduleListAdapter != null ? deviceScheduleListAdapter.getItemCount() : 0;
            for (int i13 = 0; i13 < itemCount; i13++) {
                DeviceScheduleListAdapter deviceScheduleListAdapter2 = this.scheduleListAdapter;
                Schedule schedule2 = (deviceScheduleListAdapter2 == null || (deviceScheduleListViewModelM = deviceScheduleListAdapter2.m(i13)) == null) ? null : deviceScheduleListViewModelM.getSchedule();
                if (j.c(schedule2 != null ? schedule2.getId() : null, schedule.getId()) && j.c(boolValueOf, Boolean.TRUE)) {
                    le(i13);
                    return;
                }
            }
            DeviceContext deviceContext = this.deviceContext;
            if (deviceContext != null) {
                A7(true);
                com.tplink.hellotp.features.device.schedule.list.b bVar = (com.tplink.hellotp.features.device.schedule.list.b) this.f22611g;
                if (bVar != null) {
                    bVar.q(deviceContext);
                }
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ce();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_device_schedule_list, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(u7.i.schedule_item_list);
        this.scheduleRecyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new DividerItemDecoration(getContext(), 1, h.list_divider_with_margin_20));
        }
        DeviceScheduleListAdapter deviceScheduleListAdapter = new DeviceScheduleListAdapter(new ArrayList(), this);
        this.scheduleListAdapter = deviceScheduleListAdapter;
        RecyclerView recyclerView2 = this.scheduleRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(deviceScheduleListAdapter);
        }
        RecyclerView recyclerView3 = this.scheduleRecyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
        }
        en.a.f(this.scheduleRecyclerView).g(this);
        en.a.f(this.scheduleRecyclerView).h(this);
        AppSVGImageView appSVGImageView = (AppSVGImageView) _$_findCachedViewById(u7.i.image_background);
        this.emptyBackgroundImage = appSVGImageView;
        if (appSVGImageView != null) {
            appSVGImageView.setImageDrawable(getResources().getDrawable(h.ic_schedule_empty));
        }
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) _$_findCachedViewById(u7.i.container_swipe);
        this.swipeContainer = swipeRefreshLayout;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setColorSchemeResources(u7.f.spinning_phase1, u7.f.spinning_phase2, u7.f.spinning_phase3);
        }
        SwipeRefreshLayout swipeRefreshLayout2 = this.swipeContainer;
        if (swipeRefreshLayout2 != null) {
            swipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.tplink.hellotp.features.device.schedule.list.d
                @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    DeviceScheduleListFragment.fe(this.f15727a);
                }
            });
        }
        TitleBarView titleBarView = (TitleBarView) view.findViewById(u7.i.titleBarView);
        this.titleBarView = titleBarView;
        if (titleBarView != null) {
            titleBarView.settitleIconDescription(getString(p.talkback_back_previous_page), getString(p.talkback_add_schedule));
        }
        ((ImageView) _$_findCachedViewById(u7.i.image_nav_action_icon)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.schedule.list.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DeviceScheduleListFragment.je(this.f15728a, view2);
            }
        });
        de();
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.c
    public void r5(List<? extends Schedule> scheduleList, int i11) {
        j.h(scheduleList, "scheduleList");
        List<DeviceScheduleListViewModel> listB = f.INSTANCE.b(scheduleList, this.deviceContext);
        this.scheduleFWVersion = i11;
        if (listB.isEmpty()) {
            ne();
            return;
        }
        RecyclerView recyclerView = this.scheduleRecyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        ((FrameLayout) _$_findCachedViewById(u7.i.empty_view_layout)).setVisibility(8);
        DeviceScheduleListAdapter deviceScheduleListAdapter = this.scheduleListAdapter;
        if (deviceScheduleListAdapter != null) {
            deviceScheduleListAdapter.r(listB);
        }
        DeviceScheduleListAdapter deviceScheduleListAdapter2 = this.scheduleListAdapter;
        if (deviceScheduleListAdapter2 != null) {
            deviceScheduleListAdapter2.notifyDataSetChanged();
        }
    }

    @Override // en.a.e
    public boolean r6(RecyclerView recyclerView, int position, View v11) {
        me(position);
        return true;
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.c
    public void t1(int i11, boolean z11) {
        View view;
        DeviceScheduleListAdapter deviceScheduleListAdapter = this.scheduleListAdapter;
        if (deviceScheduleListAdapter != null) {
            deviceScheduleListAdapter.s(i11, z11);
        }
        if (this.isScheduledForNextDay && z11 && (view = getView()) != null) {
            Snackbar.make(view, p.schedule_for_next_day_msg, 0).show();
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.c
    public void ze() {
        if (this.isPatrolModeMinViewpointErrorShown) {
            return;
        }
        this.isPatrolModeMinViewpointErrorShown = true;
        View view = getView();
        if (view != null) {
            Snackbar.make(view, getString(p.minimum_2_viewpoints_required), 8000).show();
        }
    }
}
