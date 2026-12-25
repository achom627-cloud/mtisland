package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t71 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    public /* synthetic */ t71(int i, int i2, x83 x83Var) {
        this.U = i2;
        this.V = i;
        this.W = x83Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        lo8 lo8Var = wk1.a;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        int i2 = this.V;
        Object obj4 = this.W;
        boolean z = false;
        switch (i) {
            case 0:
                x83 x83Var = (x83) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    o58.l(nt6.p(nt6.c(iu4Var, 1.0f), 3), i2, x83Var, ra3Var, 6);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                x83 x83Var2 = (x83) obj4;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    lu4 lu4VarM = ze9.m(x79.n(iu4Var), 0.0f, 0.0f, 16.0f, 0.0f, 11);
                    Integer numValueOf = Integer.valueOf(R.drawable.ic_eye);
                    i07 i07Var = jn4.a;
                    long j = ((hn4) ra3Var2.j(i07Var)).a.j;
                    long j2 = ((hn4) ra3Var2.j(i07Var)).a.k;
                    s86 s86VarA = t86.a(100);
                    boolean zF = ra3Var2.f(x83Var2);
                    Object objO = ra3Var2.O();
                    if (zF || objO == lo8Var) {
                        objO = new xs1(9, x83Var2);
                        ra3Var2.k0(objO);
                    }
                    z5a.b(lu4VarM, numValueOf, this.V, j, j2, s86VarA, (x83) objO, ra3Var2, 0);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                x83 x83Var3 = (x83) obj4;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    o58.l(nt6.p(nt6.c(iu4Var, 1.0f), 3), i2, x83Var3, ra3Var3, 6);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 3:
                x83 x83Var4 = (x83) obj4;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    o58.l(nt6.p(nt6.c(iu4Var, 1.0f), 3), i2, x83Var4, ra3Var4, 6);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 4:
                x83 x83Var5 = (x83) obj4;
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    lu4 lu4VarP = nt6.p(ln8.e(nt6.r(ze9.m(iu4.b, 0.0f, 0.0f, 0.0f, 0.0f, 11)), t86.a(100)), 2);
                    boolean zF2 = ra3Var5.f(x83Var5);
                    Object objO2 = ra3Var5.O();
                    if (zF2 || objO2 == lo8Var) {
                        objO2 = new f55(26, x83Var5);
                        ra3Var5.k0(objO2);
                    }
                    lu4 lu4VarK = ze9.k(w2a.c(lu4VarP, (x83) objO2, ra3Var5), 8.0f, 0.0f, 2);
                    String strC = p6a.c(i2, ra3Var5);
                    i07 i07Var2 = jn4.a;
                    nc7.b(strC, lu4VarK, ((hn4) ra3Var5.j(i07Var2)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var5.j(i07Var2)).b.h, ra3Var5, 0, 24576, 114680);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            default:
                v92 v92Var = (v92) obj4;
                lu4 lu4Var = (lu4) obj;
                ra3 ra3Var6 = (ra3) obj2;
                ((Integer) obj3).getClass();
                lu4Var.getClass();
                ra3Var6.a0(-1771721433);
                boolean zF3 = ra3Var6.f(v92Var) | ra3Var6.d(i2);
                Object objO3 = ra3Var6.O();
                if (zF3 || objO3 == lo8Var) {
                    objO3 = a5a.e(new ht1(v92Var, i2, z ? 1 : 0));
                    ra3Var6.k0(objO3);
                }
                qz6 qz6Var = (qz6) objO3;
                float fB = xu9.b(1.0f - (((Number) qz6Var.getValue()).floatValue() * 0.13f), 0.87f, 1.0f);
                float fB2 = xu9.b(1.0f - (0.8f * ((float) Math.pow(((Number) qz6Var.getValue()).floatValue(), 0.6200000047683716d))), 0.2f, 1.0f);
                boolean zC = ra3Var6.c(fB) | ra3Var6.c(fB2);
                Object objO4 = ra3Var6.O();
                if (zC || objO4 == lo8Var) {
                    objO4 = new tj1(fB, fB2, 1);
                    ra3Var6.k0(objO4);
                }
                lu4 lu4VarB = j89.b(lu4Var, (z83) objO4);
                ra3Var6.p(false);
                return lu4VarB;
        }
    }

    public /* synthetic */ t71(Object obj, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = i;
    }
}
