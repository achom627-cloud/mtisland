package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ho1 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public long Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho1(hm5 hm5Var, String str, long j, ad7 ad7Var, rb7 rb7Var, s95 s95Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = hm5Var;
        this.c0 = str;
        this.Z = j;
        this.d0 = ad7Var;
        this.e0 = rb7Var;
        this.f0 = s95Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((ho1) v((rp1) obj2, (vf6) obj)).x(mm7Var);
            case 1:
                return ((ho1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((ho1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.f0;
        Object obj3 = this.e0;
        Object obj4 = this.d0;
        Object obj5 = this.c0;
        switch (i) {
            case 0:
                ho1 ho1Var = new ho1((bo7) obj5, (jo1) obj4, (m80) obj3, this.Z, (t04) obj2, rp1Var);
                ho1Var.b0 = obj;
                return ho1Var;
            case 1:
                ho1 ho1Var2 = new ho1((oy4) obj5, (oy4) obj4, (oy4) obj3, (oy4) obj2, rp1Var);
                ho1Var2.b0 = obj;
                return ho1Var2;
            default:
                return new ho1((hm5) this.b0, (String) obj5, this.Z, (ad7) obj4, (rb7) obj3, (s95) obj2, rp1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0121  */
    /* JADX WARN: Code duplicated, block: B:55:0x014c  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x013d -> B:53:0x0140). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ho1.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho1(oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = oy4Var;
        this.d0 = oy4Var2;
        this.e0 = oy4Var3;
        this.f0 = oy4Var4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho1(bo7 bo7Var, jo1 jo1Var, m80 m80Var, long j, t04 t04Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = bo7Var;
        this.d0 = jo1Var;
        this.e0 = m80Var;
        this.Z = j;
        this.f0 = t04Var;
    }
}
