package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k8 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(sl2 sl2Var, long j, int i, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 3;
        this.b0 = sl2Var;
        this.a0 = j;
        this.Z = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((k8) v(rp1Var, gr1Var)).x(mm7Var);
                return hr1.U;
            case 1:
                return ((k8) v(rp1Var, gr1Var)).x(mm7Var);
            case 2:
                return ((k8) v(rp1Var, gr1Var)).x(mm7Var);
            case 3:
                ((k8) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 4:
                return ((k8) v(rp1Var, gr1Var)).x(mm7Var);
            case 5:
                return ((k8) v(rp1Var, gr1Var)).x(mm7Var);
            default:
                return ((k8) v(rp1Var, gr1Var)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                return new k8(this.a0, (gi5) obj2, rp1Var, 0);
            case 1:
                return new k8((ri) obj2, this.a0, rp1Var, 1);
            case 2:
                return new k8(this.a0, (cf0) obj2, rp1Var, 2);
            case 3:
                return new k8((sl2) obj2, this.a0, this.Z, rp1Var);
            case 4:
                return new k8((b46) obj2, this.a0, rp1Var, 4);
            case 5:
                return new k8(this.a0, (k67) obj2, rp1Var, 5);
            default:
                return new k8((ne7) obj2, this.a0, rp1Var, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0242  */
    /* JADX WARN: Code duplicated, block: B:105:0x024b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0249 -> B:107:0x024d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:94:0x0213
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k8.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k8(long j, Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = j;
        this.b0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k8(Object obj, long j, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = obj;
        this.a0 = j;
    }
}
