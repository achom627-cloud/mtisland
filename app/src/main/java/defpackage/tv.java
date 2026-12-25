package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tv implements w85 {
    public static final tv a = new tv();
    public static final dz2 b;
    public static final dz2 c;

    static {
        iu iuVar = new iu(1);
        HashMap map = new HashMap();
        map.put(vw5.class, iuVar);
        b = new dz2("startMs", uq1.p(map));
        iu iuVar2 = new iu(2);
        HashMap map2 = new HashMap();
        map2.put(vw5.class, iuVar2);
        c = new dz2("endMs", uq1.p(map2));
    }

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        af7 af7Var = (af7) obj;
        x85 x85Var = (x85) obj2;
        x85Var.d(b, af7Var.a);
        x85Var.d(c, af7Var.b);
    }
}
