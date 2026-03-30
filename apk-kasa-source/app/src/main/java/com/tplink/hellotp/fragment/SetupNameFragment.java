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
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import cn.f;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SetupNameFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f21462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f21463g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f21464i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f21465k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f21466o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f21467p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e f21468q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private EditText f21469r;

    class a implements TextView.OnEditorActionListener {
        a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 5) {
                return false;
            }
            SetupNameFragment.this.Ed();
            return false;
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SetupNameFragment.this.Ed();
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21473a;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f21473a = iArr;
            try {
                iArr[SubTaskEnum.SET_DEVICE_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public interface e {
        void Hb(String str);
    }

    private void Gd() {
        if (!TextUtils.isEmpty(this.f21462f)) {
            ((TextView) this.f21518b.findViewById(i.change_label_title)).setText(this.f21462f);
        }
        if (this.f21466o) {
            this.f21518b.findViewById(i.change_label_title).setVisibility(8);
            View view = this.f21518b;
            int i11 = i.change_label_message;
            ViewGroup.LayoutParams layoutParams = view.findViewById(i11).getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams).setMargins((int) a0.a(30.0f, getActivity()), (int) a0.a(48.0f, getActivity()), (int) a0.a(30.0f, getActivity()), 0);
                this.f21518b.findViewById(i11).setLayoutParams(layoutParams);
            }
        }
        if (!TextUtils.isEmpty(this.f21463g)) {
            ((TextView) this.f21518b.findViewById(i.change_label_message)).setText(this.f21463g);
        }
        this.f21469r = (EditText) this.f21518b.findViewById(i.device_label_edit_text);
        String strOptString = this.f21517a.l().f21718s.optString("KEY_DEVICE_NAME", "");
        if (strOptString.isEmpty()) {
            strOptString = this.f21517a.l().f21717r.optString("KEY_DEVICE_NAME", "");
        }
        this.f21469r.setSelectAllOnFocus(true);
        this.f21469r.setText(strOptString);
        EditText editText = this.f21469r;
        editText.setSelection(editText.getText().length());
        this.f21469r.setOnEditorActionListener(new a());
        this.f21469r.addTextChangedListener(new b());
        Button button = (Button) this.f21518b.findViewById(i.next_button);
        button.setOnClickListener(new c());
        if (com.tplink.common.i.i(this.f21465k)) {
            return;
        }
        button.setText(this.f21465k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ud() {
        TextView textView = (TextView) this.f21518b.findViewById(i.change_label_error_message);
        EditText editText = (EditText) this.f21518b.findViewById(i.device_label_edit_text);
        String strTrim = editText.getText().toString().trim();
        int iB = com.tplink.common.i.b(strTrim);
        switch (iB) {
            case 4000:
                new o8.a(textView, getActivity()).c(p.setting_name_empty);
                break;
            case PlaybackException.ERROR_CODE_DECODER_INIT_FAILED /* 4001 */:
                new o8.a(textView, getActivity()).c(p.setting_name_allowed_char);
                break;
            case PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED /* 4002 */:
                new o8.a(textView, getActivity()).c(p.setting_name_no_special_char);
                break;
        }
        int length = strTrim.length();
        Integer num = f.f2091b;
        if (length > num.intValue()) {
            editText.setText(strTrim.substring(0, num.intValue()));
            editText.setSelection(editText.getText().length());
        }
        return iB == 0;
    }

    public void Ad(String str) {
        this.f21465k = str;
    }

    public void Cd(String str) {
        this.f21463g = str;
    }

    public void Dd(String str) {
        this.f21462f = str;
    }

    public void Ed() {
        if (ud()) {
            this.f21468q.Hb(((EditText) this.f21518b.findViewById(i.device_label_edit_text)).getText().toString());
        }
    }

    public void Ld(String str) {
        this.f21467p = true;
        this.f21464i = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21468q = (e) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_setup_name, viewGroup, false);
        ActionBar supportActionBar = ((TPActivity) getActivity()).getSupportActionBar();
        if (this.f21467p) {
            supportActionBar.setTitle(this.f21464i);
        } else {
            supportActionBar.hide();
        }
        Gd();
        return this.f21518b;
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("SetupNameFragment", "on event: " + pVar.f2164b);
        StatusType statusType = pVar.f2165c;
        String str = pVar.f2166d;
        TextView textView = (TextView) this.f21518b.findViewById(i.change_label_error_message);
        if (d.f21473a[pVar.f2164b.ordinal()] == 1 && statusType != StatusType.SUCCESS) {
            new o8.a(textView, getActivity()).d(str);
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getActivity().getWindow().setSoftInputMode(5);
        this.f21469r.requestFocus();
        ((InputMethodManager) getActivity().getSystemService("input_method")).showSoftInput(this.f21469r, 1);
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

    public void yd() {
        this.f21466o = true;
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            SetupNameFragment.this.ud();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
