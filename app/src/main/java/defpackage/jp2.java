package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jp2 implements q93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ cu7 V;

    public /* synthetic */ jp2(cu7 cu7Var, int i) {
        this.U = i;
        this.V = cu7Var;
    }

    @Override // defpackage.q93
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        cu7 cu7Var = this.V;
        switch (i) {
            case 0:
                ln2 ln2Var = (ln2) cu7Var;
                xq7.I(ln2Var, new en2(ln2Var, ((Boolean) obj3).booleanValue(), ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj4).booleanValue(), ((Boolean) obj5).booleanValue(), null));
                break;
            default:
                final cw2 cw2Var = (cw2) cu7Var;
                lu4 lu4Var = (lu4) obj2;
                final bv2 bv2Var = (bv2) obj3;
                ra3 ra3Var = (ra3) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                ((q74) obj).getClass();
                lu4Var.getClass();
                bv2Var.getClass();
                int i2 = (iIntValue & 48) == 0 ? (ra3Var.f(lu4Var) ? 32 : 16) | iIntValue : iIntValue;
                if ((iIntValue & 384) == 0) {
                    i2 |= ra3Var.f(bv2Var) ? 256 : 128;
                }
                final int i3 = 1;
                final int i4 = 0;
                if (!ra3Var.R(i2 & 1, (i2 & 1169) != 1168)) {
                    ra3Var.U();
                } else {
                    rv2 rv2Var = bv2Var.a;
                    Boolean bool = bv2Var.c;
                    boolean z = bv2Var.b;
                    int i5 = i2 & 896;
                    boolean zH = ra3Var.h(cw2Var) | (i5 == 256);
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (zH || objO == lo8Var) {
                        objO = new z83() { // from class: wv2
                            @Override // defpackage.z83
                            public final Object n(Object obj6) {
                                int i6 = i4;
                                mm7 mm7Var2 = mm7.a;
                                bv2 bv2Var2 = bv2Var;
                                cw2 cw2Var2 = cw2Var;
                                ((Boolean) obj6).getClass();
                                switch (i6) {
                                    case 0:
                                        rv2 rv2Var2 = bv2Var2.a;
                                        rv2Var2.getClass();
                                        xq7.I(cw2Var2, new jn2(cw2Var2, rv2Var2, (rp1) null, 11));
                                        break;
                                    default:
                                        rv2 rv2Var3 = bv2Var2.a;
                                        rv2Var3.getClass();
                                        xq7.I(cw2Var2, new a00(cw2Var2, rv2Var3, null));
                                        break;
                                }
                                return mm7Var2;
                            }
                        };
                        ra3Var.k0(objO);
                    }
                    z83 z83Var = (z83) objO;
                    int i6 = (ra3Var.h(cw2Var) ? 1 : 0) | (i5 == 256 ? 1 : 0);
                    Object objO2 = ra3Var.O();
                    if (i6 != 0 || objO2 == lo8Var) {
                        objO2 = new z83() { // from class: wv2
                            @Override // defpackage.z83
                            public final Object n(Object obj6) {
                                int i7 = i3;
                                mm7 mm7Var2 = mm7.a;
                                bv2 bv2Var2 = bv2Var;
                                cw2 cw2Var2 = cw2Var;
                                ((Boolean) obj6).getClass();
                                switch (i7) {
                                    case 0:
                                        rv2 rv2Var2 = bv2Var2.a;
                                        rv2Var2.getClass();
                                        xq7.I(cw2Var2, new jn2(cw2Var2, rv2Var2, (rp1) null, 11));
                                        break;
                                    default:
                                        rv2 rv2Var3 = bv2Var2.a;
                                        rv2Var3.getClass();
                                        xq7.I(cw2Var2, new a00(cw2Var2, rv2Var3, null));
                                        break;
                                }
                                return mm7Var2;
                            }
                        };
                        ra3Var.k0(objO2);
                    }
                    lu9.a(lu4Var, rv2Var, bool, z, z83Var, (z83) objO2, ra3Var, (i2 >> 3) & 14);
                }
                break;
        }
        return mm7Var;
    }
}
