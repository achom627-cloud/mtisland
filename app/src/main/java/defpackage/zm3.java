package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zm3 {
    public static final eg4 a = m54.a("io.ktor.client.plugins.HttpCallValidator");
    public static final ic1 b = new ic1("HttpResponseValidator", um3.b0, new sd2(29));
    public static final pu c;

    static {
        sj7 sj7VarC;
        pb1 pb1VarA = m26.a(Boolean.class);
        try {
            sj7VarC = m26.c(Boolean.TYPE);
        } catch (Throwable unused) {
            sj7VarC = null;
        }
        c = new pu("ExpectSuccessAttributeKey", new pj7(pb1VarA, false, sj7VarC));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(List list, Throwable th, mo3 mo3Var, sp1 sp1Var) {
        wm3 wm3Var;
        Iterator it;
        if (sp1Var instanceof wm3) {
            wm3Var = (wm3) sp1Var;
            int i = wm3Var.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                wm3Var.Y = i - Integer.MIN_VALUE;
            } else {
                wm3Var = new wm3(sp1Var);
            }
        } else {
            wm3Var = new wm3(sp1Var);
        }
        Object obj = wm3Var.X;
        int i2 = wm3Var.Y;
        if (i2 == 0) {
            fy9.e(obj);
            eg4 eg4Var = a;
            if (dba.a(eg4Var)) {
                eg4Var.c("Processing exception " + m26.a(th.getClass()) + " for request " + mo3Var.T(), th);
            }
            it = list.iterator();
        } else if (i2 != 1 && i2 != 2) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return;
        } else {
            fy9.e(obj);
            it = null;
        }
        if (it.hasNext()) {
            if (it.next() == null) {
                ev2.m();
            } else {
                e83.s();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(List list, k92 k92Var, sp1 sp1Var) {
        xm3 xm3Var;
        Iterator it;
        int i;
        k92 k92Var2;
        if (sp1Var instanceof xm3) {
            xm3Var = (xm3) sp1Var;
            int i2 = xm3Var.b0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xm3Var.b0 = i2 - Integer.MIN_VALUE;
            } else {
                xm3Var = new xm3(sp1Var);
            }
        } else {
            xm3Var = new xm3(sp1Var);
        }
        Object obj = xm3Var.a0;
        int i3 = xm3Var.b0;
        if (i3 == 0) {
            fy9.e(obj);
            eg4 eg4Var = a;
            if (dba.a(eg4Var)) {
                eg4Var.f("Validating response for request " + k92Var.y().c().T());
            }
            it = list.iterator();
            i = 0;
            k92Var2 = k92Var;
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = xm3Var.Z;
            it = xm3Var.Y;
            k92 k92Var3 = xm3Var.X;
            fy9.e(obj);
            k92Var2 = k92Var3;
        }
        while (it.hasNext()) {
            n93 n93Var = (n93) it.next();
            xm3Var.X = k92Var2;
            xm3Var.Y = it;
            xm3Var.Z = i;
            xm3Var.b0 = 1;
            Object objK = n93Var.k(k92Var2, xm3Var);
            hr1 hr1Var = hr1.U;
            if (objK == hr1Var) {
                return hr1Var;
            }
        }
        return mm7.a;
    }
}
