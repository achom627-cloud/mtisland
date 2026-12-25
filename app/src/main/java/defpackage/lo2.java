package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lo2 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ zo2 V;
    public final /* synthetic */ boolean W;

    public /* synthetic */ lo2(zo2 zo2Var, boolean z) {
        this.V = zo2Var;
        this.W = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        mm7 mm7Var;
        Object obj3;
        k21 k21VarA;
        int i = this.U;
        mm7 mm7Var2 = mm7.a;
        boolean z = this.W;
        zo2 zo2Var = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zH = ra3Var.h(zo2Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == wk1.a) {
                        objO = new mo2(zo2Var, 1);
                        ra3Var.k0(objO);
                    }
                    vt5.a(z, (x83) objO, ra3Var, 0);
                } else {
                    ra3Var.U();
                }
                return mm7Var2;
            default:
                long jLongValue = ((Long) obj).longValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                tz6 tz6Var = zo2Var.j;
                while (true) {
                    Object value = tz6Var.getValue();
                    k21 k21Var = (k21) value;
                    boolean z2 = ((ru2) zo2Var.i.U.getValue()).a;
                    if (z && z2) {
                        mm7Var = mm7Var2;
                        obj3 = value;
                        k21VarA = k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, jLongValue, zBooleanValue, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -24577, 32767);
                    } else {
                        mm7Var = mm7Var2;
                        obj3 = value;
                        if (z) {
                            long j = jLongValue;
                            boolean z3 = zBooleanValue;
                            k21VarA = k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, j, z3, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -6145, 32767);
                            jLongValue = j;
                            zBooleanValue = z3;
                        } else if (z2) {
                            long j2 = jLongValue;
                            boolean z4 = zBooleanValue;
                            k21VarA = k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, j2, z4, null, null, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -393217, 32767);
                            jLongValue = j2;
                            zBooleanValue = z4;
                        } else {
                            long j3 = jLongValue;
                            boolean z5 = zBooleanValue;
                            k21VarA = k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, j3, z5, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -98305, 32767);
                            jLongValue = j3;
                            zBooleanValue = z5;
                        }
                    }
                    if (tz6Var.j(obj3, k21VarA)) {
                        return mm7Var;
                    }
                    mm7Var2 = mm7Var;
                }
                break;
        }
    }

    public /* synthetic */ lo2(boolean z, zo2 zo2Var) {
        this.W = z;
        this.V = zo2Var;
    }
}
