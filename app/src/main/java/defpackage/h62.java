package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h62 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ gr3 a0;
    public final /* synthetic */ rv2 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h62(gr3 gr3Var, rv2 rv2Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = gr3Var;
        this.b0 = rv2Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        x9 x9Var = (x9) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((h62) v(rp1Var, x9Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                h62 h62Var = new h62(this.a0, this.b0, rp1Var, 0);
                h62Var.Z = obj;
                return h62Var;
            default:
                h62 h62Var2 = new h62(this.a0, this.b0, rp1Var, 1);
                h62Var2.Z = obj;
                return h62Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        gr3 gr3Var = this.a0;
        int i2 = 0;
        rv2 rv2Var = this.b0;
        x9 x9Var = (x9) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                vy3 vy3VarU = x9Var.u();
                vy3VarU.getClass();
                Iterator it = vy3VarU.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                    } else if (((a85) it.next()).z0() != e58.t(rv2Var)) {
                        i2++;
                    }
                }
                if (i2 == -1) {
                    return x9Var;
                }
                z75 z75Var = (z75) ((a85) vy3VarU.get(i2)).r();
                hr3 hr3VarS = e58.s(gr3Var);
                z75Var.c();
                a85.M((a85) z75Var.V, hr3VarS);
                w9 w9Var = (w9) x9Var.r();
                w9Var.g(i2, (a85) z75Var.a());
                return w9Var.a();
            default:
                fy9.e(obj);
                vy3 vy3VarU2 = x9Var.u();
                vy3VarU2.getClass();
                Iterator it2 = vy3VarU2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i2 = -1;
                    } else if (((a85) it2.next()).z0() != e58.t(rv2Var)) {
                        i2++;
                    }
                }
                if (i2 == -1) {
                    return x9Var;
                }
                z75 z75Var2 = (z75) ((a85) vy3VarU2.get(i2)).r();
                hr3 hr3VarS2 = e58.s(gr3Var);
                z75Var2.c();
                a85.N((a85) z75Var2.V, hr3VarS2);
                w9 w9Var2 = (w9) x9Var.r();
                w9Var2.g(i2, (a85) z75Var2.a());
                return w9Var2.a();
        }
    }
}
