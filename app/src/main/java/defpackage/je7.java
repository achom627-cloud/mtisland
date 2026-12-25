package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class je7 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ne7 V;
    public final /* synthetic */ q05 W;

    public /* synthetic */ je7(q05 q05Var, ne7 ne7Var) {
        this.U = 0;
        this.W = q05Var;
        this.V = ne7Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        ne7 ne7Var;
        me7 me7Var;
        boolean z;
        int i;
        hf1 hf1VarA;
        int i2 = this.U;
        mm7 mm7Var = mm7.a;
        q05 q05Var = this.W;
        ne7 ne7Var2 = this.V;
        switch (i2) {
            case 0:
                Integer numA = xq7.A(q05Var);
                xq7.v(q05Var);
                if (numA == null) {
                    return mm7Var;
                }
                int iIntValue = numA.intValue();
                ie7 ie7Var = ne7Var2.j;
                if (ie7Var == null) {
                    return mm7Var;
                }
                ne7Var2.j = null;
                tz6 tz6Var = ne7Var2.h;
                while (true) {
                    Object value = tz6Var.getValue();
                    me7 me7Var2 = (me7) value;
                    hf1 hf1Var = me7Var2.a;
                    boolean z2 = me7Var2.b && hf1Var.e != null;
                    int iOrdinal = ie7Var.ordinal();
                    if (iOrdinal == 0) {
                        ne7Var = ne7Var2;
                        me7Var = me7Var2;
                        z = false;
                        i = iIntValue;
                        if (z2) {
                            hf1VarA = hf1.a(hf1Var, 0L, 0, 0, 0, numA, null, null, 111);
                        } else {
                            iIntValue = i;
                            hf1VarA = hf1.a(hf1Var, 0L, iIntValue, 0, 0, null, null, null, 125);
                            i = iIntValue;
                        }
                    } else if (iOrdinal == 1) {
                        ne7Var = ne7Var2;
                        me7Var = me7Var2;
                        z = false;
                        i = iIntValue;
                        if (z2) {
                            Integer num = numA;
                            hf1VarA = hf1.a(hf1Var, 0L, 0, 0, 0, null, num, null, 95);
                            numA = num;
                        } else {
                            hf1VarA = hf1.a(hf1Var, 0L, 0, i, 0, null, null, null, 123);
                        }
                    } else {
                        if (iOrdinal != 2) {
                            ev2.m();
                            return null;
                        }
                        if (z2) {
                            Integer num2 = numA;
                            ne7Var = ne7Var2;
                            me7Var = me7Var2;
                            z = false;
                            hf1VarA = hf1.a(hf1Var, 0L, 0, 0, 0, null, null, num2, 63);
                            numA = num2;
                            i = iIntValue;
                        } else {
                            ne7Var = ne7Var2;
                            me7Var = me7Var2;
                            z = false;
                            int i3 = iIntValue;
                            hf1VarA = hf1.a(hf1Var, 0L, 0, 0, i3, null, null, null, 119);
                            i = i3;
                        }
                    }
                    if (tz6Var.j(value, me7.a(me7Var, hf1VarA, z, z, 14))) {
                        ne7Var.e();
                        return mm7Var;
                    }
                    iIntValue = i;
                    ne7Var2 = ne7Var;
                }
                break;
            case 1:
                if (ne7Var2.f >= 1000000) {
                    xq7.I(ne7Var2, new i7(ne7Var2, (rp1) null, 18));
                }
                xq7.U(q05Var);
                return mm7Var;
            default:
                xq7.I(ne7Var2, new un6(((me7) ne7Var2.h.getValue()).a, ne7Var2, (rp1) null, 7));
                xq7.U(q05Var);
                return mm7Var;
        }
    }

    public /* synthetic */ je7(ne7 ne7Var, q05 q05Var, int i) {
        this.U = i;
        this.V = ne7Var;
        this.W = q05Var;
    }
}
