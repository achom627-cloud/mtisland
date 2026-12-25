package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fj7 extends e67 implements n93 {
    public h95[] Y;
    public gj7 Z;
    public mh7 a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public final /* synthetic */ h95[] f0;
    public final /* synthetic */ gj7 g0;
    public final /* synthetic */ mh7 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj7(h95[] h95VarArr, gj7 gj7Var, mh7 mh7Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.f0 = h95VarArr;
        this.g0 = gj7Var;
        this.h0 = mh7Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((fj7) v((rp1) obj2, (si5) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new fj7(this.f0, this.g0, this.h0, rp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX WARN: Code duplicated, block: B:15:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:27:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            r11 = this;
            int r0 = r11.e0
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L21
            if (r0 == r3) goto Lb
            if (r0 != r2) goto L1b
        Lb:
            int r0 = r11.d0
            int r4 = r11.c0
            int r5 = r11.b0
            mh7 r6 = r11.a0
            gj7 r7 = r11.Z
            h95[] r8 = r11.Y
            defpackage.fy9.e(r12)
            goto L57
        L1b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r11)
            return r1
        L21:
            defpackage.fy9.e(r12)
            h95[] r12 = r11.f0
            int r0 = r12.length
            r4 = 0
            gj7 r5 = r11.g0
            mh7 r6 = r11.h0
            r8 = r12
            r12 = r4
            r7 = r5
        L2f:
            if (r4 >= r0) goto L75
            r5 = r8[r4]
            int r9 = r12 + 1
            int r5 = r5.ordinal()
            if (r5 == 0) goto L72
            hr1 r10 = defpackage.hr1.U
            if (r5 == r3) goto L5d
            if (r5 != r2) goto L59
            r11.Y = r8
            r11.Z = r7
            r11.a0 = r6
            r11.b0 = r9
            r11.c0 = r4
            r11.d0 = r0
            r11.e0 = r2
            java.lang.Object r12 = defpackage.gj7.d(r7, r6, r12, r11)
            if (r12 != r10) goto L56
            goto L71
        L56:
            r5 = r9
        L57:
            r12 = r5
            goto L73
        L59:
            defpackage.ev2.m()
            return r1
        L5d:
            r11.Y = r8
            r11.Z = r7
            r11.a0 = r6
            r11.b0 = r9
            r11.c0 = r4
            r11.d0 = r0
            r11.e0 = r3
            java.lang.Object r12 = defpackage.gj7.c(r7, r6, r12, r11)
            if (r12 != r10) goto L56
        L71:
            return r10
        L72:
            r12 = r9
        L73:
            int r4 = r4 + r3
            goto L2f
        L75:
            mm7 r11 = defpackage.mm7.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj7.x(java.lang.Object):java.lang.Object");
    }
}
