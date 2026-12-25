package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class px0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public g90 Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ qx0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ px0(int i, qx0 qx0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = qx0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((px0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        qx0 qx0Var = this.c0;
        switch (i) {
            case 0:
                px0 px0Var = new px0(0, qx0Var, rp1Var);
                px0Var.b0 = obj;
                return px0Var;
            case 1:
                px0 px0Var2 = new px0(1, qx0Var, rp1Var);
                px0Var2.b0 = obj;
                return px0Var2;
            default:
                px0 px0Var3 = new px0(2, qx0Var, rp1Var);
                px0Var3.b0 = obj;
                return px0Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c A[Catch: all -> 0x00e4, TryCatch #0 {all -> 0x00e4, blocks: (B:57:0x0104, B:59:0x011c, B:64:0x0129), top: B:71:0x0104 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0127  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0038 -> B:13:0x003c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00a0 -> B:38:0x00a4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00ee -> B:54:0x00f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.px0.x(java.lang.Object):java.lang.Object");
    }
}
