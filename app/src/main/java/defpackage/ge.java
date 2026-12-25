package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ge extends f66 implements n93 {
    public final /* synthetic */ int W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ge(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.W = i;
        this.Z = obj;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.W;
        mm7 mm7Var = mm7.a;
        k67 k67Var = (k67) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                return ((ge) v(rp1Var, k67Var)).x(mm7Var);
            case 1:
                return ((ge) v(rp1Var, k67Var)).x(mm7Var);
            case 2:
                return ((ge) v(rp1Var, k67Var)).x(mm7Var);
            case 3:
                return ((ge) v(rp1Var, k67Var)).x(mm7Var);
            default:
                ((ge) v(rp1Var, k67Var)).x(mm7Var);
                return hr1.U;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.W;
        Object obj2 = this.Z;
        switch (i) {
            case 0:
                ge geVar = new ge((ie) obj2, rp1Var, 0);
                geVar.Y = obj;
                return geVar;
            case 1:
                ge geVar2 = new ge((eq5) obj2, rp1Var, 1);
                geVar2.Y = obj;
                return geVar2;
            case 2:
                ge geVar3 = new ge((w41) obj2, rp1Var, 2);
                geVar3.Y = obj;
                return geVar3;
            case 3:
                ge geVar4 = new ge((z83) obj2, rp1Var, 3);
                geVar4.Y = obj;
                return geVar4;
            default:
                ge geVar5 = new ge((bq1) obj2, rp1Var, 4);
                geVar5.Y = obj;
                return geVar5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0222  */
    /* JADX WARN: Code duplicated, block: B:116:0x0234 A[LOOP:3: B:112:0x0220->B:116:0x0234, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x0238 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x01f2 -> B:105:0x01f6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0039 -> B:13:0x003c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00da -> B:44:0x00df). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge.x(java.lang.Object):java.lang.Object");
    }
}
