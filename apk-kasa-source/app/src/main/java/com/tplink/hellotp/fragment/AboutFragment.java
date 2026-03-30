package com.tplink.hellotp.fragment;

import an.h;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.feedback.AppFeedbackActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import tb0.d;
import u7.j;
import u7.k;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AboutFragment extends TPFragment implements View.OnClickListener, h.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f21227o = "AboutFragment";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String f21228p = f21227o + "_TAG_DEBUG_OPTION_FRAGMENT";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private w7.a f21229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f21230g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f21231i = 10;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f21232k = false;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            w00.a.d(AboutFragment.this.requireActivity());
        }
    }

    class b implements Runnable {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            Toast.makeText(AboutFragment.this.getActivity(), AboutFragment.this.getString(p.text_something_went_wrong), 1).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(String str) {
            if (TextUtils.isEmpty(str)) {
                AboutFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.tplink.hellotp.fragment.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21547a.d();
                    }
                });
            } else {
                AboutFragment.this.fe(str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            Toast.makeText(AboutFragment.this.getActivity(), AboutFragment.this.getString(p.text_something_went_wrong), 1).show();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                final String strWd = AboutFragment.this.Wd(d.d(AboutFragment.this.getContext()).c().get(), "TPLINK", "Kasa_Android");
                AboutFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.tplink.hellotp.fragment.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21544a.e(strWd);
                    }
                });
            } catch (Throwable unused) {
                AboutFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.tplink.hellotp.fragment.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21546a.f();
                    }
                });
            }
        }
    }

    class c implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21235a;

        c(String str) {
            this.f21235a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AboutFragment.this.je(this.f21235a);
        }
    }

    @Nullable
    private File Cd(String str, String str2) {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return new File(file, String.format("%s_%s_%s.txt", str2, Ed(), new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS", Locale.US).format(new Date(System.currentTimeMillis()))));
        }
        return null;
    }

    private String Dd() {
        String[] strArrSplit = Ed().split("\\.");
        String string = "";
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            if (i11 == strArrSplit.length - 2) {
                string = string + strArrSplit[i11] + "  |  ";
            } else if (i11 == strArrSplit.length - 1) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(getString(p.about_build, SSLClient.WHITE_SPACE + strArrSplit[i11]));
                string = sb2.toString();
            } else {
                string = string + strArrSplit[i11] + ".";
            }
        }
        return getString(p.about_version, string);
    }

    private String Ed() {
        return zd0.c.i().f();
    }

    private void Gd() {
        new Thread(new b()).start();
    }

    private void Ld() {
        h.a(getActivity(), getResources().getString(p.alert_external_storage_allow_permission_title), getResources().getString(p.alert_external_storage_allow_permission_custom_icon_message), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Od(View view) {
        return ce();
    }

    private String Sd(Context context) {
        StringBuilder sb2 = new StringBuilder("All Process Exit Reasons From Recent:\n");
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (Build.VERSION.SDK_INT < 30 || activityManager == null) {
            sb2.append("None\n");
            return sb2.toString();
        }
        Iterator it = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), Process.myPid(), 0).iterator();
        while (it.hasNext()) {
            sb2.append(((ApplicationExitInfo) it.next()).toString());
            sb2.append("\n\n");
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Wd(String str, String str2, String str3) throws FileNotFoundException {
        File externalFilesDir = Build.VERSION.SDK_INT >= 29 ? i.e().getExternalFilesDir("") : Environment.getExternalStorageDirectory();
        if (externalFilesDir == null) {
            throw new FileNotFoundException("dest path doesn't exit.");
        }
        String str4 = externalFilesDir.getAbsolutePath() + File.separatorChar + str2.toUpperCase() + File.separatorChar + str3.toUpperCase();
        File fileCd = Cd(str4, str3);
        if (fileCd == null) {
            throw new FileNotFoundException("Folder " + str4 + " doesn't exit.");
        }
        new PrintStream(new FileOutputStream(fileCd)).println(str);
        if (this.f21232k) {
            File fileCd2 = Cd(str4, "Kasa_ProcessExitReasonsLog");
            if (fileCd2 == null) {
                throw new FileNotFoundException("Folder " + str4 + " doesn't exit.");
            }
            new PrintStream(new FileOutputStream(fileCd2)).println(Sd(requireContext()));
        }
        return fileCd.getAbsolutePath();
    }

    private boolean ce() {
        Ld();
        return true;
    }

    private void de(View view) {
        View viewFindViewById = view.findViewById(u7.i.term_of_use_box);
        View viewFindViewById2 = view.findViewById(u7.i.privacy_policy_box);
        View viewFindViewById3 = view.findViewById(u7.i.kasa_care_agreement);
        View viewFindViewById4 = view.findViewById(u7.i.feedback_row);
        ((TextView) view.findViewById(u7.i.software_version_text)).setText(Dd());
        viewFindViewById2.setOnClickListener(this);
        viewFindViewById.setOnClickListener(this);
        viewFindViewById3.setOnClickListener(this);
        viewFindViewById4.setOnClickListener(this);
        view.findViewById(u7.i.switch_url_panel).setOnClickListener(this);
        setHasOptionsMenu(true);
        if (m.k()) {
            view.findViewById(u7.i.setting_page_icon).setOnLongClickListener(new View.OnLongClickListener() { // from class: um.a
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return this.f90939a.Od(view2);
                }
            });
        }
        ((TextView) view.findViewById(u7.i.copy_right_text)).setText(getString(p.about_copyright, "2024"));
        view.findViewById(u7.i.delete_account_bt).setOnClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fe(String str) {
        AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getContext());
        builderTc.setPositiveButton(p.activity_share, new c(str));
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", "Kasa Log has been save in this folder: " + str, builderTc);
        if (alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        try {
            alertStyleDialogFragmentGd.sd((FragmentActivity) getContext(), "LOG_SAVED_DIALOG");
        } catch (ClassCastException e11) {
            r.b(f21227o, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void je(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                Toast.makeText(requireContext(), "Log file not exist.", 0).show();
                return;
            }
            Uri uriForFile = FileProvider.getUriForFile(requireContext(), requireContext().getApplicationInfo().packageName + ".provider", file);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setFlags(3);
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
            startActivity(Intent.createChooser(intent, "Share log file"));
        } catch (Exception unused) {
            Toast.makeText(requireContext(), getResources().getString(p.alert_lost_connection_message), 0).show();
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    public String Vc() {
        return getString(p.nav_about);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof w7.a)) {
            throw new IllegalArgumentException("fragment must implement HomeActivityListener");
        }
        this.f21229f = (w7.a) activity;
        this.f21230g = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == u7.i.term_of_use_box) {
            this.f21229f.j9();
            return;
        }
        if (id2 == u7.i.privacy_policy_box) {
            this.f21229f.jc();
        } else if (id2 == u7.i.feedback_row) {
            AppFeedbackActivity.ph(getActivity());
        } else if (id2 == u7.i.kasa_care_agreement) {
            this.f21229f.lg();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        menuInflater.inflate(k.menu_empty, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_app_settings, viewGroup, false);
        de(viewInflate);
        this.f21518b = viewInflate;
        return viewInflate;
    }

    @Override // an.h.c
    public void we() {
        Gd();
    }
}
