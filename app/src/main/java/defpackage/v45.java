package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v45 extends f66 implements n93 {
    public j26 W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ dt7 Z;
    public final /* synthetic */ Context a0;
    public final /* synthetic */ cl4 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ oy4 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v45(dt7 dt7Var, Context context, cl4 cl4Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = dt7Var;
        this.a0 = context;
        this.b0 = cl4Var;
        this.c0 = oy4Var;
        this.d0 = oy4Var2;
        this.e0 = oy4Var3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((v45) v((rp1) obj2, (k67) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        v45 v45Var = new v45(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var);
        v45Var.Y = obj;
        return v45Var;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0106 A[Catch: all -> 0x0023, TRY_LEAVE, TryCatch #1 {all -> 0x0023, blocks: (B:7:0x001e, B:46:0x00d9, B:47:0x00e1, B:49:0x00e7, B:50:0x00f1, B:52:0x00f5, B:55:0x00fc, B:56:0x0100, B:58:0x0106, B:43:0x00cc), top: B:69:0x001e, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[LOOP:1: B:56:0x0100->B:74:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00d6 -> B:46:0x00d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v45.x(java.lang.Object):java.lang.Object");
    }
}
