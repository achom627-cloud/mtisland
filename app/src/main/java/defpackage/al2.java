package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class al2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ fi5 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ al2(fi5 fi5Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = fi5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                return ((al2) v(rp1Var, gr1Var)).x(mm7Var);
            default:
                ((al2) v(rp1Var, gr1Var)).x(mm7Var);
                return hr1.U;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new al2(this.a0, rp1Var, 0);
            default:
                return new al2(this.a0, rp1Var, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005c -> B:14:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r13) {
        /*
            r12 = this;
            int r0 = r12.Y
            r1 = 0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            hr1 r3 = defpackage.hr1.U
            fi5 r4 = r12.a0
            r5 = 1
            switch(r0) {
                case 0: goto L7d;
                default: goto Ld;
            }
        Ld:
            int r0 = r12.Z
            r6 = 3
            r7 = 2
            if (r0 == 0) goto L26
            if (r0 == r5) goto L22
            if (r0 == r7) goto L1e
            if (r0 != r6) goto L1a
            goto L26
        L1a:
            defpackage.ev2.r(r2)
            goto L5f
        L1e:
            defpackage.fy9.e(r13)
            goto L4c
        L22:
            defpackage.fy9.e(r13)
            goto L34
        L26:
            defpackage.fy9.e(r13)
        L29:
            r12.Z = r5
            r0 = 700(0x2bc, double:3.46E-321)
            java.lang.Object r13 = defpackage.u99.b(r0, r12)
            if (r13 != r3) goto L34
            goto L5e
        L34:
            java.util.List r13 = defpackage.cs4.a
            float r13 = r4.i()
            r0 = 1061997773(0x3f4ccccd, float:0.8)
            int r13 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r13 < 0) goto L60
            r12.Z = r7
            r0 = 1500(0x5dc, double:7.41E-321)
            java.lang.Object r13 = defpackage.u99.b(r0, r12)
            if (r13 != r3) goto L4c
            goto L5e
        L4c:
            java.util.List r13 = defpackage.cs4.a
            r13 = 1050253722(0x3e99999a, float:0.3)
            r4.k(r13)
            r12.Z = r6
            r0 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r13 = defpackage.u99.b(r0, r12)
            if (r13 != r3) goto L29
        L5e:
            r1 = r3
        L5f:
            return r1
        L60:
            float r13 = r4.i()
            t0 r1 = defpackage.rz5.V
            float r1 = r1.c()
            r2 = 1031127695(0x3d75c28f, float:0.06)
            float r1 = r1 * r2
            float r1 = r1 + r13
            r13 = 1022739087(0x3cf5c28f, float:0.03)
            float r1 = r1 + r13
            int r13 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r13 <= 0) goto L78
            goto L79
        L78:
            r0 = r1
        L79:
            r4.k(r0)
            goto L29
        L7d:
            int r0 = r12.Z
            if (r0 == 0) goto L8b
            if (r0 != r5) goto L87
            defpackage.fy9.e(r13)
            goto La8
        L87:
            defpackage.ev2.r(r2)
            goto Laa
        L8b:
            defpackage.fy9.e(r13)
            float r6 = r4.i()
            xy6 r8 = defpackage.bl2.d
            a0 r9 = new a0
            r13 = 19
            r9.<init>(r13, r4)
            r12.Z = r5
            r7 = 0
            r11 = 4
            r10 = r12
            java.lang.Object r12 = defpackage.p7a.c(r6, r7, r8, r9, r10, r11)
            if (r12 != r3) goto La8
            r1 = r3
            goto Laa
        La8:
            mm7 r1 = defpackage.mm7.a
        Laa:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.al2.x(java.lang.Object):java.lang.Object");
    }
}
