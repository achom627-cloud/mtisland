package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class te3 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ qz6 Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ te3(oy4 oy4Var, long j, long j2, qz6 qz6Var, Object obj, int i) {
        this.U = i;
        this.V = oy4Var;
        this.W = j;
        this.X = j2;
        this.Y = qz6Var;
        this.Z = obj;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        int i2 = 14;
        Object obj4 = this.Z;
        qz6 qz6Var = this.Y;
        oy4 oy4Var = this.V;
        switch (i) {
            case 0:
                qz6 qz6Var2 = (qz6) obj4;
                bv6 bv6Var = (bv6) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                bv6Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ra3Var.f(bv6Var) : ra3Var.h(bv6Var) ? 4 : 2;
                }
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ra3Var.U();
                } else {
                    oy4Var.setValue(bv6Var);
                    boolean zF = ra3Var.f(qz6Var);
                    Object objO = ra3Var.O();
                    if (zF || objO == lo8Var) {
                        objO = new fq0(qz6Var, 13);
                        ra3Var.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    boolean zF2 = ra3Var.f(qz6Var2);
                    Object objO2 = ra3Var.O();
                    if (zF2 || objO2 == lo8Var) {
                        objO2 = new fq0(qz6Var2, i2);
                        ra3Var.k0(objO2);
                    }
                    we3.b(bv6Var, this.W, this.X, x83Var, (x83) objO2, ra3Var, 8 | (iIntValue & 14));
                }
                break;
            case 1:
                qz6 qz6Var3 = (qz6) obj4;
                bv6 bv6Var2 = (bv6) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                bv6Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ra3Var2.f(bv6Var2) : ra3Var2.h(bv6Var2) ? 4 : 2;
                }
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    oy4Var.setValue(bv6Var2);
                    hu6 hu6Var = hu6.a;
                    long j = this.W;
                    long j2 = this.X;
                    xw7.a(bv6Var2, null, hu6.g(j, j, j2, j2, ra3Var2, 1008), true, (((ch2) qz6Var.getValue()).U / 2.0f) + 4.0f, 0.0f, null, 36.0f, ((ch2) qz6Var3.getValue()).U, new ch5(new ch2(8.0f), iw7.HEAD), 4.0f, 4.0f, new hw7(u2a.d(), u2a.d(), u2a.d()), ra3Var2, 100687942 | ((iIntValue2 << 3) & 112), 36278, 98);
                }
                break;
            default:
                lj ljVar = (lj) obj4;
                bv6 bv6Var3 = (bv6) obj;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                bv6Var3.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? ra3Var3.f(bv6Var3) : ra3Var3.h(bv6Var3) ? 4 : 2;
                }
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    ra3Var3.U();
                } else {
                    oy4Var.setValue(bv6Var3);
                    boolean zF3 = ra3Var3.f(qz6Var);
                    Object objO3 = ra3Var3.O();
                    if (zF3 || objO3 == lo8Var) {
                        objO3 = new fq0(qz6Var, 11);
                        ra3Var3.k0(objO3);
                    }
                    x83 x83Var2 = (x83) objO3;
                    boolean zH = ra3Var3.h(ljVar);
                    Object objO4 = ra3Var3.O();
                    if (zH || objO4 == lo8Var) {
                        objO4 = new nz0(ljVar, 3);
                        ra3Var3.k0(objO4);
                    }
                    ud9.b(bv6Var3, this.W, this.X, x83Var2, (x83) objO4, ra3Var3, 8 | (iIntValue3 & 14));
                }
                break;
        }
        return mm7Var;
    }
}
