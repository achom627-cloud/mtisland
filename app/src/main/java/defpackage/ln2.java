package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ln2 extends cu7 {
    public final s62 b;
    public final b52 c;
    public final MIRepository d;
    public final g06 e;
    public final dq6 f;
    public final e06 g;
    public final tz6 h;
    public final g06 i;
    public final tz6 j;
    public final g06 k;
    public final tz6 l;
    public final g06 m;

    public ln2(s62 s62Var, b52 b52Var, MIRepository mIRepository, es esVar, g32 g32Var) {
        s62Var.getClass();
        b52Var.getClass();
        mIRepository.getClass();
        esVar.getClass();
        g32Var.getClass();
        this.b = s62Var;
        this.c = b52Var;
        this.d = mIRepository;
        t13 t13VarD = g32Var.d();
        da2 da2Var = af2.a;
        this.e = pz9.s(pz9.n(t13VarD, o92.W), lv9.b(this), new lz6(5000L, Long.MAX_VALUE), Boolean.FALSE);
        dq6 dq6VarB = es9.b(0, 7, null);
        this.f = dq6VarB;
        this.g = pz9.a(dq6VarB);
        tz6 tz6VarA = ws9.a(new ru2(11));
        this.h = tz6VarA;
        this.i = pz9.b(tz6VarA);
        rv2 rv2Var = rv2.U;
        tz6 tz6VarA2 = ws9.a(new nv2(rv2Var));
        this.j = tz6VarA2;
        this.k = pz9.b(tz6VarA2);
        ArrayList arrayList = new ArrayList();
        ft2 ft2Var = rv2.D0;
        ft2Var.getClass();
        i0 i0Var = new i0(0, ft2Var);
        while (i0Var.hasNext()) {
            Object next = i0Var.next();
            if (((rv2) next) != rv2Var) {
                arrayList.add(next);
            }
        }
        tz6 tz6VarA3 = ws9.a(arrayList);
        this.l = tz6VarA3;
        this.m = pz9.b(tz6VarA3);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0099  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f7 A[PHI: r4 r11 r12 r13 r15
      0x00f7: PHI (r4v1 nv2) = (r4v4 nv2), (r4v6 nv2) binds: [B:54:0x00f6, B:49:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r11v0 rv2) = (r11v1 rv2), (r11v2 rv2) binds: [B:54:0x00f6, B:49:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r12v0 java.util.Iterator) = (r12v1 java.util.Iterator), (r12v2 java.util.Iterator) binds: [B:54:0x00f6, B:49:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r13v0 nv2) = (r13v1 nv2), (r13v2 nv2) binds: [B:54:0x00f6, B:49:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r15v0 jq3) = (r15v1 jq3), (r15v5 jq3) binds: [B:54:0x00f6, B:49:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:60:0x0112  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v6, types: [jq3, nv2] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x010f -> B:62:0x0115). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0112 -> B:61:0x0114). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object e(defpackage.ln2 r17, defpackage.sp1 r18) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln2.e(ln2, sp1):java.lang.Object");
    }
}
