package com.tplink.hellotp.features.device.schedule.builder.camera;

import android.os.Bundle;
import android.view.View;
import com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment;
import com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.SchedulePatrolActionView;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import oe.a;
import u7.i;

/* JADX INFO: compiled from: CameraPatrolScheduleBuilderFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u0014\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0014J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/camera/CameraPatrolScheduleBuilderFragment;", "Lcom/tplink/hellotp/features/device/schedule/builder/base/AbstractScheduleBuilderFragment;", "Loe/a;", "", "de", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onViewCreated", "", "me", "Lcom/tplinkra/iot/devices/common/Action;", "le", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/SchedulePatrolActionView;", "B", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/SchedulePatrolActionView;", "patrolActionView", "<init>", "()V", "I", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPatrolScheduleBuilderFragment extends AbstractScheduleBuilderFragment<CameraPatrolScheduleBuilderFragment, a<CameraPatrolScheduleBuilderFragment>> {

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private SchedulePatrolActionView patrolActionView;
    public Map<Integer, View> H = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.builder.camera.CameraPatrolScheduleBuilderFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraPatrolScheduleBuilderFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/camera/CameraPatrolScheduleBuilderFragment$a;", "", "Landroid/os/Bundle;", "args", "Lcom/tplink/hellotp/features/device/schedule/builder/camera/CameraPatrolScheduleBuilderFragment;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final CameraPatrolScheduleBuilderFragment a(Bundle args) {
            j.h(args, "args");
            CameraPatrolScheduleBuilderFragment cameraPatrolScheduleBuilderFragment = new CameraPatrolScheduleBuilderFragment();
            cameraPatrolScheduleBuilderFragment.setArguments(args);
            return cameraPatrolScheduleBuilderFragment;
        }

        private Companion() {
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment
    public void _$_clearFindViewByIdCache() {
        this.H.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.H;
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

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment
    protected int de() {
        return u7.j.fragment_kc_patrol_schedule_builder;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment
    public Action le() {
        Action selectedAction;
        SchedulePatrolActionView schedulePatrolActionView = this.patrolActionView;
        return (schedulePatrolActionView == null || (selectedAction = schedulePatrolActionView.getSelectedAction()) == null) ? Action.PATROL_OFF : selectedAction;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment
    public String me() {
        String actionForAnalytics;
        SchedulePatrolActionView schedulePatrolActionView = this.patrolActionView;
        return (schedulePatrolActionView == null || (actionForAnalytics = schedulePatrolActionView.getActionForAnalytics()) == null) ? "" : actionForAnalytics;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        SchedulePatrolActionView schedulePatrolActionView;
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        this.patrolActionView = (SchedulePatrolActionView) _$_findCachedViewById(i.schedule_patrol_action_view);
        DeviceContext deviceContext = getDeviceContext();
        if (deviceContext == null || (schedulePatrolActionView = this.patrolActionView) == null) {
            return;
        }
        schedulePatrolActionView.d(deviceContext, getSchedule());
    }
}
