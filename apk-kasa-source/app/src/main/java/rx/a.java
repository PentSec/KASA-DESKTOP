package rx;

import com.tplink.iot.view.quicksetup.sub.camerainstallguide.model.SignalStrengthLevel;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraInstallGuideModels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¨\u0006\u0004"}, d2 = {"", "rssi", "Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/model/SignalStrengthLevel;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final SignalStrengthLevel a(int i11) {
        return i11 >= -40 ? SignalStrengthLevel.GREAT : (i11 < -70 || i11 >= -40) ? SignalStrengthLevel.BAD : SignalStrengthLevel.GOOD;
    }
}
