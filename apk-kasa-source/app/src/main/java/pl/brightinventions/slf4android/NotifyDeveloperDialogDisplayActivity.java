package pl.brightinventions.slf4android;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import wk0.o;

/* JADX INFO: loaded from: classes8.dex */
public class NotifyDeveloperDialogDisplayActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f86682b = "NotifyDeveloperDialogDisplayActivity";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final o f86683c = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AlertDialog f86684a;

    static class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ pl.brightinventions.slf4android.a f86685a;

        a(pl.brightinventions.slf4android.a aVar) {
            this.f86685a = aVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            pl.brightinventions.slf4android.a aVar = this.f86685a;
            if (aVar != null) {
                aVar.dispose();
            }
        }
    }

    static class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f86686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ pl.brightinventions.slf4android.b f86687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ pl.brightinventions.slf4android.a f86688c;

        b(Context context, pl.brightinventions.slf4android.b bVar, pl.brightinventions.slf4android.a aVar) {
            this.f86686a = context;
            this.f86687b = bVar;
            this.f86688c = aVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            NotifyDeveloperDialogDisplayActivity.f(this.f86686a, this.f86687b);
            dialogInterface.dismiss();
            pl.brightinventions.slf4android.a aVar = this.f86688c;
            if (aVar != null) {
                aVar.dispose();
            }
        }
    }

    class c implements pl.brightinventions.slf4android.a {
        c() {
        }

        @Override // pl.brightinventions.slf4android.a
        public void dispose() {
            NotifyDeveloperDialogDisplayActivity.this.finish();
        }
    }

    private static List<AsyncTask<Context, Void, File>> b(Iterable<String> iterable) {
        ArrayList arrayList = new ArrayList();
        for (String str : iterable) {
            Class<? extends AsyncTask<Context, Void, File>> clsE = e(str);
            if (clsE != null) {
                try {
                    arrayList.add(clsE.newInstance());
                } catch (IllegalAccessException e11) {
                    Log.e(f86682b, "Can't create attachment factory from class " + str + SSLClient.WHITE_SPACE + e11);
                } catch (InstantiationException e12) {
                    Log.e(f86682b, "Can't create attachment factory from class " + str + SSLClient.WHITE_SPACE + e12);
                }
            }
        }
        return arrayList;
    }

    private List<AsyncTask<Context, Void, File>> c() {
        return b(d());
    }

    private ArrayList<String> d() {
        return (ArrayList) getIntent().getSerializableExtra("attachments");
    }

    private static Class<? extends AsyncTask<Context, Void, File>> e(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            Log.e(f86682b, "Class not found for attachment " + str + SSLClient.WHITE_SPACE + e11);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(Context context, pl.brightinventions.slf4android.b bVar) {
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        intent.setType("message/rfc822");
        bVar.e(intent);
        bVar.f(intent);
        bVar.d(intent);
        bVar.c(intent);
        try {
            context.startActivity(Intent.createChooser(intent, "Send mail..."));
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, "There are no email clients installed.", 0).show();
        }
    }

    private static AlertDialog g(Context context, String str, List<String> list, String str2, String str3, Iterable<AsyncTask<Context, Void, File>> iterable, pl.brightinventions.slf4android.a aVar) {
        pl.brightinventions.slf4android.b bVar = new pl.brightinventions.slf4android.b(str, list, str2, str3);
        for (AsyncTask<Context, Void, File> asyncTask : iterable) {
            h(context, asyncTask);
            bVar.a(asyncTask);
        }
        int iIndexOf = str.indexOf("\n");
        if (iIndexOf > 0) {
            str = str.substring(0, iIndexOf);
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setTitle("Notify developer about error?").setMessage(str).setCancelable(true).setPositiveButton(R.string.yes, new b(context, bVar, aVar)).setNegativeButton(R.string.no, new a(aVar)).create();
        alertDialogCreate.show();
        return alertDialogCreate;
    }

    @TargetApi(11)
    private static void h(Context context, AsyncTask<Context, Void, File> asyncTask) {
        asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, context);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String str = (String) getIntent().getSerializableExtra("log_record");
        List list = (List) getIntent().getSerializableExtra("email_addresses");
        String string = getIntent().getExtras().getString("email_subject");
        String string2 = getIntent().getExtras().getString("email_body");
        List<AsyncTask<Context, Void, File>> listC = c();
        if (str != null) {
            this.f86684a = g(this, str, list, string, string2, listC, new c());
        } else {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        AlertDialog alertDialog = this.f86684a;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f86684a = null;
        }
        super.onDestroy();
    }
}
