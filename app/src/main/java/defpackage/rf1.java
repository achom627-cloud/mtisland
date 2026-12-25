package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rf1 extends f66 implements n93 {
    public final /* synthetic */ int W = 1;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf1(oy4 oy4Var, oy4 oy4Var2, pq5 pq5Var, float f, oy4 oy4Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = oy4Var;
        this.b0 = oy4Var2;
        this.d0 = pq5Var;
        this.Z = f;
        this.c0 = oy4Var3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.W;
        mm7 mm7Var = mm7.a;
        k67 k67Var = (k67) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((rf1) v(rp1Var, k67Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.W;
        Object obj2 = this.d0;
        Object obj3 = this.c0;
        Object obj4 = this.b0;
        Object obj5 = this.a0;
        switch (i) {
            case 0:
                rf1 rf1Var = new rf1((oy4) obj5, (oy4) obj4, (pq5) obj2, this.Z, (oy4) obj3, rp1Var);
                rf1Var.Y = obj;
                return rf1Var;
            default:
                rf1 rf1Var2 = new rf1((f26) obj5, (i26) obj4, (i26) obj3, (lq5) obj2, this.Z, rp1Var);
                rf1Var2.Y = obj;
                return rf1Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:14:0x0047->B:50:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003c -> B:13:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf1.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf1(f26 f26Var, i26 i26Var, i26 i26Var2, lq5 lq5Var, float f, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = f26Var;
        this.b0 = i26Var;
        this.c0 = i26Var2;
        this.d0 = lq5Var;
        this.Z = f;
    }
}
