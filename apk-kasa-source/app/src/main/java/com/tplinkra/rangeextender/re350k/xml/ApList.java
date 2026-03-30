package com.tplinkra.rangeextender.re350k.xml;

import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "ApList")
public class ApList {

    @ElementList(entry = "ApInfo", inline = true, name = "ApInfo", required = false)
    private List<ApInfo> apInfo;

    public List<ApInfo> getApInfo() {
        return this.apInfo;
    }

    public void setApInfo(List<ApInfo> list) {
        this.apInfo = list;
    }
}
