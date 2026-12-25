package defpackage;

import java.nio.charset.Charset;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h54 {
    public final i14 a;
    public final LinkedHashMap b = new LinkedHashMap();

    public h54(i14 i14Var) {
        this.a = i14Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b9, code lost:
    
        if (defpackage.a58.d(r1, r0, r6) == r10) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.h54 r13, defpackage.t13 r14, defpackage.p34 r15, java.nio.charset.Charset r16, defpackage.jc0 r17, defpackage.sp1 r18) {
        /*
            r0 = r16
            r1 = r17
            r2 = r18
            r13.getClass()
            boolean r4 = r2 instanceof defpackage.g54
            if (r4 == 0) goto L1d
            r4 = r2
            g54 r4 = (defpackage.g54) r4
            int r5 = r4.e0
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1d
            int r5 = r5 - r6
            r4.e0 = r5
        L1b:
            r6 = r4
            goto L23
        L1d:
            g54 r4 = new g54
            r4.<init>(r13, r2)
            goto L1b
        L23:
            java.lang.Object r2 = r6.c0
            int r4 = r6.e0
            r7 = 3
            r8 = 2
            r5 = 1
            r9 = 0
            hr1 r10 = defpackage.hr1.U
            if (r4 == 0) goto L5c
            if (r4 == r5) goto L48
            if (r4 == r8) goto L40
            if (r4 != r7) goto L3a
            defpackage.fy9.e(r2)
            goto Lbc
        L3a:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r0)
            return r9
        L40:
            n14 r0 = r6.b0
            jc0 r1 = r6.a0
            defpackage.fy9.e(r2)
            goto La7
        L48:
            n14 r0 = r6.b0
            jc0 r1 = r6.a0
            java.nio.charset.Charset r4 = r6.Z
            p34 r5 = r6.Y
            p34 r5 = (defpackage.p34) r5
            t13 r11 = r6.X
            defpackage.fy9.e(r2)
            r2 = r5
            r5 = r4
            r4 = r2
            r2 = r0
            goto L8d
        L5c:
            defpackage.fy9.e(r2)
            java.util.LinkedHashMap r2 = r13.b
            java.lang.Object r4 = r2.get(r0)
            if (r4 != 0) goto L6f
            n14 r4 = new n14
            r4.<init>(r0)
            r2.put(r0, r4)
        L6f:
            r2 = r4
            n14 r2 = (defpackage.n14) r2
            byte[] r4 = r2.a
            r6.X = r14
            r12 = r15
            p34 r12 = (defpackage.p34) r12
            r6.Y = r12
            r6.Z = r0
            r6.a0 = r1
            r6.b0 = r2
            r6.e0 = r5
            java.lang.Object r4 = defpackage.a58.d(r1, r4, r6)
            if (r4 != r10) goto L8a
            goto Lbb
        L8a:
            r11 = r14
            r4 = r15
            r5 = r0
        L8d:
            f54 r0 = new f54
            r3 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r6.X = r9
            r6.Y = r9
            r6.Z = r9
            r6.a0 = r1
            r6.b0 = r2
            r6.e0 = r8
            java.lang.Object r0 = r11.a(r0, r6)
            if (r0 != r10) goto La6
            goto Lbb
        La6:
            r0 = r2
        La7:
            byte[] r0 = r0.b
            r6.X = r9
            r6.Y = r9
            r6.Z = r9
            r6.a0 = r9
            r6.b0 = r9
            r6.e0 = r7
            java.lang.Object r0 = defpackage.a58.d(r1, r0, r6)
            if (r0 != r10) goto Lbc
        Lbb:
            return r10
        Lbc:
            mm7 r0 = defpackage.mm7.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h54.a(h54, t13, p34, java.nio.charset.Charset, jc0, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Charset charset, pj7 pj7Var, kx6 kx6Var, sp1 sp1Var) throws r14 {
        d54 d54Var;
        if (sp1Var instanceof d54) {
            d54Var = (d54) sp1Var;
            int i = d54Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                d54Var.Z = i - Integer.MIN_VALUE;
            } else {
                d54Var = new d54(this, sp1Var);
            }
        } else {
            d54Var = new d54(this, sp1Var);
        }
        Object obj = d54Var.X;
        int i2 = d54Var.Z;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    fy9.e(obj);
                    return obj;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
            if (!oz3.d(charset, fa1.a) || !pj7Var.a.equals(m26.a(ll6.class))) {
                return null;
            }
            i14 i14Var = this.a;
            d54Var.Z = 1;
            ll6 ll6VarD = x6a.d(i14Var, kx6Var, pj7Var);
            hr1 hr1Var = hr1.U;
            return ll6VarD == hr1Var ? hr1Var : ll6VarD;
        } catch (Throwable th) {
            throw new r14("Illegal input: " + th.getMessage(), th);
        }
    }
}
