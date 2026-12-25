package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m46 {
    public final List a;
    public final Map b;
    public final Map c;
    public final List d;
    public final c56 e;

    public m46(List list, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList, c56 c56Var, int i) {
        int i2 = i & 2;
        lr2 lr2Var = lr2.U;
        Map map = i2 != 0 ? lr2Var : linkedHashMap;
        Map map2 = (i & 4) != 0 ? lr2Var : linkedHashMap2;
        List list2 = (i & 8) != 0 ? kr2.U : arrayList;
        c56Var = (i & 16) != 0 ? null : c56Var;
        map.getClass();
        map2.getClass();
        list2.getClass();
        this.a = list;
        this.b = map;
        this.c = map2;
        this.d = list2;
        this.e = c56Var;
    }

    public final String toString() {
        String str;
        c56 c56Var = this.e;
        if (c56Var == null) {
            str = "";
        } else {
            str = ", template=" + ((Object) c56.b(c56Var.a));
        }
        return "Request(streams=" + this.a + str + ")@" + Integer.toHexString(hashCode());
    }
}
