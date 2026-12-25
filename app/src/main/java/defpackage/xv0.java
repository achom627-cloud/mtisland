package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xv0 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13 V;

    public /* synthetic */ xv0(t13 t13Var, int i) {
        this.U = i;
        this.V = t13Var;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0194  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:143:0x020c  */
    /* JADX WARN: Code duplicated, block: B:159:0x0248  */
    /* JADX WARN: Code duplicated, block: B:175:0x0284  */
    /* JADX WARN: Code duplicated, block: B:191:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:207:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:223:0x0338  */
    /* JADX WARN: Code duplicated, block: B:239:0x0374  */
    /* JADX WARN: Code duplicated, block: B:255:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:271:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:287:0x0427  */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:303:0x0462  */
    /* JADX WARN: Code duplicated, block: B:319:0x049d  */
    /* JADX WARN: Code duplicated, block: B:335:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x0132  */
    /* JADX WARN: Code duplicated, block: B:95:0x0158  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        vv0 vv0Var;
        bw0 bw0Var;
        lw0 lw0Var;
        nw0 nw0Var;
        pw0 pw0Var;
        gd1 gd1Var;
        kd1 kd1Var;
        pd1 pd1Var;
        w22 w22Var;
        g52 g52Var;
        i52 i52Var;
        l52 l52Var;
        z62 z62Var;
        b72 b72Var;
        t72 t72Var;
        y72 y72Var;
        o23 o23Var;
        Object obj;
        e e;
        vj4 vj4Var;
        qk4 qk4Var;
        as4 as4Var;
        int i = this.U;
        int i2 = 2;
        int i3 = 1;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        t13 t13Var = this.V;
        switch (i) {
            case 0:
                if (rp1Var instanceof vv0) {
                    vv0Var = (vv0) rp1Var;
                    int i4 = vv0Var.Y;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        vv0Var.Y = i4 - Integer.MIN_VALUE;
                    } else {
                        vv0Var = new vv0(this, rp1Var);
                    }
                } else {
                    vv0Var = new vv0(this, rp1Var);
                }
                Object obj2 = vv0Var.X;
                int i5 = vv0Var.Y;
                if (i5 == 0) {
                    fy9.e(obj2);
                    rv0 rv0Var = new rv0(u13Var, i3);
                    vv0Var.Y = 1;
                    if (t13Var.a(rv0Var, vv0Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj2);
                }
                return mm7Var;
            case 1:
                if (rp1Var instanceof bw0) {
                    bw0Var = (bw0) rp1Var;
                    int i6 = bw0Var.Y;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        bw0Var.Y = i6 - Integer.MIN_VALUE;
                    } else {
                        bw0Var = new bw0(this, rp1Var);
                    }
                } else {
                    bw0Var = new bw0(this, rp1Var);
                }
                Object obj3 = bw0Var.X;
                int i7 = bw0Var.Y;
                if (i7 == 0) {
                    fy9.e(obj3);
                    rv0 rv0Var2 = new rv0(u13Var, i2);
                    bw0Var.Y = 1;
                    if (t13Var.a(rv0Var2, bw0Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i7 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj3);
                }
                return mm7Var;
            case 2:
                if (rp1Var instanceof lw0) {
                    lw0Var = (lw0) rp1Var;
                    int i8 = lw0Var.Y;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        lw0Var.Y = i8 - Integer.MIN_VALUE;
                    } else {
                        lw0Var = new lw0(this, rp1Var);
                    }
                } else {
                    lw0Var = new lw0(this, rp1Var);
                }
                Object obj4 = lw0Var.X;
                int i9 = lw0Var.Y;
                if (i9 == 0) {
                    fy9.e(obj4);
                    rv0 rv0Var3 = new rv0(u13Var, 3);
                    lw0Var.Y = 1;
                    if (t13Var.a(rv0Var3, lw0Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i9 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj4);
                }
                return mm7Var;
            case 3:
                if (rp1Var instanceof nw0) {
                    nw0Var = (nw0) rp1Var;
                    int i10 = nw0Var.Y;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        nw0Var.Y = i10 - Integer.MIN_VALUE;
                    } else {
                        nw0Var = new nw0(this, rp1Var);
                    }
                } else {
                    nw0Var = new nw0(this, rp1Var);
                }
                Object obj5 = nw0Var.X;
                int i11 = nw0Var.Y;
                if (i11 == 0) {
                    fy9.e(obj5);
                    rv0 rv0Var4 = new rv0(u13Var, 4);
                    nw0Var.Y = 1;
                    if (t13Var.a(rv0Var4, nw0Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i11 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj5);
                }
                return mm7Var;
            case 4:
                if (rp1Var instanceof pw0) {
                    pw0Var = (pw0) rp1Var;
                    int i12 = pw0Var.Y;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        pw0Var.Y = i12 - Integer.MIN_VALUE;
                    } else {
                        pw0Var = new pw0(this, rp1Var);
                    }
                } else {
                    pw0Var = new pw0(this, rp1Var);
                }
                Object obj6 = pw0Var.X;
                int i13 = pw0Var.Y;
                if (i13 == 0) {
                    fy9.e(obj6);
                    rv0 rv0Var5 = new rv0(u13Var, 5);
                    pw0Var.Y = 1;
                    if (t13Var.a(rv0Var5, pw0Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i13 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj6);
                }
                return mm7Var;
            case 5:
                if (rp1Var instanceof gd1) {
                    gd1Var = (gd1) rp1Var;
                    int i14 = gd1Var.Y;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        gd1Var.Y = i14 - Integer.MIN_VALUE;
                    } else {
                        gd1Var = new gd1(this, rp1Var);
                    }
                } else {
                    gd1Var = new gd1(this, rp1Var);
                }
                Object obj7 = gd1Var.X;
                int i15 = gd1Var.Y;
                if (i15 == 0) {
                    fy9.e(obj7);
                    rv0 rv0Var6 = new rv0(u13Var, 15);
                    gd1Var.Y = 1;
                    if (t13Var.a(rv0Var6, gd1Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i15 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj7);
                }
                return mm7Var;
            case 6:
                if (rp1Var instanceof kd1) {
                    kd1Var = (kd1) rp1Var;
                    int i16 = kd1Var.Y;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        kd1Var.Y = i16 - Integer.MIN_VALUE;
                    } else {
                        kd1Var = new kd1(this, rp1Var);
                    }
                } else {
                    kd1Var = new kd1(this, rp1Var);
                }
                Object obj8 = kd1Var.X;
                int i17 = kd1Var.Y;
                if (i17 == 0) {
                    fy9.e(obj8);
                    rv0 rv0Var7 = new rv0(u13Var, 16);
                    kd1Var.Y = 1;
                    if (t13Var.a(rv0Var7, kd1Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i17 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj8);
                }
                return mm7Var;
            case 7:
                if (rp1Var instanceof pd1) {
                    pd1Var = (pd1) rp1Var;
                    int i18 = pd1Var.Y;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        pd1Var.Y = i18 - Integer.MIN_VALUE;
                    } else {
                        pd1Var = new pd1(this, rp1Var);
                    }
                } else {
                    pd1Var = new pd1(this, rp1Var);
                }
                Object obj9 = pd1Var.X;
                int i19 = pd1Var.Y;
                if (i19 == 0) {
                    fy9.e(obj9);
                    rv0 rv0Var8 = new rv0(u13Var, 17);
                    pd1Var.Y = 1;
                    if (t13Var.a(rv0Var8, pd1Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i19 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj9);
                }
                return mm7Var;
            case 8:
                if (rp1Var instanceof w22) {
                    w22Var = (w22) rp1Var;
                    int i20 = w22Var.Y;
                    if ((i20 & Integer.MIN_VALUE) != 0) {
                        w22Var.Y = i20 - Integer.MIN_VALUE;
                    } else {
                        w22Var = new w22(this, rp1Var);
                    }
                } else {
                    w22Var = new w22(this, rp1Var);
                }
                Object obj10 = w22Var.X;
                int i21 = w22Var.Y;
                if (i21 == 0) {
                    fy9.e(obj10);
                    rv0 rv0Var9 = new rv0(u13Var, 19);
                    w22Var.Y = 1;
                    if (t13Var.a(rv0Var9, w22Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i21 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj10);
                }
                return mm7Var;
            case 9:
                if (rp1Var instanceof g52) {
                    g52Var = (g52) rp1Var;
                    int i22 = g52Var.Y;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        g52Var.Y = i22 - Integer.MIN_VALUE;
                    } else {
                        g52Var = new g52(this, rp1Var);
                    }
                } else {
                    g52Var = new g52(this, rp1Var);
                }
                Object obj11 = g52Var.X;
                int i23 = g52Var.Y;
                if (i23 == 0) {
                    fy9.e(obj11);
                    rv0 rv0Var10 = new rv0(u13Var, 20);
                    g52Var.Y = 1;
                    if (t13Var.a(rv0Var10, g52Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i23 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj11);
                }
                return mm7Var;
            case 10:
                if (rp1Var instanceof i52) {
                    i52Var = (i52) rp1Var;
                    int i24 = i52Var.Y;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        i52Var.Y = i24 - Integer.MIN_VALUE;
                    } else {
                        i52Var = new i52(this, rp1Var);
                    }
                } else {
                    i52Var = new i52(this, rp1Var);
                }
                Object obj12 = i52Var.X;
                int i25 = i52Var.Y;
                if (i25 == 0) {
                    fy9.e(obj12);
                    rv0 rv0Var11 = new rv0(u13Var, 21);
                    i52Var.Y = 1;
                    if (t13Var.a(rv0Var11, i52Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i25 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj12);
                }
                return mm7Var;
            case 11:
                if (rp1Var instanceof l52) {
                    l52Var = (l52) rp1Var;
                    int i26 = l52Var.Y;
                    if ((i26 & Integer.MIN_VALUE) != 0) {
                        l52Var.Y = i26 - Integer.MIN_VALUE;
                    } else {
                        l52Var = new l52(this, rp1Var);
                    }
                } else {
                    l52Var = new l52(this, rp1Var);
                }
                Object obj13 = l52Var.X;
                int i27 = l52Var.Y;
                if (i27 == 0) {
                    fy9.e(obj13);
                    rv0 rv0Var12 = new rv0(u13Var, 22);
                    l52Var.Y = 1;
                    if (t13Var.a(rv0Var12, l52Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i27 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj13);
                }
                return mm7Var;
            case 12:
                if (rp1Var instanceof z62) {
                    z62Var = (z62) rp1Var;
                    int i28 = z62Var.Y;
                    if ((i28 & Integer.MIN_VALUE) != 0) {
                        z62Var.Y = i28 - Integer.MIN_VALUE;
                    } else {
                        z62Var = new z62(this, rp1Var);
                    }
                } else {
                    z62Var = new z62(this, rp1Var);
                }
                Object obj14 = z62Var.X;
                int i29 = z62Var.Y;
                if (i29 == 0) {
                    fy9.e(obj14);
                    rv0 rv0Var13 = new rv0(u13Var, 23);
                    z62Var.Y = 1;
                    if (t13Var.a(rv0Var13, z62Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i29 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj14);
                }
                return mm7Var;
            case 13:
                if (rp1Var instanceof b72) {
                    b72Var = (b72) rp1Var;
                    int i30 = b72Var.Y;
                    if ((i30 & Integer.MIN_VALUE) != 0) {
                        b72Var.Y = i30 - Integer.MIN_VALUE;
                    } else {
                        b72Var = new b72(this, rp1Var);
                    }
                } else {
                    b72Var = new b72(this, rp1Var);
                }
                Object obj15 = b72Var.X;
                int i31 = b72Var.Y;
                if (i31 == 0) {
                    fy9.e(obj15);
                    rv0 rv0Var14 = new rv0(u13Var, 24);
                    b72Var.Y = 1;
                    if (t13Var.a(rv0Var14, b72Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i31 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj15);
                }
                return mm7Var;
            case 14:
                if (rp1Var instanceof t72) {
                    t72Var = (t72) rp1Var;
                    int i32 = t72Var.Y;
                    if ((i32 & Integer.MIN_VALUE) != 0) {
                        t72Var.Y = i32 - Integer.MIN_VALUE;
                    } else {
                        t72Var = new t72(this, rp1Var);
                    }
                } else {
                    t72Var = new t72(this, rp1Var);
                }
                Object obj16 = t72Var.X;
                int i33 = t72Var.Y;
                if (i33 == 0) {
                    fy9.e(obj16);
                    rv0 rv0Var15 = new rv0(u13Var, 25);
                    t72Var.Y = 1;
                    if (t13Var.a(rv0Var15, t72Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i33 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj16);
                }
                return mm7Var;
            case 15:
                if (rp1Var instanceof y72) {
                    y72Var = (y72) rp1Var;
                    int i34 = y72Var.Y;
                    if ((i34 & Integer.MIN_VALUE) != 0) {
                        y72Var.Y = i34 - Integer.MIN_VALUE;
                    } else {
                        y72Var = new y72(this, rp1Var);
                    }
                } else {
                    y72Var = new y72(this, rp1Var);
                }
                Object obj17 = y72Var.X;
                int i35 = y72Var.Y;
                if (i35 == 0) {
                    fy9.e(obj17);
                    rv0 rv0Var16 = new rv0(u13Var, 26);
                    y72Var.Y = 1;
                    if (t13Var.a(rv0Var16, y72Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i35 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj17);
                }
                return mm7Var;
            case 16:
                Object objA = t13Var.a(new gr(10, new h26(), u13Var), rp1Var);
                return objA == hr1Var ? objA : mm7Var;
            case 17:
                if (rp1Var instanceof o23) {
                    o23Var = (o23) rp1Var;
                    int i36 = o23Var.Y;
                    if ((i36 & Integer.MIN_VALUE) != 0) {
                        o23Var.Y = i36 - Integer.MIN_VALUE;
                    } else {
                        o23Var = new o23(this, rp1Var);
                    }
                } else {
                    o23Var = new o23(this, rp1Var);
                }
                Object obj18 = o23Var.X;
                int i37 = o23Var.Y;
                if (i37 != 0) {
                    if (i37 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = o23Var.a0;
                    try {
                        fy9.e(obj18);
                    } catch (e e2) {
                        e = e2;
                        if (e.U != obj) {
                            throw e;
                        }
                    }
                    break;
                } else {
                    fy9.e(obj18);
                    Object obj19 = new Object();
                    try {
                        hl hlVar = new hl(6, new h26(), u13Var, obj19);
                        o23Var.a0 = obj19;
                        o23Var.Y = 1;
                        if (t13Var.a(hlVar, o23Var) == hr1Var) {
                            return hr1Var;
                        }
                    } catch (e e3) {
                        obj = obj19;
                        e = e3;
                        if (e.U != obj) {
                            throw e;
                        }
                    }
                }
                return mm7Var;
            case 18:
                Object objA2 = t13Var.a(new rv0(u13Var, 29), rp1Var);
                return objA2 == hr1Var ? objA2 : mm7Var;
            case 19:
                if (rp1Var instanceof vj4) {
                    vj4Var = (vj4) rp1Var;
                    int i38 = vj4Var.Y;
                    if ((i38 & Integer.MIN_VALUE) != 0) {
                        vj4Var.Y = i38 - Integer.MIN_VALUE;
                    } else {
                        vj4Var = new vj4(this, rp1Var);
                    }
                } else {
                    vj4Var = new vj4(this, rp1Var);
                }
                Object obj20 = vj4Var.X;
                int i39 = vj4Var.Y;
                if (i39 == 0) {
                    fy9.e(obj20);
                    od3 od3Var = new od3(u13Var, i3);
                    vj4Var.Y = 1;
                    if (t13Var.a(od3Var, vj4Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i39 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj20);
                }
                return mm7Var;
            case 20:
                if (rp1Var instanceof qk4) {
                    qk4Var = (qk4) rp1Var;
                    int i40 = qk4Var.Y;
                    if ((i40 & Integer.MIN_VALUE) != 0) {
                        qk4Var.Y = i40 - Integer.MIN_VALUE;
                    } else {
                        qk4Var = new qk4(this, rp1Var);
                    }
                } else {
                    qk4Var = new qk4(this, rp1Var);
                }
                Object obj21 = qk4Var.X;
                int i41 = qk4Var.Y;
                if (i41 == 0) {
                    fy9.e(obj21);
                    od3 od3Var2 = new od3(u13Var, i2);
                    qk4Var.Y = 1;
                    if (t13Var.a(od3Var2, qk4Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i41 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj21);
                }
                return mm7Var;
            case 21:
                if (rp1Var instanceof as4) {
                    as4Var = (as4) rp1Var;
                    int i42 = as4Var.Y;
                    if ((i42 & Integer.MIN_VALUE) != 0) {
                        as4Var.Y = i42 - Integer.MIN_VALUE;
                    } else {
                        as4Var = new as4(this, rp1Var);
                    }
                } else {
                    as4Var = new as4(this, rp1Var);
                }
                Object obj22 = as4Var.X;
                int i43 = as4Var.Y;
                if (i43 == 0) {
                    fy9.e(obj22);
                    od3 od3Var3 = new od3(u13Var, 7);
                    as4Var.Y = 1;
                    if (t13Var.a(od3Var3, as4Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i43 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj22);
                }
                return mm7Var;
            default:
                Object objA3 = t13Var.a(new od3(u13Var, 13), rp1Var);
                return objA3 == hr1Var ? objA3 : mm7Var;
        }
    }
}
