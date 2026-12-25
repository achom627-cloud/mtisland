package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e23 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13 V;
    public final /* synthetic */ o93 W;

    public /* synthetic */ e23(t13 t13Var, o93 o93Var, int i) {
        this.U = i;
        this.V = t13Var;
        this.W = o93Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) throws Throwable {
        d23 d23Var;
        u96 u96Var;
        u96 u96Var2;
        h23 h23Var;
        u13 u13Var2 = u13Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        o93 o93Var = this.W;
        t13 t13Var = this.V;
        int i2 = 0;
        Object obj = hr1.U;
        switch (i) {
            case 0:
                if (rp1Var instanceof d23) {
                    d23Var = (d23) rp1Var;
                    int i3 = d23Var.Y;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        d23Var.Y = i3 - Integer.MIN_VALUE;
                    } else {
                        d23Var = new d23(this, rp1Var);
                    }
                } else {
                    d23Var = new d23(this, rp1Var);
                }
                Object obj2 = d23Var.X;
                int i4 = d23Var.Y;
                try {
                    try {
                        if (i4 == 0) {
                            fy9.e(obj2);
                            d23Var.a0 = u13Var2;
                            d23Var.c0 = 0;
                            d23Var.Y = 1;
                            if (t13Var.a(u13Var2, d23Var) != obj) {
                            }
                            return obj;
                        }
                        if (i4 != 1) {
                            if (i4 == 2) {
                                Throwable th = (Throwable) d23Var.b0;
                                fy9.e(obj2);
                                throw th;
                            }
                            if (i4 != 3) {
                                ev2.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            u96Var2 = (u96) d23Var.b0;
                            try {
                                fy9.e(obj2);
                                u96Var2.y();
                                return mm7Var;
                            } catch (Throwable th2) {
                                th = th2;
                                u96Var2.y();
                                throw th;
                            }
                        }
                        i2 = d23Var.c0;
                        u13Var2 = d23Var.a0;
                        fy9.e(obj2);
                        d23Var.a0 = null;
                        d23Var.b0 = u96Var;
                        d23Var.c0 = i2;
                        d23Var.Y = 3;
                        if (o93Var.h(u96Var, null, d23Var) != obj) {
                            u96Var2 = u96Var;
                            u96Var2.y();
                            return mm7Var;
                        }
                        return obj;
                    } catch (Throwable th3) {
                        th = th3;
                        u96Var2 = u96Var;
                        u96Var2.y();
                        throw th;
                    }
                    xq1 xq1Var = d23Var.V;
                    xq1Var.getClass();
                    u96Var = new u96(u13Var2, xq1Var);
                } catch (Throwable th4) {
                    te7 te7Var = new te7(th4);
                    d23Var.a0 = null;
                    d23Var.b0 = th4;
                    d23Var.c0 = i2;
                    d23Var.Y = 2;
                    if (tz9.a(te7Var, o93Var, th4, d23Var) != obj) {
                        throw th4;
                    }
                }
                break;
            default:
                if (rp1Var instanceof h23) {
                    h23Var = (h23) rp1Var;
                    int i5 = h23Var.Y;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        h23Var.Y = i5 - Integer.MIN_VALUE;
                    } else {
                        h23Var = new h23(this, rp1Var);
                    }
                } else {
                    h23Var = new h23(this, rp1Var);
                }
                Object objE = h23Var.X;
                int i6 = h23Var.Y;
                if (i6 == 0) {
                    fy9.e(objE);
                    h23Var.a0 = u13Var2;
                    h23Var.b0 = 0;
                    h23Var.Y = 1;
                    objE = pz9.e(t13Var, u13Var2, h23Var);
                    if (objE != obj) {
                    }
                    return obj;
                }
                if (i6 != 1) {
                    if (i6 == 2) {
                        fy9.e(objE);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = h23Var.b0;
                u13Var2 = h23Var.a0;
                fy9.e(objE);
                Throwable th5 = (Throwable) objE;
                if (th5 == null) {
                    return mm7Var;
                }
                h23Var.a0 = null;
                h23Var.b0 = i2;
                h23Var.Y = 2;
                if (o93Var.h(u13Var2, th5, h23Var) != obj) {
                    return mm7Var;
                }
                return obj;
        }
    }
}
