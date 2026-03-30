package com.tplinkra.rangeextender.re350k.xml;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "ActionStatus")
public class ActionStatus {

    @Element(name = "code", required = false)
    private Integer code;

    @Element(name = HitTask.PushType.MESSAGE, required = false)
    private String message;

    public Integer getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public void setCode(Integer num) {
        this.code = num;
    }

    public void setMessage(String str) {
        this.message = str;
    }
}
