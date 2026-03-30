package com.tplink.hellotp.features.rules.rulelist.item;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import cm.b;
import cm.d;
import com.tplink.hellotp.features.rules.builder.edit.RuleEditActivity;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractRuleItemView<VM extends cm.b> extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected VM f20481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected TextView f20482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ImageView f20483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected SwitchWithProgressView f20484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d f20485e;

    class a implements View.OnLongClickListener {
        a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (AbstractRuleItemView.this.f20485e == null) {
                return true;
            }
            AbstractRuleItemView.this.f20485e.Y(AbstractRuleItemView.this.f20481a);
            return true;
        }
    }

    class b implements CompoundButton.OnCheckedChangeListener {
        b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (AbstractRuleItemView.this.f20485e != null) {
                AbstractRuleItemView.this.f20484d.b();
                AbstractRuleItemView.this.f20481a.c(true);
                d dVar = AbstractRuleItemView.this.f20485e;
                AbstractRuleItemView abstractRuleItemView = AbstractRuleItemView.this;
                dVar.E4(abstractRuleItemView.f20481a, abstractRuleItemView, z11);
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractRuleItemView.this.getContext() instanceof Activity) {
                RuleEditActivity.Ah((Activity) AbstractRuleItemView.this.getContext(), Long.valueOf(AbstractRuleItemView.this.f20481a.f()));
            }
        }
    }

    public AbstractRuleItemView(Context context) {
        super(context);
    }

    private void c() {
        setOnLongClickListener(new a());
        this.f20484d.setOnCheckedChangeListener(new b());
        setOnClickListener(new c());
    }

    public void b(VM vm2) {
        this.f20481a = vm2;
        if (vm2 != null) {
            this.f20482b.setText(vm2.g());
            if (vm2.e() != 0) {
                this.f20483c.setImageResource(vm2.e());
            }
            if (vm2.a()) {
                this.f20484d.b();
                return;
            }
            if (vm2.d()) {
                this.f20483c.setActivated(true);
            } else {
                this.f20483c.setActivated(false);
            }
            this.f20484d.setEnableState(vm2.d(), true);
        }
    }

    public void d(boolean z11) {
        SwitchWithProgressView switchWithProgressView = this.f20484d;
        if (switchWithProgressView == null || this.f20483c == null) {
            return;
        }
        switchWithProgressView.setEnableState(z11, true);
        if (this.f20481a.d()) {
            this.f20483c.setActivated(z11);
        } else {
            this.f20483c.setActivated(z11);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20482b = (TextView) findViewById(i.rule_name);
        this.f20483c = (ImageView) findViewById(i.rule_icon);
        this.f20484d = (SwitchWithProgressView) findViewById(i.enable_switch);
        c();
    }

    public void setRuleListContainerDelegate(d dVar) {
        this.f20485e = dVar;
    }

    public AbstractRuleItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AbstractRuleItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
