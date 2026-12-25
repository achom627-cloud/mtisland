package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iz1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public boolean a0;
    public /* synthetic */ Object b0;
    public int c0;
    public Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iz1(nz1 nz1Var, int i, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.b0 = nz1Var;
        this.c0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((iz1) v((rp1) obj2, bool)).x(mm7Var);
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((iz1) v((rp1) obj2, bool2)).x(mm7Var);
            default:
                return ((iz1) v((rp1) obj2, (k92) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                iz1 iz1Var = new iz1((nz1) this.b0, this.c0, rp1Var, 0);
                iz1Var.a0 = ((Boolean) obj).booleanValue();
                return iz1Var;
            case 1:
                iz1 iz1Var2 = new iz1((nz1) this.b0, this.c0, rp1Var, 1);
                iz1Var2.a0 = ((Boolean) obj).booleanValue();
                return iz1Var2;
            default:
                iz1 iz1Var3 = new iz1(2, rp1Var);
                iz1Var3.b0 = obj;
                return iz1Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:52:0x010a  */
    /* JADX WARN: Code duplicated, block: B:74:0x017f  */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x010a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        int iIntValue;
        Throwable th;
        boolean z;
        mz6 yz5Var;
        ?? r1;
        ?? r2;
        boolean z2;
        int iIntValue2;
        Object obj2;
        boolean zBooleanValue;
        int i;
        k92 k92VarD;
        k92 k92Var;
        String str;
        Throwable cc1Var;
        eg4 eg4Var;
        int i2 = this.Y;
        hr1 hr1Var = hr1.U;
        switch (i2) {
            case 0:
                nz1 nz1Var = (nz1) this.b0;
                ?? r3 = this.Z;
                try {
                    if (r3 == 0) {
                        fy9.e(obj);
                        boolean z3 = this.a0;
                        this.a0 = z3;
                        this.Z = 1;
                        obj = nz1.f(nz1Var, z3, this);
                        r3 = z3;
                        if (obj == hr1Var) {
                            return hr1Var;
                        }
                    } else {
                        if (r3 != 1) {
                            if (r3 != 2) {
                                ev2.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z = this.a0;
                            th = (Throwable) this.d0;
                            fy9.e(obj);
                            iIntValue = ((Number) obj).intValue();
                            r2 = z;
                            yz5Var = new yz5(th, iIntValue);
                            r1 = r2;
                            return new ch5(yz5Var, Boolean.valueOf((boolean) r1));
                        }
                        boolean z4 = this.a0;
                        fy9.e(obj);
                        r3 = z4;
                    }
                    yz5Var = (mz6) obj;
                    r1 = r3;
                    break;
                } catch (Throwable th2) {
                    if (r3 != 0) {
                        ys6 ys6VarG = nz1Var.g();
                        this.d0 = th2;
                        this.a0 = r3;
                        this.Z = 2;
                        Integer numA = ys6VarG.a();
                        if (numA != hr1Var) {
                            obj = numA;
                            th = th2;
                            z = r3 == true ? 1 : 0;
                        }
                        return hr1Var;
                    }
                    iIntValue = this.c0;
                    th = th2;
                    r2 = r3;
                }
                return new ch5(yz5Var, Boolean.valueOf((boolean) r1));
            case 1:
                nz1 nz1Var2 = (nz1) this.b0;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    z2 = this.a0;
                    this.a0 = z2;
                    this.Z = 1;
                    obj = nz1Var2.h(this);
                    if (obj != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i3 == 1) {
                    z2 = this.a0;
                    fy9.e(obj);
                } else {
                    if (i3 != 2) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = this.d0;
                    fy9.e(obj);
                }
                iIntValue2 = ((Number) obj).intValue();
                return new iv1(obj2, obj2 != null ? obj2.hashCode() : 0, iIntValue2);
                if (z2) {
                    ys6 ys6VarG2 = nz1Var2.g();
                    this.d0 = obj;
                    this.Z = 2;
                    Integer numA2 = ys6VarG2.a();
                    if (numA2 != hr1Var) {
                        Object obj3 = obj;
                        obj = numA2;
                        obj2 = obj3;
                        iIntValue2 = ((Number) obj).intValue();
                    }
                    return hr1Var;
                }
                Object obj4 = obj;
                iIntValue2 = this.c0;
                obj2 = obj4;
                return new iv1(obj2, obj2 != null ? obj2.hashCode() : 0, iIntValue2);
            default:
                k92 k92Var2 = (k92) this.b0;
                int i4 = this.c0;
                mm7 mm7Var = mm7.a;
                try {
                    if (i4 == 0) {
                        fy9.e(obj);
                        zBooleanValue = ((Boolean) k92Var2.y().getAttributes().b(zm3.c)).booleanValue();
                        if (zBooleanValue) {
                            int i5 = k92Var2.c().U;
                            en3 en3VarY = k92Var2.y();
                            if (i5 >= 300) {
                                wl1 attributes = en3VarY.getAttributes();
                                pu puVar = ba2.a;
                                attributes.getClass();
                                puVar.getClass();
                                if (!attributes.c().containsKey(puVar)) {
                                    this.b0 = k92Var2;
                                    this.a0 = zBooleanValue;
                                    this.Z = i5;
                                    this.c0 = 1;
                                    Object objB = tz9.b(en3VarY, this);
                                    if (objB != hr1Var) {
                                        i = i5;
                                        obj = objB;
                                    }
                                    return hr1Var;
                                }
                            }
                        } else {
                            eg4 eg4Var2 = ba2.b;
                            if (dba.a(eg4Var2)) {
                                eg4Var2.f("Skipping default response validation for " + k92Var2.y().c().T());
                            }
                        }
                        return mm7Var;
                    }
                    if (i4 != 1) {
                        if (i4 != 2) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i = this.Z;
                        k92Var = (k92) this.d0;
                        try {
                            fy9.e(obj);
                            str = (String) obj;
                            break;
                        } catch (eg7 unused) {
                            str = "<body failed decoding>";
                        }
                        if (300 > i && i < 400) {
                            cc1Var = new kc1(k92Var, str, 1);
                        } else if (400 > i && i < 500) {
                            cc1Var = new kc1(k92Var, str, 0);
                        } else if (500 <= i || i >= 600) {
                            cc1Var = new cc1(k92Var, str);
                        } else {
                            cc1Var = new kc1(k92Var, str, 2);
                        }
                        eg4Var = ba2.b;
                        if (dba.a(eg4Var)) {
                            throw cc1Var;
                        }
                        eg4Var.c("Default response validation for " + k92Var2.y().c().T() + " failed with exception", cc1Var);
                        throw cc1Var;
                    }
                    i = this.Z;
                    zBooleanValue = this.a0;
                    fy9.e(obj);
                    this.b0 = k92Var2;
                    this.d0 = k92VarD;
                    this.a0 = zBooleanValue;
                    this.Z = i;
                    this.c0 = 2;
                    Object objD = o4a.d(k92VarD, fa1.a, this);
                    if (objD != hr1Var) {
                        obj = objD;
                        k92Var = k92VarD;
                        str = (String) obj;
                        if (300 > i) {
                            if (400 > i) {
                                if (500 <= i) {
                                    cc1Var = new cc1(k92Var, str);
                                } else {
                                    cc1Var = new cc1(k92Var, str);
                                }
                            } else if (500 <= i) {
                                cc1Var = new cc1(k92Var, str);
                            } else {
                                cc1Var = new cc1(k92Var, str);
                            }
                        } else if (400 > i) {
                            if (500 <= i) {
                                cc1Var = new cc1(k92Var, str);
                            } else {
                                cc1Var = new cc1(k92Var, str);
                            }
                        } else if (500 <= i) {
                            cc1Var = new cc1(k92Var, str);
                        } else {
                            cc1Var = new cc1(k92Var, str);
                        }
                        eg4Var = ba2.b;
                        if (dba.a(eg4Var)) {
                            throw cc1Var;
                        }
                        eg4Var.c("Default response validation for " + k92Var2.y().c().T() + " failed with exception", cc1Var);
                        throw cc1Var;
                    }
                    return hr1Var;
                } catch (eg7 unused2) {
                    k92Var = k92VarD;
                    str = "<body failed decoding>";
                }
                en3 en3Var = (en3) obj;
                en3Var.getAttributes().e(ba2.a, mm7Var);
                k92VarD = en3Var.d();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iz1(int i, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = 2;
    }
}
