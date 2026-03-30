package com.tplink.hellotp.features.accountmanagement.createaccount;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.ConsentUrlHelper;
import com.tplink.hellotp.util.r;
import u7.f;
import u7.i;
import u7.j;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class TermsOfUseWebViewFragment extends DialogFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f11451c = "TermsOfUseWebViewFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UrlType f11452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11453b;

    public enum UrlType {
        TOU,
        UEIP,
        PP
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TermsOfUseWebViewFragment.this.dismiss();
        }
    }

    class b extends WebViewClient {
        b() {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (TermsOfUseWebViewFragment.this.isVisible()) {
                TermsOfUseWebViewFragment.this.Rc();
            }
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(TermsOfUseWebViewFragment.this.f11453b));
            TermsOfUseWebViewFragment.this.startActivity(intent);
            dialogInterface.dismiss();
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            TermsOfUseWebViewFragment.this.dismiss();
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11458a;

        static {
            int[] iArr = new int[UrlType.values().length];
            f11458a = iArr;
            try {
                iArr[UrlType.PP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11458a[UrlType.TOU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11458a[UrlType.UEIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static TermsOfUseWebViewFragment Pc(UrlType urlType) {
        TermsOfUseWebViewFragment termsOfUseWebViewFragment = new TermsOfUseWebViewFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("EXTRA_WEB_PAGE_TYPE", urlType);
        termsOfUseWebViewFragment.setArguments(bundle);
        return termsOfUseWebViewFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rc() {
        AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) getActivity().getSupportFragmentManager().findFragmentByTag("TOUErrorDialog");
        if (alertStyleDialogFragmentGd == null) {
            AlertDialog.Builder builderPc = AlertStyleDialogFragment.Pc(getActivity(), q.AppAlertDialog);
            builderPc.setPositiveButton(p.cloud_view_terms_online_uppercase, new c());
            builderPc.setNegativeButton(p.button_dismiss, new d());
            alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getActivity().getString(p.cloud_unable_load_terms), getActivity().getString(p.cloud_unable_load_terms_sub_text), builderPc);
        }
        alertStyleDialogFragmentGd.setCancelable(true);
        alertStyleDialogFragmentGd.sd(getActivity(), "TOUErrorDialog");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_with_exit_webview, viewGroup, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f11452a = (UrlType) arguments.getSerializable("EXTRA_WEB_PAGE_TYPE");
        }
        TextView textView = (TextView) viewInflate.findViewById(i.title_text_view);
        int i11 = e.f11458a[this.f11452a.ordinal()];
        if (i11 == 1) {
            textView.setText(getString(p.about_item_title_privacy));
        } else if (i11 == 2) {
            textView.setText(getString(p.cloud_terms_of_use_title));
        } else if (i11 == 3) {
            textView.setText(getString(p.check_experience_improvement_sub_str));
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.findViewById(i.view_exit).setOnClickListener(new a());
        setHasOptionsMenu(true);
        int i11 = e.f11458a[this.f11452a.ordinal()];
        if (i11 == 1) {
            this.f11453b = ConsentUrlHelper.a(getActivity(), ConsentUrlHelper.UserConsentType.PP);
        } else if (i11 == 2) {
            this.f11453b = ConsentUrlHelper.a(getActivity(), ConsentUrlHelper.UserConsentType.TOU);
        } else if (i11 == 3) {
            this.f11453b = tm.a.d();
        }
        r.a(f11451c, " ToU URL for country is " + this.f11453b);
        if (TextUtils.isEmpty(this.f11453b)) {
            dismiss();
        }
        WebView webView = (WebView) view.findViewById(i.web_content);
        webView.setBackgroundColor(getResources().getColor(f.off_white));
        webView.getSettings().setCacheMode(2);
        webView.loadUrl(this.f11453b);
        webView.setWebViewClient(new b());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setAllowContentAccess(false);
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setSavePassword(false);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
