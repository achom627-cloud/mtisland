package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nv implements w85 {
    public static final nv a = new nv();
    public static final dz2 b;
    public static final dz2 c;
    public static final dz2 d;
    public static final dz2 e;

    static {
        iu iuVar = new iu(1);
        HashMap map = new HashMap();
        map.put(vw5.class, iuVar);
        b = new dz2("window", uq1.p(map));
        iu iuVar2 = new iu(2);
        HashMap map2 = new HashMap();
        map2.put(vw5.class, iuVar2);
        c = new dz2("logSourceMetrics", uq1.p(map2));
        iu iuVar3 = new iu(3);
        HashMap map3 = new HashMap();
        map3.put(vw5.class, iuVar3);
        d = new dz2("globalMetrics", uq1.p(map3));
        iu iuVar4 = new iu(4);
        HashMap map4 = new HashMap();
        map4.put(vw5.class, iuVar4);
        e = new dz2("appNamespace", uq1.p(map4));
    }

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        gc1 gc1Var = (gc1) obj;
        x85 x85Var = (x85) obj2;
        x85Var.a(b, gc1Var.a);
        x85Var.a(c, gc1Var.b);
        x85Var.a(d, gc1Var.c);
        x85Var.a(e, gc1Var.d);
    }
}
