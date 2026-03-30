package net.minidev.json;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class JSONArray extends ArrayList<Object> implements List<Object>, b, d {
    private static final long serialVersionUID = 9106884089231309568L;

    public static String toJSONString(List<? extends Object> list) {
        return toJSONString(list, g.f83444a);
    }

    public static void writeJSONString(Iterable<? extends Object> iterable, Appendable appendable, e eVar) throws IOException {
        if (iterable == null) {
            appendable.append("null");
        } else {
            vg0.d.f91486g.a(iterable, appendable, eVar);
        }
    }

    public void merge(Object obj) {
        JSONObject.merge(this, obj);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return toJSONString();
    }

    public static String toJSONString(List<? extends Object> list, e eVar) {
        StringBuilder sb2 = new StringBuilder();
        try {
            writeJSONString(list, sb2, eVar);
        } catch (IOException unused) {
        }
        return sb2.toString();
    }

    public String toString(e eVar) {
        return toJSONString(eVar);
    }

    public static void writeJSONString(List<? extends Object> list, Appendable appendable) throws IOException {
        writeJSONString(list, appendable, g.f83444a);
    }

    @Override // net.minidev.json.c
    public void writeJSONString(Appendable appendable) throws IOException {
        writeJSONString(this, appendable, g.f83444a);
    }

    @Override // net.minidev.json.a
    public String toJSONString() {
        return toJSONString(this, g.f83444a);
    }

    @Override // net.minidev.json.d
    public void writeJSONString(Appendable appendable, e eVar) throws IOException {
        writeJSONString(this, appendable, eVar);
    }

    @Override // net.minidev.json.b
    public String toJSONString(e eVar) {
        return toJSONString(this, eVar);
    }
}
