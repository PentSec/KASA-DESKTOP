package od;

import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: AddDeviceContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&JY\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0006H&¨\u0006\u0018"}, d2 = {"Lod/b;", "Lcom/tplink/hellotp/ui/mvp/c;", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "addDeviceViewType", "Lpf0/j;", "jb", "", "show", "f1", "Se", "h5", "", HitTask.PushType.MESSAGE, "B2", "authorizationUrl", "appToAppLinkUrl", AbstractAuthentication.isLinked, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "integrationIds", "Fa", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;Ljava/util/ArrayList;)V", "linked", "V7", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends com.tplink.hellotp.ui.mvp.c {

    /* JADX INFO: compiled from: AddDeviceContract.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(b bVar, String str, String str2, Boolean bool, AddDeviceViewType addDeviceViewType, ArrayList arrayList, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showAccountLinkingView");
            }
            String str3 = (i11 & 1) != 0 ? null : str;
            String str4 = (i11 & 2) != 0 ? null : str2;
            if ((i11 & 4) != 0) {
                bool = Boolean.TRUE;
            }
            Boolean bool2 = bool;
            if ((i11 & 16) != 0) {
                arrayList = new ArrayList();
            }
            bVar.Fa(str3, str4, bool2, addDeviceViewType, arrayList);
        }
    }

    void B2(String str);

    void Fa(String authorizationUrl, String appToAppLinkUrl, Boolean isLinked, AddDeviceViewType addDeviceViewType, ArrayList<String> integrationIds);

    void Se(boolean z11);

    void V7(boolean z11);

    void f1(boolean z11);

    void h5(AddDeviceViewType addDeviceViewType);

    void jb(AddDeviceViewType addDeviceViewType);
}
