package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c75 implements p93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ float V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ x83 X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ c75(float f, ed0 ed0Var, dc2 dc2Var, x83 x83Var, boolean z) {
        this.V = f;
        this.Y = dc2Var;
        this.W = z;
        this.X = x83Var;
        this.Z = ed0Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        switch (i) {
            case 0:
                b75 b75Var = (b75) obj6;
                z83 z83Var = (z83) obj5;
                ch5 ch5Var = (ch5) obj2;
                ra3 ra3Var = (ra3) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                ch5Var.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= (iIntValue & 64) == 0 ? ra3Var.f(ch5Var) : ra3Var.h(ch5Var) ? 32 : 16;
                }
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 145) != 144)) {
                    ra3Var.U();
                } else {
                    a75 a75Var = (a75) ch5Var.U;
                    List list = (List) ch5Var.V;
                    float f = this.V;
                    x83 x83Var = this.X;
                    if (a75Var != null) {
                        ra3Var.a0(-668905623);
                        y59.b(a75Var, b75Var, f, z83Var, x83Var, ra3Var, 8);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(-669189459);
                        t59.a(this.W, f, list, b75Var, z83Var, x83Var, ra3Var, 0);
                        ra3Var.p(false);
                    }
                }
                break;
            default:
                dc2 dc2Var = (dc2) obj6;
                ed0 ed0Var = (ed0) obj5;
                fr0 fr0Var = (fr0) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                int i2 = (iIntValue2 & 6) == 0 ? ((iIntValue2 & 8) == 0 ? ra3Var2.f(fr0Var) : ra3Var2.h(fr0Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i2 |= ra3Var2.g(zBooleanValue) ? 32 : 16;
                }
                if (!ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
                    ra3Var2.U();
                } else if (fr0Var != null) {
                    k21 k21Var = fr0Var.a;
                    boolean z = taa.h(ym1.k(k21Var).c) && !taa.h(ym1.h(k21Var).c);
                    boolean zG = ra3Var2.g(z);
                    float f2 = this.V;
                    boolean zC = zG | ra3Var2.c(f2) | ra3Var2.f(dc2Var);
                    Object objO = ra3Var2.O();
                    if (zC || objO == wk1.a) {
                        objO = x3a.g(f2, ed0Var, dc2Var, this.X, z);
                        ra3Var2.k0(objO);
                    }
                    ht0 ht0Var = (ht0) objO;
                    hs4 hs4VarG = r48.g(this.W && !zBooleanValue, false, ra3Var2, 2);
                    e39.a(qq3.a.a(Integer.valueOf(hs4VarG.a)), i29.c(12194803, new n55(8, hs4VarG, fr0Var, ht0Var), ra3Var2), ra3Var2, 56);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ c75(boolean z, float f, b75 b75Var, z83 z83Var, x83 x83Var) {
        this.W = z;
        this.V = f;
        this.Y = b75Var;
        this.Z = z83Var;
        this.X = x83Var;
    }
}
