package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tq0 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ ed0 Z;
    public final /* synthetic */ oy4 a0;
    public final /* synthetic */ qx0 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ fi5 d0;
    public final /* synthetic */ an0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq0(ed0 ed0Var, oy4 oy4Var, qx0 qx0Var, oy4 oy4Var2, fi5 fi5Var, an0 an0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = ed0Var;
        this.a0 = oy4Var;
        this.b0 = qx0Var;
        this.c0 = oy4Var2;
        this.d0 = fi5Var;
        this.e0 = an0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        tq0 tq0Var = (tq0) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        tq0Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        tq0 tq0Var = new tq0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var);
        tq0Var.Y = obj;
        return tq0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var = (gr1) this.Y;
        fy9.e(obj);
        ie3 ie3Var = (ie3) this.a0.getValue();
        ed0 ed0Var = this.Z;
        ed0Var.a(ie3Var);
        boolean zBooleanValue = ((Boolean) this.b0.G0.U.getValue()).booleanValue();
        mm7 mm7Var = mm7.a;
        if (zBooleanValue) {
            return mm7Var;
        }
        oy4 oy4Var = this.c0;
        zz0 zz0Var = (zz0) oy4Var.getValue();
        boolean zD = oz3.d(zz0Var, wz0.a);
        an0 an0Var = this.e0;
        fi5 fi5Var = this.d0;
        if (zD) {
            ro0.k(gr1Var, f58.h(fi5Var, oy4Var, ed0Var, an0Var));
            return mm7Var;
        }
        if (oz3.d(zz0Var, yz0.a)) {
            ro0.l(gr1Var, f58.h(fi5Var, oy4Var, ed0Var, an0Var));
            return mm7Var;
        }
        if (!(zz0Var instanceof xz0)) {
            ev2.m();
            return null;
        }
        xl xlVarH = f58.h(fi5Var, oy4Var, ed0Var, an0Var);
        WeakHashMap weakHashMap = ro0.a;
        gr1Var.getClass();
        ro0.i((ed0) xlVarH.W);
        t7a.e(gr1Var, null, null, new qo0(xlVarH, null, 1), 3);
        return mm7Var;
    }
}
