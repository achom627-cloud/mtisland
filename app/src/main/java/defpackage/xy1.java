package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xy1 {
    public final /* synthetic */ cz4 a;
    public final /* synthetic */ f26 b;
    public final /* synthetic */ j26 c;
    public final /* synthetic */ nz1 d;

    public xy1(cz4 cz4Var, f26 f26Var, j26 j26Var, nz1 nz1Var) {
        this.a = cz4Var;
        this.b = f26Var;
        this.c = j26Var;
        this.d = nz1Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x004e, B:35:0x00a8, B:37:0x00b0), top: B:52:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(gf gfVar, sp1 sp1Var) throws Throwable {
        wy1 wy1Var;
        cz4 cz4Var;
        f26 f26Var;
        j26 j26Var;
        nz1 nz1Var;
        n93 n93Var;
        cz4 cz4Var2;
        cz4 cz4Var3;
        j26 j26Var2;
        Object obj;
        if (sp1Var instanceof wy1) {
            wy1Var = (wy1) sp1Var;
            int i = wy1Var.e0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wy1Var.e0 = i - Integer.MIN_VALUE;
            } else {
                wy1Var = new wy1(this, sp1Var);
            }
        } else {
            wy1Var = new wy1(this, sp1Var);
        }
        Object obj2 = wy1Var.c0;
        int i2 = wy1Var.e0;
        hr1 hr1Var = hr1.U;
        try {
            if (i2 == 0) {
                fy9.e(obj2);
                wy1Var.X = gfVar;
                cz4Var = this.a;
                wy1Var.Y = cz4Var;
                f26Var = this.b;
                wy1Var.Z = f26Var;
                j26Var = this.c;
                wy1Var.a0 = j26Var;
                nz1Var = this.d;
                wy1Var.b0 = nz1Var;
                wy1Var.e0 = 1;
                n93Var = gfVar;
                if (cz4Var.h(wy1Var) != hr1Var) {
                }
                return hr1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = wy1Var.Z;
                    j26Var2 = (j26) wy1Var.Y;
                    cz4Var2 = (cz4) wy1Var.X;
                    try {
                        fy9.e(obj2);
                        j26Var2.U = obj;
                        Object obj3 = j26Var2.U;
                        cz4Var2.g(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        cz4Var2.g(null);
                        throw th;
                    }
                }
                nz1Var = (nz1) wy1Var.Z;
                j26Var2 = (j26) wy1Var.Y;
                cz4Var3 = (cz4) wy1Var.X;
                try {
                    fy9.e(obj2);
                    if (!oz3.d(obj2, j26Var2.U)) {
                        wy1Var.X = cz4Var3;
                        wy1Var.Y = j26Var2;
                        wy1Var.Z = obj2;
                        wy1Var.e0 = 3;
                        if (nz1Var.i(obj2, false, wy1Var) != hr1Var) {
                            obj = obj2;
                            cz4Var2 = cz4Var3;
                            j26Var2.U = obj;
                        }
                        return hr1Var;
                    }
                    cz4Var2 = cz4Var3;
                    Object obj4 = j26Var2.U;
                    cz4Var2.g(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    cz4Var2 = cz4Var3;
                    cz4Var2.g(null);
                    throw th;
                }
            }
            nz1Var = wy1Var.b0;
            j26 j26Var3 = wy1Var.a0;
            f26Var = (f26) wy1Var.Z;
            cz4 cz4Var4 = (cz4) wy1Var.Y;
            n93 n93Var2 = (n93) wy1Var.X;
            fy9.e(obj2);
            j26Var = j26Var3;
            n93Var = n93Var2;
            cz4Var = cz4Var4;
            if (f26Var.U) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = j26Var.U;
            wy1Var.X = cz4Var;
            wy1Var.Y = j26Var;
            wy1Var.Z = nz1Var;
            wy1Var.a0 = null;
            wy1Var.b0 = null;
            wy1Var.e0 = 2;
            Object objK = n93Var.k(obj5, wy1Var);
            if (objK != hr1Var) {
                cz4Var3 = cz4Var;
                obj2 = objK;
                j26Var2 = j26Var;
                if (!oz3.d(obj2, j26Var2.U)) {
                    wy1Var.X = cz4Var3;
                    wy1Var.Y = j26Var2;
                    wy1Var.Z = obj2;
                    wy1Var.e0 = 3;
                    if (nz1Var.i(obj2, false, wy1Var) != hr1Var) {
                        obj = obj2;
                        cz4Var2 = cz4Var3;
                        j26Var2.U = obj;
                    }
                } else {
                    cz4Var2 = cz4Var3;
                }
                Object obj6 = j26Var2.U;
                cz4Var2.g(null);
                return obj6;
            }
            return hr1Var;
        } catch (Throwable th3) {
            th = th3;
            cz4Var2 = cz4Var;
            cz4Var2.g(null);
            throw th;
        }
    }
}
