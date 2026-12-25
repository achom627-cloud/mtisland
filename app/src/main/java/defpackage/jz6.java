package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jz6 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ f26 V;
    public final /* synthetic */ u13 W;

    public /* synthetic */ jz6(f26 f26Var, u13 u13Var, int i) {
        this.U = i;
        this.V = f26Var;
        this.W = u13Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(int i, rp1 rp1Var) {
        iz6 iz6Var;
        if (rp1Var instanceof iz6) {
            iz6Var = (iz6) rp1Var;
            int i2 = iz6Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iz6Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                iz6Var = new iz6(this, rp1Var);
            }
        } else {
            iz6Var = new iz6(this, rp1Var);
        }
        Object obj = iz6Var.X;
        int i3 = iz6Var.Z;
        mm7 mm7Var = mm7.a;
        if (i3 != 0) {
            if (i3 == 1) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        if (i > 0) {
            f26 f26Var = this.V;
            if (!f26Var.U) {
                f26Var.U = true;
                iz6Var.Z = 1;
                Object objB = this.W.b(iq6.U, iz6Var);
                hr1 hr1Var = hr1.U;
                if (objB == hr1Var) {
                    return hr1Var;
                }
            }
        }
        return mm7Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0038 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        Object objB;
        switch (this.U) {
            case 0:
                return a(((Number) obj).intValue(), rp1Var);
            default:
                ah2 ah2Var = (ah2) obj;
                Object[] objArr = {wg2.class, xg2.class};
                hr1 hr1Var = hr1.U;
                u13 u13Var = this.W;
                mm7 mm7Var = mm7.a;
                if (ah2Var == null) {
                    objB = u13Var.b(ah2Var, rp1Var);
                    if (objB != hr1Var) {
                        return mm7Var;
                    }
                } else {
                    for (int i = 0; i < 2; i++) {
                        Object obj2 = objArr[i];
                        if (obj2 instanceof Class) {
                            if (((Class) obj2).isInstance(ah2Var)) {
                                if (i == 0) {
                                    this.V.U = true;
                                    return mm7Var;
                                }
                                if (i != 1) {
                                    objB = u13Var.b(ah2Var, rp1Var);
                                    if (objB != hr1Var) {
                                        return mm7Var;
                                    }
                                } else {
                                    objB = u13Var.b(ah2Var, rp1Var);
                                    if (objB != hr1Var) {
                                        return mm7Var;
                                    }
                                }
                            }
                        } else if (obj2.equals(ah2Var)) {
                            if (i == 0) {
                                this.V.U = true;
                                return mm7Var;
                            }
                            if (i != 1) {
                                objB = u13Var.b(ah2Var, rp1Var);
                                if (objB != hr1Var) {
                                    return mm7Var;
                                }
                            } else {
                                objB = u13Var.b(ah2Var, rp1Var);
                                if (objB != hr1Var) {
                                    return mm7Var;
                                }
                            }
                        }
                    }
                    if (i == 0) {
                        this.V.U = true;
                        return mm7Var;
                    }
                    if (i != 1) {
                        objB = u13Var.b(ah2Var, rp1Var);
                        if (objB != hr1Var) {
                            return mm7Var;
                        }
                    } else {
                        objB = u13Var.b(ah2Var, rp1Var);
                        if (objB != hr1Var) {
                            return mm7Var;
                        }
                    }
                }
                return objB;
        }
    }
}
