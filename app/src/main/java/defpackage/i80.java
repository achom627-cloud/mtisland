package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i80 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i80(Object obj, Object obj2, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = obj;
        this.a0 = obj2;
        this.b0 = oy4Var;
        this.c0 = oy4Var2;
        this.d0 = oy4Var3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                return ((i80) v(rp1Var, gr1Var)).x(mm7Var);
            case 1:
                ((i80) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            default:
                ((i80) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.d0;
        Object obj3 = this.c0;
        Object obj4 = this.b0;
        Object obj5 = this.a0;
        switch (i) {
            case 0:
                i80 i80Var = new i80((j80) obj5, (z35) obj4, (p3) obj3, (e5) obj2, rp1Var);
                i80Var.Z = obj;
                return i80Var;
            case 1:
                return new i80((oy4) this.Z, (oy4) obj5, (oy4) obj4, (oy4) obj3, (oy4) obj2, rp1Var, 1);
            default:
                return new i80((String) this.Z, (String) obj5, (oy4) obj4, (oy4) obj3, (oy4) obj2, rp1Var, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[LOOP:3: B:51:0x00eb->B:76:?, LOOP_END, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v25 java.lang.Object, still in use, count: 2, list:
          (r0v25 java.lang.Object) from 0x0071: PHI (r0 I:??) = (r0v3 java.lang.Object), (r0v25 java.lang.Object) binds: [B:17:0x0070, B:66:0x0071] A[DONT_GENERATE, DONT_INLINE]
          (r0v25 java.lang.Object) from 0x0065: CHECK_CAST (y31) (r0v25 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i80.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i80(j80 j80Var, z35 z35Var, p3 p3Var, e5 e5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.a0 = j80Var;
        this.b0 = z35Var;
        this.c0 = p3Var;
        this.d0 = e5Var;
    }
}
