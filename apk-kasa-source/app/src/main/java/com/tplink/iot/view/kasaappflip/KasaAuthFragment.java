package com.tplink.iot.view.kasaappflip;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.authflip.BaseAppFlipFragment;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkNetworkType;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.iot.authentication.model.Authorization;

/* JADX INFO: loaded from: classes5.dex */
public class KasaAuthFragment extends BaseAppFlipFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ButtonWithProgress f55284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f55285e = new c();

    class a implements Observer<String> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            f0.j();
            if (!TextUtils.isEmpty(str)) {
                KasaAuthFragment.this.f55284d.c(false);
                if (f.f55291a[((BaseAppFlipFragment) KasaAuthFragment.this).f49361c.V().ordinal()] != 1) {
                    KasaAuthFragment.this.gd(str);
                } else {
                    KasaAuthFragment.this.cd(str);
                }
            }
            KasaAuthFragment.this.getActivity().finish();
        }
    }

    class b implements Observer<p20.a<Boolean>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(p20.a<Boolean> aVar) {
            if (aVar == null || aVar.b()) {
                return;
            }
            aVar.a();
            ((BaseAppFlipFragment) KasaAuthFragment.this).f49360b.Od("KasaLoginFragment", null);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KasaAuthFragment.this.qd();
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    class e implements DialogInterface.OnClickListener {
        e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
            ((BaseAppFlipFragment) KasaAuthFragment.this).f49361c.o0();
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55291a;

        static {
            int[] iArr = new int[ThirdPartLinkNetworkType.values().length];
            f55291a = iArr;
            try {
                iArr[ThirdPartLinkNetworkType.AMAZON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55291a[ThirdPartLinkNetworkType.GOOGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cd(String str) {
        if (getActivity() == null || getActivity().getIntent() == null || TextUtils.isEmpty(str)) {
            return;
        }
        qb0.a.f("KasaAuthFragment", "getAuthCode Success");
        Uri data = getActivity().getIntent().getData();
        String queryParameter = data.getQueryParameter(DefaultStatesBean.KEY_STATE);
        Uri.Builder builderBuildUpon = Uri.parse(data.getQueryParameter("REDIRECT_URI".toLowerCase())).buildUpon();
        builderBuildUpon.appendQueryParameter(DefaultStatesBean.KEY_STATE, queryParameter);
        builderBuildUpon.appendQueryParameter("code", str);
        requireActivity().startActivity(new Intent("android.intent.action.VIEW", builderBuildUpon.build()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd(String str) {
        if (!TextUtils.isEmpty(str)) {
            qb0.a.f("KasaAuthFragment", "getAuthCode Success");
            Intent intent = new Intent();
            intent.putExtra("AUTHORIZATION_CODE", str);
            requireActivity().setResult(-1, intent);
            return;
        }
        qb0.a.f("KasaAuthFragment", "getAuthCode Fail");
        Intent intent2 = new Intent();
        intent2.putExtra("ERROR_TYPE", 1);
        intent2.putExtra("ERROR_CODE", 1);
        intent2.putExtra("ERROR_DESCRIPTION", "Invalid Request");
        requireActivity().setResult(-2, intent2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(String str) {
        if (this.f49360b != null) {
            this.f49361c.y0(str);
            this.f49360b.Od("WebViewFragment", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(String str) {
        if (this.f49360b != null) {
            this.f49361c.y0(str);
            this.f49360b.Od("WebViewFragment", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qd() {
        AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) getActivity().getSupportFragmentManager().findFragmentByTag("KasaAuthFragmentKEY_DIALOG_TAG");
        if (alertStyleDialogFragmentGd == null) {
            alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(getString(R.string.change_account), getString(R.string.change_account_msg), AlertStyleDialogFragment.Tc(getContext()).setPositiveButton(R.string.alert_confirm_sign_out_title, new e()).setNegativeButton(R.string.button_cancel, new d()));
        }
        if (alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(getActivity(), "KasaAuthFragmentKEY_DIALOG_TAG");
    }

    private void rd() {
        this.f49361c.L().observe(this, new a());
        this.f49361c.S().observe(this, new b());
    }

    private void sd(boolean z11) {
        if (getActivity() == null || getActivity().getIntent() == null || getActivity().getIntent().getData() == null) {
            return;
        }
        Uri data = getActivity().getIntent().getData();
        if (z11) {
            requireActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(data.getQueryParameter("REDIRECT_URI".toLowerCase())).buildUpon().build()));
        } else {
            String queryParameter = data.getQueryParameter("CLIENT_ID".toLowerCase());
            String queryParameter2 = data.getQueryParameter("response_type");
            String queryParameter3 = data.getQueryParameter(DefaultStatesBean.KEY_STATE);
            String queryParameter4 = data.getQueryParameter("SCOPE".toLowerCase());
            String queryParameter5 = data.getQueryParameter("REDIRECT_URI".toLowerCase());
            Uri.Builder builderBuildUpon = Uri.parse(q60.a.a()).buildUpon();
            builderBuildUpon.appendQueryParameter("CLIENT_ID".toLowerCase(), queryParameter);
            builderBuildUpon.appendQueryParameter("response_type", queryParameter2);
            builderBuildUpon.appendQueryParameter(DefaultStatesBean.KEY_STATE, queryParameter3);
            builderBuildUpon.appendQueryParameter("SCOPE".toLowerCase(), queryParameter4);
            builderBuildUpon.appendQueryParameter("REDIRECT_URI".toLowerCase(), queryParameter5);
            Intent intent = new Intent("android.intent.action.VIEW", builderBuildUpon.build());
            intent.addFlags(268435456);
            requireActivity().startActivity(intent);
        }
        getActivity().finish();
    }

    private void td(boolean z11) {
        if (z11) {
            Intent intent = new Intent();
            intent.putExtra("ERROR_TYPE", 2);
            intent.putExtra("ERROR_CODE", 13);
            requireActivity().setResult(-2, intent);
        } else {
            requireActivity().setResult(0, new Intent());
        }
        getActivity().finish();
    }

    @Override // com.tplink.iot.view.authflip.BaseAppFlipFragment
    public int getLayoutId() {
        return R.layout.fragment_layout_google_app_flip;
    }

    public void jd() {
        f0.w(getActivity());
        Authorization authorization = new Authorization();
        if (ThirdPartLinkNetworkType.AMAZON == this.f49361c.V()) {
            Uri data = getActivity().getIntent().getData();
            authorization.setClientId(data.getQueryParameter("CLIENT_ID".toLowerCase()));
            authorization.setRedirectUri(data.getQueryParameter("REDIRECT_URI".toLowerCase()));
        } else {
            Bundle extras = getActivity().getIntent().getExtras();
            authorization.setClientId(extras.getString("CLIENT_ID"));
            authorization.setRedirectUri(extras.getString("REDIRECT_URI"));
        }
        this.f49361c.R(authorization);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.button_link /* 2131362712 */:
                jd();
                break;
            case R.id.button_link_text /* 2131362713 */:
            case R.id.image_nav_icon /* 2131364521 */:
                int i11 = f.f55291a[this.f49361c.V().ordinal()];
                if (i11 == 1) {
                    sd(true);
                    break;
                } else if (i11 == 2) {
                    td(true);
                    break;
                }
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        int i11;
        final String str;
        final String str2;
        super.onViewCreated(view, bundle);
        this.f49360b.Le();
        ((TextView) view.findViewById(R.id.signed_user_email)).setText(getString(R.string.signed_in_user, zd0.a.s(getContext()).E()));
        ((TextView) view.findViewById(R.id.tv_use_other_account)).setOnClickListener(this.f55285e);
        String string7 = getString(R.string.about_item_title_privacy);
        if (f.f55291a[this.f49361c.V().ordinal()] != 1) {
            string = getString(R.string.app_flip_title_v2);
            string2 = getString(R.string.google_auth_privacy_policy, string7);
            string3 = getString(R.string.google_auth_will_be_able);
            string4 = getString(R.string.google_auth_able_tips2);
            string5 = getString(R.string.google_auth_able_tips3);
            string6 = getString(R.string.google_auth_able_tips4);
            i11 = R.drawable.ic_google_home;
            str = "https://myaccount.google.com/";
            str2 = "https://policies.google.com/";
        } else {
            string = getString(R.string.alexa_link_title_kasa);
            string2 = getString(R.string.alexa_auth_privacy_policy, string7);
            string3 = getString(R.string.alexa_auth_will_be_able);
            string4 = getString(R.string.alexa_auth_able_tips2);
            string5 = getString(R.string.alexa_auth_able_tips3);
            string6 = getString(R.string.alexa_auth_able_tips4);
            i11 = R.mipmap.alexa_assistant;
            str = "https://alexa.amazon.com/";
            str2 = "https://www.amazon.com/alexa-privacy/apd/home";
        }
        TextView textView = (TextView) this.f49359a.findViewById(R.id.review_privacy);
        TextView textView2 = (TextView) this.f49359a.findViewById(R.id.unlink_guide);
        w0.g(textView, string2, string7, ContextCompat.getColor(requireActivity(), R.color.common_iot_main_blue), new w0.i() { // from class: xw.a
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f92934a.kd(str2);
            }
        });
        w0.g(textView2, getString(R.string.google_auth_unlink, str), str, ContextCompat.getColor(requireActivity(), R.color.common_iot_main_blue), new w0.i() { // from class: xw.b
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f92936a.pd(str);
            }
        });
        ((TextView) this.f49359a.findViewById(R.id.text_title)).setText(string);
        ((TextView) this.f49359a.findViewById(R.id.tips_title)).setText(string3);
        ((TextView) this.f49359a.findViewById(R.id.tips_1)).setText(string4);
        ((TextView) this.f49359a.findViewById(R.id.tips_2)).setText(string5);
        ((TextView) this.f49359a.findViewById(R.id.tips_3)).setText(string6);
        ((ImageView) this.f49359a.findViewById(R.id.link_image)).setImageResource(i11);
        ButtonWithProgress buttonWithProgress = (ButtonWithProgress) view.findViewById(R.id.button_link);
        this.f55284d = buttonWithProgress;
        buttonWithProgress.setOnClickListener(this);
        ((TextView) view.findViewById(R.id.button_link_text)).setOnClickListener(this);
        ((ImageView) view.findViewById(R.id.image_nav_icon)).setOnClickListener(this);
        rd();
    }
}
