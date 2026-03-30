package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers;

import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.devicefilterpicker.listpicker.DeviceFilterPickerFragment;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.TimeRangeFilterPickerFragment;
import com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.videoclassificationpicker.listpicker.VideoClassificationPickerFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ActivityCenterFilterFragmentResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/b;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ActivityCenterFilterFragmentResolver.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/b$a;", "", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/e;", "filterPickerViewModel", "Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/d;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final d a(e filterPickerViewModel) {
            j.h(filterPickerViewModel, "filterPickerViewModel");
            if (filterPickerViewModel instanceof t9.a) {
                return DeviceFilterPickerFragment.INSTANCE.a((t9.a) filterPickerViewModel);
            }
            if (filterPickerViewModel instanceof com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.e) {
                return TimeRangeFilterPickerFragment.INSTANCE.a((com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker.e) filterPickerViewModel);
            }
            if (filterPickerViewModel instanceof w9.a) {
                return VideoClassificationPickerFragment.INSTANCE.b((w9.a) filterPickerViewModel);
            }
            return null;
        }

        private Companion() {
        }
    }
}
