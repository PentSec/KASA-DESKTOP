package com.tplink.iot.view.feedback;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.net.MailTo;
import com.tplink.iot.Utils.TPMaterialDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.i;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtapocameraapi.repo.CommonCameraRepository;
import com.tplink.libtapocameraapi.repo.LdcDianoseSettingRepository;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import df0.l;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ze0.q;
import ze0.t;

/* JADX INFO: loaded from: classes5.dex */
public class FeedBackWebActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static File f50126r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f50132f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ValueCallback<Uri> f50135k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ValueCallback<Uri[]> f50136o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f50137p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CameraLoadingView f50138q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebView f50127a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ProgressBar f50128b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f50129c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MenuItem f50130d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TPMaterialDialog f50131e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<String> f50133g = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, String> f50134i = new HashMap();

    class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            FeedBackWebActivity.this.Nh();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FeedBackWebActivity.this.Sh();
            FeedBackWebActivity.this.f50131e.dismiss();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FeedBackWebActivity.this.Rh();
            FeedBackWebActivity.this.f50131e.dismiss();
        }
    }

    class d implements TPMaterialDialogV2.d {
        d() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            FeedBackWebActivity.this.startActivityForResult(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + FeedBackWebActivity.this.getPackageName())), 5);
        }
    }

    class e implements TPMaterialDialogV2.d {
        e() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            FeedBackWebActivity.this.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + FeedBackWebActivity.this.getPackageName())));
        }
    }

    public class f {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FeedBackWebActivity.this.finish();
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FeedBackWebActivity.this.finish();
            }
        }

        public f() {
        }

        @JavascriptInterface
        public String getAppParameters() {
            return FeedBackWebActivity.this.f50132f;
        }

        @JavascriptInterface
        public String getDutEncryptLog(String str) {
            if (str == null) {
                return "";
            }
            String str2 = (String) FeedBackWebActivity.this.f50134i.get(xc0.d.a(str));
            return str2 != null ? str2 : "";
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
        @android.webkit.JavascriptInterface
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void postMessage(java.lang.String r4) {
            /*
                r3 = this;
                if (r4 == 0) goto L5d
                org.json.b r0 = new org.json.b     // Catch: org.json.JSONException -> L59
                r0.<init>(r4)     // Catch: org.json.JSONException -> L59
                java.lang.String r4 = "message"
                java.lang.String r4 = r0.getString(r4)     // Catch: org.json.JSONException -> L59
                if (r4 == 0) goto L5d
                int r0 = r4.hashCode()     // Catch: org.json.JSONException -> L59
                r1 = -1357520532(0xffffffffaf15e16c, float:-1.3631557E-10)
                r2 = 1
                if (r0 == r1) goto L29
                r1 = 348678395(0x14c868fb, float:2.0236247E-26)
                if (r0 == r1) goto L1f
                goto L33
            L1f:
                java.lang.String r0 = "submitted"
                boolean r4 = r4.equals(r0)     // Catch: org.json.JSONException -> L59
                if (r4 == 0) goto L33
                r4 = 0
                goto L34
            L29:
                java.lang.String r0 = "closed"
                boolean r4 = r4.equals(r0)     // Catch: org.json.JSONException -> L59
                if (r4 == 0) goto L33
                r4 = r2
                goto L34
            L33:
                r4 = -1
            L34:
                r0 = 500(0x1f4, double:2.47E-321)
                if (r4 == 0) goto L4a
                if (r4 == r2) goto L3b
                goto L5d
            L3b:
                com.tplink.iot.view.feedback.FeedBackWebActivity r4 = com.tplink.iot.view.feedback.FeedBackWebActivity.this     // Catch: org.json.JSONException -> L59
                com.tplink.libbaseui.base.core.r r4 = com.tplink.iot.view.feedback.FeedBackWebActivity.oh(r4)     // Catch: org.json.JSONException -> L59
                com.tplink.iot.view.feedback.FeedBackWebActivity$f$b r2 = new com.tplink.iot.view.feedback.FeedBackWebActivity$f$b     // Catch: org.json.JSONException -> L59
                r2.<init>()     // Catch: org.json.JSONException -> L59
                r4.postDelayed(r2, r0)     // Catch: org.json.JSONException -> L59
                goto L5d
            L4a:
                com.tplink.iot.view.feedback.FeedBackWebActivity r4 = com.tplink.iot.view.feedback.FeedBackWebActivity.this     // Catch: org.json.JSONException -> L59
                com.tplink.libbaseui.base.core.r r4 = com.tplink.iot.view.feedback.FeedBackWebActivity.nh(r4)     // Catch: org.json.JSONException -> L59
                com.tplink.iot.view.feedback.FeedBackWebActivity$f$a r2 = new com.tplink.iot.view.feedback.FeedBackWebActivity$f$a     // Catch: org.json.JSONException -> L59
                r2.<init>()     // Catch: org.json.JSONException -> L59
                r4.postDelayed(r2, r0)     // Catch: org.json.JSONException -> L59
                goto L5d
            L59:
                r4 = move-exception
                r4.printStackTrace()
            L5d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.feedback.FeedBackWebActivity.f.postMessage(java.lang.String):void");
        }
    }

    private class g extends WebChromeClient {
        private g() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i11) {
            if (i11 == 100) {
                FeedBackWebActivity.this.f50128b.setVisibility(8);
            } else {
                FeedBackWebActivity.this.f50128b.setProgress(i11);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            FeedBackWebActivity.this.setToolbarTitle(str);
            super.onReceivedTitle(webView, str);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            FeedBackWebActivity.this.Kh(valueCallback);
            return true;
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
            FeedBackWebActivity.this.Jh(valueCallback);
        }

        /* synthetic */ g(FeedBackWebActivity feedBackWebActivity, a aVar) {
            this();
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
            FeedBackWebActivity.this.Jh(valueCallback);
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback) {
            FeedBackWebActivity.this.Jh(valueCallback);
        }
    }

    private class h extends WebViewClient {

        class a implements TPMaterialDialogV2.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f50149a;

            a(String str) {
                this.f50149a = str;
            }

            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public void onClick(View view) {
                Intent intent = new Intent("android.intent.action.DIAL");
                intent.setData(Uri.parse(this.f50149a));
                FeedBackWebActivity.this.startActivity(intent);
            }
        }

        private h() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (FeedBackWebActivity.this.f50130d != null) {
                FeedBackWebActivity.this.f50130d.setVisible(FeedBackWebActivity.this.f50127a != null && FeedBackWebActivity.this.f50127a.canGoBack());
            }
            if (FeedBackWebActivity.this.f50137p || FeedBackWebActivity.this.f50129c == null || FeedBackWebActivity.this.f50127a == null) {
                return;
            }
            FeedBackWebActivity.this.f50129c.setVisibility(8);
            FeedBackWebActivity.this.f50127a.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            FeedBackWebActivity.this.f50137p = true;
            if (FeedBackWebActivity.this.f50129c != null && FeedBackWebActivity.this.f50127a != null) {
                FeedBackWebActivity.this.f50129c.setVisibility(0);
                FeedBackWebActivity.this.f50127a.setVisibility(8);
            }
            super.onReceivedError(webView, i11, str, str2);
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(api = 21)
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("tel:")) {
                new TPMaterialDialogV2.Builder(FeedBackWebActivity.this).k(str.substring(4), R.color.feedback_call_title_color).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.feed_back_hotline_call, R.color.common_iot_main_blue, new a(str)).g(8, 8).create().show();
                return true;
            }
            if (!str.startsWith(MailTo.MAILTO_SCHEME)) {
                FeedBackWebActivity.this.f50128b.setProgress(0);
                FeedBackWebActivity.this.f50128b.setVisibility(0);
                return super.shouldOverrideUrlLoading(webView, str);
            }
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse(str));
            FeedBackWebActivity.this.startActivity(intent);
            return true;
        }

        /* synthetic */ h(FeedBackWebActivity feedBackWebActivity, a aVar) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            FeedBackWebActivity.this.f50137p = true;
            if (FeedBackWebActivity.this.f50129c != null && FeedBackWebActivity.this.f50127a != null) {
                FeedBackWebActivity.this.f50129c.setVisibility(0);
                FeedBackWebActivity.this.f50127a.setVisibility(8);
            }
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    public static File Ah(@NonNull Context context) {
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

    @SuppressLint({"SetJavaScriptEnabled"})
    private void Bh() {
        this.f50127a.getSettings().setJavaScriptEnabled(true);
        this.f50127a.getSettings().setDefaultTextEncodingName("UTF-8");
        this.f50127a.getSettings().setAllowFileAccess(false);
        this.f50127a.getSettings().setAllowContentAccess(true);
        this.f50127a.getSettings().setSavePassword(false);
        this.f50127a.getSettings().setDomStorageEnabled(true);
        this.f50127a.getSettings().setCacheMode(2);
        this.f50127a.getSettings().setSupportZoom(false);
        this.f50127a.getSettings().setBuiltInZoomControls(false);
    }

    @TargetApi(23)
    private void Ch() {
        ArrayList arrayList = new ArrayList();
        if (r10.d.H0().I0()) {
            wh(arrayList, "android.permission.CAMERA");
            if (!z70.b.f()) {
                if (z70.b.e()) {
                    wh(arrayList, "android.permission.READ_MEDIA_IMAGES");
                } else {
                    wh(arrayList, "android.permission.READ_EXTERNAL_STORAGE");
                }
                if (bp.b.c()) {
                    wh(arrayList, "android.permission.WRITE_EXTERNAL_STORAGE");
                }
            }
        } else if (!wh(arrayList, "android.permission.CAMERA")) {
            Ph();
            Nh();
            return;
        } else if (Dh(arrayList)) {
            Qh();
            Nh();
            return;
        }
        if (arrayList.isEmpty()) {
            Lh();
        } else {
            requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), 4);
        }
    }

    private boolean Dh(List<String> list) {
        if (z70.b.f()) {
            return false;
        }
        return bp.b.c() ? z70.b.e() ? (wh(list, "android.permission.READ_MEDIA_IMAGES") && wh(list, "android.permission.WRITE_EXTERNAL_STORAGE")) ? false : true : (wh(list, "android.permission.READ_EXTERNAL_STORAGE") && wh(list, "android.permission.WRITE_EXTERNAL_STORAGE")) ? false : true : z70.b.e() ? !wh(list, "android.permission.READ_MEDIA_IMAGES") : !wh(list, "android.permission.READ_EXTERNAL_STORAGE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean Eh(ALCameraDevice aLCameraDevice, String str) throws Exception {
        if (!TextUtils.isEmpty(aLCameraDevice.getMacAddress())) {
            this.f50134i.put(xc0.d.a(aLCameraDevice.getMacAddress()), str);
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t Fh(LdcDianoseSettingRepository ldcDianoseSettingRepository, final ALCameraDevice aLCameraDevice, CameraComponent cameraComponent) throws Exception {
        return cameraComponent.hasComponent(ComponentType.DIAGNOSE) ? ldcDianoseSettingRepository.M().i0(new l() { // from class: com.tplink.iot.view.feedback.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f50181a.Eh(aLCameraDevice, (String) obj);
            }
        }).t0(Boolean.TRUE) : q.h0(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh() throws Exception {
        this.f50138q.a();
        this.f50127a.setVisibility(0);
        Ih();
    }

    private void Ih() {
        if (!g0.g(this)) {
            this.f50137p = true;
            this.f50129c.setVisibility(0);
            this.f50127a.setVisibility(8);
            this.f50128b.setVisibility(8);
            return;
        }
        this.f50137p = false;
        setToolbarTitle("");
        this.f50128b.setProgress(0);
        this.f50128b.setVisibility(0);
        this.f50129c.setVisibility(8);
        this.f50127a.loadUrl(i.b() + kt.d.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jh(ValueCallback<Uri> valueCallback) {
        this.f50135k = valueCallback;
        Oh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh(ValueCallback<Uri[]> valueCallback) {
        this.f50136o = valueCallback;
        Oh();
    }

    private void Lh() {
        File fileAh = Ah(this);
        if (fileAh == null) {
            f0.C(this, getString(R.string.common_operation_failed));
            return;
        }
        File file = new File(fileAh, "tapo_feedback");
        if (!file.exists()) {
            file.mkdirs();
        }
        f50126r = new File(file + File.separator + "img_" + String.valueOf(System.currentTimeMillis()) + ".png");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getApplicationContext().getPackageName());
        sb2.append(".provider");
        Uri uriForFile = FileProvider.getUriForFile(this, sb2.toString(), f50126r);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, 2);
    }

    private void Mh() {
        Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        startActivityForResult(intent, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nh() {
        ValueCallback<Uri[]> valueCallback = this.f50136o;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
            this.f50136o = null;
        }
        ValueCallback<Uri> valueCallback2 = this.f50135k;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
            this.f50135k = null;
        }
    }

    private void Oh() {
        if (this.f50131e == null) {
            View viewInflate = getLayoutInflater().inflate(R.layout.layout_change_icon_dlg, (ViewGroup) null);
            TPMaterialDialog tPMaterialDialogCreate = new TPMaterialDialog.Builder(this).d(viewInflate).setCancelable(true).c(false).create();
            this.f50131e = tPMaterialDialogCreate;
            tPMaterialDialogCreate.setOnCancelListener(new a());
            View viewFindViewById = viewInflate.findViewById(R.id.dlg_take_photo);
            View viewFindViewById2 = viewInflate.findViewById(R.id.dlg_chose_album);
            viewFindViewById.setOnClickListener(new b());
            viewFindViewById2.setOnClickListener(new c());
        }
        this.f50131e.show();
    }

    private void Ph() {
        new TPMaterialDialogV2.Builder(this).setTitle(R.string.common_permissions).setMessage(R.string.login_deny_storage_permission_message).p(R.string.action_settings, new e()).g(8, 8).l(R.string.common_cancel, R.color.common_iot_light_black, null).show();
    }

    private void Qh() {
        new TPMaterialDialogV2.Builder(this).setTitle(R.string.login_deny_storage_permission_title).setMessage(R.string.login_deny_storage_permission_message).p(R.string.action_settings, new d()).g(8, 8).l(R.string.common_cancel, R.color.common_iot_light_black, null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rh() {
        if (z70.b.f()) {
            Mh();
            return;
        }
        if ((z70.b.e() ? checkSelfPermission("android.permission.READ_MEDIA_IMAGES") : checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE")) == 0) {
            Mh();
        } else if (z70.b.e()) {
            requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES"}, 3);
        } else {
            requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sh() {
        Ch();
    }

    @SuppressLint({"JavascriptInterface"})
    private void initView() {
        setToolbarTitle("");
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.feedback_progressbar);
        this.f50128b = progressBar;
        progressBar.setMax(100);
        this.f50128b.setVisibility(0);
        View viewFindViewById = findViewById(R.id.feed_back_reflash_layout);
        this.f50129c = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f50129c.setOnClickListener(this);
        this.f50127a = (WebView) findViewById(R.id.feed_back_webview);
        Bh();
        a aVar = null;
        this.f50127a.setWebViewClient(new h(this, aVar));
        this.f50127a.setWebChromeClient(new g(this, aVar));
        this.f50127a.addJavascriptInterface(new f(), "uploadDeviceInfo");
        this.f50138q = (CameraLoadingView) findViewById(R.id.live_loading_view);
    }

    @TargetApi(23)
    private boolean wh(List<String> list, String str) {
        if (checkSelfPermission(str) == 0) {
            return true;
        }
        list.add(str);
        return shouldShowRequestPermissionRationale(str);
    }

    private void xh() {
        if (this.f50127a.canGoBack()) {
            this.f50127a.goBack();
        } else {
            finish();
        }
    }

    private q<Boolean> yh(String str) {
        String strH = ac0.a.h(str);
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strH);
        if (!(baseALIoTDeviceW0 instanceof ALCameraDevice)) {
            return q.h0(Boolean.FALSE);
        }
        final ALCameraDevice aLCameraDevice = (ALCameraDevice) baseALIoTDeviceW0;
        if (aLCameraDevice.isRemoteOnly()) {
            return q.h0(Boolean.FALSE);
        }
        CommonCameraRepository commonCameraRepository = (CommonCameraRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(strH, CommonCameraRepository.class);
        final LdcDianoseSettingRepository ldcDianoseSettingRepository = (LdcDianoseSettingRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(strH, LdcDianoseSettingRepository.class);
        return commonCameraRepository.V1().P(new l() { // from class: com.tplink.iot.view.feedback.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f50178a.Fh(ldcDianoseSettingRepository, aLCameraDevice, (CameraComponent) obj);
            }
        });
    }

    private void zh() {
        if (getIntent() == null || getIntent().getExtras() == null) {
            return;
        }
        Bundle extras = getIntent().getExtras();
        this.f50132f = extras.getString("feed_back_faq_params", "");
        this.f50133g = extras.getStringArrayList("feed_back_faq_devices");
    }

    public void Hh() {
        this.f50138q.b();
        this.f50127a.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f50133g) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(yh(str));
            }
        }
        q.l0(arrayList).R0(jf0.a.c()).o0(bf0.a.a()).A(new df0.a() { // from class: com.tplink.iot.view.feedback.a
            @Override // df0.a
            public final void run() throws Exception {
                this.f50177a.Gh();
            }
        }).L0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        String strB;
        String strInsertImage;
        super.onActivityResult(i11, i12, intent);
        if (i12 != -1) {
            Nh();
            return;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                Nh();
                return;
            }
            try {
                strInsertImage = MediaStore.Images.Media.insertImage(getContentResolver(), f50126r.getAbsolutePath(), "", "");
            } catch (FileNotFoundException e11) {
                e11.printStackTrace();
                strInsertImage = null;
            }
            Uri uriFromFile = strInsertImage != null ? Uri.parse(strInsertImage) : null;
            if (vz.b.f91870a.equalsIgnoreCase("android4.4.4")) {
                uriFromFile = Uri.fromFile(f50126r);
            }
            ValueCallback<Uri> valueCallback = this.f50135k;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(uriFromFile);
            }
            ValueCallback<Uri[]> valueCallback2 = this.f50136o;
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(new Uri[]{uriFromFile});
            }
            this.f50135k = null;
            this.f50136o = null;
            return;
        }
        Uri data = intent == null ? null : intent.getData();
        if (data != null && vz.b.f91870a.equalsIgnoreCase("android4.4.4") && (strB = com.tplink.iot.view.feedback.e.b(this, data)) != null) {
            if (!strB.startsWith("file://")) {
                strB = "file://" + strB;
            }
            data = Uri.parse(strB);
        }
        ValueCallback<Uri> valueCallback3 = this.f50135k;
        if (valueCallback3 != null) {
            valueCallback3.onReceiveValue(data);
        }
        ValueCallback<Uri[]> valueCallback4 = this.f50136o;
        if (valueCallback4 != null) {
            valueCallback4.onReceiveValue(new Uri[]{data});
        }
        this.f50135k = null;
        this.f50136o = null;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        xh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.feed_back_reflash_layout) {
            return;
        }
        Ih();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_feed_back_webview);
        zh();
        initView();
        List<String> list = this.f50133g;
        if (list == null || list.isEmpty()) {
            Ih();
        } else {
            Hh();
        }
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_close, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_close);
        this.f50130d = menuItemFindItem;
        menuItemFindItem.setVisible(false);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        WebView webView;
        super.onDestroy();
        if (k.a() == 0 || (webView = this.f50127a) == null) {
            return;
        }
        webView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
        this.f50127a.clearHistory();
        ((ViewGroup) this.f50127a.getParent()).removeView(this.f50127a);
        this.f50127a.destroy();
        this.f50127a = null;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.common_close) {
            finish();
            return true;
        }
        if (itemId != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        xh();
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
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
                Mh();
                return;
            } else {
                Qh();
                Nh();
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
                Lh();
            } catch (Exception e11) {
                qb0.a.b("permission error --- " + e11.getMessage());
            }
        } else if (z12) {
            Qh();
            Nh();
        } else {
            Ph();
            Nh();
        }
        r10.d.H0().t1();
    }
}
