package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bx4 extends cu7 {
    public final sy1 b;
    public final h72 c;
    public final g06 d;
    public final g06 e;
    public final g06 f;
    public final g06 g;
    public final g06 h;
    public final g06 i;
    public final g06 j;
    public final g06 k;
    public final g06 l;

    public bx4(sy1 sy1Var, h72 h72Var) {
        sy1Var.getClass();
        h72Var.getClass();
        this.b = sy1Var;
        this.c = h72Var;
        ov1 ov1Var = sy1Var.a;
        t13 t13VarI = pz9.i(new vv1(ov1Var.v(), sy1Var, 19));
        zd1 zd1VarB = lv9.b(this);
        k6a k6aVar = jq6.a;
        this.d = pz9.s(t13VarI, zd1VarB, k6aVar, null);
        this.e = pz9.s(pz9.i(new vv1(ov1Var.v(), sy1Var, 24)), lv9.b(this), k6aVar, ls6.W);
        this.f = pz9.s(pz9.i(new vv1(ov1Var.v(), sy1Var, 20)), lv9.b(this), k6aVar, ks6.V);
        t13 t13VarI2 = pz9.i(new vv1(ov1Var.v(), sy1Var, 21));
        zd1 zd1VarB2 = lv9.b(this);
        Boolean bool = Boolean.FALSE;
        this.g = pz9.s(t13VarI2, zd1VarB2, k6aVar, bool);
        this.h = pz9.s(pz9.i(new vv1(ov1Var.v(), sy1Var, 23)), lv9.b(this), k6aVar, bool);
        this.i = pz9.s(pz9.i(new vv1(ov1Var.v(), sy1Var, 22)), lv9.b(this), k6aVar, 2);
        this.j = pz9.s(pz9.i(new vv1(ov1Var.v(), sy1Var, 25)), lv9.b(this), k6aVar, bool);
        List<j21> list = cx4.a;
        ArrayList arrayList = new ArrayList(ye1.r(list, 10));
        for (j21 j21Var : list) {
            arrayList.add(new su0(11, this.c.d(j21Var), j21Var));
        }
        this.k = pz9.s(new cv0((t13[]) df1.m0(arrayList).toArray(new t13[0]), 2), lv9.b(this), k6aVar, kr2.U);
        this.l = pz9.s(new x72(this.c.d(j21.Y), this.c.d(j21.Z), new zw4(this, null), 2), lv9.b(this), k6aVar, Boolean.FALSE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object e(bx4 bx4Var, j21 j21Var, pv4 pv4Var, sp1 sp1Var) {
        xw4 xw4Var;
        pv4 pv4Var2;
        h72 h72Var = bx4Var.c;
        if (sp1Var instanceof xw4) {
            xw4Var = (xw4) sp1Var;
            int i = xw4Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xw4Var.a0 = i - Integer.MIN_VALUE;
            } else {
                xw4Var = new xw4(bx4Var, sp1Var);
            }
        } else {
            xw4Var = new xw4(bx4Var, sp1Var);
        }
        Object objK = xw4Var.Y;
        int i2 = xw4Var.a0;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(objK);
            su0 su0VarD = h72Var.d(j21Var);
            pv4Var2 = pv4Var;
            xw4Var.X = pv4Var2;
            xw4Var.a0 = 1;
            objK = pz9.k(su0VarD, xw4Var);
            if (objK != hr1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fy9.e(objK);
                return objK;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        pv4Var2 = xw4Var.X;
        fy9.e(objK);
        xc3 xc3VarA = xc3.a((xc3) objK, 23, null, null, null, null, 0, 0, 0, false, false, 0, null, 0, null, 0, 0, 0, null, pv4Var2, null, 0L, null, 0L, 65011706);
        xw4Var.X = null;
        xw4Var.a0 = 2;
        Object objH = h72Var.h(xc3VarA, xw4Var);
        return objH == hr1Var ? hr1Var : objH;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(sp1 sp1Var) {
        ax4 ax4Var;
        xc3 xc3Var;
        List<xc3> listL;
        if (sp1Var instanceof ax4) {
            ax4Var = (ax4) sp1Var;
            int i = ax4Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ax4Var.a0 = i - Integer.MIN_VALUE;
            } else {
                ax4Var = new ax4(this, sp1Var);
            }
        } else {
            ax4Var = new ax4(this, sp1Var);
        }
        Object objK = ax4Var.Y;
        int i2 = ax4Var.a0;
        h72 h72Var = this.c;
        boolean z = true;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(objK);
            su0 su0VarD = h72Var.d(j21.Y);
            ax4Var.a0 = 1;
            objK = pz9.k(su0VarD, ax4Var);
            if (objK != hr1Var) {
            }
            return hr1Var;
        }
        if (i2 == 1) {
            fy9.e(objK);
        } else {
            if (i2 != 2) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xc3Var = ax4Var.X;
            fy9.e(objK);
        }
        listL = qz8.l(xc3Var, (xc3) objK);
        if (listL.isEmpty()) {
            z = false;
        } else {
            for (xc3 xc3Var2 : listL) {
                if (xc3Var2.a || xc3Var2.c == 23) {
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
        xc3 xc3Var3 = (xc3) objK;
        su0 su0VarD2 = h72Var.d(j21.Z);
        ax4Var.X = xc3Var3;
        ax4Var.a0 = 2;
        Object objK2 = pz9.k(su0VarD2, ax4Var);
        if (objK2 != hr1Var) {
            objK = objK2;
            xc3Var = xc3Var3;
            listL = qz8.l(xc3Var, (xc3) objK);
            if (listL.isEmpty()) {
                z = false;
            } else {
                while (r6.hasNext()) {
                    if (xc3Var2.a) {
                    }
                }
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return hr1Var;
    }
}
