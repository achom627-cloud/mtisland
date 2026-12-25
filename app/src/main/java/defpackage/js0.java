package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class js0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 1;
    public int Z;
    public /* synthetic */ Object a0;
    public long b0;
    public float c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(long j, float f, lj ljVar, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = j;
        this.c0 = f;
        this.d0 = ljVar;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                return ((js0) v(rp1Var, gr1Var)).x(mm7Var);
            case 1:
                return ((js0) v(rp1Var, gr1Var)).x(mm7Var);
            default:
                ((js0) v(rp1Var, gr1Var)).x(mm7Var);
                return hr1.U;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                js0 js0Var = new js0(this.b0, (lj) this.d0, this.c0, rp1Var);
                js0Var.a0 = obj;
                return js0Var;
            case 1:
                js0 js0Var2 = new js0(this.b0, this.c0, (lj) this.d0, rp1Var);
                js0Var2.a0 = obj;
                return js0Var2;
            default:
                return new js0((oy4) this.a0, (qz6) this.d0, rp1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006c -> B:18:0x006f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:43:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js0.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(long j, lj ljVar, float f, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = j;
        this.d0 = ljVar;
        this.c0 = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(oy4 oy4Var, qz6 qz6Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = oy4Var;
        this.d0 = qz6Var;
    }
}
