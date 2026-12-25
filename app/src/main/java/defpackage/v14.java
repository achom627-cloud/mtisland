package defpackage;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v14 implements wr2 {
    public static final t14 Z;
    public static final t14 a0;
    public final HashMap U;
    public final HashMap V;
    public final s14 W;
    public boolean X;
    public static final s14 Y = new s14(0);
    public static final u14 b0 = new u14();

    /* JADX WARN: Type inference failed for: r0v1, types: [t14] */
    /* JADX WARN: Type inference failed for: r0v2, types: [t14] */
    static {
        final int i = 0;
        Z = new fr7() { // from class: t14
            @Override // defpackage.vr2
            public final void a(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        ((gr7) obj2).b((String) obj);
                        break;
                    default:
                        ((gr7) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i2 = 1;
        a0 = new fr7() { // from class: t14
            @Override // defpackage.vr2
            public final void a(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        ((gr7) obj2).b((String) obj);
                        break;
                    default:
                        ((gr7) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public v14() {
        HashMap map = new HashMap();
        this.U = map;
        HashMap map2 = new HashMap();
        this.V = map2;
        this.W = Y;
        this.X = false;
        map2.put(String.class, Z);
        map.remove(String.class);
        map2.put(Boolean.class, a0);
        map.remove(Boolean.class);
        map2.put(Date.class, b0);
        map.remove(Date.class);
    }

    @Override // defpackage.wr2
    public final wr2 b(Class cls, w85 w85Var) {
        this.U.put(cls, w85Var);
        this.V.remove(cls);
        return this;
    }
}
