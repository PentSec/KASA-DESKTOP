package com.tplink.libtpnetwork.IoTNetwork.bean.sub.common;

import com.tplink.libiotcloud.bean.cloudvideo.EventType;
import com.tplinkra.iot.events.EventConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;

/* JADX INFO: compiled from: TriggerLogs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Retention(RetentionPolicy.RUNTIME)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0086\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLogEvent;", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public @interface TriggerLogEvent {
    public static final String CLOSE = "close";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String DOUBLE_CLICK = "doubleClick";
    public static final String KEEP_OPEN = "keepOpen";
    public static final String LOW_BATTERY = "lowBattery";
    public static final String MOTION = "motion";
    public static final String OPEN = "open";
    public static final String ROTATION = "rotation";
    public static final String SINGLE_CLICK = "singleClick";
    public static final String WATER_DRY = "waterDry";
    public static final String WATER_LEAK = "waterLeak";

    /* JADX INFO: compiled from: TriggerLogs.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLogEvent$Companion;", "", "()V", EventConstants.Device.NAME_CLOSE, "", EventConstants.Device.NAME_DOUBLE_CLICK, "KEEP_OPEN", "LOW_BATTERY", EventType.MOTION, EventConstants.Device.NAME_OPEN, "ROTATION", "SINGLE_CLICK", "WATER_DRY", "WATER_LEAK", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String CLOSE = "close";
        public static final String DOUBLE_CLICK = "doubleClick";
        public static final String KEEP_OPEN = "keepOpen";
        public static final String LOW_BATTERY = "lowBattery";
        public static final String MOTION = "motion";
        public static final String OPEN = "open";
        public static final String ROTATION = "rotation";
        public static final String SINGLE_CLICK = "singleClick";
        public static final String WATER_DRY = "waterDry";
        public static final String WATER_LEAK = "waterLeak";

        private Companion() {
        }
    }
}
