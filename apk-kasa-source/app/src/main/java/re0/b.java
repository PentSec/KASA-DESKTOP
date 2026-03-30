package re0;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: CameraConfigurationManager.java */
/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f88019f = "b";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f88020g = Pattern.compile(SSLClient.COMMA);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f88021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Point f88022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Point f88023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f88024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f88025e;

    b(Context context) {
        this.f88021a = context;
    }

    private static int a(CharSequence charSequence, int i11) {
        int i12 = 0;
        for (String str : f88020g.split(charSequence)) {
            try {
                double d11 = Double.parseDouble(str.trim());
                int i13 = (int) (10.0d * d11);
                if (Math.abs(((double) i11) - d11) < Math.abs(i11 - i12)) {
                    i12 = i13;
                }
            } catch (NumberFormatException unused) {
                return i11;
            }
        }
        return i12;
    }

    private static Point b(CharSequence charSequence, Point point) {
        String[] strArrSplit = f88020g.split(charSequence);
        int length = strArrSplit.length;
        int i11 = Integer.MAX_VALUE;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i12 >= length) {
                break;
            }
            String strTrim = strArrSplit[i12].trim();
            int iIndexOf = strTrim.indexOf(120);
            if (iIndexOf < 0) {
                Log.w(f88019f, "Bad preview-size: " + strTrim);
            } else {
                try {
                    int i15 = Integer.parseInt(strTrim.substring(0, iIndexOf));
                    int i16 = Integer.parseInt(strTrim.substring(iIndexOf + 1));
                    int iAbs = Math.abs(i15 - point.x) + Math.abs(i16 - point.y);
                    if (iAbs == 0) {
                        i14 = i16;
                        i13 = i15;
                        break;
                    }
                    if (iAbs < i11) {
                        i14 = i16;
                        i11 = iAbs;
                        i13 = i15;
                    }
                } catch (NumberFormatException unused) {
                    Log.w(f88019f, "Bad preview-size: " + strTrim);
                }
            }
            i12++;
        }
        if (i13 <= 0 || i14 <= 0) {
            return null;
        }
        return new Point(i13, i14);
    }

    private static Point d(Camera.Parameters parameters, Point point) {
        Point pointB;
        String str = parameters.get("preview-size-values");
        if (str == null) {
            str = parameters.get("preview-size-value");
        }
        if (str != null) {
            Log.d(f88019f, "preview-size-values parameter: " + str);
            pointB = b(str, point);
        } else {
            pointB = null;
        }
        return pointB == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : pointB;
    }

    private void j(Camera.Parameters parameters) {
        if (Build.MODEL.contains("Behold II") && c.f88030o == 3) {
            parameters.set("flash-value", 1);
        } else {
            parameters.set("flash-value", 2);
        }
        parameters.set("flash-mode", "off");
    }

    private void k(Camera.Parameters parameters) {
        String str = parameters.get("zoom-supported");
        if (str == null || Boolean.parseBoolean(str)) {
            String str2 = parameters.get("max-zoom");
            int iA = 27;
            if (str2 != null) {
                try {
                    int i11 = (int) (Double.parseDouble(str2) * 10.0d);
                    if (27 > i11) {
                        iA = i11;
                    }
                } catch (NumberFormatException unused) {
                    Log.w(f88019f, "Bad max-zoom: " + str2);
                }
            }
            String str3 = parameters.get("taking-picture-zoom-max");
            if (str3 != null) {
                try {
                    int i12 = Integer.parseInt(str3);
                    if (iA > i12) {
                        iA = i12;
                    }
                } catch (NumberFormatException unused2) {
                    Log.w(f88019f, "Bad taking-picture-zoom-max: " + str3);
                }
            }
            String str4 = parameters.get("mot-zoom-values");
            if (str4 != null) {
                iA = a(str4, iA);
            }
            String str5 = parameters.get("mot-zoom-step");
            if (str5 != null) {
                try {
                    int i13 = (int) (Double.parseDouble(str5.trim()) * 10.0d);
                    if (i13 > 1) {
                        iA -= iA % i13;
                    }
                } catch (NumberFormatException unused3) {
                }
            }
            if (str2 != null || str4 != null) {
                parameters.set("zoom", String.valueOf(((double) iA) / 10.0d));
            }
            if (str3 != null) {
                parameters.set("taking-picture-zoom", iA);
            }
        }
    }

    Point c() {
        return this.f88023c;
    }

    int e() {
        return this.f88024d;
    }

    String f() {
        return this.f88025e;
    }

    Point g() {
        return this.f88022b;
    }

    void h(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        this.f88024d = parameters.getPreviewFormat();
        this.f88025e = parameters.get("preview-format");
        String str = f88019f;
        Log.d(str, "Default preview format: " + this.f88024d + '/' + this.f88025e);
        Display defaultDisplay = ((WindowManager) this.f88021a.getSystemService("window")).getDefaultDisplay();
        this.f88022b = new Point(defaultDisplay.getWidth(), defaultDisplay.getHeight());
        Log.d(str, "Screen resolution: " + this.f88022b);
        Point point = new Point();
        Point point2 = this.f88022b;
        point.x = point2.x;
        point.y = point2.y;
        int i11 = point2.x;
        int i12 = point2.y;
        if (i11 < i12) {
            point.x = i12;
            point.y = point2.x;
        }
        Log.i("#########", "screenX:" + point.x + "   screenY:" + point.y);
        this.f88023c = d(parameters, point);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Camera resolution: ");
        sb2.append(this.f88022b);
        Log.d(str, sb2.toString());
    }

    void i(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        Log.d(f88019f, "Setting preview size: " + this.f88023c);
        Point point = this.f88023c;
        parameters.setPreviewSize(point.x, point.y);
        j(parameters);
        k(parameters);
        camera.setDisplayOrientation(90);
        camera.setParameters(parameters);
    }
}
