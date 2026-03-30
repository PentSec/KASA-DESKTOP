package nr;

import android.content.Context;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.databinding.BindingAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SensorBindingAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007\u001a!\u0010\f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroid/widget/TextView;", "view", "", NotificationCompat.CATEGORY_PROGRESS, "Lpf0/j;", "b", "(Landroid/widget/TextView;Ljava/lang/Integer;)V", "Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;", "", "sensitivity", "c", "interval", "a", "(Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;Ljava/lang/Integer;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    @BindingAdapter({"intervalInfo"})
    public static final void a(ItemSettingLayout view, Integer num) {
        j.h(view, "view");
        Context context = view.getContext();
        if (num == null || num.intValue() < 0) {
            view.setItemInfo("");
        } else if (num.intValue() <= 1) {
            view.setItemInfo(context.getString(R.string.time_second, num));
        } else {
            view.setItemInfo(context.getString(R.string.time_seconds, num));
        }
    }

    @BindingAdapter({"sensitivityHintColor"})
    public static final void b(TextView view, Integer num) {
        j.h(view, "view");
        int i11 = Integer.parseInt(view.getTag().toString());
        if (num != null && i11 == num.intValue()) {
            view.setTextColor(view.getContext().getResources().getColor(R.color.common_iot_dark_black));
        } else {
            view.setTextColor(view.getContext().getResources().getColor(R.color.common_iot_light_gray));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    @androidx.databinding.BindingAdapter({"sensitivityInfo"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(com.tplink.libbaseui.base.widget.ItemSettingLayout r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "view"
            kotlin.jvm.internal.j.h(r3, r0)
            android.content.Context r0 = r3.getContext()
            if (r4 == 0) goto L51
            int r1 = r4.hashCode()
            r2 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r1 == r2) goto L40
            r2 = 107348(0x1a354, float:1.50427E-40)
            if (r1 == r2) goto L30
            r2 = 3202466(0x30dda2, float:4.48761E-39)
            if (r1 == r2) goto L1f
            goto L51
        L1f:
            java.lang.String r1 = "high"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L28
            goto L51
        L28:
            r4 = 2131957575(0x7f131747, float:1.9551738E38)
            java.lang.String r4 = r0.getString(r4)
            goto L53
        L30:
            java.lang.String r1 = "low"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L51
            r4 = 2131957576(0x7f131748, float:1.955174E38)
            java.lang.String r4 = r0.getString(r4)
            goto L53
        L40:
            java.lang.String r1 = "normal"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L49
            goto L51
        L49:
            r4 = 2131957577(0x7f131749, float:1.9551742E38)
            java.lang.String r4 = r0.getString(r4)
            goto L53
        L51:
            java.lang.String r4 = ""
        L53:
            java.lang.String r0 = "when (sensitivity) {\n   …\n        else -> \"\"\n    }"
            kotlin.jvm.internal.j.g(r4, r0)
            r3.setItemInfo(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nr.a.c(com.tplink.libbaseui.base.widget.ItemSettingLayout, java.lang.String):void");
    }
}
