package s;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.facade.template.ILogger;

/* JADX INFO: compiled from: DefaultLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements ILogger {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f88516b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f88517c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f88518d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f88519a;

    public b(String str) {
        this.f88519a = str;
    }

    public static String a(StackTraceElement stackTraceElement) {
        if (!f88517c) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("[");
        String name = Thread.currentThread().getName();
        String fileName = stackTraceElement.getFileName();
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        long id2 = Thread.currentThread().getId();
        int lineNumber = stackTraceElement.getLineNumber();
        sb2.append("ThreadId=");
        sb2.append(id2);
        sb2.append(" & ");
        sb2.append("ThreadName=");
        sb2.append(name);
        sb2.append(" & ");
        sb2.append("FileName=");
        sb2.append(fileName);
        sb2.append(" & ");
        sb2.append("ClassName=");
        sb2.append(className);
        sb2.append(" & ");
        sb2.append("MethodName=");
        sb2.append(methodName);
        sb2.append(" & ");
        sb2.append("LineNumber=");
        sb2.append(lineNumber);
        sb2.append(" ] ");
        return sb2.toString();
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void debug(String str, String str2) {
        if (f88516b) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.d(str, str2 + a(stackTraceElement));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void error(String str, String str2) {
        if (f88516b) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.e(str, str2 + a(stackTraceElement));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public String getDefaultTag() {
        return this.f88519a;
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void info(String str, String str2) {
        if (f88516b) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.i(str, str2 + a(stackTraceElement));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public boolean isMonitorMode() {
        return f88518d;
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void monitor(String str) {
        if (f88516b && isMonitorMode()) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            Log.d(this.f88519a + "::monitor", str + a(stackTraceElement));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void showLog(boolean z11) {
        f88516b = z11;
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void showStackTrace(boolean z11) {
        f88517c = z11;
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void warning(String str, String str2) {
        if (f88516b) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.w(str, str2 + a(stackTraceElement));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.ILogger
    public void error(String str, String str2, Throwable th2) {
        if (f88516b) {
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            Log.e(str, str2, th2);
        }
    }
}
