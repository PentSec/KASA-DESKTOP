package com.tplink.hellotp.features.device.devicelist.item;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.base.AbstractDeviceItemView;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.groups.MixGroupsListItemViewModel;
import com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;
import de.hdodenhof.circleimageview.CircleImageView;
import u7.d;
import u7.i;
import u7.p;
import xa.a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDeviceListItemView<V extends c, P extends b<V>, VM extends xa.a> extends AbstractDeviceItemView<V, P, VM> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected VM f14986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected com.tplink.hellotp.features.device.devicelist.a f14987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected TextView f14988g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected ImageView f14989i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected ImageView f14990k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    protected TPCheckboxCompat f14991o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    protected ImageView f14992p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    protected TextView f14993q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    protected TextView f14994r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    protected ImageView f14995s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected TextView f14996v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected Animation f14997w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private DevicePowerButtonView f14998x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private sd.a f14999y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected boolean f15000z;

    class a implements TPCheckboxCompat.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ xa.a f15001a;

        a(xa.a aVar) {
            this.f15001a = aVar;
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                if (z11) {
                    AbstractDeviceListItemView.this.f14987f.a0(this.f15001a);
                } else {
                    AbstractDeviceListItemView.this.f14987f.e0(this.f15001a);
                }
                AbstractDeviceListItemView.this.f14987f.X();
            }
        }
    }

    public AbstractDeviceListItemView(Context context) {
        super(context);
        this.f15000z = false;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, d.anim_common_roate);
        this.f14997w = animationLoadAnimation;
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
    }

    private void E() {
        int iC0;
        if (this.f14990k == null || (iC0 = this.f14987f.c0(this.f14986e)) <= 0) {
            return;
        }
        this.f14990k.setImageResource(iC0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(xa.a aVar, View view) {
        com.tplink.hellotp.features.device.devicelist.a aVar2 = this.f14987f;
        if (aVar2 != null) {
            aVar2.d0(aVar);
        }
    }

    public abstract void A(Activity activity, int i11);

    protected void B(xa.a aVar, boolean z11) {
        this.f14989i.setActivated(p(aVar) && z11);
        if (this.f14989i instanceof CircleImageView) {
            ((CircleImageView) this.f14989i).setDisableCircularTransformation(!w(aVar));
        }
        y(this.f14989i, aVar, z11);
    }

    protected void G() {
        com.tplink.hellotp.features.device.devicelist.a aVar = this.f14987f;
        if (aVar == null || !aVar.f0()) {
            TextView textView = this.f14994r;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        VM vm2 = this.f14986e;
        if (vm2 instanceof DeviceListItemViewModel) {
            if (this.f14994r != null) {
                String strD = ((DeviceListItemViewModel) vm2).d();
                if (TextUtils.isEmpty(strD)) {
                    this.f14994r.setVisibility(8);
                    return;
                }
                this.f14994r.setVisibility(0);
                this.f14994r.setText(strD);
                this.f14994r.setContentDescription(getContext().getString(p.talkback_location, strD));
                return;
            }
            return;
        }
        if (vm2 instanceof TapoDeviceListItemViewModel) {
            if (this.f14994r != null) {
                String str = ((TapoDeviceListItemViewModel) vm2).getCom.google.firebase.analytics.FirebaseAnalytics.Param.LOCATION java.lang.String();
                if (TextUtils.isEmpty(str)) {
                    this.f14994r.setVisibility(8);
                    return;
                }
                this.f14994r.setVisibility(0);
                this.f14994r.setText(str);
                this.f14994r.setContentDescription(getContext().getString(p.talkback_location, str));
                return;
            }
            return;
        }
        if (!(vm2 instanceof MixGroupsListItemViewModel) || this.f14994r == null) {
            return;
        }
        String strD2 = ((MixGroupsListItemViewModel) vm2).d();
        if (TextUtils.isEmpty(strD2)) {
            this.f14994r.setVisibility(8);
            return;
        }
        this.f14994r.setVisibility(0);
        this.f14994r.setText(strD2);
        this.f14994r.setContentDescription(getContext().getString(p.talkback_location, strD2));
    }

    protected void K() {
        TextView textView;
        VM vm2 = this.f14986e;
        if (vm2 instanceof DeviceListItemViewModel) {
            TextView textView2 = this.f14993q;
            if (textView2 != null) {
                textView2.setVisibility(((DeviceListItemViewModel) vm2).f() ? 0 : 8);
                return;
            }
            return;
        }
        if (!(vm2 instanceof TapoDeviceListItemViewModel) || (textView = this.f14993q) == null) {
            return;
        }
        textView.setVisibility(((TapoDeviceListItemViewModel) vm2).getIsNewDevice() ? 0 : 8);
    }

    protected void M() {
        TextView textView = this.f14996v;
        if (textView != null) {
            textView.setVisibility(0);
        }
        this.f14990k.setVisibility(0);
    }

    protected void N() {
        TextView textView = this.f14996v;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.f14990k.setVisibility(8);
    }

    protected void O(final xa.a aVar) {
        com.tplink.hellotp.features.device.devicelist.a aVar2 = this.f14987f;
        if (aVar2 != null) {
            this.f15000z = aVar2.Y();
            boolean zB0 = this.f14987f.b0();
            TPCheckboxCompat tPCheckboxCompat = this.f14991o;
            if (tPCheckboxCompat != null && zB0) {
                tPCheckboxCompat.setVisibility(this.f15000z ? 0 : 8);
                this.f14991o.setOnCheckedChangeListener(new a(aVar));
                this.f14991o.setChecked(this.f14987f.h0(aVar));
            }
            ImageView imageView = this.f14992p;
            if (imageView != null) {
                imageView.setVisibility(this.f15000z ? 0 : 8);
                this.f14992p.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelist.item.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f15005a.x(aVar, view);
                    }
                });
            }
            DevicePowerButtonView devicePowerButtonView = this.f14998x;
            if (devicePowerButtonView != null) {
                devicePowerButtonView.setVisibility(this.f15000z ? 4 : 0);
            }
            ImageView imageView2 = this.f14989i;
            if (imageView2 != null) {
                ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                if (layoutParams instanceof RelativeLayout.LayoutParams) {
                    int iA = com.tplink.libbaseui.base.utils.c.a(getContext(), 8.0f);
                    ((RelativeLayout.LayoutParams) layoutParams).setMargins(com.tplink.libbaseui.base.utils.c.a(getContext(), (this.f15000z && zB0) ? 38.0f : 14.0f), iA, 0, iA);
                    this.f14989i.setLayoutParams(layoutParams);
                }
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    public void f(VM vm2) {
        this.f14986e = vm2;
        if (vm2 != null) {
            O(vm2);
            G();
            K();
            setDeviceNameView(vm2);
            setDeviceImage(vm2);
            E();
            setOnlineStateView(vm2);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f14988g = (TextView) findViewById(i.device_name);
        this.f14989i = (ImageView) findViewById(i.status_image);
        this.f14990k = (ImageView) findViewById(i.ghost_overlay);
        this.f14998x = (DevicePowerButtonView) findViewById(i.power_button_view);
        this.f14991o = (TPCheckboxCompat) findViewById(i.cb_select);
        ImageView imageView = (ImageView) findViewById(i.iv_remove);
        this.f14992p = imageView;
        if (imageView != null) {
            imageView.setContentDescription(getContext().getString(p.talkback_delete_device));
        }
        this.f14994r = (TextView) findViewById(i.tv_location);
        this.f14993q = (TextView) findViewById(i.iv_new_device);
        this.f14995s = (ImageView) findViewById(i.iv_device_loading);
        this.f14996v = (TextView) findViewById(i.tv_offline);
    }

    protected boolean p(xa.a aVar) {
        return aVar.a();
    }

    protected void setDeviceImage(xa.a aVar) {
        DevicePowerButtonView devicePowerButtonView = this.f14998x;
        B(aVar, devicePowerButtonView != null && devicePowerButtonView.a());
    }

    public void setDeviceItemImageLoader(sd.a aVar) {
        this.f14999y = aVar;
    }

    public void setDeviceListContainerDelegate(com.tplink.hellotp.features.device.devicelist.a aVar) {
        this.f14987f = aVar;
    }

    protected void setDeviceNameView(xa.a aVar) {
        this.f14988g.setText(aVar.getName());
    }

    protected void setOnlineStateView(xa.a aVar) {
        if (p(aVar)) {
            N();
        } else {
            M();
        }
    }

    public void setPowerButtonView(boolean z11, boolean z12) {
        B(this.f14986e, z11);
    }

    public void setSelect(boolean z11) {
        TPCheckboxCompat tPCheckboxCompat = this.f14991o;
        if (tPCheckboxCompat != null) {
            tPCheckboxCompat.setChecked(z11);
        }
    }

    protected boolean w(@Nullable xa.a aVar) {
        return this.f14999y.a(aVar);
    }

    protected void y(ImageView imageView, xa.a aVar, boolean z11) {
        this.f14999y.c(imageView, aVar, z11);
    }

    public AbstractDeviceListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15000z = false;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, d.anim_common_roate);
        this.f14997w = animationLoadAnimation;
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
    }

    public AbstractDeviceListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15000z = false;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, d.anim_common_roate);
        this.f14997w = animationLoadAnimation;
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
    }
}
