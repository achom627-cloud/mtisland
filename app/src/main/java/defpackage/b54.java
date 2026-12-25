package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b54 {
    public final i14 a;
    public final ArrayList b;

    public b54(i14 i14Var) {
        this.a = i14Var;
        List list = wx2.a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((c54) it.next()).getClass();
            arrayList.add(new h54(i14Var));
        }
        this.b = arrayList;
        new i54(this.a.b);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (r9 == r4) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r9 == r4) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        return r4;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007f -> B:25:0x0082). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.nio.charset.Charset r6, defpackage.pj7 r7, defpackage.ob0 r8, defpackage.sp1 r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof defpackage.x44
            if (r0 == 0) goto L13
            r0 = r9
            x44 r0 = (defpackage.x44) r0
            int r1 = r0.d0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d0 = r1
            goto L18
        L13:
            x44 r0 = new x44
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.b0
            int r1 = r0.d0
            r2 = 1
            r3 = 2
            hr1 r4 = defpackage.hr1.U
            if (r1 == 0) goto L41
            if (r1 == r2) goto L39
            if (r1 != r3) goto L32
            java.util.Iterator r6 = r0.a0
            d90 r7 = r0.Z
            pj7 r8 = r0.Y
            java.nio.charset.Charset r1 = r0.X
            defpackage.fy9.e(r9)
            goto L82
        L32:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r5)
            r5 = 0
            return r5
        L39:
            pj7 r7 = r0.Y
            java.nio.charset.Charset r6 = r0.X
            defpackage.fy9.e(r9)
            goto L51
        L41:
            defpackage.fy9.e(r9)
            r0.X = r6
            r0.Y = r7
            r0.d0 = r2
            java.lang.Object r9 = defpackage.z7a.j(r8, r0)
            if (r9 != r4) goto L51
            goto L81
        L51:
            d90 r9 = (defpackage.d90) r9
            java.util.ArrayList r8 = r5.b
            java.util.Iterator r8 = r8.iterator()
            r1 = r6
            r6 = r8
            r8 = r7
            r7 = r9
        L5d:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L86
            java.lang.Object r9 = r6.next()
            h54 r9 = (defpackage.h54) r9
            r7.getClass()
            kx6 r2 = new kx6
            r2.<init>(r7)
            r0.X = r1
            r0.Y = r8
            r0.Z = r7
            r0.a0 = r6
            r0.d0 = r3
            java.lang.Object r9 = r9.b(r1, r8, r2, r0)
            if (r9 != r4) goto L82
        L81:
            return r4
        L82:
            if (r9 != 0) goto L85
            goto L5d
        L85:
            return r9
        L86:
            i14 r5 = r5.a
            sv4 r6 = r5.b
            p34 r6 = defpackage.d2a.e(r6, r8)
            p34 r6 = (defpackage.p34) r6     // Catch: java.lang.Throwable -> L99
            java.lang.String r7 = defpackage.u6a.h(r7, r1, r3)     // Catch: java.lang.Throwable -> L99
            java.lang.Object r5 = r5.a(r6, r7)     // Catch: java.lang.Throwable -> L99
            return r5
        L99:
            r5 = move-exception
            r14 r6 = new r14
            java.lang.String r7 = r5.getMessage()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Illegal input: "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r6.<init>(r7, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b54.a(java.nio.charset.Charset, pj7, ob0, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(gp1 gp1Var, Charset charset, pj7 pj7Var, Object obj, sp1 sp1Var) {
        a54 a54Var;
        Charset charset2;
        pj7 pj7Var2;
        gp1 gp1Var2;
        Object obj2;
        p34 p34VarD;
        i14 i14Var = this.a;
        sv4 sv4Var = i14Var.b;
        if (sp1Var instanceof a54) {
            a54Var = (a54) sp1Var;
            int i = a54Var.d0;
            if ((i & Integer.MIN_VALUE) != 0) {
                a54Var.d0 = i - Integer.MIN_VALUE;
            } else {
                a54Var = new a54(this, sp1Var);
            }
        } else {
            a54Var = new a54(this, sp1Var);
        }
        Object objM = a54Var.b0;
        int i2 = a54Var.d0;
        rp1 rp1Var = null;
        if (i2 == 0) {
            fy9.e(objM);
            charset2 = charset;
            pj7Var2 = pj7Var;
            vo4 vo4Var = new vo4(new tw0(5, this.b), gp1Var, charset2, pj7Var2, obj, 2);
            q3 q3Var = new q3(2, 12, rp1Var);
            a54Var.X = gp1Var;
            a54Var.Y = charset2;
            a54Var.Z = pj7Var2;
            a54Var.a0 = obj;
            a54Var.d0 = 1;
            objM = pz9.m(vo4Var, q3Var, a54Var);
            hr1 hr1Var = hr1.U;
            if (objM == hr1Var) {
                return hr1Var;
            }
            gp1Var2 = gp1Var;
            obj2 = obj;
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = a54Var.a0;
            pj7 pj7Var3 = a54Var.Z;
            Charset charset3 = a54Var.Y;
            gp1Var2 = a54Var.X;
            fy9.e(objM);
            pj7Var2 = pj7Var3;
            charset2 = charset3;
        }
        be5 be5Var = (be5) objM;
        if (be5Var != null) {
            return be5Var;
        }
        try {
            p34VarD = d2a.e(sv4Var, pj7Var2);
        } catch (xl6 unused) {
            p34VarD = d2a.d(obj2, sv4Var);
        }
        return new m97(i14Var.b(p34VarD, obj2), jp1.b(gp1Var2, charset2));
    }
}
