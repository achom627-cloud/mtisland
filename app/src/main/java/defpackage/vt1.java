package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vt1 extends f66 implements n93 {
    public final /* synthetic */ int W;
    public int X;
    public Object Y;
    public Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vt1(Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.W = i;
        this.Z = obj;
        this.a0 = obj2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.W;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((vt1) v((rp1) obj2, (k67) obj)).x(mm7Var);
            case 1:
                return ((vt1) v((rp1) obj2, (k67) obj)).x(mm7Var);
            case 2:
                return ((vt1) v((rp1) obj2, (k67) obj)).x(mm7Var);
            case 3:
                return ((vt1) v((rp1) obj2, (ml6) obj)).x(mm7Var);
            case 4:
                return ((vt1) v((rp1) obj2, (k67) obj)).x(mm7Var);
            case 5:
                return ((vt1) v((rp1) obj2, (k67) obj)).x(mm7Var);
            default:
                return ((vt1) v((rp1) obj2, (k67) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.W;
        Object obj2 = this.a0;
        switch (i) {
            case 0:
                vt1 vt1Var = new vt1((dt7) this.Z, (oy4) obj2, rp1Var, 0);
                vt1Var.Y = obj;
                return vt1Var;
            case 1:
                vt1 vt1Var2 = new vt1((xq1) this.Z, (n93) obj2, rp1Var, 1);
                vt1Var2.Y = obj;
                return vt1Var2;
            case 2:
                vt1 vt1Var3 = new vt1((ka7) obj2, rp1Var, 2);
                vt1Var3.Y = obj;
                return vt1Var3;
            case 3:
                vt1 vt1Var4 = new vt1((x83) obj2, rp1Var, 3);
                vt1Var4.Z = obj;
                return vt1Var4;
            case 4:
                vt1 vt1Var5 = new vt1((j26) obj2, rp1Var, 4);
                vt1Var5.Y = obj;
                return vt1Var5;
            case 5:
                vt1 vt1Var6 = new vt1((eq5) this.Z, (j26) obj2, rp1Var, 5);
                vt1Var6.Y = obj;
                return vt1Var6;
            default:
                vt1 vt1Var7 = new vt1((dt7) this.Z, (en7) obj2, rp1Var, 6);
                vt1Var7.Y = obj;
                return vt1Var7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0252 A[PHI: r4
      0x0252: PHI (r4v5 k67) = (r4v5 k67), (r4v4 k67), (r4v6 k67), (r4v10 k67) binds: [B:134:0x027f, B:129:0x026e, B:122:0x0251, B:114:0x023b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:125:0x0258 A[Catch: CancellationException -> 0x023f, TRY_ENTER, TryCatch #0 {CancellationException -> 0x023f, blocks: (B:125:0x0258, B:128:0x0266, B:114:0x023b, B:119:0x0246), top: B:160:0x0221 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0265  */
    /* JADX WARN: Code duplicated, block: B:128:0x0266 A[Catch: CancellationException -> 0x023f, PHI: r4
      0x0266: PHI (r4v4 k67) = (r4v5 k67), (r4v8 k67) binds: [B:126:0x0263, B:119:0x0246] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {CancellationException -> 0x023f, blocks: (B:125:0x0258, B:128:0x0266, B:114:0x023b, B:119:0x0246), top: B:160:0x0221 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x026e -> B:123:0x0252). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:134:0x027f -> B:123:0x0252). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0105 -> B:51:0x0109). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x019b -> B:80:0x019c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x01ef -> B:96:0x01f3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt1.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vt1(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.W = i;
        this.a0 = obj;
    }
}
