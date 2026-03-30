package com.tplink.hellotp.features.device.schedule.builder.dimmer;

import android.os.Bundle;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.device.schedule.builder.light.AbstractLightScheduleBuilderFragment;
import com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleDimmerActionView;
import com.tplinkra.iot.devices.common.Action;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import oe.a;
import u7.i;

/* JADX INFO: compiled from: SmartDimmerScheduleBuilderFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\u0014\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\f\u001a\u00020\u000bH\u0016R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/dimmer/SmartDimmerScheduleBuilderFragment;", "Lcom/tplink/hellotp/features/device/schedule/builder/light/AbstractLightScheduleBuilderFragment;", "Loe/a;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onViewCreated", "", "de", "Lcom/tplinkra/iot/devices/common/Action;", "le", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleDimmerActionView;", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleDimmerActionView;", "dimmerActionView", "<init>", "()V", "Y", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartDimmerScheduleBuilderFragment extends AbstractLightScheduleBuilderFragment<SmartDimmerScheduleBuilderFragment, a<SmartDimmerScheduleBuilderFragment>> {

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private ScheduleDimmerActionView dimmerActionView;
    public Map<Integer, View> X = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartDimmerScheduleBuilderFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/dimmer/SmartDimmerScheduleBuilderFragment$a;", "", "Landroid/os/Bundle;", "args", "Lcom/tplink/hellotp/features/device/schedule/builder/dimmer/SmartDimmerScheduleBuilderFragment;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SmartDimmerScheduleBuilderFragment a(Bundle args) {
            j.h(args, "args");
            SmartDimmerScheduleBuilderFragment smartDimmerScheduleBuilderFragment = new SmartDimmerScheduleBuilderFragment();
            smartDimmerScheduleBuilderFragment.setArguments(args);
            return smartDimmerScheduleBuilderFragment;
        }

        private Companion() {
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.light.AbstractLightScheduleBuilderFragment, com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment
    public void _$_clearFindViewByIdCache() {
        this.X.clear();
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.light.AbstractLightScheduleBuilderFragment
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.X;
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
        return u7.j.fragment_smart_dimmer_schedule_builder;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.light.AbstractLightScheduleBuilderFragment, com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment
    public Action le() {
        Action selectedAction;
        ScheduleDimmerActionView scheduleDimmerActionView = this.dimmerActionView;
        return (scheduleDimmerActionView == null || (selectedAction = scheduleDimmerActionView.getSelectedAction()) == null) ? Action.OFF : selectedAction;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.light.AbstractLightScheduleBuilderFragment, com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.light.AbstractLightScheduleBuilderFragment, com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        this.dimmerActionView = (ScheduleDimmerActionView) _$_findCachedViewById(i.schedule_light_action_view);
    }
}
