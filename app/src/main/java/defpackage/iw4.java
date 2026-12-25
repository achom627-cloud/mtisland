package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iw4 extends e67 implements n93 {
    public or1 Y;
    public hc0 Z;
    public Object a0;
    public ei1 b0;
    public un3 c0;
    public long d0;
    public long e0;
    public long f0;
    public int g0;
    public /* synthetic */ Object h0;
    public final /* synthetic */ ob0 i0;
    public final /* synthetic */ hc0 j0;
    public final /* synthetic */ Long k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw4(ob0 ob0Var, hc0 hc0Var, Long l, rp1 rp1Var) {
        super(2, rp1Var);
        this.i0 = ob0Var;
        this.j0 = hc0Var;
        this.k0 = l;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((iw4) v((rp1) obj2, (cv5) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        iw4 iw4Var = new iw4(this.i0, this.j0, this.k0, rp1Var);
        iw4Var.h0 = obj;
        return iw4Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x0156 A[PHI: r0 r1 r2 r3 r5
      0x0156: PHI (r0v20 cv5) = (r0v1 cv5), (r0v1 cv5), (r0v1 cv5), (r0v17 cv5), (r0v22 cv5) binds: [B:38:0x013a, B:40:0x0152, B:27:0x00cf, B:56:0x01ac, B:75:0x022f] A[DONT_GENERATE, DONT_INLINE]
      0x0156: PHI (r1v28 hc0) = (r1v8 hc0), (r1v8 hc0), (r1v10 hc0), (r1v24 hc0), (r1v29 hc0) binds: [B:38:0x013a, B:40:0x0152, B:27:0x00cf, B:56:0x01ac, B:75:0x022f] A[DONT_GENERATE, DONT_INLINE]
      0x0156: PHI (r2v10 hc0) = (r2v0 hc0), (r2v0 hc0), (r2v0 hc0), (r2v7 hc0), (r2v12 hc0) binds: [B:38:0x013a, B:40:0x0152, B:27:0x00cf, B:56:0x01ac, B:75:0x022f] A[DONT_GENERATE, DONT_INLINE]
      0x0156: PHI (r3v24 long) = (r3v2 long), (r3v2 long), (r3v4 long), (r3v21 long), (r3v26 long) binds: [B:38:0x013a, B:40:0x0152, B:27:0x00cf, B:56:0x01ac, B:75:0x022f] A[DONT_GENERATE, DONT_INLINE]
      0x0156: PHI (r5v23 or1) = (r5v1 or1), (r5v1 or1), (r5v3 or1), (r5v19 or1), (r5v24 or1) binds: [B:38:0x013a, B:40:0x0152, B:27:0x00cf, B:56:0x01ac, B:75:0x022f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x015c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0176 A[PHI: r0 r1 r2 r3 r5 r12
      0x0176: PHI (r0v19 cv5) = (r0v1 cv5), (r0v20 cv5) binds: [B:26:0x00c2, B:45:0x0172] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r1v27 hc0) = (r1v11 hc0), (r1v28 hc0) binds: [B:26:0x00c2, B:45:0x0172] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r2v9 hc0) = (r2v0 hc0), (r2v10 hc0) binds: [B:26:0x00c2, B:45:0x0172] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r3v23 long) = (r3v5 long), (r3v24 long) binds: [B:26:0x00c2, B:45:0x0172] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r5v22 or1) = (r5v4 or1), (r5v23 or1) binds: [B:26:0x00c2, B:45:0x0172] A[DONT_GENERATE, DONT_INLINE]
      0x0176: PHI (r12v34 java.lang.Object) = (r12v13 java.lang.Object), (r12v41 java.lang.Object) binds: [B:26:0x00c2, B:45:0x0172] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x017e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0193 A[PHI: r0 r1 r2 r3 r5
      0x0193: PHI (r0v18 cv5) = (r0v1 cv5), (r0v19 cv5) binds: [B:25:0x00b7, B:50:0x018f] A[DONT_GENERATE, DONT_INLINE]
      0x0193: PHI (r1v26 hc0) = (r1v12 hc0), (r1v27 hc0) binds: [B:25:0x00b7, B:50:0x018f] A[DONT_GENERATE, DONT_INLINE]
      0x0193: PHI (r2v8 hc0) = (r2v0 hc0), (r2v9 hc0) binds: [B:25:0x00b7, B:50:0x018f] A[DONT_GENERATE, DONT_INLINE]
      0x0193: PHI (r3v22 long) = (r3v6 long), (r3v23 long) binds: [B:25:0x00b7, B:50:0x018f] A[DONT_GENERATE, DONT_INLINE]
      0x0193: PHI (r5v21 or1) = (r5v5 or1), (r5v22 or1) binds: [B:25:0x00b7, B:50:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x01a6 A[PHI: r0 r1 r2 r3 r5 r12
      0x01a6: PHI (r0v17 cv5) = (r0v1 cv5), (r0v18 cv5) binds: [B:24:0x00aa, B:53:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r1v24 hc0) = (r1v13 hc0), (r1v26 hc0) binds: [B:24:0x00aa, B:53:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r2v7 hc0) = (r2v0 hc0), (r2v8 hc0) binds: [B:24:0x00aa, B:53:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r3v21 long) = (r3v7 long), (r3v22 long) binds: [B:24:0x00aa, B:53:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r5v19 or1) = (r5v6 or1), (r5v21 or1) binds: [B:24:0x00aa, B:53:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r12v27 java.lang.Object) = (r12v14 java.lang.Object), (r12v33 java.lang.Object) binds: [B:24:0x00aa, B:53:0x01a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [rp1] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x01ac -> B:42:0x0156). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x022d -> B:127:0x022f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw4.x(java.lang.Object):java.lang.Object");
    }
}
