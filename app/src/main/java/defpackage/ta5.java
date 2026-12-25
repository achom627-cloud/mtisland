package defpackage;

import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ta5 extends ma5 implements m08 {
    /* JADX WARN: Code duplicated, block: B:72:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.m08
    public final Object b(rp1 rp1Var, Object obj) throws Exception {
        sa5 sa5Var;
        d34 d34VarQ;
        d34 d34Var;
        Throwable th;
        i06 i06Var;
        d34 d34Var2;
        Throwable th2;
        if (rp1Var instanceof sa5) {
            sa5Var = (sa5) rp1Var;
            int i = sa5Var.c0;
            if ((i & Integer.MIN_VALUE) != 0) {
                sa5Var.c0 = i - Integer.MIN_VALUE;
            } else {
                sa5Var = new sa5(this, (sp1) rp1Var);
            }
        } else {
            sa5Var = new sa5(this, (sp1) rp1Var);
        }
        Object obj2 = sa5Var.a0;
        int i2 = sa5Var.c0;
        mm7 mm7Var = mm7.a;
        aj5 aj5Var = this.b;
        Throwable th3 = null;
        try {
            if (i2 == 0) {
                fy9.e(obj2);
                if (((AtomicBoolean) this.d.V).get()) {
                    ev2.r("This scope has already been closed.");
                    return null;
                }
                tz2 tz2Var = this.a;
                tz2Var.getClass();
                aj5Var.getClass();
                d34VarQ = tz2Var.Q(aj5Var);
                try {
                    i06 i06Var2 = new i06(d34.g(d34VarQ));
                    try {
                        zm4 zm4Var = this.c;
                        sa5Var.X = d34VarQ;
                        sa5Var.Y = d34VarQ;
                        sa5Var.Z = i06Var2;
                        sa5Var.c0 = 1;
                        ((yl6) zm4Var.U).f(obj, new h06(i06Var2));
                        hr1 hr1Var = hr1.U;
                        if (mm7Var == hr1Var) {
                            return hr1Var;
                        }
                        d34Var2 = d34VarQ;
                        d34Var = d34Var2;
                        i06Var = i06Var2;
                    } catch (Throwable th4) {
                        d34Var = d34VarQ;
                        th = th4;
                        i06Var = i06Var2;
                        if (i06Var != null) {
                            i06Var.close();
                        }
                        th2 = th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    if (d34VarQ != null) {
                        d34VarQ.close();
                    }
                    th3 = th;
                }
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i06Var = sa5Var.Z;
                d34Var2 = sa5Var.Y;
                d34Var = sa5Var.X;
                try {
                    fy9.e(obj2);
                } catch (Throwable th6) {
                    th = th6;
                    if (i06Var != null) {
                        try {
                            i06Var.close();
                        } catch (Throwable th7) {
                            try {
                                fv9.a(th, th7);
                            } catch (Throwable th8) {
                                th = th8;
                                d34VarQ = d34Var;
                                if (d34VarQ != null) {
                                    try {
                                        d34VarQ.close();
                                    } catch (Throwable th9) {
                                        fv9.a(th, th9);
                                    }
                                }
                                th3 = th;
                            }
                        }
                    }
                    th2 = th;
                }
            }
            d34Var2.flush();
            if (i06Var != null) {
                try {
                    i06Var.close();
                } catch (Throwable th10) {
                    th2 = th10;
                }
            }
            th2 = null;
            d34VarQ = d34Var;
            if (th2 != null) {
                throw th2;
            }
            if (d34VarQ != null) {
                try {
                    d34VarQ.close();
                } catch (Throwable th11) {
                    th3 = th11;
                }
            }
            if (th3 == null) {
                return mm7Var;
            }
            throw th3;
        } catch (Exception e) {
            if (e instanceof FileNotFoundException) {
                throw zb9.b(String.valueOf(aj5Var.c()), (FileNotFoundException) e);
            }
            throw e;
        }
    }
}
