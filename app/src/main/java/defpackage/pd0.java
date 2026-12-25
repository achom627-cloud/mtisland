package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pd0 {
    public final z95 a;

    public /* synthetic */ pd0(z95 z95Var) {
        this.a = z95Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object a(z95 z95Var, j35 j35Var, n93 n93Var, sp1 sp1Var) {
        od0 od0Var;
        n93 n93Var2;
        Closeable closeable;
        Throwable th;
        Closeable closeable2;
        if (sp1Var instanceof od0) {
            od0Var = (od0) sp1Var;
            int i = od0Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                od0Var.a0 = i - Integer.MIN_VALUE;
            } else {
                od0Var = new od0(sp1Var);
            }
        } else {
            od0Var = new od0(sp1Var);
        }
        Object objH = od0Var.Z;
        int i2 = od0Var.a0;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(objH);
            od0Var.X = n93Var;
            od0Var.Y = z95Var;
            od0Var.a0 = 1;
            objH = f9a.h(j35Var, od0Var);
            if (objH != hr1Var) {
            }
            return hr1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable2 = (Closeable) od0Var.Y;
                try {
                    fy9.e(objH);
                    ip8.a(closeable2, null);
                    return objH;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        ip8.a(closeable2, th);
                        throw th3;
                    }
                }
            }
            n93Var2 = od0Var.X;
            fy9.e(objH);
            closeable = (Closeable) objH;
            try {
                k35 k35VarG = f9a.g((w56) closeable);
                od0Var.X = null;
                od0Var.Y = closeable;
                od0Var.a0 = 3;
                objH = n93Var2.k(k35VarG, od0Var);
                if (objH != hr1Var) {
                    closeable2 = closeable;
                    ip8.a(closeable2, null);
                    return objH;
                }
                return hr1Var;
            } catch (Throwable th4) {
                th = th4;
                closeable2 = closeable;
                throw th;
            }
        }
        z95Var = (z95) od0Var.Y;
        n93Var = od0Var.X;
        fy9.e(objH);
        l46 l46Var = (l46) objH;
        z95Var.getClass();
        l46Var.getClass();
        o06 o06Var = new o06(z95Var, l46Var, false);
        od0Var.X = n93Var;
        od0Var.Y = null;
        od0Var.a0 = 2;
        wl0 wl0Var = new wl0(1, o6a.c(od0Var));
        wl0Var.x();
        wl0Var.z(new ne0(o06Var, 0));
        o06Var.e(new q30(wl0Var));
        objH = wl0Var.v();
        if (objH != hr1Var) {
            n93Var2 = n93Var;
            closeable = (Closeable) objH;
            k35 k35VarG2 = f9a.g((w56) closeable);
            od0Var.X = null;
            od0Var.Y = closeable;
            od0Var.a0 = 3;
            objH = n93Var2.k(k35VarG2, od0Var);
            if (objH != hr1Var) {
                closeable2 = closeable;
                ip8.a(closeable2, null);
                return objH;
            }
        }
        return hr1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pd0) {
            return oz3.d(this.a, ((pd0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CallFactoryNetworkClient(callFactory=" + this.a + ")";
    }
}
