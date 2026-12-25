package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jj3 extends f66 implements n93 {
    public Iterator W;
    public int[] X;
    public int Y;
    public int Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ kj3 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj3(kj3 kj3Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = kj3Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((jj3) v((rp1) obj2, (ml6) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        jj3 jj3Var = new jj3(this.c0, rp1Var);
        jj3Var.b0 = obj;
        return jj3Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0032 -> B:12:0x003b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0043 -> B:18:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.b0
            ml6 r0 = (defpackage.ml6) r0
            int r1 = r9.a0
            kj3 r2 = r9.c0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 != r4) goto L1b
            int r1 = r9.Z
            int r5 = r9.Y
            int[] r6 = r9.X
            java.util.Iterator r7 = r9.W
            defpackage.fy9.e(r10)
            r10 = r7
            goto L5c
        L1b:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r9)
            r9 = 0
            return r9
        L22:
            defpackage.fy9.e(r10)
            java.util.ArrayList r10 = r2.a
            java.util.Iterator r10 = r10.iterator()
            r1 = r3
        L2c:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto L63
            java.lang.Object r5 = r10.next()
            int[] r5 = (int[]) r5
            r6 = r5
            r5 = r1
            r1 = r3
        L3b:
            int r7 = r6.length
            if (r1 >= r7) goto L61
            int r7 = r2.a(r5)
            r8 = -1
            if (r7 == r8) goto L5c
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r5)
            r9.b0 = r0
            r9.W = r10
            r9.X = r6
            r9.Y = r5
            r9.Z = r1
            r9.a0 = r4
            r0.c(r9, r2)
            hr1 r9 = defpackage.hr1.U
            return r9
        L5c:
            int r1 = r1 + 6
            int r5 = r5 + 6
            goto L3b
        L61:
            r1 = r5
            goto L2c
        L63:
            mm7 r9 = defpackage.mm7.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj3.x(java.lang.Object):java.lang.Object");
    }
}
