package com.tplink.iot.view.feedback;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.core.net.MailTo;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.widget.viewgroup.AutoScrolledWebView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.i;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libutility.enumerate.EnumDeviceType;
import g80.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/feedback/HelpAndFeedbackActivity")
public class HelpAndFeedbackActivity extends BaseActivity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f50152b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f50156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f50157g;

    @BindView
    TextView mFeedback;

    @BindView
    AutoScrolledWebView mFeedbackWebView;

    @BindView
    ProgressBar mLoadingProgress;

    @BindView
    View mRefreshLayout;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MenuItem f50151a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f50153c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f50154d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f50155e = "";

    private class b extends WebChromeClient {
        private b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i11) {
            if (i11 == 100) {
                HelpAndFeedbackActivity.this.mLoadingProgress.setVisibility(8);
            } else {
                HelpAndFeedbackActivity.this.mLoadingProgress.setProgress(i11);
            }
        }
    }

    private void gh() {
        if (this.mFeedbackWebView.canGoBack()) {
            this.mFeedbackWebView.goBack();
        } else {
            finish();
        }
    }

    private static String[] hh(EnumFeedbackCategory enumFeedbackCategory) {
        if (enumFeedbackCategory == null) {
            return null;
        }
        ArrayList<List> arrayList = new ArrayList();
        arrayList.add(Arrays.asList(EnumFeedbackCategory.CAMERA, EnumFeedbackCategory.KASA_CAMERA));
        arrayList.add(Arrays.asList(EnumFeedbackCategory.PLUG, EnumFeedbackCategory.KASA_PLUG));
        arrayList.add(Arrays.asList(EnumFeedbackCategory.BULB, EnumFeedbackCategory.KASA_BULB));
        arrayList.add(Arrays.asList(EnumFeedbackCategory.LIGHT_STRIP, EnumFeedbackCategory.KASA_LIGHT_STRIP));
        arrayList.add(Arrays.asList(EnumFeedbackCategory.HUB, EnumFeedbackCategory.KASA_HUB));
        arrayList.add(Arrays.asList(EnumFeedbackCategory.SWITCH, EnumFeedbackCategory.KASA_SWITCH));
        for (List list : arrayList) {
            if (list.contains(enumFeedbackCategory)) {
                String[] strArr = new String[list.size()];
                for (int i11 = 0; i11 < list.size(); i11++) {
                    strArr[i11] = ((EnumFeedbackCategory) list.get(i11)).getValue();
                }
                return strArr;
            }
        }
        return new String[]{enumFeedbackCategory.getValue()};
    }

    private void ih() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.f50153c = extras.getBoolean("help_feed_back_device_setup_fail_flag");
            this.f50154d = extras.getString("help_feed_back_device_faq_url", "");
            this.f50155e = extras.getString("help_feed_back_device_name", "");
            this.f50156f = extras.getString("help_feed_back_device_type", EnumDeviceType.UNKNOWN.getDeviceType());
            this.f50157g = extras.getStringArray("help_feed_back_feedback_category");
        }
        if (org.apache.commons.lang.a.d(this.f50157g)) {
            this.f50157g = new String[]{EnumFeedbackCategory.fromDeviceType(this.f50156f).getValue()};
        }
    }

    @SuppressLint({"JavascriptInterface"})
    private void initView() {
        setToolbarTitle(this.f50155e);
        this.mLoadingProgress.setMax(100);
        this.mLoadingProgress.setVisibility(0);
        this.mRefreshLayout.setVisibility(8);
        jh();
        this.mFeedbackWebView.setWebViewClient(new c());
        this.mFeedbackWebView.setWebChromeClient(new b());
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void jh() {
        this.mFeedbackWebView.getSettings().setJavaScriptEnabled(true);
        this.mFeedbackWebView.getSettings().setDefaultTextEncodingName("UTF-8");
        this.mFeedbackWebView.getSettings().setAllowFileAccess(false);
        this.mFeedbackWebView.getSettings().setAllowContentAccess(true);
        this.mFeedbackWebView.getSettings().setSavePassword(false);
        this.mFeedbackWebView.getSettings().setDomStorageEnabled(true);
        this.mFeedbackWebView.getSettings().setCacheMode(2);
        this.mFeedbackWebView.getSettings().setSupportZoom(false);
        this.mFeedbackWebView.getSettings().setBuiltInZoomControls(false);
        this.mFeedbackWebView.setLayerType(1, null);
    }

    public static void kh(Context context, String str, String str2, String str3, String str4, EnumFeedbackCategory enumFeedbackCategory) {
        Intent intent = new Intent(context, (Class<?>) HelpAndFeedbackActivity.class);
        intent.putExtra("help_feed_back_device_faq_url", str);
        intent.putExtra("help_feed_back_device_name", str2);
        intent.putExtra("help_feed_back_device_type", str3);
        intent.putExtra("help_feed_back_device_model", str4);
        intent.putExtra("help_feed_back_feedback_category", hh(enumFeedbackCategory));
        context.startActivity(intent);
    }

    public static void lh(Context context, String str, String str2, String str3, String str4) {
        Intent intent = new Intent(context, (Class<?>) HelpAndFeedbackActivity.class);
        intent.putExtra("help_feed_back_device_setup_fail_flag", true);
        intent.putExtra("help_feed_back_device_faq_url", str);
        intent.putExtra("help_feed_back_device_name", str2);
        intent.putExtra("help_feed_back_device_type", str3);
        intent.putExtra("help_feed_back_device_model", str4);
        context.startActivity(intent);
    }

    public static void mh(Context context, String str, String str2, EnumFeedbackCategory[] enumFeedbackCategoryArr) {
        Intent intent = new Intent(context, (Class<?>) HelpAndFeedbackActivity.class);
        intent.putExtra("help_feed_back_device_faq_url", str);
        intent.putExtra("help_feed_back_device_name", str2);
        ArrayList arrayList = new ArrayList();
        for (EnumFeedbackCategory enumFeedbackCategory : enumFeedbackCategoryArr) {
            arrayList.add(enumFeedbackCategory.getValue());
        }
        intent.putExtra("help_feed_back_feedback_category", (String[]) arrayList.toArray(new String[0]));
        context.startActivity(intent);
    }

    private void nh() {
        if (!g0.g(this)) {
            this.f50152b = true;
            this.mRefreshLayout.setVisibility(0);
            this.mFeedbackWebView.setVisibility(8);
            this.mLoadingProgress.setVisibility(8);
            return;
        }
        this.f50152b = false;
        this.mLoadingProgress.setProgress(0);
        this.mLoadingProgress.setVisibility(0);
        qb0.a.f("Feedback", "FAQ URL: " + this.f50154d);
        this.mFeedbackWebView.loadUrl(this.f50154d);
    }

    @OnClick
    void gotoSelectFeedbackDeviceActivity() {
        Intent intent = new Intent(this, (Class<?>) SelectFeedbackDeviceActivity.class);
        intent.putExtra("help_feed_back_device_type", this.f50156f);
        intent.putExtra("help_feed_back_feedback_category", this.f50157g);
        String strA = kt.d.a();
        if (this.f50153c) {
            intent.setClass(this, FeedBackWebActivity.class);
            intent.putExtra("feed_back_faq_params", kt.d.c(this, null, this.f50155e));
        } else if (this.f50154d.startsWith(i.a()) && this.f50154d.contains(strA)) {
            intent.putExtra("help_feed_back_total_product_type", this.f50154d.replace(strA, "").substring(i.a().length()));
        } else if (this.f50154d.startsWith("https://www.tapo.com/app/#/support-center/?productType=") && this.f50154d.contains(strA)) {
            String strSubstring = this.f50154d.replace(strA, "").substring(55);
            if (!TextUtils.isEmpty(strSubstring)) {
                if (strSubstring.contains("robotVac")) {
                    strSubstring = getString(R.string.robot_vac_param);
                }
                intent.putExtra("help_feed_back_total_product_type", strSubstring);
            }
        } else {
            intent.putExtra("help_feed_back_total_product_type", "");
        }
        startActivity(intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        gh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_help_and_feed_back_webview);
        ButterKnife.a(this);
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        ih();
        initView();
        nh();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.common_close, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.common_close);
        this.f50151a = menuItemFindItem;
        menuItemFindItem.setVisible(false);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        AutoScrolledWebView autoScrolledWebView;
        super.onDestroy();
        if (k.a() == 0 || (autoScrolledWebView = this.mFeedbackWebView) == null) {
            return;
        }
        autoScrolledWebView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
        this.mFeedbackWebView.clearHistory();
        ((ViewGroup) this.mFeedbackWebView.getParent()).removeView(this.mFeedbackWebView);
        this.mFeedbackWebView.destroy();
        this.mFeedbackWebView = null;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            gh();
            return false;
        }
        if (itemId != R.id.common_close) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @OnClick
    void refreshLayout() {
        nh();
    }

    private class c extends WebViewClient {

        class a implements TPMaterialDialogV2.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f50160a;

            a(String str) {
                this.f50160a = str;
            }

            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public void onClick(View view) {
                Intent intent = new Intent("android.intent.action.DIAL");
                intent.setData(Uri.parse(this.f50160a));
                HelpAndFeedbackActivity.this.startActivity(intent);
            }
        }

        private c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            HelpAndFeedbackActivity helpAndFeedbackActivity;
            View view;
            super.onPageFinished(webView, str);
            if (HelpAndFeedbackActivity.this.f50151a != null) {
                MenuItem menuItem = HelpAndFeedbackActivity.this.f50151a;
                AutoScrolledWebView autoScrolledWebView = HelpAndFeedbackActivity.this.mFeedbackWebView;
                menuItem.setVisible(autoScrolledWebView != null && autoScrolledWebView.canGoBack());
            }
            if (HelpAndFeedbackActivity.this.f50152b || (view = (helpAndFeedbackActivity = HelpAndFeedbackActivity.this).mRefreshLayout) == null || helpAndFeedbackActivity.mFeedbackWebView == null) {
                return;
            }
            view.setVisibility(8);
            HelpAndFeedbackActivity.this.mFeedbackWebView.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            qb0.a.f("HelpAndFeedback", "onReceivedError: " + i11 + " description: " + str + " failingUrl: " + str2);
            super.onReceivedError(webView, i11, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            qb0.a.f("HelpAndFeedback", "onReceivedHttpError WebResourceRequest: " + l.j(webResourceRequest));
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(api = 21)
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("tel:")) {
                new TPMaterialDialogV2.Builder(HelpAndFeedbackActivity.this).k(str.substring(4), R.color.feedback_call_title_color).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.feed_back_hotline_call, R.color.common_iot_main_blue, new a(str)).g(8, 8).create().show();
                return true;
            }
            if (!str.startsWith(MailTo.MAILTO_SCHEME)) {
                HelpAndFeedbackActivity.this.mLoadingProgress.setProgress(0);
                HelpAndFeedbackActivity.this.mLoadingProgress.setVisibility(0);
                return super.shouldOverrideUrlLoading(webView, str);
            }
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse(str));
            HelpAndFeedbackActivity.this.startActivity(intent);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            qb0.a.f("HelpAndFeedback", "onReceivedError WebResourceRequest: " + l.j(webResourceRequest) + " WebResourceError: " + l.i(webResourceError));
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }
}
