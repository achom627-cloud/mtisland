package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ih7 extends j45 {
    public final o90 f;
    public dz6 g;

    public ih7(wf6 wf6Var, hj1 hj1Var, dc2 dc2Var) {
        super(wf6Var, hj1Var, dc2Var);
        this.f = d58.a(Integer.MAX_VALUE, null, null, 6);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00da, code lost:
    
        if (r0.k(r3, r7) == r10) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(defpackage.ih7 r16, defpackage.wf6 r17, defpackage.gh7 r18, defpackage.sp1 r19) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih7.c(ih7, wf6, gh7, sp1):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static gh7 e(o90 o90Var) {
        gh7 gh7Var = null;
        ml6 ml6VarA = ol6.a(new vt1(new hv4(o90Var, 1), 0 == true ? 1 : 0, 3));
        while (ml6VarA.hasNext()) {
            gh7 gh7VarA = (gh7) ml6VarA.next();
            if (gh7Var != null) {
                gh7VarA = gh7Var.a(gh7VarA);
            }
            gh7Var = gh7VarA;
        }
        return gh7Var;
    }

    public final boolean d(dq5 dq5Var) {
        boolean z;
        boolean z2;
        boolean z3;
        o90 o90Var;
        wf6 wf6Var;
        lq5 lq5Var = (lq5) df1.H(dq5Var.a);
        if (lq5Var != null) {
            List listB = lq5Var.b();
            int size = listB.size();
            int i = 0;
            z3 = false;
            while (true) {
                o90Var = this.f;
                wf6Var = this.a;
                if (i >= size) {
                    break;
                }
                fk3 fk3Var = (fk3) listB.get(i);
                long j = fk3Var.d ^ (-9223372034707292160L);
                if (!(wf6Var.j(wf6Var.f(j)) == 0.0f)) {
                    z3 = !(o90Var.c(new gh7(j, fk3Var.a, false)) instanceof b91) || z3;
                }
                i++;
            }
            z = true;
            z2 = false;
            long j2 = lq5Var.l ^ (-9223372034707292160L);
            boolean z4 = dq5Var.f == 12;
            if (!(wf6Var.j(wf6Var.f(j2)) == 0.0f) || z4) {
                if (!(o90Var.c(new gh7(j2, lq5Var.b, z4)) instanceof b91) || z3) {
                    z3 = true;
                }
            }
            return (!z3 || this.d) ? z : z2;
        }
        z = true;
        z2 = false;
        z3 = z2;
        if (z3) {
        }
    }
}
