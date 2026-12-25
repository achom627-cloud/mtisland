package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l32 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13 V;
    public final /* synthetic */ b52 W;

    public /* synthetic */ l32(t13 t13Var, b52 b52Var, int i) {
        this.U = i;
        this.V = t13Var;
        this.W = b52Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:144:0x0235  */
    /* JADX WARN: Code duplicated, block: B:159:0x026f  */
    /* JADX WARN: Code duplicated, block: B:174:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:204:0x031d  */
    /* JADX WARN: Code duplicated, block: B:219:0x0356  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX WARN: Code duplicated, block: B:84:0x014b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0186  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        i32 i32Var;
        m32 m32Var;
        o32 o32Var;
        q32 q32Var;
        s32 s32Var;
        u32 u32Var;
        w32 w32Var;
        y32 y32Var;
        a42 a42Var;
        c42 c42Var;
        e42 e42Var;
        g42 g42Var;
        i42 i42Var;
        k42 k42Var;
        m42 m42Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        b52 b52Var = this.W;
        t13 t13Var = this.V;
        hr1 hr1Var = hr1.U;
        int i2 = 1;
        switch (i) {
            case 0:
                if (rp1Var instanceof i32) {
                    i32Var = (i32) rp1Var;
                    int i3 = i32Var.Y;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        i32Var.Y = i3 - Integer.MIN_VALUE;
                    } else {
                        i32Var = new i32(this, rp1Var);
                    }
                } else {
                    i32Var = new i32(this, rp1Var);
                }
                Object obj = i32Var.X;
                int i4 = i32Var.Y;
                if (i4 == 0) {
                    fy9.e(obj);
                    k32 k32Var = new k32(u13Var, b52Var, 0);
                    i32Var.Y = 1;
                    return t13Var.a(k32Var, i32Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (rp1Var instanceof m32) {
                    m32Var = (m32) rp1Var;
                    int i5 = m32Var.Y;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        m32Var.Y = i5 - Integer.MIN_VALUE;
                    } else {
                        m32Var = new m32(this, rp1Var);
                    }
                } else {
                    m32Var = new m32(this, rp1Var);
                }
                Object obj2 = m32Var.X;
                int i6 = m32Var.Y;
                if (i6 == 0) {
                    fy9.e(obj2);
                    k32 k32Var2 = new k32(u13Var, b52Var, i2);
                    m32Var.Y = 1;
                    return t13Var.a(k32Var2, m32Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj2);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (rp1Var instanceof o32) {
                    o32Var = (o32) rp1Var;
                    int i7 = o32Var.Y;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        o32Var.Y = i7 - Integer.MIN_VALUE;
                    } else {
                        o32Var = new o32(this, rp1Var);
                    }
                } else {
                    o32Var = new o32(this, rp1Var);
                }
                Object obj3 = o32Var.X;
                int i8 = o32Var.Y;
                if (i8 == 0) {
                    fy9.e(obj3);
                    k32 k32Var3 = new k32(u13Var, b52Var, 2);
                    o32Var.Y = 1;
                    return t13Var.a(k32Var3, o32Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i8 == 1) {
                    fy9.e(obj3);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (rp1Var instanceof q32) {
                    q32Var = (q32) rp1Var;
                    int i9 = q32Var.Y;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        q32Var.Y = i9 - Integer.MIN_VALUE;
                    } else {
                        q32Var = new q32(this, rp1Var);
                    }
                } else {
                    q32Var = new q32(this, rp1Var);
                }
                Object obj4 = q32Var.X;
                int i10 = q32Var.Y;
                if (i10 == 0) {
                    fy9.e(obj4);
                    k32 k32Var4 = new k32(u13Var, b52Var, 3);
                    q32Var.Y = 1;
                    return t13Var.a(k32Var4, q32Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i10 == 1) {
                    fy9.e(obj4);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (rp1Var instanceof s32) {
                    s32Var = (s32) rp1Var;
                    int i11 = s32Var.Y;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        s32Var.Y = i11 - Integer.MIN_VALUE;
                    } else {
                        s32Var = new s32(this, rp1Var);
                    }
                } else {
                    s32Var = new s32(this, rp1Var);
                }
                Object obj5 = s32Var.X;
                int i12 = s32Var.Y;
                if (i12 == 0) {
                    fy9.e(obj5);
                    k32 k32Var5 = new k32(u13Var, b52Var, 4);
                    s32Var.Y = 1;
                    return t13Var.a(k32Var5, s32Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i12 == 1) {
                    fy9.e(obj5);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (rp1Var instanceof u32) {
                    u32Var = (u32) rp1Var;
                    int i13 = u32Var.Y;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        u32Var.Y = i13 - Integer.MIN_VALUE;
                    } else {
                        u32Var = new u32(this, rp1Var);
                    }
                } else {
                    u32Var = new u32(this, rp1Var);
                }
                Object obj6 = u32Var.X;
                int i14 = u32Var.Y;
                if (i14 == 0) {
                    fy9.e(obj6);
                    k32 k32Var6 = new k32(u13Var, b52Var, 5);
                    u32Var.Y = 1;
                    return t13Var.a(k32Var6, u32Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i14 == 1) {
                    fy9.e(obj6);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (rp1Var instanceof w32) {
                    w32Var = (w32) rp1Var;
                    int i15 = w32Var.Y;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        w32Var.Y = i15 - Integer.MIN_VALUE;
                    } else {
                        w32Var = new w32(this, rp1Var);
                    }
                } else {
                    w32Var = new w32(this, rp1Var);
                }
                Object obj7 = w32Var.X;
                int i16 = w32Var.Y;
                if (i16 == 0) {
                    fy9.e(obj7);
                    k32 k32Var7 = new k32(u13Var, b52Var, 6);
                    w32Var.Y = 1;
                    return t13Var.a(k32Var7, w32Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i16 == 1) {
                    fy9.e(obj7);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                if (rp1Var instanceof y32) {
                    y32Var = (y32) rp1Var;
                    int i17 = y32Var.Y;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        y32Var.Y = i17 - Integer.MIN_VALUE;
                    } else {
                        y32Var = new y32(this, rp1Var);
                    }
                } else {
                    y32Var = new y32(this, rp1Var);
                }
                Object obj8 = y32Var.X;
                int i18 = y32Var.Y;
                if (i18 == 0) {
                    fy9.e(obj8);
                    k32 k32Var8 = new k32(u13Var, b52Var, 7);
                    y32Var.Y = 1;
                    return t13Var.a(k32Var8, y32Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i18 == 1) {
                    fy9.e(obj8);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                if (rp1Var instanceof a42) {
                    a42Var = (a42) rp1Var;
                    int i19 = a42Var.Y;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        a42Var.Y = i19 - Integer.MIN_VALUE;
                    } else {
                        a42Var = new a42(this, rp1Var);
                    }
                } else {
                    a42Var = new a42(this, rp1Var);
                }
                Object obj9 = a42Var.X;
                int i20 = a42Var.Y;
                if (i20 == 0) {
                    fy9.e(obj9);
                    k32 k32Var9 = new k32(u13Var, b52Var, 8);
                    a42Var.Y = 1;
                    return t13Var.a(k32Var9, a42Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i20 == 1) {
                    fy9.e(obj9);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                if (rp1Var instanceof c42) {
                    c42Var = (c42) rp1Var;
                    int i21 = c42Var.Y;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        c42Var.Y = i21 - Integer.MIN_VALUE;
                    } else {
                        c42Var = new c42(this, rp1Var);
                    }
                } else {
                    c42Var = new c42(this, rp1Var);
                }
                Object obj10 = c42Var.X;
                int i22 = c42Var.Y;
                if (i22 == 0) {
                    fy9.e(obj10);
                    k32 k32Var10 = new k32(u13Var, b52Var, 9);
                    c42Var.Y = 1;
                    return t13Var.a(k32Var10, c42Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i22 == 1) {
                    fy9.e(obj10);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                if (rp1Var instanceof e42) {
                    e42Var = (e42) rp1Var;
                    int i23 = e42Var.Y;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        e42Var.Y = i23 - Integer.MIN_VALUE;
                    } else {
                        e42Var = new e42(this, rp1Var);
                    }
                } else {
                    e42Var = new e42(this, rp1Var);
                }
                Object obj11 = e42Var.X;
                int i24 = e42Var.Y;
                if (i24 == 0) {
                    fy9.e(obj11);
                    k32 k32Var11 = new k32(u13Var, b52Var, 10);
                    e42Var.Y = 1;
                    return t13Var.a(k32Var11, e42Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i24 == 1) {
                    fy9.e(obj11);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                if (rp1Var instanceof g42) {
                    g42Var = (g42) rp1Var;
                    int i25 = g42Var.Y;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        g42Var.Y = i25 - Integer.MIN_VALUE;
                    } else {
                        g42Var = new g42(this, rp1Var);
                    }
                } else {
                    g42Var = new g42(this, rp1Var);
                }
                Object obj12 = g42Var.X;
                int i26 = g42Var.Y;
                if (i26 == 0) {
                    fy9.e(obj12);
                    k32 k32Var12 = new k32(u13Var, b52Var, 11);
                    g42Var.Y = 1;
                    return t13Var.a(k32Var12, g42Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i26 == 1) {
                    fy9.e(obj12);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                if (rp1Var instanceof i42) {
                    i42Var = (i42) rp1Var;
                    int i27 = i42Var.Y;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        i42Var.Y = i27 - Integer.MIN_VALUE;
                    } else {
                        i42Var = new i42(this, rp1Var);
                    }
                } else {
                    i42Var = new i42(this, rp1Var);
                }
                Object obj13 = i42Var.X;
                int i28 = i42Var.Y;
                if (i28 == 0) {
                    fy9.e(obj13);
                    k32 k32Var13 = new k32(u13Var, b52Var, 12);
                    i42Var.Y = 1;
                    return t13Var.a(k32Var13, i42Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i28 == 1) {
                    fy9.e(obj13);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 13:
                if (rp1Var instanceof k42) {
                    k42Var = (k42) rp1Var;
                    int i29 = k42Var.Y;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        k42Var.Y = i29 - Integer.MIN_VALUE;
                    } else {
                        k42Var = new k42(this, rp1Var);
                    }
                } else {
                    k42Var = new k42(this, rp1Var);
                }
                Object obj14 = k42Var.X;
                int i30 = k42Var.Y;
                if (i30 == 0) {
                    fy9.e(obj14);
                    k32 k32Var14 = new k32(u13Var, b52Var, 13);
                    k42Var.Y = 1;
                    return t13Var.a(k32Var14, k42Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i30 == 1) {
                    fy9.e(obj14);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (rp1Var instanceof m42) {
                    m42Var = (m42) rp1Var;
                    int i31 = m42Var.Y;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        m42Var.Y = i31 - Integer.MIN_VALUE;
                    } else {
                        m42Var = new m42(this, rp1Var);
                    }
                } else {
                    m42Var = new m42(this, rp1Var);
                }
                Object obj15 = m42Var.X;
                int i32 = m42Var.Y;
                if (i32 == 0) {
                    fy9.e(obj15);
                    k32 k32Var15 = new k32(u13Var, b52Var, 14);
                    m42Var.Y = 1;
                    return t13Var.a(k32Var15, m42Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i32 == 1) {
                    fy9.e(obj15);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
