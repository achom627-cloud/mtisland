package defpackage;

import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ma5 implements zz5 {
    public final tz2 a;
    public final aj5 b;
    public final zm4 c;
    public final i86 d;

    public ma5(tz2 tz2Var, aj5 aj5Var, zm4 zm4Var) {
        tz2Var.getClass();
        aj5Var.getClass();
        this.a = tz2Var;
        this.b = aj5Var;
        this.c = zm4Var;
        this.d = new i86(9);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x00e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f4 A[Catch: Exception -> 0x00f5, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x00f5, blocks: (B:76:0x00f4, B:52:0x00b0), top: B:109:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:83:0x010d  */
    /* JADX WARN: Code duplicated, block: B:94:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v23, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v29, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v34, types: [java.lang.Throwable] */
    public static Object f(ma5 ma5Var, sp1 sp1Var) throws Exception {
        la5 la5Var;
        ma5 ma5Var2;
        k06 k06Var;
        Throwable th;
        Throwable th2;
        tz2 tz2Var;
        yl6 yl6Var;
        aj5 aj5Var;
        k06 k06VarH;
        ma5 ma5Var3;
        k06 k06Var2;
        ?? th3;
        Object objI;
        if (sp1Var instanceof la5) {
            la5Var = (la5) sp1Var;
            int i = la5Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                la5Var.b0 = i - Integer.MIN_VALUE;
            } else {
                la5Var = new la5(ma5Var, sp1Var);
            }
        } else {
            la5Var = new la5(ma5Var, sp1Var);
        }
        Object obj = la5Var.Z;
        int i2 = la5Var.b0;
        Object th4 = null;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(obj);
            if (((AtomicBoolean) ma5Var.d.V).get()) {
                ev2.r("This scope has already been closed.");
                return null;
            }
            try {
                k06 k06VarH2 = f79.h(ma5Var.a.T(ma5Var.b));
                try {
                    zm4 zm4Var = ma5Var.c;
                    la5Var.X = ma5Var;
                    la5Var.Y = k06VarH2;
                    la5Var.b0 = 1;
                    Object objI2 = ((yl6) zm4Var.U).i(new j06(k06VarH2));
                    if (objI2 != hr1Var) {
                        ma5Var2 = ma5Var;
                        k06Var = k06VarH2;
                        obj = objI2;
                        if (k06Var != null) {
                            k06Var.close();
                        }
                        th2 = null;
                    }
                    return hr1Var;
                } catch (Throwable th5) {
                    ma5Var2 = ma5Var;
                    k06Var = k06VarH2;
                    th = th5;
                    if (k06Var != null) {
                        k06Var.close();
                    }
                    th2 = th;
                    obj = null;
                }
            } catch (FileNotFoundException unused) {
                tz2Var = ma5Var.a;
                yl6Var = (yl6) ma5Var.c.U;
                aj5Var = ma5Var.b;
                if (tz2Var.z(aj5Var)) {
                    return yl6Var.g();
                }
                k06VarH = f79.h(ma5Var.a.T(aj5Var));
                la5Var.X = ma5Var;
                la5Var.Y = k06VarH;
                la5Var.b0 = 2;
                objI = yl6Var.i(new j06(k06VarH));
                if (objI != hr1Var) {
                    ma5Var3 = ma5Var;
                    k06Var2 = k06VarH;
                    obj = objI;
                    if (k06Var2 != null) {
                        k06Var2.close();
                    }
                    Object obj2 = th4;
                    th4 = obj;
                    th3 = obj2;
                    ma5Var = ma5Var3;
                    if (th3 == 0) {
                        return th4;
                    }
                    throw th3;
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k06Var2 = la5Var.Y;
                ma5Var3 = la5Var.X;
                try {
                    fy9.e(obj);
                    if (k06Var2 != null) {
                        try {
                            k06Var2.close();
                        } catch (Throwable th6) {
                            th4 = th6;
                        }
                    }
                    Object obj3 = th4;
                    th4 = obj;
                    th3 = obj3;
                } catch (Throwable th7) {
                    th3 = th7;
                    if (k06Var2 != null) {
                        try {
                            k06Var2.close();
                        } catch (Throwable th8) {
                            try {
                                fv9.a(th3, th8);
                            } catch (Exception e) {
                                e = e;
                                if (e instanceof FileNotFoundException) {
                                    throw zb9.b(String.valueOf(ma5Var3.b.c()), (FileNotFoundException) e);
                                }
                                throw e;
                            }
                        }
                    }
                }
                ma5Var = ma5Var3;
                if (th3 == 0) {
                    return th4;
                }
                throw th3;
            }
            k06Var = la5Var.Y;
            ma5Var2 = la5Var.X;
            try {
                fy9.e(obj);
                if (k06Var != null) {
                    try {
                        k06Var.close();
                    } catch (Throwable th9) {
                        th2 = th9;
                    }
                }
                th2 = null;
            } catch (Throwable th10) {
                th = th10;
                if (k06Var != null) {
                    try {
                        try {
                            k06Var.close();
                        } catch (Throwable th11) {
                            fv9.a(th, th11);
                        }
                    } catch (FileNotFoundException unused2) {
                        ma5Var = ma5Var2;
                        tz2Var = ma5Var.a;
                        yl6Var = (yl6) ma5Var.c.U;
                        aj5Var = ma5Var.b;
                        if (tz2Var.z(aj5Var)) {
                            return yl6Var.g();
                        }
                        try {
                            k06VarH = f79.h(ma5Var.a.T(aj5Var));
                            try {
                                la5Var.X = ma5Var;
                                la5Var.Y = k06VarH;
                                la5Var.b0 = 2;
                                objI = yl6Var.i(new j06(k06VarH));
                                if (objI != hr1Var) {
                                    ma5Var3 = ma5Var;
                                    k06Var2 = k06VarH;
                                    obj = objI;
                                    if (k06Var2 != null) {
                                        k06Var2.close();
                                    }
                                    Object obj4 = th4;
                                    th4 = obj;
                                    th3 = obj4;
                                    ma5Var = ma5Var3;
                                    if (th3 == 0) {
                                        return th4;
                                    }
                                    throw th3;
                                }
                                return hr1Var;
                            } catch (Throwable th12) {
                                ma5Var3 = ma5Var;
                                k06Var2 = k06VarH;
                                th3 = th12;
                                if (k06Var2 != null) {
                                    k06Var2.close();
                                }
                            }
                        } catch (Exception e2) {
                            ma5Var3 = ma5Var;
                            e = e2;
                            if (e instanceof FileNotFoundException) {
                                throw zb9.b(String.valueOf(ma5Var3.b.c()), (FileNotFoundException) e);
                            }
                            throw e;
                        }
                    }
                }
                th2 = th;
                obj = null;
            }
        }
        if (th2 == null) {
            return obj;
        }
        throw th2;
    }

    @Override // defpackage.yd1
    public final void close() {
        ((AtomicBoolean) this.d.V).set(true);
    }

    @Override // defpackage.zz5
    public final Object d(az1 az1Var) {
        return f(this, az1Var);
    }
}
