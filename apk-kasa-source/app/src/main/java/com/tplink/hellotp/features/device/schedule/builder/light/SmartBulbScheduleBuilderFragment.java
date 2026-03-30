package com.tplink.hellotp.features.device.schedule.builder.light;

import android.os.Bundle;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartBulbScheduleBuilderFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00072\u0014\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0004\u001a\u00020\u0003H\u0014¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/light/SmartBulbScheduleBuilderFragment;", "Lcom/tplink/hellotp/features/device/schedule/builder/light/AbstractLightScheduleBuilderFragment;", "Loe/a;", "", "de", "<init>", "()V", "X", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class SmartBulbScheduleBuilderFragment extends AbstractLightScheduleBuilderFragment<SmartBulbScheduleBuilderFragment, oe.a<SmartBulbScheduleBuilderFragment>> {

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> W = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.builder.light.SmartBulbScheduleBuilderFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartBulbScheduleBuilderFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/light/SmartBulbScheduleBuilderFragment$a;", "", "Landroid/os/Bundle;", "args", "Lcom/tplink/hellotp/features/device/schedule/builder/light/SmartBulbScheduleBuilderFragment;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SmartBulbScheduleBuilderFragment a(Bundle args) {
            j.h(args, "args");
            SmartBulbScheduleBuilderFragment smartBulbScheduleBuilderFragment = new SmartBulbScheduleBuilderFragment();
            smartBulbScheduleBuilderFragment.setArguments(args);
            return smartBulbScheduleBuilderFragment;
        }

        private Companion() {
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.light.AbstractLightScheduleBuilderFragment, com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment
    public void _$_clearFindViewByIdCache() {
        this.W.clear();
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.light.AbstractLightScheduleBuilderFragment
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.W;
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
        return u7.j.fragment_smart_bulb_schedule_builder;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.light.AbstractLightScheduleBuilderFragment, com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
