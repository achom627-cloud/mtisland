package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k9a {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Code duplicated, block: B:112:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd A[Catch: l04 -> 0x01bf, TryCatch #1 {l04 -> 0x01bf, blocks: (B:37:0x00c8, B:38:0x00ca, B:39:0x00cd, B:58:0x011c, B:40:0x00d6), top: B:112:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6 A[Catch: l04 -> 0x01bf, TRY_LEAVE, TryCatch #1 {l04 -> 0x01bf, blocks: (B:37:0x00c8, B:38:0x00ca, B:39:0x00cd, B:58:0x011c, B:40:0x00d6), top: B:112:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e2 A[Catch: l04 -> 0x01b9, TRY_ENTER, TRY_LEAVE, TryCatch #6 {l04 -> 0x01b9, blocks: (B:35:0x00c4, B:42:0x00e2, B:57:0x010b, B:59:0x0121, B:63:0x0136, B:67:0x013e), top: B:121:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0108  */
    /* JADX WARN: Code duplicated, block: B:56:0x010a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0133  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:65:0x0139  */
    /* JADX WARN: Code duplicated, block: B:66:0x013c  */
    /* JADX WARN: Code duplicated, block: B:76:0x018e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [q94] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, q94] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4, types: [boolean] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x018e -> B:118:0x0199). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.q94 r28, int r29, int r30, int r31, defpackage.dc2 r32, defpackage.sp1 r33) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k9a.a(q94, int, int, int, dc2, sp1):java.lang.Object");
    }

    public static final boolean b(boolean z, q94 q94Var, int i, int i2) {
        if (z) {
            if (q94Var.c() > i) {
                return true;
            }
            return q94Var.c() == i && q94Var.d() > i2;
        }
        if (q94Var.c() < i) {
            return true;
        }
        return q94Var.c() == i && q94Var.d() < i2;
    }

    public static final boolean c(q94 q94Var, int i) {
        return i <= q94Var.e() && q94Var.c() <= i;
    }

    public static void d(ac7 ac7Var, ia7 ia7Var, sc7 sc7Var, c64 c64Var, jc7 jc7Var, boolean z, s95 s95Var) {
        x16 x16VarB;
        if (z) {
            int iL = s95Var.l(ad7.e(ac7Var.b));
            String str = pa7.a;
            if (iL < sc7Var.a.a.V.length()) {
                x16VarB = sc7Var.b(iL);
            } else {
                x16VarB = iL != 0 ? sc7Var.b(iL - 1) : new x16(0.0f, 0.0f, 1.0f, (int) (pa7.a(ia7Var.b, ia7Var.g, ia7Var.h) & 4294967295L));
            }
            float f = x16VarB.b;
            float f2 = x16VarB.a;
            long jT = c64Var.T((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
            x16 x16VarC = nv9.c((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jT & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jT >> 32)))) << 32), (((long) Float.floatToRawIntBits(x16VarB.c - f2)) << 32) | (((long) Float.floatToRawIntBits(x16VarB.d - f)) & 4294967295L));
            if (oz3.d((jc7) jc7Var.a.b.get(), jc7Var)) {
                jc7Var.b.h(x16VarC);
            }
        }
    }
}
