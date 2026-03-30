package ns;

import android.app.Activity;
import android.content.Intent;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.feedback.FeedbackActivity;
import com.tplink.iot.Utils.w0;
import com.tplink.kasa_android.R;

/* JADX INFO: compiled from: KasaQuickSetupUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: compiled from: KasaQuickSetupUtils.java */
    class a implements w0.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f83612a;

        a(Activity activity) {
            this.f83612a = activity;
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            b.b(this.f83612a);
        }
    }

    public static int a(int i11) {
        return i11 >= 3 ? R.drawable.ic_wi_fi_great : i11 == 2 ? R.drawable.ic_wi_fi_good : R.drawable.ic_wi_fi_fair;
    }

    public static void b(@Nullable Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) FeedbackActivity.class));
    }

    public static void c(Activity activity, TextView textView) {
        if (activity == null || textView == null) {
            return;
        }
        String upperCase = activity.getString(R.string.quicksetup_common_contact_us_end).toUpperCase();
        w0.g(textView, activity.getString(R.string.quicksetup_common_contact_us_problem, upperCase), upperCase, ContextCompat.getColor(activity, R.color.common_iot_main_blue), new a(activity));
    }
}
