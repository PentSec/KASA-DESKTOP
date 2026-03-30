package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.features.device.firmwareupdate.FirmwareUpdateActivity;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class FirmwareUpdateDoneDialogue extends DialogFragment {

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11004a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.FirmwareUpdateDoneDialogue$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0196a implements View.OnClickListener {
            ViewOnClickListenerC0196a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
                ((FirmwareUpdateActivity) FirmwareUpdateDoneDialogue.this.getActivity()).rh("FirmwareUpdateActivity.TAG_FIRMWARE_UPDATE_FRAGMENT", null);
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11004a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_update_firmware_done);
            ((Button) findViewById(i.firmware_succeed_done)).setOnClickListener(new ViewOnClickListenerC0196a());
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Jc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }
}
