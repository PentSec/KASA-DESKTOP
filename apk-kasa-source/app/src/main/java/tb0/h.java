package tb0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.tplink.libtputility.security.PlainEncryptKeyDelegate;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: TinyDiskWriteHandler.java */
/* JADX INFO: loaded from: classes6.dex */
public class h extends Handler {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f90068j = System.getProperty("line.separator");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xb0.a f90069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f90071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final StringBuffer f90072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BlockingQueue<ub0.a> f90073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ExecutorService f90074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f90075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f90076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f90077i;

    /* JADX INFO: compiled from: TinyDiskWriteHandler.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f90078a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("pool-tinyLogCache.executorService-" + this.f90078a.incrementAndGet());
            return thread;
        }
    }

    public h(Context context, Looper looper) {
        super(looper);
        byte[] bArrG = new byte[0];
        try {
            bArrG = ac0.a.g(PlainEncryptKeyDelegate.b().getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
        }
        this.f90069a = new xb0.a(bArrG, null, "AES");
        String absolutePath = context.getApplicationContext().getCacheDir().getAbsolutePath();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(absolutePath);
        String str = File.separator;
        sb2.append(str);
        sb2.append("tiny_logger");
        String string = sb2.toString();
        this.f90070b = string + str + "snap";
        this.f90071c = string + str + "block";
        int iJ = j();
        this.f90076h = iJ;
        this.f90077i = (int) (((double) iJ) * 0.8d);
        this.f90073e = new LinkedBlockingQueue();
        this.f90072d = new StringBuffer(2048002);
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1, new a());
        this.f90074f = executorServiceNewFixedThreadPool;
        executorServiceNewFixedThreadPool.execute(new Runnable() { // from class: tb0.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f90066a.o();
            }
        });
    }

    private void d(ub0.d dVar) {
        ub0.a aVar;
        if (dVar == null || dVar.b() == null) {
            return;
        }
        if (dVar.b().length() >= 1024000 - this.f90072d.length()) {
            try {
                aVar = new ub0.a(this.f90072d.toString());
            } catch (Exception unused) {
                aVar = null;
            }
            if (aVar != null) {
                m(aVar);
                aVar.j(this.f90071c);
                if (this.f90075g - this.f90076h > 0 && this.f90073e.size() > 2) {
                    i(2);
                }
                ob0.b.d(new File(this.f90070b, "logs_snap.dat"));
                StringBuffer stringBuffer = this.f90072d;
                stringBuffer.delete(0, stringBuffer.length());
            }
        }
        q(dVar);
    }

    private File f() {
        ob0.b.e(this.f90070b);
        return new File(this.f90070b, "logs_snap.dat");
    }

    private String g(String str) throws Exception {
        return new String(ac0.a.f(this.f90069a.b(Base64.decode(str, 2))), StandardCharsets.UTF_8);
    }

    private String h(String str) throws Exception {
        return new String(Base64.encode(this.f90069a.d(ac0.a.e(str.getBytes(StandardCharsets.UTF_8))), 2), StandardCharsets.UTF_8);
    }

    private void i(int i11) {
        if (i11 <= this.f90073e.size()) {
            for (int i12 = 0; i12 < i11; i12++) {
                n();
            }
        }
    }

    private int j() {
        try {
            return Math.max(Integer.parseInt(qb0.a.i("tiny_log_block_buffer_size")), 2048000);
        } catch (Exception unused) {
            return 2048000;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String k() throws Exception {
        ub0.a aVar;
        ArrayList<ub0.a> arrayList = new ArrayList(Arrays.asList((ub0.a[]) this.f90073e.toArray(new ub0.a[this.f90073e.size()])));
        int iG = this.f90075g;
        try {
            aVar = new ub0.a(this.f90072d.toString());
        } catch (Exception unused) {
            aVar = null;
        }
        if (aVar != null) {
            arrayList.add(aVar);
            iG += aVar.g();
        }
        if (iG <= this.f90077i) {
            return new ub0.b(arrayList).a();
        }
        ArrayList arrayList2 = new ArrayList();
        for (ub0.a aVar2 : arrayList) {
            arrayList2.add(aVar2);
            iG -= aVar2.g();
            if (iG <= this.f90077i) {
                break;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        for (int i11 = size; i11 < arrayList.size(); i11++) {
            arrayList3.add((ub0.a) arrayList.get(i11));
        }
        i(size);
        return new ub0.b(arrayList3).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(String str, String str2) {
        d(new ub0.d(str, str2));
    }

    private void m(ub0.a aVar) {
        this.f90073e.offer(aVar);
        this.f90075g += aVar.g();
    }

    private void n() {
        ub0.a aVarPoll = this.f90073e.poll();
        if (aVarPoll != null) {
            this.f90075g -= aVarPoll.g();
            ob0.b.d(new File(this.f90071c, aVarPoll.f()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        File file = new File(this.f90071c);
        if (file.exists() && !file.isFile()) {
            Iterator<File> it = ob0.b.g(file.listFiles()).iterator();
            while (it.hasNext()) {
                ub0.a aVarD = ub0.a.d(it.next());
                if (aVarD != null) {
                    m(aVarD);
                }
            }
        }
        p();
    }

    private void p() {
        BufferedReader bufferedReader;
        StringBuilder sb2;
        String string = "";
        try {
            FileReader fileReader = new FileReader(f());
            try {
                bufferedReader = new BufferedReader(fileReader);
                try {
                    sb2 = new StringBuilder();
                } finally {
                }
            } finally {
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                } else {
                    sb2.append(g(line));
                }
            }
            string = sb2.toString();
            bufferedReader.close();
            fileReader.close();
        } catch (Exception unused) {
        }
        this.f90072d.append(string);
    }

    private void q(ub0.d dVar) {
        this.f90072d.append(dVar.b());
        try {
            FileWriter fileWriter = new FileWriter(f(), true);
            try {
                fileWriter.append((CharSequence) dVar.a());
                fileWriter.flush();
                fileWriter.close();
            } finally {
            }
        } catch (Exception unused) {
        }
    }

    public Future<String> e() {
        return this.f90074f.submit(new Callable() { // from class: tb0.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f90067a.k();
            }
        });
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        final String str = (String) message.obj;
        try {
            final String str2 = h(str) + f90068j;
            this.f90074f.execute(new Runnable() { // from class: tb0.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f90063a.l(str2, str);
                }
            });
        } catch (Exception unused) {
        }
    }
}
