package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yr4 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ gi5 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr4(int i, gi5 gi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.Z = i;
        this.a0 = gi5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((yr4) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 1:
                ((yr4) v(rp1Var, gr1Var)).x(mm7Var);
                return hr1Var;
            case 2:
                ((yr4) v(rp1Var, gr1Var)).x(mm7Var);
                return hr1Var;
            case 3:
                ((yr4) v(rp1Var, gr1Var)).x(mm7Var);
                return hr1Var;
            case 4:
                ((yr4) v(rp1Var, gr1Var)).x(mm7Var);
                return hr1Var;
            default:
                ((yr4) v(rp1Var, gr1Var)).x(mm7Var);
                return hr1Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new yr4(this.Z, this.a0, rp1Var);
            case 1:
                return new yr4(this.a0, rp1Var, 1);
            case 2:
                return new yr4(this.a0, rp1Var, 2);
            case 3:
                return new yr4(this.a0, rp1Var, 3);
            case 4:
                return new yr4(this.a0, rp1Var, 4);
            default:
                return new yr4(this.a0, rp1Var, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002c -> B:14:0x0030). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0050 -> B:25:0x0054). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x007e -> B:40:0x0082). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00a6 -> B:51:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x00d5 -> B:62:0x00d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:65:0x00e3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yr4.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yr4(gi5 gi5Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = gi5Var;
    }
}
