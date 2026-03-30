package com.tplink.hellotp.dialogfragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.ui.h;
import com.tplink.hellotp.util.n;
import com.tplink.hellotp.util.r;
import u7.f;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DeleteDeviceDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f10980a;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeleteDeviceDialogFragment.this.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            r.e("DeleteDeviceDialogFragment", "Delete device from device list");
            DeleteDeviceDialogFragment.this.f10980a.Ia();
            if (DeleteDeviceDialogFragment.this.getActivity().isFinishing()) {
                return;
            }
            DeleteDeviceDialogFragment.this.dismiss();
        }
    }

    public interface c {
        void Ia();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f10980a = (c) activity;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity activity = getActivity();
        int i11 = p.button_delete;
        h hVar = new h(activity, getString(i11), getString(p.alert_confirm_delete_device));
        int i12 = p.button_cancel;
        hVar.b(getString(i12));
        hVar.show();
        TextView textViewF = hVar.f();
        textViewF.setTextSize(2, 20.0f);
        textViewF.setTextColor(getResources().getColor(f.dark_gray));
        n.b(textViewF, getActivity());
        TextView textViewE = hVar.e();
        textViewE.setTextSize(2, 16.0f);
        textViewE.setTextColor(getResources().getColor(f.brownish_grey));
        n.c(textViewE, getActivity());
        TextView textView = hVar.c().getTextView();
        textView.setAllCaps(false);
        textView.setText(getString(i11));
        textView.setTextSize(2, 14.0f);
        Resources resources = getResources();
        int i13 = f.muted_blue;
        textView.setTextColor(resources.getColor(i13));
        n.b(textView, getActivity());
        TextView textView2 = hVar.d().getTextView();
        textView2.setAllCaps(false);
        textView2.setText(getString(i12));
        textView2.setTextSize(2, 14.0f);
        textView2.setTextColor(getResources().getColor(i13));
        n.b(textView2, getActivity());
        hVar.i(new a());
        hVar.h(new b());
        return hVar;
    }
}
