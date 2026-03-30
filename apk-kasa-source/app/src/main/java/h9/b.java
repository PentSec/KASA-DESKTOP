package h9;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel;
import com.tplinkra.activitycenter.impl.CameraActivityOptions;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: ActivityCenterUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static SpannableStringBuilder a(Typeface typeface, String str, String str2) {
        if (typeface == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return new SpannableStringBuilder("");
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf == -1) {
            return spannableStringBuilder;
        }
        spannableStringBuilder.setSpan(new co.a(typeface), iIndexOf, str2.length() + iIndexOf, 34);
        return spannableStringBuilder;
    }

    public static CameraActivityOptions b() {
        CameraActivityOptions cameraActivityOptions = new CameraActivityOptions();
        Boolean bool = Boolean.TRUE;
        cameraActivityOptions.setDeleteActivity(bool);
        cameraActivityOptions.setDeleteSnapshot(bool);
        cameraActivityOptions.setDeleteVideo(bool);
        return cameraActivityOptions;
    }

    public static int c() {
        return 30;
    }

    public static long d() {
        return 10800000L;
    }

    public static SpannableStringBuilder e(AssetManager assetManager, String str, String str2) {
        return a(Typeface.createFromAsset(assetManager, "Roboto/Roboto-Regular.ttf"), str, str2);
    }

    public static boolean f(CameraClipItemViewModel cameraClipItemViewModel) {
        return cameraClipItemViewModel.r() && DateTime.now().getMillis() - cameraClipItemViewModel.getViewModelTimeStamp() > 10800000;
    }

    public static boolean g(fa.b bVar) {
        return !(bVar instanceof y9.a);
    }
}
