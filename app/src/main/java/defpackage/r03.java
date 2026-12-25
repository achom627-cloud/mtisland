package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r03 extends f66 implements n93 {
    public lq5 W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ l67 Z;
    public final /* synthetic */ oy4 a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ fi5 c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ oy4 f0;
    public final /* synthetic */ float g0;
    public final /* synthetic */ float h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r03(l67 l67Var, oy4 oy4Var, oy4 oy4Var2, fi5 fi5Var, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5, float f, float f2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = l67Var;
        this.a0 = oy4Var;
        this.b0 = oy4Var2;
        this.c0 = fi5Var;
        this.d0 = oy4Var3;
        this.e0 = oy4Var4;
        this.f0 = oy4Var5;
        this.g0 = f;
        this.h0 = f2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((r03) v((rp1) obj2, (k67) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        r03 r03Var = new r03(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var);
        r03Var.Y = obj;
        return r03Var;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x012d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0141 A[LOOP:0: B:36:0x0127->B:41:0x0141, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0146 A[EDGE_INSN: B:55:0x0146->B:43:0x0146 BREAK  A[LOOP:0: B:36:0x0127->B:41:0x0141], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x011c -> B:35:0x011f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r03.x(java.lang.Object):java.lang.Object");
    }
}
