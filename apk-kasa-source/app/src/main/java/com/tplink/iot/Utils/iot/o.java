package com.tplink.iot.Utils.iot;

import com.tplink.kasa_android.R;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: ControlComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/iot/Utils/iot/o;", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<Integer, ControlComponent> f23508b;

    /* JADX INFO: renamed from: com.tplink.iot.Utils.iot.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ControlComponent.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR3\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/Utils/iot/o$a;", "", "Ljava/util/HashMap;", "", "Lcom/tplink/iot/Utils/iot/p;", "Lkotlin/collections/HashMap;", "componentMap", "Ljava/util/HashMap;", "a", "()Ljava/util/HashMap;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final HashMap<Integer, ControlComponent> a() {
            return o.f23508b;
        }

        private Companion() {
        }
    }

    static {
        HashMap<Integer, ControlComponent> map = new HashMap<>();
        f23508b = map;
        map.put(0, new ControlComponent(0, R.string.video_control_talk, 2131235961, null, 8, null));
        map.put(1, new ControlComponent(1, R.string.video_control_voice_call, 2131232278, null, 8, null));
        map.put(2, new ControlComponent(2, R.string.video_control_tilt_control, 2131232704, null, 8, null));
        map.put(3, new ControlComponent(3, R.string.video_control_privacy_mode, 2131235195, null, 8, null));
        map.put(4, new ControlComponent(4, R.string.camera_alarm_sound_siren, 2131231816, null, 8, null));
        map.put(5, new ControlComponent(5, R.string.video_control_playback_and_memory, 2131235074, null, 8, null));
        map.put(9, new ControlComponent(9, R.string.tapo_care, R.mipmap.tapocare, null, 8, null));
        map.put(10, new ControlComponent(10, R.string.live_detection_rect_open, 2131232753, null, 8, null));
        map.put(11, new ControlComponent(11, R.string.quick_response, R.mipmap.icon_quick_response, null, 8, null));
    }
}
