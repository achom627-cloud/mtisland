package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pv implements w85 {
    public static final pv a = new pv();
    public static final dz2 b;
    public static final dz2 c;

    static {
        iu iuVar = new iu(1);
        HashMap map = new HashMap();
        map.put(vw5.class, iuVar);
        b = new dz2("eventsDroppedCount", uq1.p(map));
        iu iuVar2 = new iu(3);
        HashMap map2 = new HashMap();
        map2.put(vw5.class, iuVar2);
        c = new dz2("reason", uq1.p(map2));
    }

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        xf4 xf4Var = (xf4) obj;
        x85 x85Var = (x85) obj2;
        x85Var.d(b, xf4Var.a);
        x85Var.a(c, xf4Var.b);
    }
}
