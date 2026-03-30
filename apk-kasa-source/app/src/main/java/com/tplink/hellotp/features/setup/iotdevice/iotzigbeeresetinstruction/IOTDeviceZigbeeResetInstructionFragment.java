package com.tplink.hellotp.features.setup.iotdevice.iotzigbeeresetinstruction;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.common.utils.Utils;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class IOTDeviceZigbeeResetInstructionFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f20847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f20848g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f20849i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20850k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f20851o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f20852p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f20853q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f20854r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Button f20855s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f20856v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f20857w;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IOTDeviceZigbeeResetInstructionFragment.this.f20857w != null) {
                IOTDeviceZigbeeResetInstructionFragment.this.f20857w.a();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IOTDeviceZigbeeResetInstructionFragment.this.f20857w != null) {
                IOTDeviceZigbeeResetInstructionFragment.this.f20857w.m();
            }
        }
    }

    public interface c {
        void a();

        void m();
    }

    private void Cd() {
        ud();
        if (!TextUtils.isEmpty(this.f20847f)) {
            this.f20852p.setText(this.f20847f);
        }
        if (!TextUtils.isEmpty(this.f20848g)) {
            this.f20853q.setText(this.f20848g);
        }
        if (!TextUtils.isEmpty(this.f20849i)) {
            this.f20855s.setText(this.f20849i);
        }
        int i11 = this.f20850k;
        if (i11 != 0) {
            this.f20854r.setImageResource(i11);
        }
        if (TextUtils.isEmpty(this.f20851o)) {
            return;
        }
        this.f20856v.setVisibility(0);
        this.f20856v.setText(this.f20851o);
        this.f20856v.setOnClickListener(new b());
    }

    private void ud() {
        em.a aVar;
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("IOTDeviceZigbeeResetInstructionFragment.EXTRA_VIEW_MODEL") || (aVar = (em.a) Utils.C(arguments.getString("IOTDeviceZigbeeResetInstructionFragment.EXTRA_VIEW_MODEL"), em.a.class)) == null) {
            return;
        }
        this.f20847f = aVar.e();
        this.f20848g = aVar.b();
        this.f20849i = aVar.a();
        this.f20850k = aVar.c();
        this.f20851o = aVar.d();
    }

    public static IOTDeviceZigbeeResetInstructionFragment yd(em.a aVar, c cVar) {
        IOTDeviceZigbeeResetInstructionFragment iOTDeviceZigbeeResetInstructionFragment = new IOTDeviceZigbeeResetInstructionFragment();
        String strA0 = Utils.A0(aVar);
        Bundle bundle = new Bundle();
        bundle.putString("IOTDeviceZigbeeResetInstructionFragment.EXTRA_VIEW_MODEL", strA0);
        iOTDeviceZigbeeResetInstructionFragment.setArguments(bundle);
        iOTDeviceZigbeeResetInstructionFragment.Ad(cVar);
        return iOTDeviceZigbeeResetInstructionFragment;
    }

    public void Ad(c cVar) {
        this.f20857w = cVar;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.view_sub_text_install_guide, viewGroup, false);
        this.f21518b = viewInflate;
        this.f20852p = (TextView) viewInflate.findViewById(i.guide_title);
        this.f20854r = (ImageView) this.f21518b.findViewById(i.guide_image);
        this.f20853q = (TextView) this.f21518b.findViewById(i.guide_text);
        this.f20855s = (Button) this.f21518b.findViewById(i.install_guide_next_button);
        TextView textView = (TextView) this.f21518b.findViewById(i.sub_text);
        this.f20856v = textView;
        textView.setVisibility(8);
        this.f20855s.setOnClickListener(new a());
        Cd();
        return this.f21518b;
    }
}
