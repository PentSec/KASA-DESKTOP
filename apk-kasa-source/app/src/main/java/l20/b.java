package l20;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.tplink.libtapocameraapi.repo.CameraSettingRepository;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import df0.l;
import java.util.ArrayList;
import java.util.Iterator;
import lp.n;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: TapoCameraWidgetApi.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static Drawable b(Context context, String str) {
        return k80.a.f80703l.V(context, str);
    }

    public static q<Boolean> c(String str) {
        final CameraSettingRepository cameraSettingRepository = (CameraSettingRepository) d.e(str, CameraSettingRepository.class);
        return q.h0((CommonCameraRepository) d.e(str, CommonCameraRepository.class)).P(new n()).P(new l() { // from class: l20.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return b.d(cameraSettingRepository, (CameraComponent) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t d(CameraSettingRepository cameraSettingRepository, CameraComponent cameraComponent) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator<ComponentBean> it = cameraComponent.getComponentList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ComponentBean next = it.next();
            if ("sdCard".equals(next.getName())) {
                arrayList.add(next);
                break;
            }
        }
        return cameraSettingRepository.B0(new CameraComponent(arrayList));
    }
}
