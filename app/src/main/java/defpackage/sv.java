package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sv implements w85 {
    public static final sv a = new sv();
    public static final dz2 b;
    public static final dz2 c;

    static {
        iu iuVar = new iu(1);
        HashMap map = new HashMap();
        map.put(vw5.class, iuVar);
        b = new dz2("currentCacheSizeBytes", uq1.p(map));
        iu iuVar2 = new iu(2);
        HashMap map2 = new HashMap();
        map2.put(vw5.class, iuVar2);
        c = new dz2("maxCacheSizeBytes", uq1.p(map2));
    }

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        l17 l17Var = (l17) obj;
        x85 x85Var = (x85) obj2;
        x85Var.d(b, l17Var.a);
        x85Var.d(c, l17Var.b);
    }
}
