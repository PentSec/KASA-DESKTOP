package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SetupPasswordFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    f f21487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f21488g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f21489i;

    class b implements TextView.OnEditorActionListener {
        b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 5) {
                return false;
            }
            SetupPasswordFragment.this.Dd();
            return true;
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetupPasswordFragment.this.Ad(view);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetupPasswordFragment.this.Dd();
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21494a;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f21494a = iArr;
            try {
                iArr[SubTaskEnum.SET_CREDENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public interface f {
        void S9(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dd() {
        String string = ((EditText) this.f21518b.findViewById(i.password_edit)).getText().toString();
        if (TextUtils.isEmpty(string)) {
            Toast.makeText(getActivity(), "Please enter a password.", 0).show();
        } else {
            this.f21487f.S9(string);
            this.f21517a.q().C("admin", string);
        }
    }

    private void Gd() {
        ((TPActivity) getActivity()).getSupportActionBar().hide();
        if (!TextUtils.isEmpty(this.f21488g)) {
            ((TextView) this.f21518b.findViewById(i.change_password_title)).setText(this.f21488g);
        }
        if (!TextUtils.isEmpty(this.f21489i)) {
            ((TextView) this.f21518b.findViewById(i.change_password_message)).setText(this.f21489i);
        }
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        String strOptString = this.f21517a.l().f21718s.optString("KEY_DEVICE_PASSWORD", "");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = this.f21517a.l().getPassword();
        }
        editText.setText(strOptString);
        editText.setSelection(editText.getText().length());
        editText.addTextChangedListener(new a());
        editText.setOnEditorActionListener(new b());
        ((CheckBox) this.f21518b.findViewById(i.password_show_view)).setOnClickListener(new c());
        ((Button) this.f21518b.findViewById(i.next_button)).setOnClickListener(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean yd(String str) {
        String string;
        boolean z11;
        if (str.length() <= 0 || str.length() > cn.f.f2090a.intValue()) {
            string = getString(p.re_change_admin_password_length_error);
            int length = str.length();
            Integer num = cn.f.f2090a;
            if (length > num.intValue()) {
                EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
                editText.setText(str.substring(0, num.intValue()));
                editText.setSelection(editText.getText().length());
            }
            z11 = false;
        } else {
            z11 = true;
            string = "";
        }
        if (!z11) {
            new o8.a((TextView) this.f21518b.findViewById(i.change_password_error_message), getActivity()).d(string);
        }
        return z11;
    }

    public void Ad(View view) {
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        if (((CheckBox) view).isChecked()) {
            editText.setInputType(BR.moveListener);
        } else {
            editText.setInputType(BR.location);
        }
        editText.setSelection(editText.getText().length());
    }

    public void Cd(String str) {
        this.f21489i = str;
    }

    public void Ed(String str) {
        this.f21488g = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21487f = (f) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_setup_password, viewGroup, false);
        Gd();
        return this.f21518b;
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("SetupPasswordFragment", "on event: " + pVar.f2164b);
        StatusType statusType = pVar.f2165c;
        String str = pVar.f2166d;
        TextView textView = (TextView) this.f21518b.findViewById(i.change_password_error_message);
        if (e.f21494a[pVar.f2164b.ordinal()] == 1 && statusType != StatusType.SUCCESS) {
            new o8.a(textView, getActivity()).d(str);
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
        ve0.c.b().s(this);
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SetupPasswordFragment.this.yd(editable.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
