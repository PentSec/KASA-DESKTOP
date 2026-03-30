package com.tplink.hellotp.features.device.setdevicename.setting;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.common.i;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.features.devicesettings.common.deviceiconview.DevicePortraitAliasView;
import com.tplink.hellotp.ui.ClearableEditTextPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import u7.j;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceSetNameFragment extends AbstractMvpFragment<te.b, te.a> implements te.b, we.a, pn.d {
    private static final String A;
    private static final String B;
    private static final String H;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f15775z = "DeviceSetNameFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DevicePortraitAliasView f15776i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ClearableEditTextPlus f15777k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextInputLayout f15778o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f15779p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DeviceContext f15780q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AppSVGImageView f15781r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private e f15782s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private KasaUserFormFactors f15783v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f15784w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextWatcher f15785x = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView.OnEditorActionListener f15786y = new d();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceSetNameFragment.this.getActivity() != null) {
                DeviceSetNameFragment.this.getActivity().onBackPressed();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceSetNameFragment.this.f15782s != null) {
                DeviceSetNameFragment deviceSetNameFragment = DeviceSetNameFragment.this;
                deviceSetNameFragment.Yc(deviceSetNameFragment.getView());
                DeviceSetNameFragment.this.f15782s.a(DeviceSetNameFragment.this.f15780q);
                l00.a.a();
            }
        }
    }

    class d implements TextView.OnEditorActionListener {
        d() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 6) {
                return false;
            }
            if (DeviceSetNameFragment.this.getActivity() == null) {
                return true;
            }
            DeviceSetNameFragment.this.getActivity().onBackPressed();
            return true;
        }
    }

    public interface e {
        void a(DeviceContext deviceContext);
    }

    static {
        String simpleName = DeviceSetNameFragment.class.getSimpleName();
        A = simpleName + "_EXTRA_KEY_CHILD_DEVICE_ID";
        B = simpleName + "_EXTRA_KEY_CHILD_SLOT_NUMBER";
        H = simpleName + "_TAG_PROGRESS_DIALOG";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean De() {
        this.f15778o.setErrorEnabled(false);
        int iB = i.b(this.f15777k.getText().toString().trim());
        switch (iB) {
            case 4000:
                this.f15778o.setError(getString(p.set_child_name_empty_error_message));
                break;
            case PlaybackException.ERROR_CODE_DECODER_INIT_FAILED /* 4001 */:
                this.f15778o.setError(getString(p.setting_name_allowed_char));
                break;
            case PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED /* 4002 */:
                this.f15778o.setError(getString(p.setting_name_no_special_char));
                break;
        }
        TextInputLayout textInputLayout = this.f15778o;
        textInputLayout.setHintTextAppearance(textInputLayout.isErrorEnabled() ? q.TextInputLayout_ErrorAppearance : q.TextInputLayout_HintAppearance);
        return iB == 0;
    }

    private void M0(boolean z11) {
        if (this.f21519c) {
            if (z11) {
                ln.b.d((AppCompatActivity) getActivity(), H, true);
            } else {
                ln.b.g((AppCompatActivity) getActivity(), H);
            }
        }
    }

    private void Od() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        String str = A;
        if (arguments.containsKey(str)) {
            this.f15780q = this.f21517a.c().z(arguments.getString(str));
        }
    }

    private int Sd() {
        Integer numF = DeviceSetNameHelper.f(this.f15780q, Wd());
        if (numF == null) {
            numF = Integer.valueOf(j.fragment_set_child_device_name_hs107_left_slot);
        }
        return numF.intValue();
    }

    private int Wd() {
        if (getArguments() != null) {
            return getArguments().getInt(B, 0);
        }
        return 0;
    }

    public static DeviceSetNameFragment ce(DeviceContext deviceContext, e eVar) {
        Bundle bundle = new Bundle();
        bundle.putString(A, deviceContext.getDeviceId());
        bundle.putInt(B, 0);
        DeviceSetNameFragment deviceSetNameFragment = new DeviceSetNameFragment();
        deviceSetNameFragment.setArguments(bundle);
        deviceSetNameFragment.me(eVar);
        l00.a.d();
        return deviceSetNameFragment;
    }

    public static DeviceSetNameFragment de(DeviceContext deviceContext, e eVar, int i11) {
        Bundle bundle = new Bundle();
        bundle.putString(A, deviceContext.getDeviceId());
        bundle.putInt(B, i11);
        DeviceSetNameFragment deviceSetNameFragment = new DeviceSetNameFragment();
        deviceSetNameFragment.setArguments(bundle);
        deviceSetNameFragment.me(eVar);
        l00.a.d();
        return deviceSetNameFragment;
    }

    private void fe() {
        this.f15784w = false;
        if (getActivity() == null || !this.f21519c) {
            return;
        }
        getActivity().onBackPressed();
    }

    private void je() {
        Resources resources = getResources();
        if (resources == null || this.f15780q == null) {
            return;
        }
        if (getView() != null) {
            xe(getView());
        }
        this.f15779p.setText(resources.getString(p.set_child_name_title, Utils.M(this.f15777k.getText().toString(), this.f15780q.getDeviceAlias())));
    }

    private void le() {
        M0(true);
        getPresenter().z(this.f15780q, this.f15777k.getText().toString());
    }

    private void ne() {
        String strE = DeviceSetNameHelper.e(this.f15780q, Wd(), this.f15783v);
        if (TextUtils.isEmpty(strE)) {
            strE = "svg/devicesetting/childdevicesetname/hs107/hs107_left_side.svg";
        }
        this.f15781r.setImageAsset(strE);
    }

    private void pe() {
        this.f15776i.a();
        this.f15776i.setDeviceIconAlias(this.f15780q, true);
        getView().findViewById(u7.i.device_icon_view).setOnClickListener(new b());
    }

    private void re() {
        DeviceContext deviceContext;
        Resources resources = getResources();
        if (resources == null || (deviceContext = this.f15780q) == null) {
            return;
        }
        this.f15778o.setHint(getString(DeviceSetNameHelper.c(deviceContext)));
        this.f15777k.setText(this.f15780q.getDeviceAlias());
        this.f15777k.d();
        this.f15777k.addTextChangedListener(this.f15785x);
        this.f15777k.setOnEditorActionListener(this.f15786y);
        xe(this.f15777k);
        this.f15779p.setText(resources.getString(p.set_child_name_title, Utils.M(this.f15780q.getDeviceAlias(), "").trim()));
    }

    private void ve() {
        pe();
        re();
        ne();
    }

    private void xe(View view) {
        if (getActivity() != null && view.requestFocus()) {
            ((InputMethodManager) getActivity().getSystemService("input_method")).showSoftInput(view, 1);
        }
    }

    @Override // te.b
    public void Ib(DeviceContext deviceContext) {
        M0(false);
        fe();
    }

    @Override // te.b
    public void L(boolean z11) {
        M0(z11);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public te.a td() {
        return new te.c((u8.a) this.f21517a.h().get(u8.a.class), this.f21517a.c());
    }

    @Override // on.b
    public void X() {
        pe();
        je();
        if (getView() != null) {
            kd(getView());
        }
    }

    @Override // te.b
    public void bd(IOTResponse iOTResponse) {
        if (this.f21519c && getView() != null) {
            if (IOTResponseStatus.FAILED == iOTResponse.getStatus()) {
                Toast.makeText(getActivity(), td0.c.j(iOTResponse), 0).show();
            } else {
                Toast.makeText(getActivity(), td0.c.k(iOTResponse), 0).show();
            }
        }
        fe();
    }

    public void me(e eVar) {
        this.f15782s = eVar;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        if (getView() != null) {
            Yc(getView());
        }
        if (De() && this.f15784w) {
            le();
        } else {
            this.f15784w = false;
        }
        return this.f15784w;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Od();
        this.f21518b = layoutInflater.inflate(Sd(), viewGroup, false);
        KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) this.f21517a.h().get(KasaUserFormFactors.class);
        this.f15783v = kasaUserFormFactors;
        kasaUserFormFactors.init();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f15776i = (DevicePortraitAliasView) view.findViewById(u7.i.device_icon_view);
        this.f15777k = (ClearableEditTextPlus) view.findViewById(u7.i.text_device_name);
        this.f15778o = (TextInputLayout) view.findViewById(u7.i.text_input_layout_name);
        this.f15781r = (AppSVGImageView) view.findViewById(u7.i.svg_image_background);
        this.f15779p = (TextView) view.findViewById(u7.i.text_title);
        view.findViewById(u7.i.image_nav_back).setOnClickListener(new a());
        ve();
    }

    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            DeviceSetNameFragment.this.De();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
