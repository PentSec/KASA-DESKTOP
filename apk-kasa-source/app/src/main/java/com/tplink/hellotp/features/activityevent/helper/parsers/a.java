package com.tplink.hellotp.features.activityevent.helper.parsers;

import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.tplinkra.iot.activities.Activity;
import java.util.List;

/* JADX INFO: compiled from: AbstractActivityParser.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    protected List<z9.a> f12108a;

    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.b
    public void W(List<z9.a> list) {
        this.f12108a = list;
    }

    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.b
    @CallSuper
    public boolean Y(Activity activity) {
        return (TextUtils.isEmpty(activity.getId()) || activity.getEvent() == null || activity.getEvent().getTimestamp() == null) ? false : true;
    }
}
