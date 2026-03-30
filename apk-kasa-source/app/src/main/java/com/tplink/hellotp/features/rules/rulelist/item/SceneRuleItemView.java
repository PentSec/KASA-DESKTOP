package com.tplink.hellotp.features.rules.rulelist.item;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import cm.c;
import com.tplink.hellotp.features.rules.builder.schedulepickers.model.RepeatInfo;
import com.tplink.hellotp.features.rules.d;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.common.Schedule;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SceneRuleItemView extends AbstractRuleItemView<c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f20490f;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20491a;

        static {
            int[] iArr = new int[Schedule.TimeOption.values().length];
            f20491a = iArr;
            try {
                iArr[Schedule.TimeOption.SUNRISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20491a[Schedule.TimeOption.SUNSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20491a[Schedule.TimeOption.TIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SceneRuleItemView(Context context) {
        super(context);
    }

    private void f() {
        Schedule scheduleF = d.f(((c) this.f20481a).h());
        if (scheduleF == null || getContext() == null || scheduleF.getTimeOption() == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = a.f20491a[scheduleF.getTimeOption().ordinal()];
        sb2.append(i11 != 1 ? i11 != 2 ? i11 != 3 ? "" : TpTime.c(scheduleF.getMin().intValue(), getContext()).e(getContext()) : getResources().getString(p.event_sunset) : getResources().getString(p.event_sunrise));
        sb2.append(", ");
        sb2.append(RepeatInfo.getRepeatInfoFromRepetitionIntegerList(scheduleF.getWday()).getRuleScheduleString(getResources()));
        this.f20490f.setText(sb2.toString());
    }

    @Override // com.tplink.hellotp.features.rules.rulelist.item.AbstractRuleItemView
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void b(c cVar) {
        super.b(cVar);
        if (cVar != null) {
            f();
        }
    }

    @Override // com.tplink.hellotp.features.rules.rulelist.item.AbstractRuleItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20490f = (TextView) findViewById(i.rule_time);
    }

    public SceneRuleItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SceneRuleItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
