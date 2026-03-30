package com.tplink.hellotp.features.device.detail.camera.cvr;

import java.util.List;
import kotlin.Metadata;
import xb.CVREvent;

/* JADX INFO: compiled from: CameraCVRInformation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B%\b\u0016\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\b\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/j0;", "", "", "Lxb/a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "availableCameraRecording", "b", "cameraDetectEvents", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<CVREvent> availableCameraRecording;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<CVREvent> cameraDetectEvents;

    public j0(List<CVREvent> availableCameraRecording, List<CVREvent> cameraDetectEvents) {
        kotlin.jvm.internal.j.h(availableCameraRecording, "availableCameraRecording");
        kotlin.jvm.internal.j.h(cameraDetectEvents, "cameraDetectEvents");
        this.availableCameraRecording = availableCameraRecording;
        this.cameraDetectEvents = cameraDetectEvents;
    }

    public final List<CVREvent> a() {
        return this.availableCameraRecording;
    }

    public final List<CVREvent> b() {
        return this.cameraDetectEvents;
    }
}
