package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uz1 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ d12 W;

    public /* synthetic */ uz1(u13 u13Var, d12 d12Var, int i) {
        this.U = i;
        this.V = u13Var;
        this.W = d12Var;
    }

    /* JADX WARN: Code duplicated, block: B:209:0x039e  */
    /* JADX WARN: Code duplicated, block: B:227:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:9:0x002b  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        tz1 tz1Var;
        xz1 xz1Var;
        zz1 zz1Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        u13 u13Var = this.V;
        hr1 hr1Var = hr1.U;
        d12 d12Var = this.W;
        switch (i) {
            case 0:
                if (rp1Var instanceof tz1) {
                    tz1Var = (tz1) rp1Var;
                    int i2 = tz1Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        tz1Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        tz1Var = new tz1(this, rp1Var);
                    }
                } else {
                    tz1Var = new tz1(this, rp1Var);
                }
                Object obj2 = tz1Var.X;
                int i3 = tz1Var.Y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj2);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj2);
                Boolean bool = (Boolean) ((dy4) obj).c(d12Var.b.K0);
                Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                tz1Var.Y = 1;
                return u13Var.b(boolValueOf, tz1Var) == hr1Var ? hr1Var : mm7Var;
            case 1:
                if (rp1Var instanceof xz1) {
                    xz1Var = (xz1) rp1Var;
                    int i4 = xz1Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        xz1Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        xz1Var = new xz1(this, rp1Var);
                    }
                } else {
                    xz1Var = new xz1(this, rp1Var);
                }
                Object obj3 = xz1Var.X;
                int i5 = xz1Var.Y;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj3);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj3);
                Boolean bool2 = (Boolean) ((dy4) obj).c(d12Var.b.C0);
                Boolean boolValueOf2 = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                xz1Var.Y = 1;
                return u13Var.b(boolValueOf2, xz1Var) == hr1Var ? hr1Var : mm7Var;
            default:
                ty1 ty1Var = d12Var.b;
                if (rp1Var instanceof zz1) {
                    zz1Var = (zz1) rp1Var;
                    int i6 = zz1Var.Y;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        zz1Var.Y = i6 - Integer.MIN_VALUE;
                    } else {
                        zz1Var = new zz1(this, rp1Var);
                    }
                } else {
                    zz1Var = new zz1(this, rp1Var);
                }
                Object obj4 = zz1Var.X;
                int i7 = zz1Var.Y;
                if (i7 != 0) {
                    if (i7 == 1) {
                        fy9.e(obj4);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj4);
                dy4 dy4Var = (dy4) obj;
                Boolean bool3 = (Boolean) dy4Var.c(ty1Var.C0);
                boolean zBooleanValue = bool3 != null ? bool3.booleanValue() : false;
                Integer num = (Integer) dy4Var.c(ty1Var.D0);
                c85 c85Var = (c85) c85.W.get(num != null ? num.intValue() : 0);
                Boolean bool4 = (Boolean) dy4Var.c(ty1Var.H0);
                boolean zBooleanValue2 = bool4 != null ? bool4.booleanValue() : false;
                Long l = (Long) dy4Var.c(ty1Var.E0);
                long jLongValue = l != null ? l.longValue() : 3000L;
                Boolean bool5 = (Boolean) dy4Var.c(ty1Var.I0);
                boolean zBooleanValue3 = bool5 != null ? bool5.booleanValue() : false;
                Boolean bool6 = (Boolean) dy4Var.c(ty1Var.J0);
                boolean zBooleanValue4 = bool6 != null ? bool6.booleanValue() : true;
                Integer num2 = (Integer) dy4Var.c(ty1Var.F0);
                int iIntValue = num2 != null ? num2.intValue() : 2;
                ft2 ft2Var = er3.T0;
                er3 er3Var = (er3) df1.I(iIntValue, ft2Var);
                if (er3Var == null) {
                    er3Var = er3.W;
                }
                er3 er3Var2 = er3Var;
                Long l2 = (Long) dy4Var.c(ty1Var.G0);
                long jLongValue2 = l2 != null ? l2.longValue() : 0L;
                Integer num3 = (Integer) dy4Var.c(ty1Var.N0);
                p11 p11Var = (p11) df1.I(num3 != null ? num3.intValue() : -1, p11.Y);
                if (p11Var == null) {
                    p11Var = p11.U;
                }
                p11 p11Var2 = p11Var;
                Boolean bool7 = (Boolean) dy4Var.c(ty1Var.O0);
                boolean zBooleanValue5 = bool7 != null ? bool7.booleanValue() : true;
                Integer num4 = (Integer) dy4Var.c(ty1Var.P0);
                int iIntValue2 = num4 != null ? num4.intValue() : 0;
                Integer num5 = (Integer) dy4Var.c(ty1Var.Q0);
                h21.U.getClass();
                h21 h21Var = (h21) df1.I(num5 != null ? num5.intValue() : -1, h21.Y);
                if (h21Var == null) {
                    h21Var = h21.V;
                }
                h21 h21Var2 = h21Var;
                Boolean bool8 = (Boolean) dy4Var.c(ty1Var.R0);
                boolean zBooleanValue6 = bool8 != null ? bool8.booleanValue() : false;
                Long l3 = (Long) dy4Var.c(ty1Var.U0);
                long jLongValue3 = l3 != null ? l3.longValue() : 1L;
                Long l4 = (Long) dy4Var.c(ty1Var.V0);
                long jLongValue4 = l4 != null ? l4.longValue() : 1L;
                Boolean bool9 = (Boolean) dy4Var.c(ty1Var.W0);
                boolean zBooleanValue7 = bool9 != null ? bool9.booleanValue() : true;
                Boolean bool10 = (Boolean) dy4Var.c(ty1Var.X0);
                boolean zBooleanValue8 = bool10 != null ? bool10.booleanValue() : true;
                Long l5 = (Long) dy4Var.c(ty1Var.Y0);
                long jLongValue5 = l5 != null ? l5.longValue() : 1L;
                Long l6 = (Long) dy4Var.c(ty1Var.Z0);
                long jLongValue6 = l6 != null ? l6.longValue() : 1L;
                Boolean bool11 = (Boolean) dy4Var.c(ty1Var.a1);
                boolean zBooleanValue9 = bool11 != null ? bool11.booleanValue() : true;
                Boolean bool12 = (Boolean) dy4Var.c(ty1Var.b1);
                boolean zBooleanValue10 = bool12 != null ? bool12.booleanValue() : true;
                Integer num6 = (Integer) dy4Var.c(ty1Var.c1);
                er3 er3Var3 = (er3) df1.I(num6 != null ? num6.intValue() : -1, ft2Var);
                er3 er3Var4 = er3.Z;
                if (er3Var3 == null) {
                    er3Var3 = er3Var4;
                }
                Integer num7 = (Integer) dy4Var.c(ty1Var.d1);
                er3 er3Var5 = (er3) df1.I(num7 != null ? num7.intValue() : -1, ft2Var);
                er3 er3Var6 = er3Var5 == null ? er3Var4 : er3Var5;
                Integer num8 = (Integer) dy4Var.c(ty1Var.e1);
                int iIntValue3 = num8 != null ? num8.intValue() : -1;
                ft2 ft2Var2 = gr3.Y;
                gr3 gr3Var = (gr3) df1.I(iIntValue3, ft2Var2);
                gr3 gr3Var2 = gr3.V;
                gr3 gr3Var3 = gr3Var == null ? gr3Var2 : gr3Var;
                Integer num9 = (Integer) dy4Var.c(ty1Var.f1);
                gr3 gr3Var4 = (gr3) df1.I(num9 != null ? num9.intValue() : -1, ft2Var2);
                gr3 gr3Var5 = gr3Var4 == null ? gr3Var2 : gr3Var4;
                Integer num10 = (Integer) dy4Var.c(ty1Var.g1);
                int iIntValue4 = num10 != null ? num10.intValue() : -1;
                ft2 ft2Var3 = pq3.f0;
                pq3 pq3Var = (pq3) df1.I(iIntValue4, ft2Var3);
                pq3 pq3Var2 = pq3.U;
                pq3 pq3Var3 = pq3Var == null ? pq3Var2 : pq3Var;
                Integer num11 = (Integer) dy4Var.c(ty1Var.h1);
                pq3 pq3Var4 = (pq3) df1.I(num11 != null ? num11.intValue() : -1, ft2Var3);
                pq3 pq3Var5 = pq3Var4 == null ? pq3Var2 : pq3Var4;
                Long l7 = (Long) dy4Var.c(ty1Var.i1);
                long jLongValue7 = l7 != null ? l7.longValue() : -1L;
                Long l8 = (Long) dy4Var.c(ty1Var.j1);
                long jLongValue8 = l8 != null ? l8.longValue() : -1L;
                Integer num12 = (Integer) dy4Var.c(ty1Var.k1);
                xr0 xr0Var = (xr0) df1.I(num12 != null ? num12.intValue() : -1, xr0.g0);
                if (xr0Var == null) {
                    xr0Var = xr0.U;
                }
                xr0 xr0Var2 = xr0Var;
                Integer num13 = (Integer) dy4Var.c(ty1Var.l1);
                ur0 ur0Var = (ur0) df1.I(num13 != null ? num13.intValue() : -1, ur0.Z);
                if (ur0Var == null) {
                    ur0Var = ur0.U;
                }
                ur0 ur0Var2 = ur0Var;
                Long l9 = (Long) dy4Var.c(ty1Var.m1);
                long jLongValue9 = l9 != null ? l9.longValue() : 1L;
                Long l10 = (Long) dy4Var.c(ty1Var.n1);
                long jLongValue10 = l10 != null ? l10.longValue() : 1L;
                Boolean bool13 = (Boolean) dy4Var.c(ty1Var.o1);
                boolean zBooleanValue11 = bool13 != null ? bool13.booleanValue() : true;
                Boolean bool14 = (Boolean) dy4Var.c(ty1Var.p1);
                boolean zBooleanValue12 = bool14 != null ? bool14.booleanValue() : true;
                Boolean bool15 = (Boolean) dy4Var.c(ty1Var.S0);
                boolean zBooleanValue13 = bool15 != null ? bool15.booleanValue() : true;
                Boolean bool16 = (Boolean) dy4Var.c(ty1Var.T0);
                rt0 rt0Var = new rt0(zBooleanValue, c85Var, zBooleanValue3, jLongValue, zBooleanValue4, zBooleanValue2, er3Var2, jLongValue2, p11Var2, zBooleanValue5, iIntValue2, h21Var2, zBooleanValue6, jLongValue3, jLongValue4, zBooleanValue7, zBooleanValue8, jLongValue5, jLongValue6, zBooleanValue9, zBooleanValue10, er3Var3, er3Var6, gr3Var3, gr3Var5, pq3Var3, pq3Var5, jLongValue7, jLongValue8, xr0Var2, ur0Var2, jLongValue9, jLongValue10, zBooleanValue11, zBooleanValue12, zBooleanValue13, bool16 != null ? bool16.booleanValue() : true);
                zz1Var.Y = 1;
                return u13Var.b(rt0Var, zz1Var) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
