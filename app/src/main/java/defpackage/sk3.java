package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sk3 extends f66 implements n93 {
    public lq5 W;
    public dt7 X;
    public uk3 Y;
    public c64 Z;
    public c64 a0;
    public long b0;
    public int c0;
    public int d0;
    public /* synthetic */ Object e0;
    public final /* synthetic */ tk3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk3(tk3 tk3Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.f0 = tk3Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((sk3) v((rp1) obj2, (k67) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        sk3 sk3Var = new sk3(this.f0, rp1Var);
        sk3Var.e0 = obj;
        return sk3Var;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x018e A[EDGE_INSN: B:176:0x018e->B:59:0x018e BREAK  A[LOOP:0: B:52:0x0167->B:57:0x0184], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x016d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0184 A[LOOP:0: B:52:0x0167->B:57:0x0184, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r34v2, types: [java.lang.Number] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x015c -> B:51:0x015f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r42) {
        /*
            Method dump skipped, instruction units count: 1080
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk3.x(java.lang.Object):java.lang.Object");
    }
}
