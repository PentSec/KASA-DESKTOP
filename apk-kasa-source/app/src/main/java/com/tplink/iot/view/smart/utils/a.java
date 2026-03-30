package com.tplink.iot.view.smart.utils;

import android.widget.ImageView;
import androidx.databinding.BindingAdapter;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.libbaseui.base.core.m;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ImageBindingAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/smart/utils/a;", "", "Landroid/widget/ImageView;", "view", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f57750a = new a();

    private a() {
    }

    @BindingAdapter({"smartAvatar"})
    public static final void a(ImageView view, SmartInfo smartInfo) {
        j.h(view, "view");
        if (smartInfo != null) {
            SmartTrigger triggerSetting = smartInfo.getTriggerSetting();
            boolean z11 = false;
            if (triggerSetting != null && triggerSetting.isManual()) {
                z11 = true;
            }
            if (z11) {
                String avatarUrl = smartInfo.getAvatarUrl();
                view.setImageResource(m.i() ? g.b(avatarUrl) : h.p(avatarUrl));
            } else {
                String strJ = h.j(smartInfo);
                view.setImageResource(m.i() ? g.a(strJ) : h.k(strJ));
            }
        }
    }
}
