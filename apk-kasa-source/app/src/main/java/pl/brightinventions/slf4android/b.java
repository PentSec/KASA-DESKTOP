package pl.brightinventions.slf4android;

import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcelable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: EmailErrorReport.java */
/* JADX INFO: loaded from: classes8.dex */
class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f86690f = LoggerFactory.getLogger(b.class.getSimpleName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f86691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f86692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f86693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f86694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<AsyncTask<?, ?, File>> f86695e = new ArrayList();

    b(String str, List<String> list, String str2, String str3) {
        this.f86692b = str;
        this.f86691a = list;
        this.f86693c = str2;
        this.f86694d = str3;
    }

    private Uri b(AsyncTask<?, ?, File> asyncTask) {
        try {
            File file = asyncTask.get(5L, TimeUnit.SECONDS);
            if (file != null) {
                return Uri.fromFile(file);
            }
            f86690f.warn("Attachment task {} returned null", asyncTask.getClass().getSimpleName());
            return null;
        } catch (InterruptedException e11) {
            f86690f.warn("Interrupted while waiting for attachment", (Throwable) e11);
            return null;
        } catch (ExecutionException e12) {
            f86690f.warn("Error while waiting for attachment", (Throwable) e12);
            return null;
        } catch (TimeoutException e13) {
            f86690f.warn("Timed out while waiting for attachment", (Throwable) e13);
            return null;
        }
    }

    public void a(AsyncTask<?, ?, File> asyncTask) {
        this.f86695e.add(asyncTask);
    }

    public void c(Intent intent) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator<AsyncTask<?, ?, File>> it = this.f86695e.iterator();
        while (it.hasNext()) {
            Uri uriB = b(it.next());
            if (uriB != null) {
                arrayList.add(uriB);
            }
        }
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
    }

    public void d(Intent intent) {
        intent.putExtra("android.intent.extra.TEXT", this.f86694d + this.f86692b);
    }

    public void e(Intent intent) {
        String[] strArr = new String[this.f86691a.size()];
        this.f86691a.toArray(strArr);
        intent.putExtra("android.intent.extra.EMAIL", strArr);
    }

    public void f(Intent intent) {
        intent.putExtra("android.intent.extra.SUBJECT", this.f86693c);
    }
}
