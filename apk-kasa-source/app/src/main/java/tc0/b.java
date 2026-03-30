package tc0;

import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: DisplayViewUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static void a(ArrayList<WeakReference<oc0.a>> streamDisplayCommonCallbacks, w70.a<oc0.a> callBackIterator) {
        if (streamDisplayCommonCallbacks == null || streamDisplayCommonCallbacks.size() <= 0) {
            return;
        }
        int i11 = 0;
        while (i11 < streamDisplayCommonCallbacks.size()) {
            WeakReference<oc0.a> weakReference = streamDisplayCommonCallbacks.get(i11);
            if (weakReference.get() != null) {
                callBackIterator.a(weakReference.get());
                i11++;
            } else {
                streamDisplayCommonCallbacks.remove(i11);
            }
        }
    }

    public static void b(ArrayList<WeakReference<oc0.b>> panoramaCallbacks, w70.a<oc0.b> callBackIterator) {
        if (panoramaCallbacks == null || panoramaCallbacks.size() <= 0) {
            return;
        }
        int i11 = 0;
        while (i11 < panoramaCallbacks.size()) {
            WeakReference<oc0.b> weakReference = panoramaCallbacks.get(i11);
            if (weakReference.get() != null) {
                callBackIterator.a(weakReference.get());
                i11++;
            } else {
                panoramaCallbacks.remove(i11);
            }
        }
    }
}
