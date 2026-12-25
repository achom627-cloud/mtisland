package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qz extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public int a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ qz6 d0;
    public final /* synthetic */ Object e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qz(tx3 tx3Var, int i, Object obj, int i2, int i3, oy4 oy4Var, rp1 rp1Var, int i4) {
        super(2, rp1Var);
        this.Y = i4;
        this.Z = tx3Var;
        this.a0 = i;
        this.e0 = obj;
        this.b0 = i2;
        this.c0 = i3;
        this.d0 = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((qz) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 1:
                ((qz) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            default:
                return ((qz) v(rp1Var, gr1Var)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        qz6 qz6Var = this.d0;
        Object obj2 = this.e0;
        Object obj3 = this.Z;
        switch (i) {
            case 0:
                return new qz((tx3) obj3, this.a0, (y31) obj2, this.b0, this.c0, (oy4) qz6Var, rp1Var, 0);
            case 1:
                return new qz((tx3) obj3, this.a0, (k21) obj2, this.b0, this.c0, (oy4) qz6Var, rp1Var, 1);
            default:
                return new qz((fi4) obj3, (t04) obj2, this.b0, this.c0, (zh4) qz6Var, rp1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0073 -> B:23:0x0077). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:4:0x0019
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz(fi4 fi4Var, t04 t04Var, int i, int i2, zh4 zh4Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 2;
        this.Z = fi4Var;
        this.e0 = t04Var;
        this.b0 = i;
        this.c0 = i2;
        this.d0 = zh4Var;
    }
}
