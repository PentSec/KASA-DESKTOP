package com.tplink.iot.kasalogin;

import an.h;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.FileProvider;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.iot.viewmodel.login.LoginViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import xk.b;

/* JADX INFO: compiled from: WelcomeLandingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Route(path = "/kasalogin/welcome")
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J \u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002J\b\u0010\u0011\u001a\u00020\tH\u0002J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\tH\u0002J\u0012\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0019\u001a\u00020\u0006H\u0014J\u0012\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\"\u0010\"\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0014J\b\u0010#\u001a\u00020\u0006H\u0016R\u0014\u0010&\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/tplink/iot/kasalogin/WelcomeLandingActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lan/h$c;", "", "jh", "Lpf0/j;", "rh", "nh", "", "log", "company", "appName", "th", "folderName", "Ljava/io/File;", "kh", "mh", "folder", "uh", "logPath", "wh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "Landroid/view/View;", "v", "onClick", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "we", "a", "I", "REQUEST_SIGNUP_EMAIL", "b", "Ljava/lang/String;", "SVG_FILE_PATH", "Lcom/tplink/iot/viewmodel/login/LoginViewModel;", "c", "Lpf0/f;", "lh", "()Lcom/tplink/iot/viewmodel/login/LoginViewModel;", "mLoginViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WelcomeLandingActivity extends BaseActivity implements View.OnClickListener, h.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f45880d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int REQUEST_SIGNUP_EMAIL = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String SVG_FILE_PATH = "svg/landingpage/new_user_landing_page_background.svg";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mLoginViewModel = kotlin.b.b(new yf0.a<LoginViewModel>() { // from class: com.tplink.iot.kasalogin.WelcomeLandingActivity$mLoginViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LoginViewModel invoke() {
            return (LoginViewModel) new ViewModelProvider(this.this$0).get(LoginViewModel.class);
        }
    });

    private final boolean jh() {
        rh();
        return true;
    }

    private final File kh(String folderName, String appName) {
        File file = new File(folderName);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS", Locale.US);
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format("%s_%s_%s.txt", Arrays.copyOf(new Object[]{appName, mh(), simpleDateFormat.format(new Date(System.currentTimeMillis()))}, 3));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        return new File(file, str);
    }

    private final LoginViewModel lh() {
        return (LoginViewModel) this.mLoginViewModel.getValue();
    }

    private final String mh() {
        String strF = zd0.c.i().f();
        kotlin.jvm.internal.j.g(strF, "instance().getAppVersion()");
        return strF;
    }

    private final void nh() {
        new Thread(new Runnable() { // from class: com.tplink.iot.kasalogin.b1
            @Override // java.lang.Runnable
            public final void run() {
                WelcomeLandingActivity.oh(this.f45886a);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(final WelcomeLandingActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        try {
            String log = tb0.d.d(this$0).c().get();
            kotlin.jvm.internal.j.g(log, "log");
            final String strTh = this$0.th(log, "TPLINK", "Kasa_Android");
            this$0.runOnUiThread(new Runnable() { // from class: com.tplink.iot.kasalogin.c1
                @Override // java.lang.Runnable
                public final void run() {
                    WelcomeLandingActivity.ph(strTh, this$0);
                }
            });
        } catch (Throwable unused) {
            this$0.runOnUiThread(new Runnable() { // from class: com.tplink.iot.kasalogin.d1
                @Override // java.lang.Runnable
                public final void run() {
                    WelcomeLandingActivity.qh(this.f45893a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(String filePath, WelcomeLandingActivity this$0) {
        kotlin.jvm.internal.j.h(filePath, "$filePath");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (TextUtils.isEmpty(filePath)) {
            Toast.makeText(this$0, this$0.getString(R.string.text_something_went_wrong), 1).show();
        } else {
            this$0.uh(filePath);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(WelcomeLandingActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.D(this$0, this$0.getString(R.string.common_operation_failed), null);
    }

    private final void rh() {
        an.h.a(this, getResources().getString(R.string.alert_external_storage_allow_permission_title), getResources().getString(R.string.alert_external_storage_allow_permission_custom_icon_message), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sh(WelcomeLandingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return this$0.jh();
    }

    private final String th(String log, String company, String appName) throws FileNotFoundException {
        File externalFilesDir = Build.VERSION.SDK_INT >= 29 ? x7.i.e().getExternalFilesDir("") : Environment.getExternalStorageDirectory();
        if (externalFilesDir == null) {
            throw new FileNotFoundException("dest path doesn't exit.");
        }
        String absolutePath = externalFilesDir.getAbsolutePath();
        kotlin.jvm.internal.j.g(absolutePath, "rootFile.absolutePath");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(absolutePath);
        sb2.append(File.separatorChar);
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.j.g(locale, "getDefault()");
        String upperCase = company.toUpperCase(locale);
        kotlin.jvm.internal.j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
        sb2.append(upperCase);
        sb2.append(File.separatorChar);
        Locale locale2 = Locale.getDefault();
        kotlin.jvm.internal.j.g(locale2, "getDefault()");
        String upperCase2 = appName.toUpperCase(locale2);
        kotlin.jvm.internal.j.g(upperCase2, "this as java.lang.String).toUpperCase(locale)");
        sb2.append(upperCase2);
        String string = sb2.toString();
        File fileKh = kh(string, appName);
        if (fileKh != null) {
            new PrintStream(new FileOutputStream(fileKh)).println(log);
            String absolutePath2 = fileKh.getAbsolutePath();
            kotlin.jvm.internal.j.g(absolutePath2, "destFile.absolutePath");
            return absolutePath2;
        }
        throw new FileNotFoundException("Folder " + string + " doesn't exit.");
    }

    private final void uh(final String str) {
        AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(this);
        builderTc.setPositiveButton(R.string.activity_share, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.kasalogin.e1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                WelcomeLandingActivity.vh(this.f45896a, str, dialogInterface, i11);
            }
        });
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", "Kasa Log has been save in this folder: " + str, builderTc);
        if (alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        try {
            alertStyleDialogFragmentGd.sd(this, "LOG_SAVED_DIALOG");
        } catch (ClassCastException e11) {
            com.tplink.common.j.b("WelcomeActivity", Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(WelcomeLandingActivity this$0, String folder, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(folder, "$folder");
        this$0.wh(folder);
    }

    private final void wh(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                Toast.makeText(this, "Log file not exist.", 0).show();
                return;
            }
            Uri uriForFile = FileProvider.getUriForFile(this, getApplicationInfo().packageName + ".provider", file);
            kotlin.jvm.internal.j.g(uriForFile, "{\n                // And…          )\n            }");
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setFlags(3);
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
            startActivity(Intent.createChooser(intent, "Share log file"));
        } catch (Exception unused) {
            Toast.makeText(this, getResources().getString(R.string.alert_lost_connection_message), 0).show();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        String stringExtra;
        super.onActivityResult(i11, i12, intent);
        if (intent != null && i11 == this.REQUEST_SIGNUP_EMAIL && i12 == -1 && (stringExtra = intent.getStringExtra("SignUpEmail")) != null) {
            Intent intent2 = new Intent(this, (Class<?>) KasaLoginActivity.class);
            intent2.putExtra("SignUpEmail", stringExtra);
            startActivity(intent2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.sign_up) {
            startActivityForResult(new Intent(this, (Class<?>) KasaSignUpActivity.class), this.REQUEST_SIGNUP_EMAIL);
            uo.p.y();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.login_in) {
            gotoActivity(KasaLoginActivity.class);
            uo.p.y();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        ImageView imageView;
        super.onCreate(bundle);
        setContentView(R.layout.activity_welcome_landing);
        ((TextView) findViewById(R.id.sign_up)).setOnClickListener(this);
        ((TextView) findViewById(R.id.login_in)).setOnClickListener(this);
        new xk.a(findViewById(R.id.content)).d(new b.C0802b().f0(getString(R.string.welcome_title)).c0(getString(R.string.welcome_detail)).W(this.SVG_FILE_PATH).V(getString(R.string.cloud_create_account)).L(getString(R.string.cloud_log_in_button)).T(this).J(this).E());
        if (!com.tplink.libbaseui.base.core.m.k() || (imageView = (ImageView) findViewById(R.id.app_icon)) == null) {
            return;
        }
        imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tplink.iot.kasalogin.a1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return WelcomeLandingActivity.sh(this.f45883a, view);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (lh().z()) {
            gotoMainActivity();
        }
    }

    @Override // an.h.c
    public void we() {
        nh();
    }
}
