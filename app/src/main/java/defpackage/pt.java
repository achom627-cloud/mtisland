package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pt implements qz6 {
    public final List U;
    public final xj7 V;
    public final z83 W;
    public final ji5 X;
    public boolean Y = true;

    public pt(List list, Object obj, xj7 xj7Var, ic1 ic1Var, z83 z83Var, qe qeVar) {
        this.U = list;
        this.V = xj7Var;
        this.W = z83Var;
        this.X = a5a.k(obj);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0096 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:35:0x0096, B:21:0x0047, B:23:0x004c, B:27:0x0073, B:33:0x008c), top: B:40:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0096 -> B:36:0x009f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.sp1 r13) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt.b(sp1):java.lang.Object");
    }

    @Override // defpackage.qz6
    public final Object getValue() {
        return this.X.getValue();
    }
}
