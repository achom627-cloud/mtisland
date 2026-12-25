package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j01 extends e67 implements n93 {
    public ic1 Y;
    public oy4 Z;
    public Iterator a0;
    public long b0;
    public int c0;
    public final /* synthetic */ lj d0;
    public final /* synthetic */ ic1 e0;
    public final /* synthetic */ x83 f0;
    public final /* synthetic */ qz6 g0;
    public final /* synthetic */ oy4 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j01(lj ljVar, ic1 ic1Var, x83 x83Var, qz6 qz6Var, oy4 oy4Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.d0 = ljVar;
        this.e0 = ic1Var;
        this.f0 = x83Var;
        this.g0 = qz6Var;
        this.h0 = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((j01) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new j01(this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:33:0x0100  */
    /* JADX WARN: Code duplicated, block: B:34:0x0105  */
    /* JADX WARN: Code duplicated, block: B:38:0x0158  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0158 -> B:39:0x015a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j01.x(java.lang.Object):java.lang.Object");
    }
}
