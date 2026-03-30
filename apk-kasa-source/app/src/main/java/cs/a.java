package cs;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.db.android.model.Device;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import yc0.c;

/* JADX INFO: compiled from: KasaSensorUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\f\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0007J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007J\"\u0010\u0015\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0007J\u0016\u0010\u0018\u001a\u00020\t2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0016¨\u0006\u001b"}, d2 = {"Lcs/a;", "", "Landroid/content/Context;", "context", "", "deviceId", "b", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", "e", Device.DEVICE_MODEL, "c", "Landroidx/recyclerview/widget/RecyclerView;", "view", "", "direction", "a", "Landroid/view/View;", "x", "y", "f", "", "deviceList", "d", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f74032a = new a();

    private a() {
    }

    public static final boolean a(RecyclerView view, int direction) {
        View childAt;
        j.h(view, "view");
        Rect rect = new Rect();
        if (direction < 1 && view.getChildCount() > 0 && (childAt = view.getChildAt(0)) != null && view.getChildLayoutPosition(childAt) == 0) {
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            j.f(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
            RecyclerView.LayoutManager layoutManager = view.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.calculateItemDecorationsForChild(childAt, rect);
                return (childAt.getTop() - rect.top) - ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin < 0;
            }
        }
        return view.canScrollVertically(direction);
    }

    public static final String b(Context context, String deviceId) {
        j.h(context, "context");
        j.h(deviceId, "deviceId");
        String strF = q.f(context, TPIoTClientManager.W0(ac0.a.h(deviceId)));
        j.g(strF, "getDeviceName(context,alIoTDevice)");
        return strF;
    }

    public static final boolean c(String deviceModel) {
        return c.p(deviceModel);
    }

    public static final boolean e(BaseALIoTDevice baseALIoTDevice) {
        String deviceModel;
        return (baseALIoTDevice == null || (deviceModel = baseALIoTDevice.getDeviceModel()) == null || !t.C(deviceModel, "T110", false, 2, null)) ? false : true;
    }

    public static final boolean f(View view, int x11, int y11) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        for (int i11 = 0; i11 < 2; i11++) {
            iArr[i11] = 0;
        }
        view.getLocationOnScreen(iArr);
        int i12 = iArr[0];
        int i13 = iArr[1];
        return y11 >= i13 && y11 <= view.getMeasuredHeight() + i13 && x11 >= i12 && x11 <= view.getMeasuredWidth() + i12;
    }

    public final boolean d(List<String> deviceList) {
        List<String> list = deviceList;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<String> it = deviceList.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(it.next()));
            if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.getDeviceState() == EnumIoTDeviceState.OFFLINE) {
                return true;
            }
        }
        return false;
    }
}
