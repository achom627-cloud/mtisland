package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mz1 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public boolean Z;
    public int a0;
    public /* synthetic */ Object b0;
    public Object c0;
    public Object d0;
    public Object e0;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz1(h26 h26Var, nz1 nz1Var, Object obj, boolean z, rp1 rp1Var) {
        super(2, rp1Var);
        this.d0 = h26Var;
        this.f0 = nz1Var;
        this.e0 = obj;
        this.Z = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((mz1) v((rp1) obj2, (m08) obj)).x(mm7Var);
            default:
                return ((mz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.f0;
        switch (i) {
            case 0:
                mz1 mz1Var = new mz1((h26) this.d0, (nz1) obj2, this.e0, this.Z, rp1Var);
                mz1Var.b0 = obj;
                return mz1Var;
            default:
                mz1 mz1Var2 = new mz1((h72) obj2, rp1Var);
                mz1Var2.b0 = obj;
                return mz1Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044 A[PHI: r0 r3 r11
      0x0044: PHI (r0v15 boolean) = (r0v13 boolean), (r0v16 boolean) binds: [B:40:0x00ea, B:15:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r3v16 h72) = (r3v13 h72), (r3v19 h72) binds: [B:40:0x00ea, B:15:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r11v24 xc3) = (r11v23 xc3), (r11v26 xc3) binds: [B:40:0x00ea, B:15:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0094 A[Catch: all -> 0x0116, TryCatch #0 {all -> 0x0116, blocks: (B:8:0x0026, B:11:0x0031, B:45:0x0101, B:14:0x0040, B:42:0x00ed, B:18:0x0051, B:39:0x00d7, B:21:0x005c, B:36:0x00b5, B:24:0x0065, B:30:0x008c, B:32:0x0094, B:27:0x006f), top: B:72:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7 A[Catch: all -> 0x0116, PHI: r0 r2 r3 r11
      0x00d7: PHI (r0v13 boolean) = (r0v11 boolean), (r0v14 boolean) binds: [B:37:0x00d4, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r2v11 xc3) = (r2v8 xc3), (r2v14 xc3) binds: [B:37:0x00d4, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r3v13 h72) = (r3v11 h72), (r3v15 h72) binds: [B:37:0x00d4, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x00d7: PHI (r11v22 java.lang.Object) = (r11v21 java.lang.Object), (r11v0 java.lang.Object) binds: [B:37:0x00d4, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0116, blocks: (B:8:0x0026, B:11:0x0031, B:45:0x0101, B:14:0x0040, B:42:0x00ed, B:18:0x0051, B:39:0x00d7, B:21:0x005c, B:36:0x00b5, B:24:0x0065, B:30:0x008c, B:32:0x0094, B:27:0x006f), top: B:72:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX WARN: Code duplicated, block: B:45:0x0101 A[Catch: all -> 0x0116, PHI: r0 r2
      0x0101: PHI (r0v17 boolean) = (r0v15 boolean), (r0v18 boolean) binds: [B:43:0x00fe, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0101: PHI (r2v18 h72) = (r2v15 h72), (r2v20 h72) binds: [B:43:0x00fe, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0116, blocks: (B:8:0x0026, B:11:0x0031, B:45:0x0101, B:14:0x0040, B:42:0x00ed, B:18:0x0051, B:39:0x00d7, B:21:0x005c, B:36:0x00b5, B:24:0x0065, B:30:0x008c, B:32:0x0094, B:27:0x006f), top: B:72:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0174, code lost:
    
        if (r5.b(r10, r0) == r6) goto L62;
     */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz1.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz1(h72 h72Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.f0 = h72Var;
    }
}
