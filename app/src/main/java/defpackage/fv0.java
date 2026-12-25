package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fv0 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ u13 V;
    public final /* synthetic */ y31 W;

    public /* synthetic */ fv0(u13 u13Var, y31 y31Var, int i) {
        this.U = i;
        this.V = u13Var;
        this.W = y31Var;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01db  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:72:0x0145  */
    /* JADX WARN: Code duplicated, block: B:90:0x0190  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        ev0 ev0Var;
        iv0 iv0Var;
        kv0 kv0Var;
        mv0 mv0Var;
        ov0 ov0Var;
        uv0 uv0Var;
        zv0 zv0Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        y31 y31Var = this.W;
        u13 u13Var = this.V;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                if (rp1Var instanceof ev0) {
                    ev0Var = (ev0) rp1Var;
                    int i2 = ev0Var.Y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        ev0Var.Y = i2 - Integer.MIN_VALUE;
                    } else {
                        ev0Var = new ev0(this, rp1Var);
                    }
                } else {
                    ev0Var = new ev0(this, rp1Var);
                }
                Object obj2 = ev0Var.X;
                int i3 = ev0Var.Y;
                if (i3 == 0) {
                    fy9.e(obj2);
                    ch5 ch5Var = new ch5(new Long(y31Var.a.a), Boolean.valueOf(((Number) obj).floatValue() > 0.0f));
                    ev0Var.Y = 1;
                    return u13Var.b(ch5Var, ev0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj2);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (rp1Var instanceof iv0) {
                    iv0Var = (iv0) rp1Var;
                    int i4 = iv0Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        iv0Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        iv0Var = new iv0(this, rp1Var);
                    }
                } else {
                    iv0Var = new iv0(this, rp1Var);
                }
                Object obj3 = iv0Var.X;
                int i5 = iv0Var.Y;
                if (i5 == 0) {
                    fy9.e(obj3);
                    ch5 ch5Var2 = new ch5(new Long(y31Var.a.a), Boolean.valueOf(((mw5) obj) != null));
                    iv0Var.Y = 1;
                    return u13Var.b(ch5Var2, iv0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj3);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (rp1Var instanceof kv0) {
                    kv0Var = (kv0) rp1Var;
                    int i6 = kv0Var.Y;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        kv0Var.Y = i6 - Integer.MIN_VALUE;
                    } else {
                        kv0Var = new kv0(this, rp1Var);
                    }
                } else {
                    kv0Var = new kv0(this, rp1Var);
                }
                Object obj4 = kv0Var.X;
                int i7 = kv0Var.Y;
                if (i7 == 0) {
                    fy9.e(obj4);
                    ch5 ch5Var3 = new ch5(new Long(y31Var.a.a), Boolean.valueOf(((tc1) obj) != null));
                    kv0Var.Y = 1;
                    return u13Var.b(ch5Var3, kv0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i7 == 1) {
                    fy9.e(obj4);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (rp1Var instanceof mv0) {
                    mv0Var = (mv0) rp1Var;
                    int i8 = mv0Var.Y;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        mv0Var.Y = i8 - Integer.MIN_VALUE;
                    } else {
                        mv0Var = new mv0(this, rp1Var);
                    }
                } else {
                    mv0Var = new mv0(this, rp1Var);
                }
                Object obj5 = mv0Var.X;
                int i9 = mv0Var.Y;
                if (i9 == 0) {
                    fy9.e(obj5);
                    ch5 ch5Var4 = new ch5(new Long(y31Var.a.a), Boolean.valueOf(((jd0) obj) != null));
                    mv0Var.Y = 1;
                    return u13Var.b(ch5Var4, mv0Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i9 == 1) {
                    fy9.e(obj5);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (rp1Var instanceof ov0) {
                    ov0Var = (ov0) rp1Var;
                    int i10 = ov0Var.Y;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        ov0Var.Y = i10 - Integer.MIN_VALUE;
                    } else {
                        ov0Var = new ov0(this, rp1Var);
                    }
                } else {
                    ov0Var = new ov0(this, rp1Var);
                }
                Object obj6 = ov0Var.X;
                int i11 = ov0Var.Y;
                if (i11 != 0) {
                    if (i11 == 1) {
                        fy9.e(obj6);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj6);
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ch5 ch5Var5 = new ch5(new Long(y31Var.a.a), bool);
                ov0Var.Y = 1;
                return u13Var.b(ch5Var5, ov0Var) == hr1Var ? hr1Var : mm7Var;
            case 5:
                if (rp1Var instanceof uv0) {
                    uv0Var = (uv0) rp1Var;
                    int i12 = uv0Var.Y;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        uv0Var.Y = i12 - Integer.MIN_VALUE;
                    } else {
                        uv0Var = new uv0(this, rp1Var);
                    }
                } else {
                    uv0Var = new uv0(this, rp1Var);
                }
                Object obj7 = uv0Var.X;
                int i13 = uv0Var.Y;
                if (i13 != 0) {
                    if (i13 == 1) {
                        fy9.e(obj7);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj7);
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                ch5 ch5Var6 = new ch5(new Long(y31Var.a.a), bool2);
                uv0Var.Y = 1;
                return u13Var.b(ch5Var6, uv0Var) == hr1Var ? hr1Var : mm7Var;
            default:
                if (rp1Var instanceof zv0) {
                    zv0Var = (zv0) rp1Var;
                    int i14 = zv0Var.Y;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        zv0Var.Y = i14 - Integer.MIN_VALUE;
                    } else {
                        zv0Var = new zv0(this, rp1Var);
                    }
                } else {
                    zv0Var = new zv0(this, rp1Var);
                }
                Object obj8 = zv0Var.X;
                int i15 = zv0Var.Y;
                if (i15 != 0) {
                    if (i15 == 1) {
                        fy9.e(obj8);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj8);
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                ch5 ch5Var7 = new ch5(new Long(y31Var.a.a), bool3);
                zv0Var.Y = 1;
                return u13Var.b(ch5Var7, zv0Var) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
