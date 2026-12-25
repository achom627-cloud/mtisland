package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ov implements w85 {
    public static final ov a = new ov();
    public static final dz2 b;

    static {
        iu iuVar = new iu(1);
        HashMap map = new HashMap();
        map.put(vw5.class, iuVar);
        b = new dz2("storageMetrics", uq1.p(map));
    }

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        ((x85) obj2).a(b, ((je3) obj).a);
    }
}
