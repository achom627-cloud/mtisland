package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f81 implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;
    public final /* synthetic */ long W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ dt7 Z;
    public final /* synthetic */ n93 a0;
    public final /* synthetic */ z83 b0;

    public /* synthetic */ f81(List list, long j, boolean z, boolean z2, dt7 dt7Var, n93 n93Var, z83 z83Var, int i) {
        this.U = i;
        this.V = list;
        this.W = j;
        this.X = z;
        this.Y = z2;
        this.Z = dt7Var;
        this.a0 = n93Var;
        this.b0 = z83Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z2 = this.X;
        long j = this.W;
        List list = this.V;
        lo8 lo8Var = wk1.a;
        dt7 dt7Var = this.Z;
        n93 n93Var = this.a0;
        z83 z83Var = this.b0;
        switch (i) {
            case 0:
                q74 q74Var = (q74) obj;
                int iIntValue = ((Number) obj2).intValue();
                ra3 ra3Var = (ra3) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i2 = (iIntValue2 & 6) == 0 ? iIntValue2 | (ra3Var.f(q74Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i2 |= ra3Var.d(iIntValue) ? 32 : 16;
                }
                if (!ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
                    ra3Var.U();
                } else {
                    ff1 ff1Var = (ff1) list.get(iIntValue);
                    ra3Var.a0(-694198303);
                    boolean z3 = ff1Var.a == j && !z2;
                    lu4 lu4VarM = ze9.m(iu4.b, 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = px.Y;
                        ra3Var.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    boolean zH = ra3Var.h(dt7Var) | ra3Var.f(n93Var) | ra3Var.h(ff1Var);
                    Object objO2 = ra3Var.O();
                    if (zH || objO2 == lo8Var) {
                        objO2 = new c81(dt7Var, n93Var, ff1Var, 1);
                        ra3Var.k0(objO2);
                    }
                    x83 x83Var2 = (x83) objO2;
                    boolean zF = ra3Var.f(z83Var) | ra3Var.h(ff1Var);
                    Object objO3 = ra3Var.O();
                    if (zF || objO3 == lo8Var) {
                        z = false;
                        objO3 = new d81(z83Var, ff1Var, 0);
                        ra3Var.k0(objO3);
                    } else {
                        z = false;
                    }
                    jf9.a(lu4VarM, ff1Var, false, this.Y, z3, x83Var, x83Var2, u89.b(null, (x83) objO3), ra3Var, 197056, 0);
                    ra3Var.p(z);
                }
                break;
            default:
                q74 q74Var2 = (q74) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i3 = (iIntValue4 & 6) == 0 ? iIntValue4 | (ra3Var2.f(q74Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i3 |= ra3Var2.d(iIntValue3) ? 32 : 16;
                }
                int i4 = i3;
                if (!ra3Var2.R(i4 & 1, (i4 & 147) != 146)) {
                    ra3Var2.U();
                } else {
                    ff1 ff1Var2 = (ff1) list.get(iIntValue3);
                    ra3Var2.a0(-291113767);
                    boolean z4 = ff1Var2.a == j && !z2;
                    lu4 lu4VarM2 = ze9.m(q74.a(q74Var2, iu4.b), iIntValue3 == 0 ? jh5.a : 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    boolean z5 = (((i4 & 112) ^ 48) > 32 && ra3Var2.d(iIntValue3)) || (i4 & 48) == 32;
                    Object objO4 = ra3Var2.O();
                    if (z5 || objO4 == lo8Var) {
                        objO4 = new qh6(iIntValue3);
                        ra3Var2.k0(objO4);
                    }
                    lu4 lu4VarB = pk6.b(lu4VarM2, false, (z83) objO4);
                    Object objO5 = ra3Var2.O();
                    if (objO5 == lo8Var) {
                        objO5 = px.d0;
                        ra3Var2.k0(objO5);
                    }
                    x83 x83Var3 = (x83) objO5;
                    boolean zH2 = ra3Var2.h(dt7Var) | ra3Var2.f(n93Var) | ra3Var2.h(ff1Var2);
                    Object objO6 = ra3Var2.O();
                    if (zH2 || objO6 == lo8Var) {
                        objO6 = new c81(dt7Var, n93Var, ff1Var2, 3);
                        ra3Var2.k0(objO6);
                    }
                    x83 x83Var4 = (x83) objO6;
                    boolean zF2 = ra3Var2.f(z83Var) | ra3Var2.h(ff1Var2);
                    Object objO7 = ra3Var2.O();
                    if (zF2 || objO7 == lo8Var) {
                        objO7 = new d81(z83Var, ff1Var2, 1);
                        ra3Var2.k0(objO7);
                    }
                    jf9.a(lu4VarB, ff1Var2, true, this.Y, z4, x83Var3, x83Var4, u89.b(null, (x83) objO7), ra3Var2, 197056, 0);
                    ra3Var2.p(false);
                }
                break;
        }
        return mm7Var;
    }
}
