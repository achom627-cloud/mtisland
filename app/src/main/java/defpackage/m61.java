package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m61 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ p61 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m61(p61 p61Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = p61Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((m61) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((m61) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        p61 p61Var = this.Z;
        switch (i) {
            case 0:
                return new m61(p61Var, rp1Var, 0);
            default:
                return new m61(p61Var, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object value;
        Object value2;
        Object value3;
        y31 y31VarA;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        p61 p61Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                ra6 ra6Var = p61Var.b;
                Object objA = ra6Var.a("card_id_argument");
                if (objA != null) {
                    long jLongValue = ((Number) objA).longValue();
                    Long l = (Long) ra6Var.a("selected_color_id_argument");
                    long jLongValue2 = l != null ? l.longValue() : -1L;
                    Integer num = (Integer) ra6Var.a("colors_type_argument");
                    int iIntValue = num != null ? num.intValue() : 0;
                    Boolean bool = (Boolean) ra6Var.a("is_night_mode_argument");
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    t41 t41VarM = p61Var.d.m();
                    y31 y31Var = (y31) f89.g(t41VarM.a, true, true, new d41(jLongValue, t41VarM, 0));
                    fh1 fh1Var = p61Var.c;
                    p61Var.o = jLongValue2 == -1 ? if1.a(((pg1) fh1Var.k.getValue()).b(Boolean.TRUE, new Long(2L)), 30) : ((pg1) fh1Var.k.getValue()).b(Boolean.FALSE, new Long(jLongValue2));
                    rg1 rg1Var = (rg1) rg1.c0.get(iIntValue);
                    tz6 tz6Var = p61Var.j;
                    do {
                        value = tz6Var.getValue();
                    } while (!tz6Var.j(value, l61.a((l61) value, rg1Var, zBooleanValue, false, 4)));
                    tz6 tz6Var2 = p61Var.i;
                    do {
                        value2 = tz6Var2.getValue();
                    } while (!tz6Var2.j(value2, if1.a(p61Var.o, 31)));
                    tz6 tz6Var3 = p61Var.h;
                    do {
                        value3 = tz6Var3.getValue();
                        y31VarA = y31.a(y31Var);
                        k21 k21Var = y31VarA.a;
                        p61Var.e.b(y31VarA.b);
                        switch (rg1Var.ordinal()) {
                            case 0:
                                k21Var.r = -1L;
                                break;
                            case 1:
                                k21Var.k = -1L;
                                break;
                            case 2:
                                k21Var.m = -1L;
                                break;
                            case 3:
                                k21Var.I = -1L;
                                break;
                            case 4:
                                k21Var.u = -1L;
                                break;
                            case 5:
                                k21Var.O = -1L;
                                break;
                            case 6:
                                k21Var.W = -1L;
                                break;
                            case 7:
                                k21Var.Z = -1L;
                                break;
                            case 8:
                                k21Var.b0 = -1L;
                                break;
                            default:
                                ev2.m();
                                break;
                        }
                    } while (!tz6Var3.j(value3, y31VarA));
                    return mm7Var;
                }
                ev2.r("Required value was null.");
                return null;
            default:
                fy9.e(obj);
                iq7 iq7VarR = p61Var.d.r();
                if1 if1Var = (if1) p61Var.n.U.getValue();
                iq7VarR.getClass();
                if1Var.getClass();
                ((Number) f89.g(iq7VarR.a, false, true, new yj7(6, iq7VarR, if1Var))).longValue();
                return mm7Var;
        }
    }
}
