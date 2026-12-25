package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vv1 implements t13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ t13 V;
    public final /* synthetic */ sy1 W;

    public /* synthetic */ vv1(t13 t13Var, sy1 sy1Var, int i) {
        this.U = i;
        this.V = t13Var;
        this.W = sy1Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:144:0x0237  */
    /* JADX WARN: Code duplicated, block: B:159:0x0272  */
    /* JADX WARN: Code duplicated, block: B:174:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:204:0x0323  */
    /* JADX WARN: Code duplicated, block: B:219:0x035e  */
    /* JADX WARN: Code duplicated, block: B:234:0x0399  */
    /* JADX WARN: Code duplicated, block: B:249:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:264:0x040f  */
    /* JADX WARN: Code duplicated, block: B:279:0x044a  */
    /* JADX WARN: Code duplicated, block: B:294:0x0484  */
    /* JADX WARN: Code duplicated, block: B:309:0x04be  */
    /* JADX WARN: Code duplicated, block: B:324:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:339:0x0532  */
    /* JADX WARN: Code duplicated, block: B:354:0x056c  */
    /* JADX WARN: Code duplicated, block: B:369:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:384:0x05df  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX WARN: Code duplicated, block: B:84:0x014b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0186  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.t13
    public final Object a(u13 u13Var, rp1 rp1Var) {
        sv1 sv1Var;
        wv1 wv1Var;
        yv1 yv1Var;
        aw1 aw1Var;
        cw1 cw1Var;
        ew1 ew1Var;
        gw1 gw1Var;
        iw1 iw1Var;
        kw1 kw1Var;
        mw1 mw1Var;
        ow1 ow1Var;
        qw1 qw1Var;
        sw1 sw1Var;
        uw1 uw1Var;
        ww1 ww1Var;
        yw1 yw1Var;
        ax1 ax1Var;
        cx1 cx1Var;
        ex1 ex1Var;
        gx1 gx1Var;
        ix1 ix1Var;
        kx1 kx1Var;
        mx1 mx1Var;
        ox1 ox1Var;
        qx1 qx1Var;
        sx1 sx1Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        sy1 sy1Var = this.W;
        t13 t13Var = this.V;
        hr1 hr1Var = hr1.U;
        int i2 = 1;
        switch (i) {
            case 0:
                if (rp1Var instanceof sv1) {
                    sv1Var = (sv1) rp1Var;
                    int i3 = sv1Var.Y;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        sv1Var.Y = i3 - Integer.MIN_VALUE;
                    } else {
                        sv1Var = new sv1(this, rp1Var);
                    }
                } else {
                    sv1Var = new sv1(this, rp1Var);
                }
                Object obj = sv1Var.X;
                int i4 = sv1Var.Y;
                if (i4 == 0) {
                    fy9.e(obj);
                    uv1 uv1Var = new uv1(u13Var, sy1Var, 0);
                    sv1Var.Y = 1;
                    return t13Var.a(uv1Var, sv1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (rp1Var instanceof wv1) {
                    wv1Var = (wv1) rp1Var;
                    int i5 = wv1Var.Y;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        wv1Var.Y = i5 - Integer.MIN_VALUE;
                    } else {
                        wv1Var = new wv1(this, rp1Var);
                    }
                } else {
                    wv1Var = new wv1(this, rp1Var);
                }
                Object obj2 = wv1Var.X;
                int i6 = wv1Var.Y;
                if (i6 == 0) {
                    fy9.e(obj2);
                    uv1 uv1Var2 = new uv1(u13Var, sy1Var, i2);
                    wv1Var.Y = 1;
                    return t13Var.a(uv1Var2, wv1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj2);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (rp1Var instanceof yv1) {
                    yv1Var = (yv1) rp1Var;
                    int i7 = yv1Var.Y;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        yv1Var.Y = i7 - Integer.MIN_VALUE;
                    } else {
                        yv1Var = new yv1(this, rp1Var);
                    }
                } else {
                    yv1Var = new yv1(this, rp1Var);
                }
                Object obj3 = yv1Var.X;
                int i8 = yv1Var.Y;
                if (i8 == 0) {
                    fy9.e(obj3);
                    uv1 uv1Var3 = new uv1(u13Var, sy1Var, 2);
                    yv1Var.Y = 1;
                    return t13Var.a(uv1Var3, yv1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i8 == 1) {
                    fy9.e(obj3);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (rp1Var instanceof aw1) {
                    aw1Var = (aw1) rp1Var;
                    int i9 = aw1Var.Y;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        aw1Var.Y = i9 - Integer.MIN_VALUE;
                    } else {
                        aw1Var = new aw1(this, rp1Var);
                    }
                } else {
                    aw1Var = new aw1(this, rp1Var);
                }
                Object obj4 = aw1Var.X;
                int i10 = aw1Var.Y;
                if (i10 == 0) {
                    fy9.e(obj4);
                    uv1 uv1Var4 = new uv1(u13Var, sy1Var, 3);
                    aw1Var.Y = 1;
                    return t13Var.a(uv1Var4, aw1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i10 == 1) {
                    fy9.e(obj4);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (rp1Var instanceof cw1) {
                    cw1Var = (cw1) rp1Var;
                    int i11 = cw1Var.Y;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        cw1Var.Y = i11 - Integer.MIN_VALUE;
                    } else {
                        cw1Var = new cw1(this, rp1Var);
                    }
                } else {
                    cw1Var = new cw1(this, rp1Var);
                }
                Object obj5 = cw1Var.X;
                int i12 = cw1Var.Y;
                if (i12 == 0) {
                    fy9.e(obj5);
                    uv1 uv1Var5 = new uv1(u13Var, sy1Var, 4);
                    cw1Var.Y = 1;
                    return t13Var.a(uv1Var5, cw1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i12 == 1) {
                    fy9.e(obj5);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (rp1Var instanceof ew1) {
                    ew1Var = (ew1) rp1Var;
                    int i13 = ew1Var.Y;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        ew1Var.Y = i13 - Integer.MIN_VALUE;
                    } else {
                        ew1Var = new ew1(this, rp1Var);
                    }
                } else {
                    ew1Var = new ew1(this, rp1Var);
                }
                Object obj6 = ew1Var.X;
                int i14 = ew1Var.Y;
                if (i14 == 0) {
                    fy9.e(obj6);
                    uv1 uv1Var6 = new uv1(u13Var, sy1Var, 5);
                    ew1Var.Y = 1;
                    return t13Var.a(uv1Var6, ew1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i14 == 1) {
                    fy9.e(obj6);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (rp1Var instanceof gw1) {
                    gw1Var = (gw1) rp1Var;
                    int i15 = gw1Var.Y;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        gw1Var.Y = i15 - Integer.MIN_VALUE;
                    } else {
                        gw1Var = new gw1(this, rp1Var);
                    }
                } else {
                    gw1Var = new gw1(this, rp1Var);
                }
                Object obj7 = gw1Var.X;
                int i16 = gw1Var.Y;
                if (i16 == 0) {
                    fy9.e(obj7);
                    uv1 uv1Var7 = new uv1(u13Var, sy1Var, 6);
                    gw1Var.Y = 1;
                    return t13Var.a(uv1Var7, gw1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i16 == 1) {
                    fy9.e(obj7);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                if (rp1Var instanceof iw1) {
                    iw1Var = (iw1) rp1Var;
                    int i17 = iw1Var.Y;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        iw1Var.Y = i17 - Integer.MIN_VALUE;
                    } else {
                        iw1Var = new iw1(this, rp1Var);
                    }
                } else {
                    iw1Var = new iw1(this, rp1Var);
                }
                Object obj8 = iw1Var.X;
                int i18 = iw1Var.Y;
                if (i18 == 0) {
                    fy9.e(obj8);
                    uv1 uv1Var8 = new uv1(u13Var, sy1Var, 7);
                    iw1Var.Y = 1;
                    return t13Var.a(uv1Var8, iw1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i18 == 1) {
                    fy9.e(obj8);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                if (rp1Var instanceof kw1) {
                    kw1Var = (kw1) rp1Var;
                    int i19 = kw1Var.Y;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        kw1Var.Y = i19 - Integer.MIN_VALUE;
                    } else {
                        kw1Var = new kw1(this, rp1Var);
                    }
                } else {
                    kw1Var = new kw1(this, rp1Var);
                }
                Object obj9 = kw1Var.X;
                int i20 = kw1Var.Y;
                if (i20 == 0) {
                    fy9.e(obj9);
                    uv1 uv1Var9 = new uv1(u13Var, sy1Var, 8);
                    kw1Var.Y = 1;
                    return t13Var.a(uv1Var9, kw1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i20 == 1) {
                    fy9.e(obj9);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                if (rp1Var instanceof mw1) {
                    mw1Var = (mw1) rp1Var;
                    int i21 = mw1Var.Y;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        mw1Var.Y = i21 - Integer.MIN_VALUE;
                    } else {
                        mw1Var = new mw1(this, rp1Var);
                    }
                } else {
                    mw1Var = new mw1(this, rp1Var);
                }
                Object obj10 = mw1Var.X;
                int i22 = mw1Var.Y;
                if (i22 == 0) {
                    fy9.e(obj10);
                    uv1 uv1Var10 = new uv1(u13Var, sy1Var, 9);
                    mw1Var.Y = 1;
                    return t13Var.a(uv1Var10, mw1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i22 == 1) {
                    fy9.e(obj10);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                if (rp1Var instanceof ow1) {
                    ow1Var = (ow1) rp1Var;
                    int i23 = ow1Var.Y;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        ow1Var.Y = i23 - Integer.MIN_VALUE;
                    } else {
                        ow1Var = new ow1(this, rp1Var);
                    }
                } else {
                    ow1Var = new ow1(this, rp1Var);
                }
                Object obj11 = ow1Var.X;
                int i24 = ow1Var.Y;
                if (i24 == 0) {
                    fy9.e(obj11);
                    uv1 uv1Var11 = new uv1(u13Var, sy1Var, 10);
                    ow1Var.Y = 1;
                    return t13Var.a(uv1Var11, ow1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i24 == 1) {
                    fy9.e(obj11);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                if (rp1Var instanceof qw1) {
                    qw1Var = (qw1) rp1Var;
                    int i25 = qw1Var.Y;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        qw1Var.Y = i25 - Integer.MIN_VALUE;
                    } else {
                        qw1Var = new qw1(this, rp1Var);
                    }
                } else {
                    qw1Var = new qw1(this, rp1Var);
                }
                Object obj12 = qw1Var.X;
                int i26 = qw1Var.Y;
                if (i26 == 0) {
                    fy9.e(obj12);
                    uv1 uv1Var12 = new uv1(u13Var, sy1Var, 11);
                    qw1Var.Y = 1;
                    return t13Var.a(uv1Var12, qw1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i26 == 1) {
                    fy9.e(obj12);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                if (rp1Var instanceof sw1) {
                    sw1Var = (sw1) rp1Var;
                    int i27 = sw1Var.Y;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        sw1Var.Y = i27 - Integer.MIN_VALUE;
                    } else {
                        sw1Var = new sw1(this, rp1Var);
                    }
                } else {
                    sw1Var = new sw1(this, rp1Var);
                }
                Object obj13 = sw1Var.X;
                int i28 = sw1Var.Y;
                if (i28 == 0) {
                    fy9.e(obj13);
                    uv1 uv1Var13 = new uv1(u13Var, sy1Var, 12);
                    sw1Var.Y = 1;
                    return t13Var.a(uv1Var13, sw1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i28 == 1) {
                    fy9.e(obj13);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 13:
                if (rp1Var instanceof uw1) {
                    uw1Var = (uw1) rp1Var;
                    int i29 = uw1Var.Y;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        uw1Var.Y = i29 - Integer.MIN_VALUE;
                    } else {
                        uw1Var = new uw1(this, rp1Var);
                    }
                } else {
                    uw1Var = new uw1(this, rp1Var);
                }
                Object obj14 = uw1Var.X;
                int i30 = uw1Var.Y;
                if (i30 == 0) {
                    fy9.e(obj14);
                    uv1 uv1Var14 = new uv1(u13Var, sy1Var, 13);
                    uw1Var.Y = 1;
                    return t13Var.a(uv1Var14, uw1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i30 == 1) {
                    fy9.e(obj14);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                if (rp1Var instanceof ww1) {
                    ww1Var = (ww1) rp1Var;
                    int i31 = ww1Var.Y;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        ww1Var.Y = i31 - Integer.MIN_VALUE;
                    } else {
                        ww1Var = new ww1(this, rp1Var);
                    }
                } else {
                    ww1Var = new ww1(this, rp1Var);
                }
                Object obj15 = ww1Var.X;
                int i32 = ww1Var.Y;
                if (i32 == 0) {
                    fy9.e(obj15);
                    uv1 uv1Var15 = new uv1(u13Var, sy1Var, 14);
                    ww1Var.Y = 1;
                    return t13Var.a(uv1Var15, ww1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i32 == 1) {
                    fy9.e(obj15);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                if (rp1Var instanceof yw1) {
                    yw1Var = (yw1) rp1Var;
                    int i33 = yw1Var.Y;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        yw1Var.Y = i33 - Integer.MIN_VALUE;
                    } else {
                        yw1Var = new yw1(this, rp1Var);
                    }
                } else {
                    yw1Var = new yw1(this, rp1Var);
                }
                Object obj16 = yw1Var.X;
                int i34 = yw1Var.Y;
                if (i34 == 0) {
                    fy9.e(obj16);
                    uv1 uv1Var16 = new uv1(u13Var, sy1Var, 15);
                    yw1Var.Y = 1;
                    return t13Var.a(uv1Var16, yw1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i34 == 1) {
                    fy9.e(obj16);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                if (rp1Var instanceof ax1) {
                    ax1Var = (ax1) rp1Var;
                    int i35 = ax1Var.Y;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        ax1Var.Y = i35 - Integer.MIN_VALUE;
                    } else {
                        ax1Var = new ax1(this, rp1Var);
                    }
                } else {
                    ax1Var = new ax1(this, rp1Var);
                }
                Object obj17 = ax1Var.X;
                int i36 = ax1Var.Y;
                if (i36 == 0) {
                    fy9.e(obj17);
                    uv1 uv1Var17 = new uv1(u13Var, sy1Var, 16);
                    ax1Var.Y = 1;
                    return t13Var.a(uv1Var17, ax1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i36 == 1) {
                    fy9.e(obj17);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                if (rp1Var instanceof cx1) {
                    cx1Var = (cx1) rp1Var;
                    int i37 = cx1Var.Y;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        cx1Var.Y = i37 - Integer.MIN_VALUE;
                    } else {
                        cx1Var = new cx1(this, rp1Var);
                    }
                } else {
                    cx1Var = new cx1(this, rp1Var);
                }
                Object obj18 = cx1Var.X;
                int i38 = cx1Var.Y;
                if (i38 == 0) {
                    fy9.e(obj18);
                    uv1 uv1Var18 = new uv1(u13Var, sy1Var, 17);
                    cx1Var.Y = 1;
                    return t13Var.a(uv1Var18, cx1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i38 == 1) {
                    fy9.e(obj18);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 18:
                if (rp1Var instanceof ex1) {
                    ex1Var = (ex1) rp1Var;
                    int i39 = ex1Var.Y;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        ex1Var.Y = i39 - Integer.MIN_VALUE;
                    } else {
                        ex1Var = new ex1(this, rp1Var);
                    }
                } else {
                    ex1Var = new ex1(this, rp1Var);
                }
                Object obj19 = ex1Var.X;
                int i40 = ex1Var.Y;
                if (i40 == 0) {
                    fy9.e(obj19);
                    uv1 uv1Var19 = new uv1(u13Var, sy1Var, 18);
                    ex1Var.Y = 1;
                    return t13Var.a(uv1Var19, ex1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i40 == 1) {
                    fy9.e(obj19);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                if (rp1Var instanceof gx1) {
                    gx1Var = (gx1) rp1Var;
                    int i41 = gx1Var.Y;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        gx1Var.Y = i41 - Integer.MIN_VALUE;
                    } else {
                        gx1Var = new gx1(this, rp1Var);
                    }
                } else {
                    gx1Var = new gx1(this, rp1Var);
                }
                Object obj20 = gx1Var.X;
                int i42 = gx1Var.Y;
                if (i42 == 0) {
                    fy9.e(obj20);
                    uv1 uv1Var20 = new uv1(u13Var, sy1Var, 19);
                    gx1Var.Y = 1;
                    return t13Var.a(uv1Var20, gx1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i42 == 1) {
                    fy9.e(obj20);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                if (rp1Var instanceof ix1) {
                    ix1Var = (ix1) rp1Var;
                    int i43 = ix1Var.Y;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        ix1Var.Y = i43 - Integer.MIN_VALUE;
                    } else {
                        ix1Var = new ix1(this, rp1Var);
                    }
                } else {
                    ix1Var = new ix1(this, rp1Var);
                }
                Object obj21 = ix1Var.X;
                int i44 = ix1Var.Y;
                if (i44 == 0) {
                    fy9.e(obj21);
                    uv1 uv1Var21 = new uv1(u13Var, sy1Var, 20);
                    ix1Var.Y = 1;
                    return t13Var.a(uv1Var21, ix1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i44 == 1) {
                    fy9.e(obj21);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 21:
                if (rp1Var instanceof kx1) {
                    kx1Var = (kx1) rp1Var;
                    int i45 = kx1Var.Y;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        kx1Var.Y = i45 - Integer.MIN_VALUE;
                    } else {
                        kx1Var = new kx1(this, rp1Var);
                    }
                } else {
                    kx1Var = new kx1(this, rp1Var);
                }
                Object obj22 = kx1Var.X;
                int i46 = kx1Var.Y;
                if (i46 == 0) {
                    fy9.e(obj22);
                    uv1 uv1Var22 = new uv1(u13Var, sy1Var, 21);
                    kx1Var.Y = 1;
                    return t13Var.a(uv1Var22, kx1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i46 == 1) {
                    fy9.e(obj22);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 22:
                if (rp1Var instanceof mx1) {
                    mx1Var = (mx1) rp1Var;
                    int i47 = mx1Var.Y;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        mx1Var.Y = i47 - Integer.MIN_VALUE;
                    } else {
                        mx1Var = new mx1(this, rp1Var);
                    }
                } else {
                    mx1Var = new mx1(this, rp1Var);
                }
                Object obj23 = mx1Var.X;
                int i48 = mx1Var.Y;
                if (i48 == 0) {
                    fy9.e(obj23);
                    uv1 uv1Var23 = new uv1(u13Var, sy1Var, 22);
                    mx1Var.Y = 1;
                    return t13Var.a(uv1Var23, mx1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i48 == 1) {
                    fy9.e(obj23);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                if (rp1Var instanceof ox1) {
                    ox1Var = (ox1) rp1Var;
                    int i49 = ox1Var.Y;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        ox1Var.Y = i49 - Integer.MIN_VALUE;
                    } else {
                        ox1Var = new ox1(this, rp1Var);
                    }
                } else {
                    ox1Var = new ox1(this, rp1Var);
                }
                Object obj24 = ox1Var.X;
                int i50 = ox1Var.Y;
                if (i50 == 0) {
                    fy9.e(obj24);
                    uv1 uv1Var24 = new uv1(u13Var, sy1Var, 23);
                    ox1Var.Y = 1;
                    return t13Var.a(uv1Var24, ox1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i50 == 1) {
                    fy9.e(obj24);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 24:
                if (rp1Var instanceof qx1) {
                    qx1Var = (qx1) rp1Var;
                    int i51 = qx1Var.Y;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        qx1Var.Y = i51 - Integer.MIN_VALUE;
                    } else {
                        qx1Var = new qx1(this, rp1Var);
                    }
                } else {
                    qx1Var = new qx1(this, rp1Var);
                }
                Object obj25 = qx1Var.X;
                int i52 = qx1Var.Y;
                if (i52 == 0) {
                    fy9.e(obj25);
                    uv1 uv1Var25 = new uv1(u13Var, sy1Var, 24);
                    qx1Var.Y = 1;
                    return t13Var.a(uv1Var25, qx1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i52 == 1) {
                    fy9.e(obj25);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (rp1Var instanceof sx1) {
                    sx1Var = (sx1) rp1Var;
                    int i53 = sx1Var.Y;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        sx1Var.Y = i53 - Integer.MIN_VALUE;
                    } else {
                        sx1Var = new sx1(this, rp1Var);
                    }
                } else {
                    sx1Var = new sx1(this, rp1Var);
                }
                Object obj26 = sx1Var.X;
                int i54 = sx1Var.Y;
                if (i54 == 0) {
                    fy9.e(obj26);
                    uv1 uv1Var26 = new uv1(u13Var, sy1Var, 25);
                    sx1Var.Y = 1;
                    return t13Var.a(uv1Var26, sx1Var) == hr1Var ? hr1Var : mm7Var;
                }
                if (i54 == 1) {
                    fy9.e(obj26);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
