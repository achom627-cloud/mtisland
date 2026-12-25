package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cc3 implements p93 {
    public final /* synthetic */ List U;
    public final /* synthetic */ int V;
    public final /* synthetic */ z83 W;

    public cc3(z83 z83Var, List list, int i) {
        this.U = list;
        this.V = i;
        this.W = z83Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        q74 q74Var = (q74) obj;
        int iIntValue = ((Number) obj2).intValue();
        ra3 ra3Var = (ra3) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        int i2 = 4;
        if ((iIntValue2 & 6) == 0) {
            i = (ra3Var.f(q74Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ra3Var.d(iIntValue) ? 32 : 16;
        }
        if (ra3Var.R(i & 1, (i & 147) != 146)) {
            dh6 dh6Var = (dh6) this.U.get(iIntValue);
            ra3Var.a0(83948227);
            lu4 lu4VarM = ze9.m(iu4.b, 16.0f, iIntValue == 0 ? 8.0f : 4.0f, 16.0f, 0.0f, 8);
            boolean z = dh6Var.a == this.V;
            z83 z83Var = this.W;
            boolean zF = ra3Var.f(z83Var) | ra3Var.h(dh6Var);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new jr(i2, z83Var, dh6Var);
                ra3Var.k0(objO);
            }
            g89.a(lu4VarM, dh6Var, z, (x83) objO, ra3Var, 64);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
