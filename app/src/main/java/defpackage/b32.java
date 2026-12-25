package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b32 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ g32 W;

    public /* synthetic */ b32(u13 u13Var, g32 g32Var, int i) {
        this.U = i;
        this.V = u13Var;
        this.W = g32Var;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        a32 a32Var;
        Integer num;
        e32 e32Var;
        Integer num2;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        bs5 bs5Var = n72.b;
        bs5 bs5Var2 = n72.d;
        u13 u13Var = this.V;
        hr1 hr1Var = hr1.U;
        g32 g32Var = this.W;
        boolean zEquals = false;
        Boolean boolValueOf = null;
        switch (i) {
            case 0:
                if (rp1Var instanceof a32) {
                    a32Var = (a32) rp1Var;
                    int i2 = a32Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        a32Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        a32Var = new a32(this, rp1Var);
                    }
                } else {
                    a32Var = new a32(this, rp1Var);
                }
                Object obj2 = a32Var.X;
                int i3 = a32Var.Y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj2);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj2);
                dy4 dy4Var = (dy4) obj;
                Object objC = dy4Var.c(bs5Var2);
                Boolean bool = Boolean.FALSE;
                if (!oz3.d(objC, bool) || ((num = (Integer) dy4Var.c(bs5Var)) != null && num.intValue() == 148)) {
                    String str = (String) dy4Var.c(g32Var.b);
                    if (str != null && str.length() != 0) {
                        try {
                            zEquals = g32.a(str, g32.b()).equals("yes");
                            break;
                        } catch (Exception unused) {
                        }
                        boolValueOf = Boolean.valueOf(zEquals);
                    }
                } else {
                    boolValueOf = bool;
                }
                a32Var.Y = 1;
                return u13Var.b(boolValueOf, a32Var) == hr1Var ? hr1Var : mm7Var;
            default:
                if (rp1Var instanceof e32) {
                    e32Var = (e32) rp1Var;
                    int i4 = e32Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        e32Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        e32Var = new e32(this, rp1Var);
                    }
                } else {
                    e32Var = new e32(this, rp1Var);
                }
                Object obj3 = e32Var.X;
                int i5 = e32Var.Y;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj3);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj3);
                dy4 dy4Var2 = (dy4) obj;
                Object objC2 = dy4Var2.c(bs5Var2);
                Boolean boolValueOf2 = Boolean.FALSE;
                if (!oz3.d(objC2, boolValueOf2) || ((num2 = (Integer) dy4Var2.c(bs5Var)) != null && num2.intValue() == 148)) {
                    String str2 = (String) dy4Var2.c(g32Var.b);
                    if (str2 != null && str2.length() != 0) {
                        try {
                            zEquals = g32.a(str2, g32.b()).equals("yes");
                            break;
                        } catch (Exception unused2) {
                        }
                    }
                    boolValueOf2 = Boolean.valueOf(zEquals);
                }
                e32Var.Y = 1;
                return u13Var.b(boolValueOf2, e32Var) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
