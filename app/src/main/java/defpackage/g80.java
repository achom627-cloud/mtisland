package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g80 {
    public final ty4 a = new ty4(new h80[16]);

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:19:0x0063). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.x16 r8, defpackage.sp1 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.f80
            if (r0 == 0) goto L13
            r0 = r9
            f80 r0 = (defpackage.f80) r0
            int r1 = r0.d0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d0 = r1
            goto L18
        L13:
            f80 r0 = new f80
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.b0
            int r1 = r0.d0
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2e
            int r7 = r0.a0
            int r8 = r0.Z
            java.lang.Object[] r1 = r0.Y
            x16 r3 = r0.X
            defpackage.fy9.e(r9)
            r9 = r3
            goto L63
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            r7 = 0
            return r7
        L35:
            defpackage.fy9.e(r9)
            ty4 r7 = r7.a
            java.lang.Object[] r9 = r7.U
            int r7 = r7.W
            r1 = 0
            r6 = r9
            r9 = r8
            r8 = r1
            r1 = r6
        L43:
            if (r8 >= r7) goto L65
            r3 = r1[r8]
            h80 r3 = (defpackage.h80) r3
            o8 r4 = new o8
            r5 = 9
            r4.<init>(r5, r9)
            r0.X = r9
            r0.Y = r1
            r0.Z = r8
            r0.a0 = r7
            r0.d0 = r2
            java.lang.Object r3 = defpackage.l7a.b(r3, r4, r0)
            hr1 r4 = defpackage.hr1.U
            if (r3 != r4) goto L63
            return r4
        L63:
            int r8 = r8 + r2
            goto L43
        L65:
            mm7 r7 = defpackage.mm7.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g80.a(x16, sp1):java.lang.Object");
    }
}
