package com.tplink.hellotp.feedback;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Message;
import android.provider.MediaStore;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import androidx.core.net.MailTo;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.feedback.model.FaqsParamBean;
import com.tplink.hellotp.feedback.widget.TPMaterialDialog;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.core.r;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class FeedbackActivity extends TPActivity implements View.OnClickListener, r.a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static File f21183w;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f21184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WebView f21185g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ProgressBar f21186i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f21187k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f21188o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TPMaterialDialog f21189p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected r f21190q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueCallback<Uri> f21191r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ValueCallback<Uri[]> f21192s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private FaqsParamBean f21193v;

    class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            FeedbackActivity.this.Eh(null);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FeedbackActivity.this.Jh();
            FeedbackActivity.this.f21189p.dismiss();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FeedbackActivity.this.Ih();
            FeedbackActivity.this.f21189p.dismiss();
        }
    }

    class d implements TPMaterialDialogV2.d {
        d() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            FeedbackActivity.this.startActivityForResult(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + FeedbackActivity.this.getPackageName())), 5);
        }
    }

    class e implements TPMaterialDialogV2.d {
        e() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            FeedbackActivity.this.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + FeedbackActivity.this.getPackageName())));
        }
    }

    public class f {
        public f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            FeedbackActivity.this.finish();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void postMessage(java.lang.String r4) {
            /*
                r3 = this;
                java.lang.String r0 = "Feedback---"
                java.lang.String r1 = "postMessage"
                android.util.Log.i(r0, r1)
                if (r4 == 0) goto L51
                org.json.b r0 = new org.json.b     // Catch: org.json.JSONException -> L4d
                r0.<init>(r4)     // Catch: org.json.JSONException -> L4d
                java.lang.String r4 = "message"
                java.lang.String r4 = r0.getString(r4)     // Catch: org.json.JSONException -> L4d
                int r0 = r4.hashCode()     // Catch: org.json.JSONException -> L4d
                r1 = -1357520532(0xffffffffaf15e16c, float:-1.3631557E-10)
                r2 = 1
                if (r0 == r1) goto L2e
                r1 = 348678395(0x14c868fb, float:2.0236247E-26)
                if (r0 == r1) goto L24
                goto L38
            L24:
                java.lang.String r0 = "submitted"
                boolean r4 = r4.equals(r0)     // Catch: org.json.JSONException -> L4d
                if (r4 == 0) goto L38
                r4 = 0
                goto L39
            L2e:
                java.lang.String r0 = "closed"
                boolean r4 = r4.equals(r0)     // Catch: org.json.JSONException -> L4d
                if (r4 == 0) goto L38
                r4 = r2
                goto L39
            L38:
                r4 = -1
            L39:
                if (r4 == 0) goto L3e
                if (r4 == r2) goto L3e
                goto L51
            L3e:
                com.tplink.hellotp.feedback.FeedbackActivity r4 = com.tplink.hellotp.feedback.FeedbackActivity.this     // Catch: org.json.JSONException -> L4d
                com.tplink.libbaseui.base.core.r r4 = r4.f21190q     // Catch: org.json.JSONException -> L4d
                rm.a r0 = new rm.a     // Catch: org.json.JSONException -> L4d
                r0.<init>()     // Catch: org.json.JSONException -> L4d
                r1 = 500(0x1f4, double:2.47E-321)
                r4.postDelayed(r0, r1)     // Catch: org.json.JSONException -> L4d
                goto L51
            L4d:
                r4 = move-exception
                r4.printStackTrace()
            L51:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.feedback.FeedbackActivity.f.postMessage(java.lang.String):void");
        }
    }

    private class g extends WebChromeClient {
        private g() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i11) {
            if (i11 == 100) {
                FeedbackActivity.this.f21186i.setVisibility(8);
            } else {
                FeedbackActivity.this.f21186i.setProgress(i11);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            FeedbackActivity.this.zh(valueCallback);
            return true;
        }

        /* synthetic */ g(FeedbackActivity feedbackActivity, a aVar) {
            this();
        }
    }

    private class h extends WebViewClient {

        class a implements TPMaterialDialogV2.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f21202a;

            a(String str) {
                this.f21202a = str;
            }

            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public void onClick(View view) {
                Intent intent = new Intent("android.intent.action.DIAL");
                intent.setData(Uri.parse(this.f21202a));
                FeedbackActivity.this.startActivity(intent);
            }
        }

        private h() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("tel:")) {
                new TPMaterialDialogV2.Builder(FeedbackActivity.this).k(str.substring(4), u7.f.feedback_call_title_color).l(p.common_cancel, u7.f.common_iot_light_black, null).o(p.feed_back_hotline_call, u7.f.common_iot_main_blue, new a(str)).g(8, 8).create().show();
                return true;
            }
            if (!str.startsWith(MailTo.MAILTO_SCHEME)) {
                FeedbackActivity.this.f21186i.setProgress(0);
                FeedbackActivity.this.f21186i.setVisibility(0);
                return super.shouldOverrideUrlLoading(webView, str);
            }
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse(str));
            FeedbackActivity.this.startActivity(intent);
            return true;
        }

        /* synthetic */ h(FeedbackActivity feedbackActivity, a aVar) {
            this();
        }
    }

    public FeedbackActivity() {
        this.f21184f = m.j() ? "https://www.tp-link.com/app/kasa/support-center/?app=kasa" : "https://internal-test.tp-link.com/app/kasa/support-center/?app=kasa";
        this.f21185g = null;
        this.f21186i = null;
        this.f21187k = null;
        this.f21189p = null;
        this.f21193v = new FaqsParamBean();
    }

    private void Ah() {
        if (this.f21189p == null) {
            View viewInflate = getLayoutInflater().inflate(j.layout_change_icon_dlg, (ViewGroup) null);
            TPMaterialDialog tPMaterialDialogA = new TPMaterialDialog.Builder(this).d(viewInflate).setCancelable(true).c(false).create();
            this.f21189p = tPMaterialDialogA;
            tPMaterialDialogA.setOnCancelListener(new a());
            View viewFindViewById = viewInflate.findViewById(i.dlg_take_photo);
            View viewFindViewById2 = viewInflate.findViewById(i.dlg_chose_album);
            viewFindViewById.setOnClickListener(new b());
            viewFindViewById2.setOnClickListener(new c());
        }
        this.f21189p.show();
    }

    private void Bh() {
        File fileVh = vh(this);
        if (fileVh == null) {
            f0.C(this, getString(p.common_operation_failed));
            return;
        }
        File file = new File(fileVh, "tapo_feedback");
        if (!file.exists()) {
            file.mkdirs();
        }
        f21183w = new File(file + File.separator + "img_" + String.valueOf(System.currentTimeMillis()) + ".png");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getApplicationContext().getPackageName());
        sb2.append(".provider");
        Uri uriForFile = FileProvider.getUriForFile(this, sb2.toString(), f21183w);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 2);
    }

    private void Ch() {
        Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        startActivityForResult(intent, 1);
    }

    private void Dh(String str) {
        this.f21185g.loadUrl(String.format("javascript:post('%s', %s);", str, rm.b.a(this.f21193v.toString())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh(Uri uri) {
        ValueCallback<Uri> valueCallback = this.f21191r;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(uri);
            this.f21191r = null;
        }
        ValueCallback<Uri[]> valueCallback2 = this.f21192s;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(uri != null ? new Uri[]{uri} : null);
            this.f21192s = null;
        }
    }

    private void Fh() {
        new TPMaterialDialogV2.Builder(this).setTitle(p.common_permissions).j(getString(p.camera_permission_deny).replace("Tapo", "Kasa")).p(p.action_settings, new e()).g(8, 8).l(p.common_cancel, u7.f.common_iot_light_black, null).show();
    }

    private void Gh() {
        new TPMaterialDialogV2.Builder(this).setTitle(p.login_deny_storage_permission_title).setMessage(p.login_deny_storage_permission_message).p(p.action_settings, new d()).g(8, 8).l(p.common_cancel, u7.f.common_iot_light_black, null).show();
    }

    public static void Hh(Activity activity, boolean z11) {
        wb0.a.g(activity);
        Intent intent = new Intent(activity, (Class<?>) FeedbackActivity.class);
        intent.putExtra("IS_EXTRA_CONTACT", z11);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ih() {
        if (z70.b.f()) {
            Ch();
            return;
        }
        if ((z70.b.e() ? checkSelfPermission("android.permission.READ_MEDIA_IMAGES") : checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE")) == 0) {
            Ch();
        } else if (z70.b.e()) {
            requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES"}, 3);
        } else {
            requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jh() {
        xh();
    }

    private void initData() {
        String strB = g0.b(this);
        String strF = zd0.b.f();
        String strB2 = zd0.b.b();
        String strA = com.tplink.common.a.INSTANCE.a();
        String strD = zd0.b.d();
        String strD2 = zd0.b.d();
        String str = new SimpleDateFormat("yyyyMMdd").format((Date) new Timestamp(System.currentTimeMillis()));
        this.f21193v.setModeltype("Kasa");
        this.f21193v.setTimeStamp(str);
        this.f21193v.setArea(strB);
        this.f21193v.setCountry(strF);
        this.f21193v.setAppVersion(strB2);
        this.f21193v.setMobileOsVersion(strA);
        this.f21193v.setId(strD);
        this.f21193v.setName(strD2);
        this.f21193v.setMobileType(Build.BRAND + SSLClient.WHITE_SPACE + Build.MODEL + "(" + Build.DEVICE + ")");
    }

    @SuppressLint({"JavascriptInterface"})
    private void initView() {
        ImageView imageView = (ImageView) findViewById(i.title_bar_close);
        this.f21188o = imageView;
        imageView.setOnClickListener(this);
        ProgressBar progressBar = (ProgressBar) findViewById(i.feedback_progressbar);
        this.f21186i = progressBar;
        progressBar.setMax(100);
        this.f21186i.setVisibility(0);
        View viewFindViewById = findViewById(i.feed_back_reflash_layout);
        this.f21187k = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f21187k.setOnClickListener(this);
        WebView webView = (WebView) findViewById(i.feedback_webview);
        this.f21185g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f21185g.getSettings().setDefaultTextEncodingName("UTF-8");
        this.f21185g.getSettings().setAllowFileAccess(false);
        this.f21185g.getSettings().setAllowContentAccess(false);
        this.f21185g.getSettings().setSavePassword(false);
        this.f21185g.getSettings().setDomStorageEnabled(true);
        this.f21185g.getSettings().setCacheMode(1);
        a aVar = null;
        this.f21185g.setWebViewClient(new h(this, aVar));
        this.f21185g.setWebChromeClient(new g(this, aVar));
        this.f21185g.addJavascriptInterface(new f(), "uploadDeviceInfo");
        this.f21185g.loadUrl("javascript:var post = function(path, params) {   var method = \"post\";   var form = document.createElement(\"form\");   form.setAttribute(\"method\", method);   form.setAttribute(\"action\", path);        for(var key in params) {            if(params.hasOwnProperty(key)) {               var hiddenField = document.createElement(\"input\");               hiddenField.setAttribute(\"type\", \"hidden\");               hiddenField.setAttribute(\"name\", key);               hiddenField.setAttribute(\"value\", params[key]);               form.appendChild(hiddenField);            }        }    document.body.appendChild(form);    form.submit();}");
    }

    @TargetApi(23)
    private boolean th(List<String> list, String str) {
        if (checkSelfPermission(str) == 0) {
            return true;
        }
        list.add(str);
        return shouldShowRequestPermissionRationale(str);
    }

    private void uh() {
        if (getIntent() != null && getIntent().hasExtra("IS_EXTRA_CONTACT") && getIntent().getBooleanExtra("IS_EXTRA_CONTACT", false)) {
            this.f21184f = m.j() ? "https://www.tp-link.com/app/kasa/feedback/?app=kasa" : "https://internal-test.tp-link.com/app/kasa/feedback/?app=kasa";
        }
    }

    public static File vh(@NonNull Context context) {
        File externalStoragePublicDirectory;
        if (Build.VERSION.SDK_INT >= 29) {
            externalStoragePublicDirectory = context.getApplicationContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        } else {
            if (!Environment.getExternalStorageState().equals("mounted")) {
                return null;
            }
            externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        }
        if (externalStoragePublicDirectory != null && !externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        return externalStoragePublicDirectory;
    }

    private void wh() {
        if (tm.a.i(this)) {
            Dh(this.f21184f);
            return;
        }
        this.f21187k.setVisibility(0);
        this.f21185g.setVisibility(8);
        this.f21186i.setVisibility(8);
    }

    @TargetApi(23)
    private void xh() {
        ArrayList arrayList = new ArrayList();
        if (r10.d.H0().I0()) {
            th(arrayList, "android.permission.CAMERA");
            if (!z70.b.f()) {
                if (z70.b.e()) {
                    th(arrayList, "android.permission.READ_MEDIA_IMAGES");
                } else {
                    th(arrayList, "android.permission.READ_EXTERNAL_STORAGE");
                }
                if (bp.b.c()) {
                    th(arrayList, "android.permission.WRITE_EXTERNAL_STORAGE");
                }
            }
        } else if (!th(arrayList, "android.permission.CAMERA")) {
            Fh();
            Eh(null);
            return;
        } else if (yh(arrayList)) {
            Gh();
            Eh(null);
            return;
        }
        if (arrayList.isEmpty()) {
            Bh();
        } else {
            requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), 4);
        }
    }

    private boolean yh(List<String> list) {
        if (z70.b.f()) {
            return false;
        }
        return bp.b.c() ? Build.VERSION.SDK_INT >= 33 ? (th(list, "android.permission.READ_MEDIA_IMAGES") && th(list, "android.permission.WRITE_EXTERNAL_STORAGE")) ? false : true : (th(list, "android.permission.READ_EXTERNAL_STORAGE") && th(list, "android.permission.WRITE_EXTERNAL_STORAGE")) ? false : true : Build.VERSION.SDK_INT >= 33 ? !th(list, "android.permission.READ_MEDIA_IMAGES") : !th(list, "android.permission.READ_EXTERNAL_STORAGE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh(ValueCallback<Uri[]> valueCallback) {
        this.f21192s = valueCallback;
        Ah();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        String strC;
        String strInsertImage;
        super.onActivityResult(i11, i12, intent);
        if (i12 != -1) {
            Eh(null);
            return;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                Eh(null);
                return;
            }
            try {
                strInsertImage = MediaStore.Images.Media.insertImage(getContentResolver(), f21183w.getAbsolutePath(), "", "");
            } catch (FileNotFoundException e11) {
                e11.printStackTrace();
                strInsertImage = null;
            }
            Uri uriFromFile = strInsertImage != null ? Uri.parse(strInsertImage) : null;
            if (vz.b.f91870a.equalsIgnoreCase("android4.4.4")) {
                uriFromFile = Uri.fromFile(f21183w);
            }
            ValueCallback<Uri> valueCallback = this.f21191r;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(uriFromFile);
            }
            ValueCallback<Uri[]> valueCallback2 = this.f21192s;
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(new Uri[]{uriFromFile});
            }
            this.f21191r = null;
            this.f21192s = null;
            return;
        }
        Uri data = intent == null ? null : intent.getData();
        if (data != null && vz.b.f91870a.equalsIgnoreCase("android4.4.4") && (strC = tm.a.c(this, data)) != null) {
            if (!strC.startsWith("file://")) {
                strC = "file://" + strC;
            }
            data = Uri.parse(strC);
        }
        ValueCallback<Uri> valueCallback3 = this.f21191r;
        if (valueCallback3 != null) {
            valueCallback3.onReceiveValue(data);
        }
        ValueCallback<Uri[]> valueCallback4 = this.f21192s;
        if (valueCallback4 != null) {
            valueCallback4.onReceiveValue(new Uri[]{data});
        }
        this.f21191r = null;
        this.f21192s = null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f21185g.canGoBack()) {
            this.f21185g.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != i.feed_back_reflash_layout) {
            if (id2 == i.title_bar_close) {
                if (this.f21185g.canGoBack()) {
                    this.f21185g.goBack();
                    return;
                } else {
                    finish();
                    return;
                }
            }
            return;
        }
        if (tm.a.i(this)) {
            this.f21185g.setVisibility(0);
            this.f21187k.setVisibility(8);
            this.f21186i.setProgress(0);
            this.f21186i.setVisibility(0);
            Dh(this.f21184f);
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"JavascriptInterface"})
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.feedback);
        this.f21190q = new r(this);
        uh();
        initView();
        initData();
        wh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        WebView webView = this.f21185g;
        if (webView != null) {
            webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            this.f21185g.clearHistory();
            ((ViewGroup) this.f21185g.getParent()).removeView(this.f21185g);
            this.f21185g.destroy();
            this.f21185g = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            if (this.f21185g.canGoBack()) {
                this.f21185g.goBack();
                return true;
            }
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        boolean z11 = false;
        boolean z12 = true;
        if (i11 == 3) {
            int length = iArr.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    z11 = true;
                    break;
                } else if (iArr[i12] != 0) {
                    break;
                } else {
                    i12++;
                }
            }
            if (z11) {
                Ch();
                return;
            } else {
                Gh();
                Eh(null);
                return;
            }
        }
        if (i11 != 4) {
            return;
        }
        boolean z13 = true;
        for (int i13 = 0; i13 < strArr.length; i13++) {
            if ("android.permission.CAMERA".equals(strArr[i13])) {
                if (iArr[i13] != 0) {
                    z12 = false;
                }
            } else if (("android.permission.READ_MEDIA_IMAGES".equals(strArr[i13]) || "android.permission.READ_EXTERNAL_STORAGE".equals(strArr[i13]) || "android.permission.WRITE_EXTERNAL_STORAGE".equals(strArr[i13])) && iArr[i13] != 0) {
                z13 = false;
            }
        }
        if (z12 && z13) {
            try {
                Bh();
            } catch (Exception e11) {
                qb0.a.b("permission error --- " + e11.getMessage());
            }
        } else if (z12) {
            Gh();
            Eh(null);
        } else {
            Fh();
            Eh(null);
        }
        r10.d.H0().t1();
    }

    @Override // com.tplink.libbaseui.base.core.r.a
    public void handleMessage(Message message) {
    }
}
