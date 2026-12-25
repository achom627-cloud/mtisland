package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ln1 implements pt6, k64 {
    public long b;
    public ArrayList c;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.pt6
    public final Object d(rp1 rp1Var) throws Throwable {
        kn1 kn1Var;
        j26 j26Var;
        Throwable th;
        he2 fe2Var;
        if (rp1Var instanceof kn1) {
            kn1Var = (kn1) rp1Var;
            int i = kn1Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                kn1Var.a0 = i - Integer.MIN_VALUE;
            } else {
                kn1Var = new kn1(this, (sp1) rp1Var);
            }
        } else {
            kn1Var = new kn1(this, (sp1) rp1Var);
        }
        Object obj = kn1Var.Y;
        int i2 = kn1Var.a0;
        if (i2 == 0) {
            fy9.e(obj);
            if (in1.k(this.b)) {
                j26 j26Var2 = new j26();
                try {
                    kn1Var.X = j26Var2;
                    kn1Var.a0 = 1;
                    wl0 wl0Var = new wl0(1, o6a.c(kn1Var));
                    wl0Var.x();
                    j26Var2.U = wl0Var;
                    this.c.add(wl0Var);
                    Object objV = wl0Var.v();
                    hr1 hr1Var = hr1.U;
                    if (objV == hr1Var) {
                        return hr1Var;
                    }
                    j26Var = j26Var2;
                    ArrayList arrayList = this.c;
                    Object obj2 = j26Var.U;
                    qj7.d(arrayList);
                    arrayList.remove(obj2);
                } catch (Throwable th2) {
                    j26Var = j26Var2;
                    th = th2;
                    ArrayList arrayList2 = this.c;
                    Object obj3 = j26Var.U;
                    qj7.d(arrayList2);
                    arrayList2.remove(obj3);
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j26Var = kn1Var.X;
            try {
                fy9.e(obj);
                ArrayList arrayList3 = this.c;
                Object obj4 = j26Var.U;
                qj7.d(arrayList3);
                arrayList3.remove(obj4);
            } catch (Throwable th3) {
                th = th3;
                ArrayList arrayList4 = this.c;
                Object obj5 = j26Var.U;
                qj7.d(arrayList4);
                arrayList4.remove(obj5);
                throw th;
            }
        }
        long j = this.b;
        int iH = in1.h(j);
        he2 fe2Var2 = ge2.a;
        if (iH != Integer.MAX_VALUE) {
            pb9.a(iH);
            fe2Var = new fe2(iH);
        } else {
            fe2Var = fe2Var2;
        }
        int iG = in1.g(j);
        if (iG != Integer.MAX_VALUE) {
            pb9.a(iG);
            fe2Var2 = new fe2(iG);
        }
        return new gt6(fe2Var, fe2Var2);
    }

    @Override // defpackage.k64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        g(j);
        tl5 tl5VarE = nn4Var.e(j);
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 4));
    }

    public final void g(long j) {
        this.b = j;
        if (in1.k(j)) {
            return;
        }
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return;
        }
        this.c = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rp1) obj).j(mm7.a);
        }
    }
}
