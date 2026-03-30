package com.tplink.iot.view.authflip;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkNetworkType;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpgoogleassistant.bean.params.AuthCodeParams;
import com.tplinkra.iot.authentication.model.Authorization;

/* JADX INFO: loaded from: classes5.dex */
public class AuthFragment extends BaseAppFlipFragment implements View.OnClickListener {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f49357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f49358b;

        static {
            int[] iArr = new int[ThirdPartLinkAppType.values().length];
            f49358b = iArr;
            try {
                iArr[ThirdPartLinkAppType.KASA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49358b[ThirdPartLinkAppType.TAPO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[ThirdPartLinkNetworkType.values().length];
            f49357a = iArr2;
            try {
                iArr2[ThirdPartLinkNetworkType.AMAZON.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f49357a[ThirdPartLinkNetworkType.GOOGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void Tc(String str) {
        if (getActivity() == null || getActivity().getIntent() == null || TextUtils.isEmpty(str)) {
            return;
        }
        qb0.a.f("AuthFragment", "getAuthCode Success");
        Uri data = getActivity().getIntent().getData();
        String queryParameter = data.getQueryParameter(DefaultStatesBean.KEY_STATE);
        Uri.Builder builderBuildUpon = Uri.parse(data.getQueryParameter("REDIRECT_URI".toLowerCase())).buildUpon();
        builderBuildUpon.appendQueryParameter(DefaultStatesBean.KEY_STATE, queryParameter);
        builderBuildUpon.appendQueryParameter("code", str);
        requireActivity().startActivity(new Intent("android.intent.action.VIEW", builderBuildUpon.build()));
    }

    private void Uc(String str) {
        if (!TextUtils.isEmpty(str)) {
            qb0.a.f("AuthFragment", "getAuthCode Success");
            Intent intent = new Intent();
            intent.putExtra("AUTHORIZATION_CODE", str);
            requireActivity().setResult(-1, intent);
            return;
        }
        qb0.a.f("AuthFragment", "getAuthCode Fail");
        Intent intent2 = new Intent();
        intent2.putExtra("ERROR_TYPE", 1);
        intent2.putExtra("ERROR_CODE", 1);
        intent2.putExtra("ERROR_DESCRIPTION", "Invalid Request");
        requireActivity().setResult(-2, intent2);
    }

    private void Vc(String str, ThirdPartLinkAppType thirdPartLinkAppType) {
        int i11 = a.f49358b[thirdPartLinkAppType.ordinal()];
        if (i11 == 1) {
            f0.w(getActivity());
            Authorization authorization = new Authorization();
            Uri data = getActivity().getIntent().getData();
            authorization.setClientId(data.getQueryParameter("CLIENT_ID".toLowerCase()));
            authorization.setRedirectUri(data.getQueryParameter("REDIRECT_URI".toLowerCase()));
            this.f49361c.R(authorization);
            return;
        }
        if (i11 != 2) {
            return;
        }
        f0.w(getActivity());
        AuthCodeParams authCodeParams = new AuthCodeParams();
        authCodeParams.setToken(str);
        authCodeParams.setClientIdInternal(q60.a.c());
        this.f49361c.X(authCodeParams);
    }

    private void Wc(String str, ThirdPartLinkAppType thirdPartLinkAppType) {
        int i11 = a.f49358b[thirdPartLinkAppType.ordinal()];
        if (i11 == 1) {
            f0.w(getActivity());
            Authorization authorization = new Authorization();
            Bundle extras = getActivity().getIntent().getExtras();
            authorization.setClientId(extras.getString("CLIENT_ID"));
            authorization.setRedirectUri(extras.getString("REDIRECT_URI"));
            this.f49361c.R(authorization);
            return;
        }
        if (i11 != 2) {
            return;
        }
        f0.w(getActivity());
        AuthCodeParams authCodeParams = new AuthCodeParams();
        authCodeParams.setToken(str);
        authCodeParams.setClientIdInternal(q60.a.i());
        this.f49361c.X(authCodeParams);
    }

    @DrawableRes
    private int Yc() {
        return a.f49358b[this.f49361c.K().ordinal()] != 1 ? R.mipmap.icon_about_us : R.mipmap.ic_kasa;
    }

    @StringRes
    private int Zc() {
        return a.f49357a[this.f49361c.V().ordinal()] != 1 ? a.f49358b[this.f49361c.K().ordinal()] != 1 ? R.string.google_auth_with_title : R.string.app_flip_title_v2 : a.f49358b[this.f49361c.K().ordinal()] != 1 ? R.string.alexa_link_title_tapo : R.string.alexa_link_title_kasa;
    }

    private void cd() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        final String str;
        final String str2;
        TextView textView = (TextView) this.f49359a.findViewById(R.id.tv_user);
        TextView textView2 = (TextView) this.f49359a.findViewById(R.id.tv_google_privacy);
        TextView textView3 = (TextView) this.f49359a.findViewById(R.id.tv_unbind_link);
        this.f49359a.findViewById(R.id.img_close).setOnClickListener(this);
        this.f49359a.findViewById(R.id.btn_agree).setOnClickListener(this);
        this.f49359a.findViewById(R.id.btn_cancel).setOnClickListener(this);
        String strO = this.f49361c.O();
        if (!TextUtils.isEmpty(strO)) {
            textView.setText(getString(R.string.google_auth_user_is, strO));
        }
        String string6 = getString(R.string.about_item_title_privacy);
        if (a.f49357a[this.f49361c.V().ordinal()] != 1) {
            string = getString(R.string.google_auth_privacy_policy, string6);
            string2 = getString(R.string.google_auth_will_be_able);
            string3 = getString(R.string.google_auth_able_tips2);
            string4 = getString(R.string.google_auth_able_tips3);
            string5 = getString(R.string.google_auth_able_tips4);
            str = "https://myaccount.google.com/";
            str2 = "https://policies.google.com/";
        } else {
            string = getString(R.string.alexa_auth_privacy_policy, string6);
            string2 = getString(R.string.alexa_auth_will_be_able);
            string3 = getString(R.string.alexa_auth_able_tips2);
            string4 = getString(R.string.alexa_auth_able_tips3);
            string5 = getString(R.string.alexa_auth_able_tips4);
            str = "https://alexa.amazon.com/";
            str2 = "https://www.amazon.com/alexa-privacy/apd/home";
        }
        w0.g(textView2, string, string6, ContextCompat.getColor(requireActivity(), R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.authflip.a
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f49403a.gd(str2);
            }
        });
        String string7 = getString(R.string.common_here);
        w0.g(textView3, getString(R.string.google_auth_unlink, string7), string7, ContextCompat.getColor(requireActivity(), R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.authflip.b
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f49405a.jd(str);
            }
        });
        ((TextView) this.f49359a.findViewById(R.id.tv_title)).setText(Zc());
        ((ImageView) this.f49359a.findViewById(R.id.iv_app_icon)).setImageResource(Yc());
        ((TextView) this.f49359a.findViewById(R.id.tv_link_able_title)).setText(string2);
        ((PointTextView) this.f49359a.findViewById(R.id.tv_tips2)).setContent(string3);
        ((PointTextView) this.f49359a.findViewById(R.id.tv_tips3)).setContent(string4);
        ((PointTextView) this.f49359a.findViewById(R.id.tv_tips4)).setContent(string5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(String str) {
        if (this.f49360b != null) {
            this.f49361c.y0(str);
            this.f49360b.Od("WebViewFragment", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(String str) {
        if (this.f49360b != null) {
            this.f49361c.y0(str);
            this.f49360b.Od("WebViewFragment", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(String str) {
        if (getActivity() == null) {
            return;
        }
        f0.j();
        if (a.f49357a[this.f49361c.V().ordinal()] != 1) {
            Uc(str);
        } else {
            Tc(str);
        }
        getActivity().finish();
    }

    private void pd() {
        this.f49361c.L().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.authflip.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f49407a.kd((String) obj);
            }
        });
    }

    private void qd(boolean z11) {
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
            Uri.Builder builderBuildUpon = Uri.parse(q60.a.b()).buildUpon();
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

    private void rd(boolean z11) {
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
        return R.layout.fragment_auth;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_agree) {
            int i11 = a.f49357a[this.f49361c.V().ordinal()];
            if (i11 == 1) {
                Vc(this.f49361c.J(), this.f49361c.K());
                return;
            } else {
                if (i11 != 2) {
                    return;
                }
                Wc(this.f49361c.J(), this.f49361c.K());
                return;
            }
        }
        if (id2 == R.id.btn_cancel) {
            int i12 = a.f49357a[this.f49361c.V().ordinal()];
            if (i12 == 1) {
                qd(true);
                return;
            } else {
                if (i12 != 2) {
                    return;
                }
                rd(true);
                return;
            }
        }
        if (id2 != R.id.img_close) {
            return;
        }
        int i13 = a.f49357a[this.f49361c.V().ordinal()];
        if (i13 == 1) {
            qd(false);
        } else {
            if (i13 != 2) {
                return;
            }
            rd(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f49360b.Le();
        cd();
        pd();
    }
}
