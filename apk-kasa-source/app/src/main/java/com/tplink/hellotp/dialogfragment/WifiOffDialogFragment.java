package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import java.io.Serializable;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class WifiOffDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SmartRELightsOffListener f11221a;

    public interface SmartRELightsOffListener extends Serializable {
        void onStartConfiguration();
    }

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11222a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.WifiOffDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0224a implements View.OnClickListener {
            ViewOnClickListenerC0224a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WifiOffDialogFragment.this.f11221a.onStartConfiguration();
                a.this.dismiss();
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
            this.f11222a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_wifi_lights_off);
            findViewById(i.tv_try_tips).setVisibility(8);
            Button button = (Button) findViewById(i.button_try_again);
            View viewFindViewById = findViewById(i.dialog_exit_image_view);
            TextView textView = (TextView) findViewById(i.unable_to_connect_dialog_title);
            TextView textView2 = (TextView) findViewById(i.first_tip_title);
            TextView textView3 = (TextView) findViewById(i.first_tip_desc);
            TextView textView4 = (TextView) findViewById(i.second_tip_title);
            TextView textView5 = (TextView) findViewById(i.second_tip_desc);
            textView.setText(WifiOffDialogFragment.this.getString(p.extender_smart_plug_wifi_off_title));
            textView2.setText(WifiOffDialogFragment.this.getString(p.extender_smart_plug_wifi_off_title_1));
            textView3.setText(WifiOffDialogFragment.this.getString(p.extender_smart_plug_wifi_off_desc_1));
            textView4.setText(WifiOffDialogFragment.this.getString(p.extender_smart_plug_wifi_off_title_2));
            textView5.setText(WifiOffDialogFragment.this.getString(p.extender_smart_plug_wifi_off_desc_2));
            button.setText(WifiOffDialogFragment.this.getString(p.extender_smart_plug_btn_still_not_working));
            button.setOnClickListener(new ViewOnClickListenerC0224a());
            viewFindViewById.setOnClickListener(new b());
        }
    }

    public static WifiOffDialogFragment Lc(SmartRELightsOffListener smartRELightsOffListener) {
        WifiOffDialogFragment wifiOffDialogFragment = new WifiOffDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("SmartRELightsOffListener", smartRELightsOffListener);
        wifiOffDialogFragment.setArguments(bundle);
        return wifiOffDialogFragment;
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Pc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        this.f11221a = (SmartRELightsOffListener) getArguments().getSerializable("SmartRELightsOffListener");
        aVar.show();
        return aVar;
    }
}
