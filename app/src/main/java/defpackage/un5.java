package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class un5 implements o93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ qz6 d0;

    public /* synthetic */ un5(k21 k21Var, boolean z, long j, long j2, long j3, cp5 cp5Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3) {
        this.Z = k21Var;
        this.Y = z;
        this.V = j;
        this.W = j2;
        this.X = j3;
        this.a0 = cp5Var;
        this.b0 = oy4Var;
        this.c0 = oy4Var2;
        this.d0 = oy4Var3;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        float f;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qz6 qz6Var = this.d0;
        Object obj4 = this.c0;
        Object obj5 = this.b0;
        Object obj6 = this.a0;
        Object obj7 = this.Z;
        switch (i) {
            case 0:
                k21 k21Var = (k21) obj7;
                final cp5 cp5Var = (cp5) obj6;
                final oy4 oy4Var = (oy4) obj5;
                final oy4 oy4Var2 = (oy4) obj4;
                final oy4 oy4Var3 = (oy4) qz6Var;
                lu4 lu4Var = (lu4) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                lu4Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ra3Var.f(lu4Var) ? 4 : 2;
                }
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ra3Var.U();
                } else {
                    Object objO = ra3Var.O();
                    if (objO == wk1.a) {
                        objO = new sn5(1);
                        ra3Var.k0(objO);
                    }
                    final boolean z = this.Y;
                    final long j = this.V;
                    final long j2 = this.W;
                    final long j3 = this.X;
                    ij1 ij1VarC = i29.c(-1509283971, new o93() { // from class: wn5
                        @Override // defpackage.o93
                        public final Object h(Object obj8, Object obj9, Object obj10) {
                            k21 k21Var2 = (k21) obj8;
                            ra3 ra3Var2 = (ra3) obj9;
                            int iIntValue2 = ((Integer) obj10).intValue();
                            k21Var2.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= (iIntValue2 & 8) == 0 ? ra3Var2.f(k21Var2) : ra3Var2.h(k21Var2) ? 4 : 2;
                            }
                            if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                lu4 lu4VarC = nt6.c(qq3.a(k21Var2.k0, iu4.b, 0), 1.0f);
                                gp5 gp5Var = k21Var2.T0;
                                float f2 = gn1.a;
                                long j4 = j;
                                long jB = ef1.b(0.44f, j4);
                                cp5 cp5Var2 = cp5Var;
                                long j5 = cp5Var2.b;
                                Object objO2 = ra3Var2.O();
                                oy4 oy4Var4 = oy4Var;
                                oy4 oy4Var5 = oy4Var2;
                                lo8 lo8Var = wk1.a;
                                if (objO2 == lo8Var) {
                                    objO2 = new nb5(oy4Var4, oy4Var5, 1);
                                    ra3Var2.k0(objO2);
                                }
                                z83 z83Var = (z83) objO2;
                                boolean zH = ra3Var2.h(cp5Var2);
                                Object objO3 = ra3Var2.O();
                                if (zH || objO3 == lo8Var) {
                                    n7 n7Var = new n7(cp5Var2, oy4Var4, oy4Var5, oy4Var3, 22);
                                    ra3Var2.k0(n7Var);
                                    objO3 = n7Var;
                                }
                                h19.a(lu4VarC, gp5Var, z, j4, jB, j2, 10.0f, j3, j5, z83Var, (z83) objO3, ra3Var2, 806879232);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var);
                    g77 g77Var = k21.h1;
                    lp5.a(k21Var, (z83) objO, lu4Var, ij1VarC, ra3Var, 3128 | ((iIntValue << 6) & 896), 0);
                }
                break;
            default:
                y31 y31Var = (y31) obj7;
                List list = (List) obj6;
                z83 z83Var = (z83) obj5;
                z83 z83Var2 = (z83) obj4;
                lu4 lu4Var2 = (lu4) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                lu4Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var2.f(lu4Var2) ? 4 : 2;
                }
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    ev6 ev6Var = y31Var.a.h;
                    float fFloatValue = ((Number) qz6Var.getValue()).floatValue();
                    boolean z2 = this.Y;
                    float f2 = z2 ? 90.0f : 0.0f;
                    if (z2) {
                        f = wt6.a;
                    } else {
                        int i2 = st6.a;
                        f = 48.0f;
                    }
                    u79.a(lu4Var2, ev6Var, this.V, this.W, this.X, list, fFloatValue, z83Var, z83Var2, f2, f, ra3Var2, iIntValue2 & 14);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ un5(y31 y31Var, long j, long j2, long j3, List list, z83 z83Var, z83 z83Var2, boolean z, qz6 qz6Var) {
        this.Z = y31Var;
        this.V = j;
        this.W = j2;
        this.X = j3;
        this.a0 = list;
        this.b0 = z83Var;
        this.c0 = z83Var2;
        this.Y = z;
        this.d0 = qz6Var;
    }
}
