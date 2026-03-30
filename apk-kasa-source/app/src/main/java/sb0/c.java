package sb0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.io.FileWriter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: PureLogWriteHandler.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends Handler {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f88841g = System.getProperty("line.separator");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f88842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f88843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f88844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final xb0.a f88845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f88846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f88847f;

    public c(Looper looper, String str, int i11, byte[] bArr, long j11) {
        super(looper);
        File file = new File(str);
        this.f88842a = file;
        this.f88847f = a(file);
        this.f88843b = i11;
        this.f88844c = j11;
        if (bArr != null) {
            this.f88845d = new xb0.a(bArr, null, "AES");
        } else {
            this.f88845d = null;
        }
    }

    private int a(File file) {
        boolean z11;
        if (!file.exists()) {
            file.mkdirs();
        }
        boolean z12 = file.isFile() || file.listFiles() == null;
        this.f88846e = new File(file, String.format(Locale.US, "logs_%04d.dat", 0));
        File file2 = null;
        int iD = 0;
        while (true) {
            if (!this.f88846e.exists() && z12) {
                z11 = false;
                break;
            }
            if (this.f88846e.exists()) {
                z12 = true;
            }
            file2 = this.f88846e;
            iD++;
            this.f88846e = new File(file, String.format(Locale.US, "logs_%04d.dat", Integer.valueOf(iD)));
            if (iD >= 10000) {
                z11 = true;
                break;
            }
        }
        if (file2 != null && file2.length() >= this.f88843b) {
            if (z11) {
                iD = d();
            }
            this.f88846e = new File(file, String.format(Locale.US, "logs_%04d.dat", Integer.valueOf(iD)));
        }
        return iD;
    }

    private void b() {
        if (this.f88844c > 0 && this.f88842a.exists() && !this.f88842a.isFile() && ob0.b.f(this.f88842a) >= this.f88844c) {
            List<File> listG = ob0.b.g(this.f88842a.listFiles());
            if (listG.size() > 0) {
                listG.get(0).delete();
            }
        }
    }

    private File c() {
        if (this.f88846e.length() >= this.f88843b) {
            int i11 = this.f88847f + 1;
            this.f88847f = i11;
            if (i11 >= 10000) {
                this.f88847f = d();
            }
            this.f88846e = new File(this.f88842a, String.format(Locale.US, "logs_%04d.dat", Integer.valueOf(this.f88847f)));
        }
        return this.f88846e;
    }

    private int d() {
        if (!this.f88842a.exists() || this.f88842a.isFile()) {
            return 0;
        }
        List<File> listG = ob0.b.g(this.f88842a.listFiles());
        if (listG.isEmpty() || "logs_0000.dat".equals(listG.get(0).getName())) {
            return 0;
        }
        Iterator<File> it = listG.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            it.next().renameTo(new File(this.f88842a, String.format(Locale.US, "logs_%04d.dat", Integer.valueOf(i11))));
            i11++;
        }
        return listG.size();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        String strM = (String) message.obj;
        b();
        try {
            FileWriter fileWriter = new FileWriter(c(), true);
            try {
                xb0.a aVar = this.f88845d;
                if (aVar != null) {
                    strM = ac0.a.m(aVar.d(strM.getBytes()));
                }
                fileWriter.append((CharSequence) strM);
                fileWriter.append((CharSequence) f88841g);
                fileWriter.flush();
                fileWriter.close();
            } finally {
            }
        } catch (Exception unused) {
        }
    }
}
