package com.tplink.hellotp.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tplink.hellotp.shared.Action;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.n;
import u7.f;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class BottomActionBarFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Action[] f21243f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f21244g = false;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String string = ((TextView) view).getText().toString();
            for (Action action : BottomActionBarFragment.this.f21243f) {
                if (action.getName().equals(string)) {
                    ve0.c.b().i(new cn.a(action));
                }
            }
        }
    }

    private void ud(Action action) {
        LinearLayout linearLayout;
        Button button = new Button(getActivity());
        if (action.isLeftAlign()) {
            linearLayout = (LinearLayout) this.f21518b.findViewById(i.action_root_left);
            button.setTextColor(getResources().getColor(f.grey_negative_text));
        } else {
            linearLayout = (LinearLayout) this.f21518b.findViewById(i.action_root_right);
            button.setTextColor(getResources().getColor(f.grey_positive_text));
        }
        button.setPadding((int) a0.a(16.0f, getActivity()), 0, (int) a0.a(16.0f, getActivity()), 0);
        button.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        button.setText(action.getName());
        button.setTextSize(2, 16.0f);
        button.setBackgroundResource(h.selector_lt_grey);
        button.setOnClickListener(new a());
        n.c(button, getActivity());
        linearLayout.addView(button);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_bottom_action_bar, viewGroup, false);
        yd();
        return this.f21518b;
    }

    public void yd() {
        LinearLayout linearLayout = (LinearLayout) this.f21518b.findViewById(i.action_root_left);
        LinearLayout linearLayout2 = (LinearLayout) this.f21518b.findViewById(i.action_root_right);
        if (linearLayout.getChildCount() > 0) {
            linearLayout.removeAllViews();
        }
        if (linearLayout2.getChildCount() > 0) {
            linearLayout2.removeAllViews();
        }
        for (Action action : this.f21243f) {
            ud(action);
        }
        View viewFindViewById = this.f21518b.findViewById(i.next_arrow);
        if (this.f21244g) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }
}
