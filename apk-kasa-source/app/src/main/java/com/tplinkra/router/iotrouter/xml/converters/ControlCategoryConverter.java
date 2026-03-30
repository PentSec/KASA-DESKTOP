package com.tplinkra.router.iotrouter.xml.converters;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.router.iotrouter.xml.ControlCategory;
import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;

/* JADX INFO: loaded from: classes7.dex */
public class ControlCategoryConverter implements Converter<ControlCategory> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.simpleframework.xml.convert.Converter
    public ControlCategory read(InputNode inputNode) throws Exception {
        String value = inputNode.getValue();
        if (Utils.h0(value)) {
            return null;
        }
        return ControlCategory.valueOf(Integer.valueOf(value));
    }

    @Override // org.simpleframework.xml.convert.Converter
    public void write(OutputNode outputNode, ControlCategory controlCategory) throws Exception {
        if (controlCategory == null) {
            return;
        }
        outputNode.setValue(String.valueOf(controlCategory.id()));
    }
}
