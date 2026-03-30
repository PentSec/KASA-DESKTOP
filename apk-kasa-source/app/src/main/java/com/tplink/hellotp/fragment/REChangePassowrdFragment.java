package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.fragment.SetupPasswordFragment;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class REChangePassowrdFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    SetupPasswordFragment.f f21352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f21353g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Button f21354i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private EditText f21355k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private EditText f21356o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CheckBox f21357p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CheckBox f21358q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f21359r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f21360s = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f21361v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextWatcher f21362w = new b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextWatcher f21363x = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnFocusChangeListener f21364y = new d();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView.OnEditorActionListener f21365z = new e();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            REChangePassowrdFragment.this.Od();
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            if (!z11) {
                if (view.getId() == i.change_password_current_password_edit) {
                    REChangePassowrdFragment.this.f21357p.setVisibility(4);
                }
                if (view.getId() == i.change_password_new_password_edit) {
                    REChangePassowrdFragment.this.f21358q.setVisibility(4);
                    return;
                }
                return;
            }
            if (view.getId() == i.change_password_current_password_edit && REChangePassowrdFragment.this.f21355k.getText().length() > 0) {
                REChangePassowrdFragment.this.f21357p.setVisibility(0);
            }
            if (view.getId() != i.change_password_new_password_edit || REChangePassowrdFragment.this.f21356o.getText().length() <= 0) {
                return;
            }
            REChangePassowrdFragment.this.f21358q.setVisibility(0);
        }
    }

    class e implements TextView.OnEditorActionListener {
        e() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 6) {
                return false;
            }
            REChangePassowrdFragment.this.Od();
            return true;
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w00.a.i(REChangePassowrdFragment.this.getActivity());
        }
    }

    static /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21372a;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f21372a = iArr;
            try {
                iArr[SubTaskEnum.SET_CREDENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private class h implements CompoundButton.OnCheckedChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21373a;

        public h(int i11) {
            this.f21373a = i11;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            int id2 = compoundButton.getId();
            int i11 = i.change_password_current_password_clear;
            int i12 = BR.monthSelectedListener;
            if (id2 == i11) {
                EditText editText = REChangePassowrdFragment.this.f21355k;
                if (!z11) {
                    i12 = 129;
                }
                editText.setInputType(i12);
                Editable text = editText.getText();
                Selection.setSelection(text, text.length());
                return;
            }
            if (id2 == i.change_password_new_password_clear) {
                EditText editText2 = REChangePassowrdFragment.this.f21356o;
                if (!z11) {
                    i12 = 129;
                }
                editText2.setInputType(i12);
                Editable text2 = editText2.getText();
                Selection.setSelection(text2, text2.length());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Gd(String str, EditText editText) {
        String str2;
        boolean z11;
        if (str.length() <= 0 || str.length() > cn.f.f2090a.intValue()) {
            String string = getString(p.re_change_admin_password_length_error);
            int length = str.length();
            Integer num = cn.f.f2090a;
            if (length > num.intValue()) {
                editText.setText(str.substring(0, num.intValue()));
                editText.setSelection(editText.getText().length());
            }
            str2 = string;
            z11 = false;
        } else {
            z11 = true;
            str2 = "";
        }
        if (!z11) {
            new o8.a(this.f21359r, getActivity()).d(str2);
        }
        return z11;
    }

    private void Ld(View view) {
        this.f21355k = (EditText) view.findViewById(i.change_password_current_password_edit);
        this.f21356o = (EditText) view.findViewById(i.change_password_new_password_edit);
        this.f21359r = (TextView) view.findViewById(i.error_message);
        this.f21355k.setOnFocusChangeListener(this.f21364y);
        this.f21355k.addTextChangedListener(this.f21363x);
        this.f21356o.setOnFocusChangeListener(this.f21364y);
        this.f21356o.addTextChangedListener(this.f21362w);
        this.f21356o.setOnEditorActionListener(this.f21365z);
        this.f21357p = (CheckBox) view.findViewById(i.change_password_current_password_clear);
        this.f21358q = (CheckBox) view.findViewById(i.change_password_new_password_clear);
        this.f21357p.setOnCheckedChangeListener(new h(769));
        this.f21358q.setOnCheckedChangeListener(new h(769));
        Button button = (Button) view.findViewById(i.button_change_password);
        this.f21354i = button;
        button.setOnClickListener(new a());
        setHasOptionsMenu(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Od() {
        String string = this.f21355k.getText().toString();
        if (!TextUtils.isEmpty(string) && !string.equals(this.f21517a.l().getPassword())) {
            new o8.a(this.f21359r, getActivity()).d(getString(p.error_admin_password_incorrect_7_4_na32));
            return;
        }
        String string2 = this.f21356o.getText().toString();
        if (TextUtils.isEmpty(string2)) {
            new o8.a(this.f21359r, getActivity()).c(p.device_setting_pwd_empty);
        } else if (string2.equals(this.f21517a.l().getPassword())) {
            new o8.a(this.f21359r, getActivity()).d(getString(p.device_setting_old_pwd_and_new_pwd_same));
        } else {
            this.f21352f.S9(string2);
            this.f21517a.q().C("admin", string2);
        }
    }

    private void Sd() {
        ActionBar supportActionBar = ((TPActivity) getActivity()).getSupportActionBar();
        if (this.f21361v) {
            supportActionBar.setTitle(this.f21353g);
        } else {
            supportActionBar.hide();
        }
        if (getActivity() != null) {
            getActivity().getWindow().setSoftInputMode(4);
        }
    }

    public void Wd(String str) {
        this.f21361v = true;
        this.f21353g = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21352f = (SetupPasswordFragment.f) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_re_change_password, viewGroup, false);
        this.f21518b = viewInflate;
        Ld(viewInflate);
        Sd();
        return this.f21518b;
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("REChangePassowrdFragment", "on event: " + pVar.f2164b);
        StatusType statusType = pVar.f2165c;
        String str = pVar.f2166d;
        if (g.f21372a[pVar.f2164b.ordinal()] == 1 && statusType != StatusType.SUCCESS) {
            if (statusType != StatusType.FAILED_AUTH) {
                new o8.a(this.f21359r, getActivity()).d(str);
            } else {
                new o8.a(this.f21359r, getActivity()).c(p.device_setting_password_changed_login_again);
                new Handler().postDelayed(new f(), 1500L);
            }
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ve0.c.b().n(this);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Yc(this.f21518b);
        ve0.c.b().s(this);
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() > 0) {
                REChangePassowrdFragment.this.f21358q.setVisibility(0);
            } else {
                REChangePassowrdFragment.this.f21358q.setVisibility(4);
            }
            if (REChangePassowrdFragment.this.f21355k.getText().length() <= 0 || REChangePassowrdFragment.this.f21356o.getText().length() <= 0) {
                REChangePassowrdFragment.this.f21354i.setEnabled(false);
                REChangePassowrdFragment.this.Gd(editable.toString(), REChangePassowrdFragment.this.f21356o);
            } else {
                REChangePassowrdFragment.this.f21354i.setEnabled(true);
                REChangePassowrdFragment.this.Gd(editable.toString(), REChangePassowrdFragment.this.f21356o);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() > 0) {
                REChangePassowrdFragment.this.f21357p.setVisibility(0);
            } else {
                REChangePassowrdFragment.this.f21357p.setVisibility(4);
            }
            if (REChangePassowrdFragment.this.f21355k.getText().length() <= 0 || REChangePassowrdFragment.this.f21356o.getText().length() <= 0) {
                REChangePassowrdFragment.this.f21354i.setEnabled(false);
                REChangePassowrdFragment.this.Gd(editable.toString(), REChangePassowrdFragment.this.f21355k);
            } else {
                REChangePassowrdFragment.this.f21354i.setEnabled(true);
                REChangePassowrdFragment.this.Gd(editable.toString(), REChangePassowrdFragment.this.f21355k);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
