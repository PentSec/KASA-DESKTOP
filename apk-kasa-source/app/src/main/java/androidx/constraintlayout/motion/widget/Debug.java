package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.events.EventConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public class Debug {
    public static void dumpLayoutParams(ViewGroup viewGroup, String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = ".(" + stackTraceElement.getFileName() + SSLClient.COLON + stackTraceElement.getLineNumber() + ") " + str + "  ";
        int childCount = viewGroup.getChildCount();
        System.out.println(str + " children " + childCount);
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            System.out.println(str2 + "     " + getName(childAt));
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Field[] fields = layoutParams.getClass().getFields();
            for (int i12 = 0; i12 < fields.length; i12++) {
                Field field = fields[i12];
                try {
                    Object obj = field.get(layoutParams);
                    if (field.getName().contains("To") && !obj.toString().equals("-1")) {
                        System.out.println(str2 + "       " + field.getName() + SSLClient.WHITE_SPACE + obj);
                    }
                } catch (IllegalAccessException unused) {
                }
            }
        }
    }

    public static void dumpPoc(Object obj) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str = ".(" + stackTraceElement.getFileName() + SSLClient.COLON + stackTraceElement.getLineNumber() + ")";
        Class<?> cls = obj.getClass();
        System.out.println(str + "------------- " + cls.getName() + " --------------------");
        for (Field field : cls.getFields()) {
            try {
                Object obj2 = field.get(obj);
                if (field.getName().startsWith("layout_constraint") && ((!(obj2 instanceof Integer) || !obj2.toString().equals("-1")) && ((!(obj2 instanceof Integer) || !obj2.toString().equals("0")) && ((!(obj2 instanceof Float) || !obj2.toString().equals("1.0")) && (!(obj2 instanceof Float) || !obj2.toString().equals("0.5")))))) {
                    System.out.println(str + "    " + field.getName() + SSLClient.WHITE_SPACE + obj2);
                }
            } catch (IllegalAccessException unused) {
            }
        }
        System.out.println(str + "------------- " + cls.getSimpleName() + " --------------------");
    }

    public static String getActionType(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        for (Field field : MotionEvent.class.getFields()) {
            try {
                if (Modifier.isStatic(field.getModifiers()) && field.getType().equals(Integer.TYPE) && field.getInt(null) == action) {
                    return field.getName();
                }
            } catch (IllegalAccessException unused) {
            }
        }
        return "---";
    }

    public static String getCallFrom(int i11) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[i11 + 2];
        return ".(" + stackTraceElement.getFileName() + SSLClient.COLON + stackTraceElement.getLineNumber() + ")";
    }

    public static String getLoc() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + SSLClient.COLON + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "()";
    }

    public static String getLocation() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + SSLClient.COLON + stackTraceElement.getLineNumber() + ")";
    }

    public static String getLocation2() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        return ".(" + stackTraceElement.getFileName() + SSLClient.COLON + stackTraceElement.getLineNumber() + ")";
    }

    public static String getName(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return EventConstants.Device.NAME_UNKNOWN;
        }
    }

    public static String getState(MotionLayout motionLayout, int i11) {
        return i11 == -1 ? "UNDEFINED" : motionLayout.getContext().getResources().getResourceEntryName(i11);
    }

    public static void logStack(String str, String str2, int i11) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(i11, stackTrace.length - 1);
        String str3 = SSLClient.WHITE_SPACE;
        for (int i12 = 1; i12 <= iMin; i12++) {
            StackTraceElement stackTraceElement = stackTrace[i12];
            String str4 = ".(" + stackTrace[i12].getFileName() + SSLClient.COLON + stackTrace[i12].getLineNumber() + ") " + stackTrace[i12].getMethodName();
            str3 = str3 + SSLClient.WHITE_SPACE;
            Log.v(str, str2 + str3 + str4 + str3);
        }
    }

    public static void printStack(String str, int i11) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(i11, stackTrace.length - 1);
        String str2 = SSLClient.WHITE_SPACE;
        for (int i12 = 1; i12 <= iMin; i12++) {
            StackTraceElement stackTraceElement = stackTrace[i12];
            String str3 = ".(" + stackTrace[i12].getFileName() + SSLClient.COLON + stackTrace[i12].getLineNumber() + ") ";
            str2 = str2 + SSLClient.WHITE_SPACE;
            System.out.println(str + str2 + str3 + str2);
        }
    }

    public static String getName(Context context, int i11) {
        if (i11 == -1) {
            return EventConstants.Device.NAME_UNKNOWN;
        }
        try {
            return context.getResources().getResourceEntryName(i11);
        } catch (Exception unused) {
            return "?" + i11;
        }
    }

    public static String getName(Context context, int[] iArr) {
        String resourceEntryName;
        try {
            String str = iArr.length + "[";
            int i11 = 0;
            while (i11 < iArr.length) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(i11 == 0 ? "" : SSLClient.WHITE_SPACE);
                String string = sb2.toString();
                try {
                    resourceEntryName = context.getResources().getResourceEntryName(iArr[i11]);
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = "? " + iArr[i11] + SSLClient.WHITE_SPACE;
                }
                str = string + resourceEntryName;
                i11++;
            }
            return str + "]";
        } catch (Exception e11) {
            Log.v("DEBUG", e11.toString());
            return EventConstants.Device.NAME_UNKNOWN;
        }
    }

    public static void dumpLayoutParams(ViewGroup.LayoutParams layoutParams, String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = ".(" + stackTraceElement.getFileName() + SSLClient.COLON + stackTraceElement.getLineNumber() + ") " + str + "  ";
        System.out.println(" >>>>>>>>>>>>>>>>>>. dump " + str2 + "  " + layoutParams.getClass().getName());
        for (Field field : layoutParams.getClass().getFields()) {
            try {
                Object obj = field.get(layoutParams);
                String name = field.getName();
                if (name.contains("To") && !obj.toString().equals("-1")) {
                    System.out.println(str2 + "       " + name + SSLClient.WHITE_SPACE + obj);
                }
            } catch (IllegalAccessException unused) {
            }
        }
        System.out.println(" <<<<<<<<<<<<<<<<< dump " + str2);
    }
}
