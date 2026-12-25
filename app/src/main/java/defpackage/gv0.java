package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gv0 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13 V;
    public final /* synthetic */ y31 W;

    public /* synthetic */ gv0(t13 t13Var, y31 y31Var, int i) {
        this.U = i;
        this.V = t13Var;
        this.W = y31Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0146  */
    /* JADX WARN: Code duplicated, block: B:99:0x017f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        dv0 dv0Var;
        hv0 hv0Var;
        jv0 jv0Var;
        lv0 lv0Var;
        nv0 nv0Var;
        tv0 tv0Var;
        yv0 yv0Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        y31 y31Var = this.W;
        t13 t13Var = this.V;
        hr1 hr1Var = hr1.U;
        int i2 = 1;
        switch (i) {
            case 0:
                if (rp1Var instanceof dv0) {
                    dv0Var = (dv0) rp1Var;
                    int i3 = dv0Var.Y;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        dv0Var.Y = i3 - Integer.MIN_VALUE;
                    } else {
                        dv0Var = new dv0(this, rp1Var);
                    }
                } else {
                    dv0Var = new dv0(this, rp1Var);
                }
                Object obj = dv0Var.X;
                int i4 = dv0Var.Y;
                if (i4 == 0) {
                    fy9.e(obj);
                    fv0 fv0Var = new fv0(u13Var, y31Var, 0);
                    dv0Var.Y = 1;
                    return t13Var.a(fv0Var, dv0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (rp1Var instanceof hv0) {
                    hv0Var = (hv0) rp1Var;
                    int i5 = hv0Var.Y;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        hv0Var.Y = i5 - Integer.MIN_VALUE;
                    } else {
                        hv0Var = new hv0(this, rp1Var);
                    }
                } else {
                    hv0Var = new hv0(this, rp1Var);
                }
                Object obj2 = hv0Var.X;
                int i6 = hv0Var.Y;
                if (i6 == 0) {
                    fy9.e(obj2);
                    fv0 fv0Var2 = new fv0(u13Var, y31Var, i2);
                    hv0Var.Y = 1;
                    return t13Var.a(fv0Var2, hv0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj2);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (rp1Var instanceof jv0) {
                    jv0Var = (jv0) rp1Var;
                    int i7 = jv0Var.Y;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        jv0Var.Y = i7 - Integer.MIN_VALUE;
                    } else {
                        jv0Var = new jv0(this, rp1Var);
                    }
                } else {
                    jv0Var = new jv0(this, rp1Var);
                }
                Object obj3 = jv0Var.X;
                int i8 = jv0Var.Y;
                if (i8 == 0) {
                    fy9.e(obj3);
                    fv0 fv0Var3 = new fv0(u13Var, y31Var, 2);
                    jv0Var.Y = 1;
                    return t13Var.a(fv0Var3, jv0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i8 == 1) {
                    fy9.e(obj3);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (rp1Var instanceof lv0) {
                    lv0Var = (lv0) rp1Var;
                    int i9 = lv0Var.Y;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        lv0Var.Y = i9 - Integer.MIN_VALUE;
                    } else {
                        lv0Var = new lv0(this, rp1Var);
                    }
                } else {
                    lv0Var = new lv0(this, rp1Var);
                }
                Object obj4 = lv0Var.X;
                int i10 = lv0Var.Y;
                if (i10 == 0) {
                    fy9.e(obj4);
                    fv0 fv0Var4 = new fv0(u13Var, y31Var, 3);
                    lv0Var.Y = 1;
                    return t13Var.a(fv0Var4, lv0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i10 == 1) {
                    fy9.e(obj4);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (rp1Var instanceof nv0) {
                    nv0Var = (nv0) rp1Var;
                    int i11 = nv0Var.Y;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        nv0Var.Y = i11 - Integer.MIN_VALUE;
                    } else {
                        nv0Var = new nv0(this, rp1Var);
                    }
                } else {
                    nv0Var = new nv0(this, rp1Var);
                }
                Object obj5 = nv0Var.X;
                int i12 = nv0Var.Y;
                if (i12 == 0) {
                    fy9.e(obj5);
                    fv0 fv0Var5 = new fv0(u13Var, y31Var, 4);
                    nv0Var.Y = 1;
                    return t13Var.a(fv0Var5, nv0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i12 == 1) {
                    fy9.e(obj5);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (rp1Var instanceof tv0) {
                    tv0Var = (tv0) rp1Var;
                    int i13 = tv0Var.Y;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        tv0Var.Y = i13 - Integer.MIN_VALUE;
                    } else {
                        tv0Var = new tv0(this, rp1Var);
                    }
                } else {
                    tv0Var = new tv0(this, rp1Var);
                }
                Object obj6 = tv0Var.X;
                int i14 = tv0Var.Y;
                if (i14 == 0) {
                    fy9.e(obj6);
                    fv0 fv0Var6 = new fv0(u13Var, y31Var, 5);
                    tv0Var.Y = 1;
                    return t13Var.a(fv0Var6, tv0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i14 == 1) {
                    fy9.e(obj6);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (rp1Var instanceof yv0) {
                    yv0Var = (yv0) rp1Var;
                    int i15 = yv0Var.Y;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        yv0Var.Y = i15 - Integer.MIN_VALUE;
                    } else {
                        yv0Var = new yv0(this, rp1Var);
                    }
                } else {
                    yv0Var = new yv0(this, rp1Var);
                }
                Object obj7 = yv0Var.X;
                int i16 = yv0Var.Y;
                if (i16 == 0) {
                    fy9.e(obj7);
                    fv0 fv0Var7 = new fv0(u13Var, y31Var, 6);
                    yv0Var.Y = 1;
                    return t13Var.a(fv0Var7, yv0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i16 == 1) {
                    fy9.e(obj7);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
