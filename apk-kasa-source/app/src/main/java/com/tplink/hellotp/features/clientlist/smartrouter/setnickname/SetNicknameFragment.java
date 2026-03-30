package com.tplink.hellotp.features.clientlist.smartrouter.setnickname;

import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.clientlist.smartrouter.itemview.SRClientItemViewModel;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.ClearableEditTextPlus;
import com.tplink.hellotp.ui.l;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SetNicknameFragment extends AbstractMvpFragment<com.tplink.hellotp.features.clientlist.smartrouter.setnickname.b, com.tplink.hellotp.features.clientlist.smartrouter.setnickname.a> implements com.tplink.hellotp.features.clientlist.smartrouter.setnickname.b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f12421x = "SetNicknameFragment";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f12422y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f12423z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ButtonWithProgressView f12425k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    SRClientItemViewModel f12426o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f12427p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f12428q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f12429r = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ClearableEditTextPlus f12424i;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private l f12430s = new l(this.f12424i, new b());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnClickListener f12431v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView.OnEditorActionListener f12432w = new d();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetNicknameFragment.this.de();
        }
    }

    class b implements l.a {
        b() {
        }

        @Override // com.tplink.hellotp.ui.l.a
        public void a(EditText editText, String str) {
            if (str == null) {
                SetNicknameFragment.this.me(false);
            } else {
                SetNicknameFragment.this.me(!TextUtils.isEmpty(str.trim()));
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetNicknameFragment.this.Ld();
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
            SetNicknameFragment.this.de();
            return true;
        }
    }

    static {
        String simpleName = SetNicknameFragment.class.getSimpleName();
        f12422y = simpleName + "EXTRA_DEVICE_ID";
        f12423z = simpleName + "EXTRA_CLIENT_INFO";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ld() {
        Yc(getView());
        if (getActivity() != null) {
            getActivity().onBackPressed();
        }
    }

    private void Od() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = f12422y;
            if (arguments.containsKey(str)) {
                this.f12428q = arguments.getString(str);
            }
            String str2 = f12423z;
            if (arguments.containsKey(str2)) {
                this.f12426o = (SRClientItemViewModel) arguments.getParcelable(str2);
            }
        }
    }

    public static SetNicknameFragment Sd(String str, SRClientItemViewModel sRClientItemViewModel) {
        SetNicknameFragment setNicknameFragment = new SetNicknameFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f12422y, str);
        bundle.putParcelable(f12423z, sRClientItemViewModel);
        setNicknameFragment.setArguments(bundle);
        return setNicknameFragment;
    }

    private String Wd() {
        return this.f12424i.getText().toString();
    }

    private void ce() {
        Editable text = this.f12424i.getText();
        try {
            Selection.setSelection(text, text.length());
        } catch (IndexOutOfBoundsException e11) {
            r.g(f12421x, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de() {
        if (TextUtils.isEmpty(Wd())) {
            return;
        }
        this.f12425k.c();
        getPresenter().v0(Wd(), this.f12426o.b());
    }

    private void fe() {
        this.f12424i.addTextChangedListener(this.f12430s);
        this.f12424i.requestFocus();
        this.f12424i.setOnEditorActionListener(this.f12432w);
        if (TextUtils.isEmpty(this.f12426o.f())) {
            this.f12424i.setText(this.f12426o.c());
        } else {
            this.f12424i.setText(this.f12426o.f());
        }
        me(!TextUtils.isEmpty(Wd()));
    }

    private void je() {
        this.f12425k.setButtonText(getString(p.button_save_uppercase));
        this.f12425k.setOnClickListener(this.f12429r);
    }

    private void le() {
        fe();
        je();
        this.f12427p.setOnClickListener(this.f12431v);
        ce();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me(boolean z11) {
        this.f12425k.setAlpha(z11 ? 1.0f : 0.5f);
        this.f12425k.setEnabled(z11);
        this.f12425k.setBackgroundResource(z11 ? h.button_lt_blue_background_normal : h.button_lt_blue_background_disabled);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.clientlist.smartrouter.setnickname.a i1() {
        return new com.tplink.hellotp.features.clientlist.smartrouter.setnickname.c(this.f21517a.c().z(this.f12428q), td0.c.o(zd0.a.t(this.f21517a)), getResources());
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.setnickname.b
    public void b(String str) {
        Toast.makeText(getContext(), str, 0).show();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_sr_set_client_nickname, viewGroup, false);
        this.f12424i = (ClearableEditTextPlus) viewInflate.findViewById(i.name_edit_text);
        this.f12425k = (ButtonWithProgressView) viewInflate.findViewById(i.action_button);
        this.f12427p = viewInflate.findViewById(i.exit_button);
        Od();
        le();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.setnickname.b
    public void onFinish() {
        this.f12425k.a();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Yc(getView());
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.setnickname.b
    public void qg() {
        Ld();
    }
}
