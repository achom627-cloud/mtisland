package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u52 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ rv2 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u52(boolean z, float f, rv2 rv2Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = z;
        this.a0 = f;
        this.b0 = rv2Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((u52) v((rp1) obj2, (x9) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        u52 u52Var = new u52(this.Z, this.a0, this.b0, rp1Var);
        u52Var.Y = obj;
        return u52Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        x9 x9Var = (x9) this.Y;
        fy9.e(obj);
        vy3 vy3VarU = x9Var.u();
        vy3VarU.getClass();
        Iterator it = vy3VarU.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((a85) it.next()).z0() == e58.t(this.b0)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            return x9Var;
        }
        z75 z75Var = (z75) ((a85) vy3VarU.get(i)).r();
        boolean z = this.Z;
        float f = this.a0;
        if (z) {
            z75Var.c();
            a85.s((a85) z75Var.V, f);
        } else {
            z75Var.c();
            a85.t((a85) z75Var.V, f);
        }
        w9 w9Var = (w9) x9Var.r();
        w9Var.g(i, (a85) z75Var.a());
        return w9Var.a();
    }
}
