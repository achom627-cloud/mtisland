package defpackage;

import android.graphics.ImageDecoder;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h40 {
    public final /* synthetic */ int a = 1;
    public final sd5 b;
    public final el6 c;
    public final Object d;
    public final Object e;

    public h40(ht3 ht3Var, sd5 sd5Var, el6 el6Var, xw2 xw2Var) {
        this.d = ht3Var;
        this.b = sd5Var;
        this.c = el6Var;
        this.e = xw2Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    public final Object a(sp1 sp1Var) {
        g40 g40Var;
        el6 el6Var;
        o8 o8Var;
        f07 f07Var;
        int i = this.a;
        el6 el6Var2 = this.c;
        hr1 hr1Var = hr1.U;
        rp1 rp1Var = null;
        switch (i) {
            case 0:
                if (sp1Var instanceof g40) {
                    g40Var = (g40) sp1Var;
                    int i2 = g40Var.a0;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        g40Var.a0 = i2 - Integer.MIN_VALUE;
                    } else {
                        g40Var = new g40(this, sp1Var);
                    }
                } else {
                    g40Var = new g40(this, sp1Var);
                }
                Object objG = g40Var.Y;
                int i3 = g40Var.a0;
                try {
                    try {
                        if (i3 == 0) {
                            fy9.e(objG);
                            g40Var.X = el6Var2;
                            g40Var.a0 = 1;
                            if (el6Var2.a(g40Var) == hr1Var) {
                                return hr1Var;
                            }
                        } else {
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                el6Var = g40Var.X;
                                try {
                                    fy9.e(objG);
                                    s82 s82Var = (s82) objG;
                                    el6Var.c();
                                    return s82Var;
                                } catch (Throwable th) {
                                    th = th;
                                    el6Var.c();
                                    throw th;
                                }
                            }
                            el6Var2 = g40Var.X;
                            fy9.e(objG);
                        }
                        objG = t7a.g(gr2.U, new bb1(o8Var, rp1Var, 16), g40Var);
                        if (objG == hr1Var) {
                            return hr1Var;
                        }
                        el6Var = el6Var2;
                        s82 s82Var2 = (s82) objG;
                        el6Var.c();
                        return s82Var2;
                    } catch (Throwable th2) {
                        th = th2;
                        el6Var = el6Var2;
                        el6Var.c();
                        throw th;
                    }
                    o8Var = new o8(8, this);
                    g40Var.X = el6Var2;
                    g40Var.a0 = 2;
                } catch (Throwable th3) {
                    th = th3;
                }
                break;
            default:
                if (sp1Var instanceof f07) {
                    f07Var = (f07) sp1Var;
                    int i4 = f07Var.a0;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        f07Var.a0 = i4 - Integer.MIN_VALUE;
                    } else {
                        f07Var = new f07(this, sp1Var);
                    }
                } else {
                    f07Var = new f07(this, sp1Var);
                }
                Object obj = f07Var.Y;
                int i5 = f07Var.a0;
                if (i5 == 0) {
                    fy9.e(obj);
                    f07Var.X = el6Var2;
                    f07Var.a0 = 1;
                    if (el6Var2.a(f07Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    el6Var2 = f07Var.X;
                    fy9.e(obj);
                }
                try {
                    AutoCloseable autoCloseable = (AutoCloseable) this.e;
                    try {
                        f26 f26Var = new f26();
                        s82 s82Var3 = new s82(new j40(ImageDecoder.decodeBitmap((ImageDecoder.Source) this.d, new g07(this, f26Var))), f26Var.U);
                        q4a.c(autoCloseable, null);
                        el6Var2.c();
                        return s82Var3;
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            q4a.c(autoCloseable, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    el6Var2.c();
                    throw th6;
                }
        }
    }

    public h40(ImageDecoder.Source source, AutoCloseable autoCloseable, sd5 sd5Var, el6 el6Var) {
        this.d = source;
        this.e = autoCloseable;
        this.b = sd5Var;
        this.c = el6Var;
    }
}
