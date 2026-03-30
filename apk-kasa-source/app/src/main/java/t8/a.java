package t8;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.IntelligenceFeature;
import com.tplinkra.iot.devices.camera.impl.IntelligenceFeatureType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import td0.b;

/* JADX INFO: compiled from: CameraIntelligenceHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lt8/a;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: t8.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: CameraIntelligenceHelper.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¨\u0006\n"}, d2 = {"Lt8/a$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "c", "a", "b", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final boolean a(DeviceContext deviceContext) {
            IntelligenceFeature intelligenceFeature;
            List<IntelligenceFeatureType> supportedIntelligenceFeatureTypes;
            CameraDeviceState cameraDeviceState = (CameraDeviceState) b.e(deviceContext, CameraDeviceState.class);
            return (cameraDeviceState == null || (intelligenceFeature = cameraDeviceState.getIntelligenceFeature()) == null || (supportedIntelligenceFeatureTypes = intelligenceFeature.getSupportedIntelligenceFeatureTypes()) == null || !supportedIntelligenceFeatureTypes.contains(IntelligenceFeatureType.BABY_CRY)) ? false : true;
        }

        public final boolean b(DeviceContext deviceContext) {
            if (deviceContext != null) {
                return j.c(deviceContext.getModel(), DeviceRegistry.IPCamera.KD110);
            }
            return false;
        }

        public final boolean c(DeviceContext deviceContext) {
            IntelligenceFeature intelligenceFeature;
            List<IntelligenceFeatureType> supportedIntelligenceFeatureTypes;
            CameraDeviceState cameraDeviceState = (CameraDeviceState) b.e(deviceContext, CameraDeviceState.class);
            return (cameraDeviceState == null || (intelligenceFeature = cameraDeviceState.getIntelligenceFeature()) == null || (supportedIntelligenceFeatureTypes = intelligenceFeature.getSupportedIntelligenceFeatureTypes()) == null || !supportedIntelligenceFeatureTypes.contains(IntelligenceFeatureType.PERSON)) ? false : true;
        }

        private Companion() {
        }
    }
}
