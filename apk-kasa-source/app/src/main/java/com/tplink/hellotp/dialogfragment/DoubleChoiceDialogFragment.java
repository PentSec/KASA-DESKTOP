package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import u7.j;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DoubleChoiceDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f10983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f10984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f10985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f10986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f10987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Button f10988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Button f10989g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f10990i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f10991k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c f10992o;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View.OnClickListener f10993a;

        a(View.OnClickListener onClickListener) {
            this.f10993a = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View.OnClickListener onClickListener = this.f10993a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            DoubleChoiceDialogFragment.this.dismiss();
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View.OnClickListener f10995a;

        b(View.OnClickListener onClickListener) {
            this.f10995a = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View.OnClickListener onClickListener = this.f10995a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            DoubleChoiceDialogFragment.this.dismiss();
        }
    }

    public class c extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f10997a;

        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.this.dismiss();
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.this.dismiss();
            }
        }

        public c(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f10997a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_double_choice);
            DoubleChoiceDialogFragment.this.f10984b = (TextView) findViewById(u7.i.title);
            DoubleChoiceDialogFragment.this.f10985c = (TextView) findViewById(u7.i.sub_text);
            DoubleChoiceDialogFragment.this.f10986d = (TextView) findViewById(u7.i.sub_text_two);
            DoubleChoiceDialogFragment.this.f10987e = (TextView) findViewById(u7.i.sub_text_three);
            DoubleChoiceDialogFragment.this.f10988f = (Button) findViewById(u7.i.positive_button);
            DoubleChoiceDialogFragment.this.f10989g = (Button) findViewById(u7.i.negative_button);
            DoubleChoiceDialogFragment.this.f10987e.setOnClickListener(new a());
            DoubleChoiceDialogFragment.this.f10991k = (ImageView) findViewById(u7.i.image_view);
            DoubleChoiceDialogFragment.this.f10990i = findViewById(u7.i.dialog_exit_image_view);
            DoubleChoiceDialogFragment.this.f10990i.setOnClickListener(new b());
        }
    }

    public void Ad() {
        this.f10990i.setVisibility(0);
    }

    public void cd() {
        this.f10985c.setVisibility(8);
    }

    public void gd() {
        this.f10986d.setVisibility(8);
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    /* JADX INFO: renamed from: jd, reason: merged with bridge method [inline-methods] */
    public c onCreateDialog(Bundle bundle) {
        c cVar = new c(getActivity());
        this.f10992o = cVar;
        cVar.show();
        return this.f10992o;
    }

    public void kd(int i11) {
        this.f10991k.setImageResource(i11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f10983a = i.u();
    }

    public void pd(View.OnClickListener onClickListener) {
        this.f10988f.setOnClickListener(new a(onClickListener));
    }

    public void qd(String str) {
        this.f10988f.setText(str);
    }

    public void rd(String str) {
        this.f10985c.setText(str);
    }

    public void sd(String str) {
        this.f10987e.setText(str);
        this.f10987e.setVisibility(0);
    }

    public void td(View.OnClickListener onClickListener) {
        this.f10987e.setOnClickListener(new b(onClickListener));
    }

    public void ud(String str) {
        this.f10986d.setText(str);
        this.f10986d.setVisibility(0);
    }

    public void yd(String str) {
        this.f10984b.setText(str);
    }
}
