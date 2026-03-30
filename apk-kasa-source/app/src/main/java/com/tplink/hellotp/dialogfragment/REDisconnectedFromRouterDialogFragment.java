package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import u7.j;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class REDisconnectedFromRouterDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f11122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View.OnClickListener f11123b = null;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f11125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f11126c;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.REDisconnectedFromRouterDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnTouchListenerC0213a implements View.OnTouchListener {
            ViewOnTouchListenerC0213a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getX() >= a.this.f11125b.getLeft() && motionEvent.getX() <= a.this.f11125b.getRight() && motionEvent.getY() <= a.this.f11125b.getBottom() && motionEvent.getY() >= a.this.f11125b.getTop()) {
                    return false;
                }
                a.this.dismiss();
                return false;
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11124a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_re_disconnect_from_router);
            this.f11125b = (RelativeLayout) findViewById(u7.i.contentDialog);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(u7.i.dialog_rootView);
            this.f11126c = relativeLayout;
            relativeLayout.setOnTouchListener(new ViewOnTouchListenerC0213a());
            findViewById(u7.i.dialog_exit_image_view).setOnClickListener(new b());
            Button button = (Button) findViewById(u7.i.view_detail_button);
            if (REDisconnectedFromRouterDialogFragment.this.f11123b != null) {
                button.setOnClickListener(REDisconnectedFromRouterDialogFragment.this.f11123b);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Lc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    public void Pc(View.OnClickListener onClickListener) {
        this.f11123b = onClickListener;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11122a = i.u();
    }
}
