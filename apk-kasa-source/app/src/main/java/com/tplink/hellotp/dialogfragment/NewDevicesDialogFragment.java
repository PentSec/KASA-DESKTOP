package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.PreconfiguredDevicesActivity;
import u7.j;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class NewDevicesDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f11047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b f11048b = null;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f11050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f11051c;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.NewDevicesDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnTouchListenerC0201a implements View.OnTouchListener {
            ViewOnTouchListenerC0201a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getX() >= a.this.f11050b.getLeft() && motionEvent.getX() <= a.this.f11050b.getRight() && motionEvent.getY() <= a.this.f11050b.getBottom() && motionEvent.getY() >= a.this.f11050b.getTop()) {
                    return false;
                }
                a.this.dismiss();
                b bVar = NewDevicesDialogFragment.this.f11048b;
                if (bVar == null) {
                    return false;
                }
                bVar.onDismiss();
                return false;
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NewDevicesDialogFragment.this.Tc();
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
                b bVar = NewDevicesDialogFragment.this.f11048b;
                if (bVar != null) {
                    bVar.a();
                }
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11049a = context;
        }

        private void a() {
            int iIntValue = NewDevicesDialogFragment.this.Pc().intValue();
            ((TextView) findViewById(u7.i.new_devices_title)).setText(NewDevicesDialogFragment.this.getString(p.new_devices_title_text, Integer.valueOf(iIntValue)));
            ((TextView) findViewById(u7.i.new_devices_desc)).setText(iIntValue > 0 ? NewDevicesDialogFragment.this.getString(p.found_discovered_devices, Integer.valueOf(iIntValue)) : "");
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.fragment_new_devices);
            this.f11050b = findViewById(u7.i.contentDialog);
            View viewFindViewById = findViewById(u7.i.dialog_rootView);
            this.f11051c = viewFindViewById;
            viewFindViewById.setOnTouchListener(new ViewOnTouchListenerC0201a());
            ((TextView) findViewById(u7.i.button_view)).setOnClickListener(new b());
            ((TextView) findViewById(u7.i.button_not_now)).setOnClickListener(new c());
            a();
        }
    }

    public interface b {
        void a();

        void onDismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Integer Pc() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return -1;
        }
        return Integer.valueOf(arguments.getInt("EXTRA_NEW_TOTAL_DEVICE_COUNT", -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Tc() {
        PreconfiguredDevicesActivity.INSTANCE.b(getActivity(), false);
        dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Rc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11047a = i.u();
        this.f11048b = (b) activity;
    }
}
