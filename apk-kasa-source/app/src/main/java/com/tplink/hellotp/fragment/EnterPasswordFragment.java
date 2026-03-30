package com.tplink.hellotp.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.activity.REDetailActivity;
import com.tplink.hellotp.shared.AppManagerNotification;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.TaskEnum;
import com.tplink.hellotp.util.r;
import java.util.Date;
import org.json.JSONException;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class EnterPasswordFragment extends TPFragment {

    class a implements TextView.OnEditorActionListener {
        a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 5) {
                return false;
            }
            EnterPasswordFragment.this.yd();
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnterPasswordFragment.this.Gd(view);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnterPasswordFragment.this.yd();
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f21286c;

        static {
            int[] iArr = new int[AppManagerNotification.values().length];
            f21286c = iArr;
            try {
                iArr[AppManagerNotification.CONNECT_TO_HOST_ACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21286c[AppManagerNotification.CONNECTED_HOST_IP_CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[StatusType.values().length];
            f21285b = iArr2;
            try {
                iArr2[StatusType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21285b[StatusType.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21285b[StatusType.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21285b[StatusType.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[TaskEnum.values().length];
            f21284a = iArr3;
            try {
                iArr3[TaskEnum.LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private void Ad(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            Ed();
        } else if (statusType == StatusType.FAILED_AUTH) {
            Dd(str);
        } else {
            Cd(str);
        }
    }

    private void Ld() {
        org.json.b currentDevice = this.f21517a.l().getCurrentDevice();
        if (currentDevice == null) {
            Toast.makeText(getActivity(), p.text_something_went_wrong, 0).show();
            if (getActivity() != null) {
                getActivity().onBackPressed();
                return;
            }
            return;
        }
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        if (!TextUtils.isEmpty(this.f21517a.l().getDeviceIndex())) {
            String strOptString = currentDevice.optString("KEY_RE_PASSWORD", "");
            if (!TextUtils.isEmpty(strOptString)) {
                editText.setText(strOptString);
                editText.setSelection(editText.getText().length());
            }
        }
        editText.setOnEditorActionListener(new a());
        this.f21518b.findViewById(i.password_show_view).setOnClickListener(new b());
        this.f21518b.findViewById(i.next_button).setOnClickListener(new c());
    }

    private void b(String str) {
        Toast.makeText(getActivity(), str, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yd() {
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        ud();
        qd("Logging in...", "EnterPasswordFragment.tag_progress_fragment");
        this.f21517a.q().u("admin", editText.getText().toString());
    }

    public void Cd(String str) {
        r.f("EnterPasswordFragment", "on login error");
        Rc("EnterPasswordFragment.tag_progress_fragment");
        b(str);
    }

    public void Dd(String str) {
        r.f("EnterPasswordFragment", "on login failed");
        Rc("EnterPasswordFragment.tag_progress_fragment");
        b("Incorrect password");
    }

    public void Ed() {
        r.f("EnterPasswordFragment", "on login success");
        Rc("EnterPasswordFragment.tag_progress_fragment");
        this.f21517a.q().z();
        org.json.b currentDevice = null;
        try {
            currentDevice = this.f21517a.l().getCurrentDevice();
            if (currentDevice == null) {
                org.json.b bVar = new org.json.b();
                try {
                    bVar.put("KEY_DEVICE_DATE_ADDED", new Date().getTime());
                    currentDevice = bVar;
                } catch (JSONException e11) {
                    e = e11;
                    currentDevice = bVar;
                    e.printStackTrace();
                }
            }
            currentDevice.remove("KEY_USERNAME");
            currentDevice.put("KEY_USERNAME", "admin");
            currentDevice.put("KEY_RE_PASSWORD", ((EditText) this.f21518b.findViewById(i.password_edit)).getText().toString());
        } catch (JSONException e12) {
            e = e12;
        }
        this.f21517a.l().setDevice(currentDevice);
        startActivity(new Intent(getActivity(), (Class<?>) REDetailActivity.class));
        getActivity().finish();
    }

    public void Gd(View view) {
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        if (((CheckBox) view).isChecked()) {
            editText.setInputType(BR.moveListener);
        } else {
            editText.setInputType(BR.location);
        }
        editText.setSelection(editText.getText().length());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_enter_password, viewGroup, false);
        Ld();
        return this.f21518b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Rc("EnterPasswordFragment.tag_progress_fragment");
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("EnterPasswordFragment", "on event");
        TaskEnum taskEnum = pVar.f2163a;
        StatusType statusType = pVar.f2165c;
        String str = pVar.f2166d;
        if (d.f21284a[taskEnum.ordinal()] != 1) {
            return;
        }
        Ad(statusType, str);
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

    public void onEventMainThread(cn.c cVar) {
        r.e("EnterPasswordFragment", "on event");
        AppManagerNotification appManagerNotification = cVar.f2081a;
        StatusType statusType = cVar.f2082b;
        String str = cVar.f2083c;
        int i11 = d.f21286c[appManagerNotification.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return;
            }
            int i12 = d.f21285b[statusType.ordinal()];
            if (i12 == 1) {
                r.e("EnterPasswordFragment", "discover direct host success");
                Rc("EnterPasswordFragment.tag_progress_fragment");
                return;
            } else {
                if (i12 != 3) {
                    return;
                }
                r.e("EnterPasswordFragment", "discover direct host failed");
                b("Failed to connect.");
                Rc("EnterPasswordFragment.tag_progress_fragment");
                return;
            }
        }
        int i13 = d.f21285b[statusType.ordinal()];
        if (i13 == 1) {
            r.e("EnterPasswordFragment", "connect to host action success");
            Rc("EnterPasswordFragment.tag_progress_fragment");
            return;
        }
        if (i13 == 2) {
            r.e("EnterPasswordFragment", "connect to host action error");
            b(str);
            Rc("EnterPasswordFragment.tag_progress_fragment");
        } else if (i13 != 3) {
            if (i13 != 4) {
                return;
            }
            r.e("EnterPasswordFragment", "connect to host action pending");
        } else {
            r.e("EnterPasswordFragment", "connect to host action failed");
            b(str);
            Rc("EnterPasswordFragment.tag_progress_fragment");
        }
    }

    private void ud() {
    }
}
