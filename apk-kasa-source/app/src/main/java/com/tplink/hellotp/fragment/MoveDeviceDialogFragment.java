package com.tplink.hellotp.fragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.dialogfragment.TPDialogFragment;
import u7.j;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class MoveDeviceDialogFragment extends TPDialogFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f21333g = "TAG_MOVE_DEVICE_DIALOG";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f21334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f21335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f21336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f21337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f21338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f21339f;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f21340a;

        /* JADX INFO: renamed from: com.tplink.hellotp.fragment.MoveDeviceDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0350a implements View.OnClickListener {
            ViewOnClickListenerC0350a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
                if (MoveDeviceDialogFragment.this.f21339f != null) {
                    MoveDeviceDialogFragment.this.f21339f.pe();
                }
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
                if (MoveDeviceDialogFragment.this.f21339f != null) {
                    MoveDeviceDialogFragment.this.f21339f.E();
                }
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f21340a = context;
        }

        private void a() {
            if (MoveDeviceDialogFragment.this.getArguments() == null || !MoveDeviceDialogFragment.this.getArguments().containsKey("ARG_RESOURCE_ID")) {
                return;
            }
            MoveDeviceDialogFragment.this.f21338e.setImageDrawable(ContextCompat.getDrawable(this.f21340a, MoveDeviceDialogFragment.this.getArguments().getInt("ARG_RESOURCE_ID")));
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_move_your_device);
            MoveDeviceDialogFragment.this.f21335b = (Button) findViewById(u7.i.move_your_router_restart_button);
            MoveDeviceDialogFragment.this.f21336c = findViewById(u7.i.dialog_exit_image_view);
            MoveDeviceDialogFragment.this.f21337d = findViewById(u7.i.move_your_device_exit_button);
            MoveDeviceDialogFragment.this.f21338e = (ImageView) findViewById(u7.i.iv_device_router);
            a();
            MoveDeviceDialogFragment.this.f21335b.setOnClickListener(new ViewOnClickListenerC0350a());
            MoveDeviceDialogFragment.this.f21337d.setOnClickListener(new b());
            MoveDeviceDialogFragment.this.f21336c.setOnClickListener(new c());
        }
    }

    public interface b {
        void E();

        void pe();
    }

    public static MoveDeviceDialogFragment jd(Bundle bundle) {
        MoveDeviceDialogFragment moveDeviceDialogFragment = new MoveDeviceDialogFragment();
        moveDeviceDialogFragment.setArguments(bundle);
        return moveDeviceDialogFragment;
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: kd, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21334a = i.u();
        if (!(activity instanceof b)) {
            throw new IllegalArgumentException("Must implement IMoveDeviceCloserListener");
        }
        this.f21339f = (b) activity;
    }
}
