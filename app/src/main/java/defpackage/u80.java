package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u80 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ w80 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u80(w80 w80Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = w80Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Map map = (Map) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((u80) v(rp1Var, map)).x(mm7Var);
                break;
            default:
                ((u80) v(rp1Var, map)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        w80 w80Var = this.a0;
        switch (i) {
            case 0:
                u80 u80Var = new u80(w80Var, rp1Var, 0);
                u80Var.Z = obj;
                return u80Var;
            default:
                u80 u80Var2 = new u80(w80Var, rp1Var, 1);
                u80Var2.Z = obj;
                return u80Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        switch (this.Y) {
            case 0:
                Map map = (Map) this.Z;
                fy9.e(obj);
                this.a0.o = map;
                break;
            default:
                Map map2 = (Map) this.Z;
                fy9.e(obj);
                w80 w80Var = this.a0;
                for (Map.Entry entry : ((Map) w80Var.Y.getValue()).entrySet()) {
                    rv2 rv2Var = (rv2) entry.getKey();
                    zs1 zs1Var = (zs1) entry.getValue();
                    nv2 nv2Var = (nv2) map2.get(rv2Var);
                    w80.a(w80Var, zs1Var, nv2Var != null && nv2Var.a);
                    if (rv2Var == rv2.X && nv2Var != null && nv2Var.a) {
                        zs1Var.getClass();
                        fj4 fj4Var = (fj4) zs1Var;
                        int i = nv2Var.r;
                        if (i != fj4Var.c) {
                            fj4Var.c = i;
                            fj4Var.b = false;
                        }
                    }
                    if (rv2Var == rv2.z0 && nv2Var != null && nv2Var.a) {
                        zs1Var.getClass();
                        t20 t20Var = (t20) zs1Var;
                        int i2 = nv2Var.r;
                        if (i2 != t20Var.c) {
                            t20Var.c = i2;
                            t20Var.d = true;
                        }
                    }
                }
                break;
        }
        return mm7.a;
    }
}
