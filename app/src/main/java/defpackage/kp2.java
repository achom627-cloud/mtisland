package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kp2 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ pg1 Z;
    public final /* synthetic */ cu7 a0;

    public /* synthetic */ kp2(Object obj, long j, long j2, boolean z, pg1 pg1Var, cu7 cu7Var, int i) {
        this.U = i;
        this.V = obj;
        this.W = j;
        this.X = j2;
        this.Y = z;
        this.Z = pg1Var;
        this.a0 = cu7Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        cu7 cu7Var = this.a0;
        pg1 pg1Var = this.Z;
        boolean z = this.Y;
        Object obj4 = this.V;
        switch (i) {
            case 0:
                nv2 nv2Var = (nv2) obj4;
                ln2 ln2Var = (ln2) cu7Var;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    ur0 ur0Var = nv2Var.v;
                    long jD = nv2Var.d(z, pg1Var);
                    boolean zH = ra3Var.h(ln2Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new bp2(ln2Var, 7);
                        ra3Var.k0(objO);
                    }
                    mt9.b(ur0Var, this.W, this.X, jD, null, (z83) objO, ra3Var, 0, 16);
                }
                break;
            case 1:
                nv2 nv2Var2 = (nv2) obj4;
                av2 av2Var = (av2) cu7Var;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    ur0 ur0Var2 = nv2Var2.v;
                    long jD2 = nv2Var2.d(z, pg1Var);
                    boolean zH2 = ra3Var2.h(av2Var);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new fu2(av2Var, 11);
                        ra3Var2.k0(objO2);
                    }
                    mt9.b(ur0Var2, this.W, this.X, jD2, null, (z83) objO2, ra3Var2, 0, 16);
                }
                break;
            default:
                rt0 rt0Var = (rt0) obj4;
                m85 m85Var = (m85) cu7Var;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    ur0 ur0Var3 = rt0Var.E;
                    long jD3 = rt0Var.d(z, pg1Var);
                    ef1 ef1Var = new ef1(hw4.b(-7354470));
                    boolean zH3 = ra3Var3.h(m85Var);
                    Object objO3 = ra3Var3.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new s21(m85Var, 13);
                        ra3Var3.k0(objO3);
                    }
                    mt9.b(ur0Var3, this.W, this.X, jD3, ef1Var, (z83) objO3, ra3Var3, 24576, 0);
                }
                break;
        }
        return mm7Var;
    }
}
