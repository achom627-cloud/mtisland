package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z7a {
    public static kt3 a;
    public static kt3 b;

    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r1.h(r6, r13) == r8) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
    
        if (r0 == r8) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [jc0] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [jc0] */
    /* JADX WARN: Type inference failed for: r2v5, types: [jc0] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00cb -> B:20:0x0050). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.ob0 r17, defpackage.jc0 r18, long r19, defpackage.sp1 r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7a.a(ob0, jc0, long, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004d -> B:26:0x006a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0060 -> B:25:0x0065). Please report as a decompilation issue!!! */
    public static final Object b(ob0 ob0Var, long j, sp1 sp1Var) {
        qb0 qb0Var;
        qb0 qb0Var2;
        long j2;
        ob0 ob0Var2;
        long j3;
        long j4;
        if (sp1Var instanceof qb0) {
            qb0Var = (qb0) sp1Var;
            int i = qb0Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qb0Var.b0 = i - Integer.MIN_VALUE;
            } else {
                qb0Var = new qb0(sp1Var);
            }
        } else {
            qb0Var = new qb0(sp1Var);
        }
        Object obj = qb0Var.a0;
        int i2 = qb0Var.b0;
        if (i2 == 0) {
            fy9.e(obj);
            qb0Var2 = qb0Var;
            j2 = j;
            if (j > 0 || ob0Var.g()) {
                return new Long(j2 - j);
            }
            d90 d90VarE = ob0Var.e();
            d90VarE.getClass();
            if (((int) d90VarE.W) == 0) {
                qb0Var2.X = ob0Var;
                qb0Var2.Y = j2;
                qb0Var2.Z = j;
                qb0Var2.b0 = 1;
                Object objH = ob0Var.h(1, qb0Var2);
                hr1 hr1Var = hr1.U;
                if (objH == hr1Var) {
                    return hr1Var;
                }
                ob0Var2 = ob0Var;
                j3 = j;
                j4 = j2;
                qb0Var = qb0Var2;
            }
            long jMin = Math.min(j, a8a.c(ob0Var.e()));
            a8a.a(ob0Var.e(), jMin);
            j -= jMin;
            if (j > 0) {
            }
            return new Long(j2 - j);
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j3 = qb0Var.Z;
        j4 = qb0Var.Y;
        ob0Var2 = qb0Var.X;
        fy9.e(obj);
        long j5 = j3;
        ob0Var = ob0Var2;
        j = j5;
        qb0Var2 = qb0Var;
        j2 = j4;
        long jMin2 = Math.min(j, a8a.c(ob0Var.e()));
        a8a.a(ob0Var.e(), jMin2);
        j -= jMin2;
        if (j > 0) {
        }
        return new Long(j2 - j);
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.LastPage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(5.59f, 7.41f, 10.18f, 12.0f);
        bj5VarK.i(-4.59f, 4.59f);
        bj5VarK.h(7.0f, 18.0f);
        bj5VarK.i(6.0f, -6.0f);
        j33.t(bj5VarK, -6.0f, -6.0f, -1.41f, 1.41f);
        hi0.B(bj5VarK, 16.0f, 6.0f, 2.0f, 12.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.n(6.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SystemUpdateAlt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(12.0f, 16.0f);
        bj5Var.i(4.0f, -4.0f);
        bj5Var.g(-3.0f);
        uq1.B(bj5Var, 13.0f, 3.0f, -2.0f, 9.0f);
        bj5Var.h(8.0f, 12.0f);
        bj5Var.i(4.0f, 4.0f);
        bj5Var.c();
        hi0.B(bj5Var, 21.0f, 3.0f, -6.0f, 1.99f);
        hi0.u(bj5Var, 6.0f, 14.03f, 3.0f, 19.02f);
        bj5Var.h(3.0f, 4.99f);
        bj5Var.g(6.0f);
        bj5Var.h(9.0f, 3.0f);
        bj5Var.h(3.0f, 3.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(14.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(18.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(23.0f, 5.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        kq5.C(bj5Var, 12.0f, 16.0f, 4.0f, -4.0f);
        uq1.C(bj5Var, -3.0f, 13.0f, 3.0f, -2.0f);
        bj5Var.o(9.0f);
        bj5Var.h(8.0f, 12.0f);
        bj5Var.i(4.0f, 4.0f);
        bj5Var.c();
        hi0.B(bj5Var, 21.0f, 3.0f, -6.0f, 1.99f);
        hi0.u(bj5Var, 6.0f, 14.03f, 3.0f, 19.02f);
        bj5Var.h(3.0f, 4.99f);
        bj5Var.g(6.0f);
        bj5Var.h(9.0f, 3.0f);
        bj5Var.h(3.0f, 3.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(14.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(18.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(23.0f, 5.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x02d3 A[Catch: all -> 0x02ee, TRY_LEAVE, TryCatch #6 {all -> 0x02ee, blocks: (B:127:0x0294, B:131:0x02cb, B:133:0x02d3, B:142:0x02f4, B:146:0x0313), top: B:254:0x0294 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02de  */
    /* JADX WARN: Code duplicated, block: B:141:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:150:0x033e A[Catch: all -> 0x039d, TryCatch #15 {all -> 0x039d, blocks: (B:148:0x0338, B:150:0x033e, B:152:0x0346), top: B:269:0x0338 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0385  */
    /* JADX WARN: Code duplicated, block: B:161:0x038c  */
    /* JADX WARN: Code duplicated, block: B:167:0x039f  */
    /* JADX WARN: Code duplicated, block: B:180:0x03d6 A[Catch: all -> 0x004c, TryCatch #4 {all -> 0x004c, blocks: (B:16:0x0045, B:217:0x04a3, B:219:0x04ab, B:224:0x04b8, B:225:0x04ce, B:197:0x042c, B:203:0x0458, B:205:0x0466, B:213:0x0488, B:200:0x0439, B:201:0x0451, B:178:0x03d0, B:180:0x03d6, B:182:0x03dc, B:187:0x03f3, B:192:0x0404, B:194:0x040c, B:226:0x04cf, B:227:0x04d6, B:230:0x04db, B:235:0x04e6, B:236:0x04fa, B:237:0x04fb, B:238:0x0524), top: B:251:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x03f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:192:0x0404 A[Catch: all -> 0x004c, TryCatch #4 {all -> 0x004c, blocks: (B:16:0x0045, B:217:0x04a3, B:219:0x04ab, B:224:0x04b8, B:225:0x04ce, B:197:0x042c, B:203:0x0458, B:205:0x0466, B:213:0x0488, B:200:0x0439, B:201:0x0451, B:178:0x03d0, B:180:0x03d6, B:182:0x03dc, B:187:0x03f3, B:192:0x0404, B:194:0x040c, B:226:0x04cf, B:227:0x04d6, B:230:0x04db, B:235:0x04e6, B:236:0x04fa, B:237:0x04fb, B:238:0x0524), top: B:251:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x040c A[Catch: all -> 0x004c, TryCatch #4 {all -> 0x004c, blocks: (B:16:0x0045, B:217:0x04a3, B:219:0x04ab, B:224:0x04b8, B:225:0x04ce, B:197:0x042c, B:203:0x0458, B:205:0x0466, B:213:0x0488, B:200:0x0439, B:201:0x0451, B:178:0x03d0, B:180:0x03d6, B:182:0x03dc, B:187:0x03f3, B:192:0x0404, B:194:0x040c, B:226:0x04cf, B:227:0x04d6, B:230:0x04db, B:235:0x04e6, B:236:0x04fa, B:237:0x04fb, B:238:0x0524), top: B:251:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x042a  */
    /* JADX WARN: Code duplicated, block: B:199:0x0434  */
    /* JADX WARN: Code duplicated, block: B:200:0x0439 A[Catch: all -> 0x004c, TryCatch #4 {all -> 0x004c, blocks: (B:16:0x0045, B:217:0x04a3, B:219:0x04ab, B:224:0x04b8, B:225:0x04ce, B:197:0x042c, B:203:0x0458, B:205:0x0466, B:213:0x0488, B:200:0x0439, B:201:0x0451, B:178:0x03d0, B:180:0x03d6, B:182:0x03dc, B:187:0x03f3, B:192:0x0404, B:194:0x040c, B:226:0x04cf, B:227:0x04d6, B:230:0x04db, B:235:0x04e6, B:236:0x04fa, B:237:0x04fb, B:238:0x0524), top: B:251:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0452  */
    /* JADX WARN: Code duplicated, block: B:205:0x0466 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #4 {all -> 0x004c, blocks: (B:16:0x0045, B:217:0x04a3, B:219:0x04ab, B:224:0x04b8, B:225:0x04ce, B:197:0x042c, B:203:0x0458, B:205:0x0466, B:213:0x0488, B:200:0x0439, B:201:0x0451, B:178:0x03d0, B:180:0x03d6, B:182:0x03dc, B:187:0x03f3, B:192:0x0404, B:194:0x040c, B:226:0x04cf, B:227:0x04d6, B:230:0x04db, B:235:0x04e6, B:236:0x04fa, B:237:0x04fb, B:238:0x0524), top: B:251:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x0482  */
    /* JADX WARN: Code duplicated, block: B:212:0x0486  */
    /* JADX WARN: Code duplicated, block: B:216:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:219:0x04ab A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #4 {all -> 0x004c, blocks: (B:16:0x0045, B:217:0x04a3, B:219:0x04ab, B:224:0x04b8, B:225:0x04ce, B:197:0x042c, B:203:0x0458, B:205:0x0466, B:213:0x0488, B:200:0x0439, B:201:0x0451, B:178:0x03d0, B:180:0x03d6, B:182:0x03dc, B:187:0x03f3, B:192:0x0404, B:194:0x040c, B:226:0x04cf, B:227:0x04d6, B:230:0x04db, B:235:0x04e6, B:236:0x04fa, B:237:0x04fb, B:238:0x0524), top: B:251:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x04b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:226:0x04cf A[Catch: all -> 0x004c, TryCatch #4 {all -> 0x004c, blocks: (B:16:0x0045, B:217:0x04a3, B:219:0x04ab, B:224:0x04b8, B:225:0x04ce, B:197:0x042c, B:203:0x0458, B:205:0x0466, B:213:0x0488, B:200:0x0439, B:201:0x0451, B:178:0x03d0, B:180:0x03d6, B:182:0x03dc, B:187:0x03f3, B:192:0x0404, B:194:0x040c, B:226:0x04cf, B:227:0x04d6, B:230:0x04db, B:235:0x04e6, B:236:0x04fa, B:237:0x04fb, B:238:0x0524), top: B:251:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:230:0x04db A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #4 {all -> 0x004c, blocks: (B:16:0x0045, B:217:0x04a3, B:219:0x04ab, B:224:0x04b8, B:225:0x04ce, B:197:0x042c, B:203:0x0458, B:205:0x0466, B:213:0x0488, B:200:0x0439, B:201:0x0451, B:178:0x03d0, B:180:0x03d6, B:182:0x03dc, B:187:0x03f3, B:192:0x0404, B:194:0x040c, B:226:0x04cf, B:227:0x04d6, B:230:0x04db, B:235:0x04e6, B:236:0x04fa, B:237:0x04fb, B:238:0x0524), top: B:251:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x04e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:235:0x04e6 A[Catch: all -> 0x004c, TRY_ENTER, TryCatch #4 {all -> 0x004c, blocks: (B:16:0x0045, B:217:0x04a3, B:219:0x04ab, B:224:0x04b8, B:225:0x04ce, B:197:0x042c, B:203:0x0458, B:205:0x0466, B:213:0x0488, B:200:0x0439, B:201:0x0451, B:178:0x03d0, B:180:0x03d6, B:182:0x03dc, B:187:0x03f3, B:192:0x0404, B:194:0x040c, B:226:0x04cf, B:227:0x04d6, B:230:0x04db, B:235:0x04e6, B:236:0x04fa, B:237:0x04fb, B:238:0x0524), top: B:251:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x04fb A[Catch: all -> 0x004c, TryCatch #4 {all -> 0x004c, blocks: (B:16:0x0045, B:217:0x04a3, B:219:0x04ab, B:224:0x04b8, B:225:0x04ce, B:197:0x042c, B:203:0x0458, B:205:0x0466, B:213:0x0488, B:200:0x0439, B:201:0x0451, B:178:0x03d0, B:180:0x03d6, B:182:0x03dc, B:187:0x03f3, B:192:0x0404, B:194:0x040c, B:226:0x04cf, B:227:0x04d6, B:230:0x04db, B:235:0x04e6, B:236:0x04fa, B:237:0x04fb, B:238:0x0524), top: B:251:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:241:0x0529  */
    /* JADX WARN: Code duplicated, block: B:276:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x014d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0155  */
    /* JADX WARN: Code duplicated, block: B:52:0x0166 A[Catch: all -> 0x03b5, TryCatch #10 {all -> 0x03b5, blocks: (B:50:0x0160, B:52:0x0166, B:54:0x016c, B:119:0x026d), top: B:259:0x0160 }] */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0160, code lost:
    
        r7 = r8;
        r8 = r9;
        r9 = r10;
        r12 = r15;
        r20 = 1;
        r10 = r0;
        r0 = r2;
        r2 = r3;
        r3 = r5;
        r14 = r13;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:200:0x0439, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:235:0x04e6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:237:0x04fb, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [ob0] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v19, types: [ob0] */
    /* JADX WARN: Type inference failed for: r0v4, types: [ob0] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r0v95 */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12, types: [ob0] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v15, types: [ob0] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v20, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r1v27, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43, types: [rb0, sp1] */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13, types: [rb0, sp1] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [rb0, sp1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v6, types: [ob0] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r35v1 */
    /* JADX WARN: Type inference failed for: r36v4, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r36v7 */
    /* JADX WARN: Type inference failed for: r37v1 */
    /* JADX WARN: Type inference failed for: r37v3 */
    /* JADX WARN: Type inference failed for: r37v4 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v20, types: [rb0, sp1] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v5, types: [rb0, sp1] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2, types: [j26] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:156:0x0374 -> B:263:0x037d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(defpackage.ob0 r35, defpackage.h91 r36, long r37, boolean r39, boolean r40, defpackage.sp1 r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7a.e(ob0, h91, long, boolean, boolean, sp1):java.lang.Object");
    }

    public static final void f(j26 j26Var, Appendable appendable, jx6 jx6Var, i26 i26Var, long j) throws IOException {
        if (j26Var.U != null) {
            g(j26Var, jx6Var, i26Var, j);
        } else if (j > 0) {
            jx6Var.n(j);
            appendable.append(aj8.b(jx6Var.d(), j));
            i26Var.U += j;
        }
    }

    public static final void g(j26 j26Var, jx6 jx6Var, i26 i26Var, long j) throws EOFException {
        if (j > 0) {
            if (j26Var.U == null) {
                j26Var.U = new d90();
            }
            d90 d90Var = (d90) j26Var.U;
            d90Var.getClass();
            jx6Var.getClass();
            if (j < 0) {
                ev2.g(kq5.m(j, "byteCount (", ") < 0"));
                return;
            }
            long j2 = j;
            while (j2 > 0) {
                long jL = jx6Var.L(d90Var, j2);
                if (jL == -1) {
                    throw new EOFException(j33.p(kq5.s(j, "Source exhausted before reading ", " bytes. Only "), j - j2, " were read."));
                }
                j2 -= jL;
            }
            i26Var.U += j;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[PHI: r9 r11
      0x0057: PHI (r9v4 jx6) = (r9v0 jx6), (r9v6 jx6) binds: [B:15:0x003d, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r11v2 boolean) = (r11v0 boolean), (r11v3 boolean) binds: [B:15:0x003d, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(jx6 jx6Var, ob0 ob0Var, boolean z, sp1 sp1Var) {
        sb0 sb0Var;
        if (sp1Var instanceof sb0) {
            sb0Var = (sb0) sp1Var;
            int i = sb0Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                sb0Var.a0 = i - Integer.MIN_VALUE;
            } else {
                sb0Var = new sb0(sp1Var);
            }
        } else {
            sb0Var = new sb0(sp1Var);
        }
        Object objH = sb0Var.Z;
        int i2 = sb0Var.a0;
        if (i2 == 0) {
            fy9.e(objH);
            if (a8a.c(jx6Var) < 2) {
                sb0Var.X = jx6Var;
                sb0Var.Y = z;
                sb0Var.a0 = 1;
                objH = ob0Var.h(2, sb0Var);
                Object obj = hr1.U;
                if (objH == obj) {
                    return obj;
                }
            } else if (jx6Var.d().g(1L) == 10) {
                a8a.a(jx6Var, 2L);
                return Boolean.TRUE;
            }
            if (z) {
                return Boolean.FALSE;
            }
            a8a.a(jx6Var, 1L);
            return Boolean.TRUE;
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = sb0Var.Y;
        jx6Var = sb0Var.X;
        fy9.e(objH);
        if (((Boolean) objH).booleanValue()) {
            if (jx6Var.d().g(1L) == 10) {
                a8a.a(jx6Var, 2L);
                return Boolean.TRUE;
            }
        }
        if (z) {
            return Boolean.FALSE;
        }
        a8a.a(jx6Var, 1L);
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Comparable i(ob0 ob0Var, int i, sp1 sp1Var) {
        tb0 tb0Var;
        if (sp1Var instanceof tb0) {
            tb0Var = (tb0) sp1Var;
            int i2 = tb0Var.a0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tb0Var.a0 = i2 - Integer.MIN_VALUE;
            } else {
                tb0Var = new tb0(sp1Var);
            }
        } else {
            tb0Var = new tb0(sp1Var);
        }
        Object objH = tb0Var.Z;
        int i3 = tb0Var.a0;
        if (i3 == 0) {
            fy9.e(objH);
            if (!ob0Var.g()) {
                tb0Var.X = ob0Var;
                tb0Var.Y = i;
                tb0Var.a0 = 1;
                objH = ob0Var.h(i, tb0Var);
                hr1 hr1Var = hr1.U;
                if (objH == hr1Var) {
                    return hr1Var;
                }
            }
            return null;
        }
        if (i3 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = tb0Var.Y;
        ob0Var = tb0Var.X;
        fy9.e(objH);
        if (((Boolean) objH).booleanValue()) {
            d90 d90VarE = ob0Var.e();
            d90VarE.getClass();
            return new hc0(g5a.c(new f16(new jk5(d90VarE)), i));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0046 -> B:24:0x005b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0057 -> B:23:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object j(defpackage.ob0 r4, defpackage.sp1 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof defpackage.ub0
            if (r0 == 0) goto L13
            r0 = r5
            ub0 r0 = (defpackage.ub0) r0
            int r1 = r0.a0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.a0 = r1
            goto L18
        L13:
            ub0 r0 = new ub0
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.Z
            int r1 = r0.a0
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            d90 r4 = r0.Y
            ob0 r1 = r0.X
            defpackage.fy9.e(r5)
            goto L59
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r4)
            r4 = 0
            return r4
        L30:
            defpackage.fy9.e(r5)
            d90 r5 = new d90
            r5.<init>()
        L38:
            boolean r1 = r4.g()
            if (r1 != 0) goto L63
            d90 r1 = r4.e()
            boolean r1 = r1.J()
            if (r1 == 0) goto L5b
            r0.X = r4
            r0.Y = r5
            r0.a0 = r2
            java.lang.Object r1 = r4.h(r2, r0)
            hr1 r3 = defpackage.hr1.U
            if (r1 != r3) goto L57
            return r3
        L57:
            r1 = r4
            r4 = r5
        L59:
            r5 = r4
            r4 = r1
        L5b:
            d90 r1 = r4.e()
            r5.y(r1)
            goto L38
        L63:
            java.lang.Throwable r4 = r4.b()
            if (r4 != 0) goto L6a
            return r5
        L6a:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7a.j(ob0, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[PHI: r10 r11 r12
      0x0063: PHI (r10v5 ob0) = (r10v11 ob0), (r10v7 ob0) binds: [B:18:0x004c, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r11v6 d90) = (r11v5 d90), (r11v7 d90) binds: [B:18:0x004c, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r12v7 int) = (r12v6 int), (r12v8 int) binds: [B:18:0x004c, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004c -> B:24:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005f -> B:23:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object k(defpackage.or1 r10, int r11, defpackage.sp1 r12) {
        /*
            boolean r0 = r12 instanceof defpackage.vb0
            if (r0 == 0) goto L13
            r0 = r12
            vb0 r0 = (defpackage.vb0) r0
            int r1 = r0.b0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b0 = r1
            goto L18
        L13:
            vb0 r0 = new vb0
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.a0
            int r1 = r0.b0
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            int r10 = r0.Z
            d90 r11 = r0.Y
            ob0 r1 = r0.X
            defpackage.fy9.e(r12)
            goto L61
        L2b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r10)
            r10 = 0
            return r10
        L32:
            defpackage.fy9.e(r12)
            d90 r12 = new d90
            r12.<init>()
            r9 = r12
            r12 = r11
            r11 = r9
        L3d:
            long r3 = r11.W
            long r5 = (long) r12
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 >= 0) goto L93
            d90 r1 = r10.e()
            boolean r1 = r1.J()
            if (r1 == 0) goto L63
            r0.X = r10
            r0.Y = r11
            r0.Z = r12
            r0.b0 = r2
            java.lang.Object r1 = r10.h(r2, r0)
            hr1 r3 = defpackage.hr1.U
            if (r1 != r3) goto L5f
            return r3
        L5f:
            r1 = r10
            r10 = r12
        L61:
            r12 = r10
            r10 = r1
        L63:
            boolean r1 = r10.g()
            if (r1 != 0) goto L93
            d90 r1 = r10.e()
            long r3 = defpackage.a8a.c(r1)
            long r5 = (long) r12
            long r7 = r11.W
            long r7 = r5 - r7
            int r1 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r1 <= 0) goto L85
            d90 r1 = r10.e()
            long r3 = r11.W
            long r5 = r5 - r3
            r1.m(r11, r5)
            goto L3d
        L85:
            d90 r1 = r10.e()
            long r3 = r1.z(r11)
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r3)
            goto L3d
        L93:
            long r0 = r11.W
            long r2 = (long) r12
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 < 0) goto L9b
            return r11
        L9b:
            java.io.EOFException r10 = new java.io.EOFException
            java.lang.String r0 = "Not enough data available, required "
            java.lang.String r1 = " bytes but only "
            java.lang.StringBuilder r12 = defpackage.hi0.o(r12, r0, r1)
            long r0 = r11.W
            java.lang.String r11 = " available"
            java.lang.String r11 = defpackage.j33.p(r12, r0, r11)
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7a.k(or1, int, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (b(r6, r7, r0) == r5) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(defpackage.ob0 r6, defpackage.hc0 r7, defpackage.sp1 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.wb0
            if (r0 == 0) goto L13
            r0 = r8
            wb0 r0 = (defpackage.wb0) r0
            int r1 = r0.a0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.a0 = r1
            goto L18
        L13:
            wb0 r0 = new wb0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.Z
            int r1 = r0.a0
            r2 = 0
            r3 = 2
            r4 = 1
            hr1 r5 = defpackage.hr1.U
            if (r1 == 0) goto L39
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.fy9.e(r8)
            goto L63
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r6)
            return r2
        L31:
            hc0 r7 = r0.Y
            ob0 r6 = r0.X
            defpackage.fy9.e(r8)
            goto L4c
        L39:
            defpackage.fy9.e(r8)
            byte[] r8 = r7.U
            int r8 = r8.length
            r0.X = r6
            r0.Y = r7
            r0.a0 = r4
            java.lang.Comparable r8 = i(r6, r8, r0)
            if (r8 != r5) goto L4c
            goto L62
        L4c:
            boolean r8 = defpackage.oz3.d(r8, r7)
            if (r8 == 0) goto L66
            byte[] r7 = r7.U
            int r7 = r7.length
            long r7 = (long) r7
            r0.X = r2
            r0.Y = r2
            r0.a0 = r3
            java.lang.Object r6 = b(r6, r7, r0)
            if (r6 != r5) goto L63
        L62:
            return r5
        L63:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L66:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7a.l(ob0, hc0, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v3, types: [byte[], java.io.Serializable] */
    public static final Serializable m(ob0 ob0Var, sp1 sp1Var) throws Throwable {
        xb0 xb0Var;
        if (sp1Var instanceof xb0) {
            xb0Var = (xb0) sp1Var;
            int i = xb0Var.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                xb0Var.Y = i - Integer.MIN_VALUE;
            } else {
                xb0Var = new xb0(sp1Var);
            }
        } else {
            xb0Var = new xb0(sp1Var);
        }
        Object objJ = xb0Var.X;
        int i2 = xb0Var.Y;
        if (i2 == 0) {
            fy9.e(objJ);
            xb0Var.Y = 1;
            objJ = j(ob0Var, xb0Var);
            hr1 hr1Var = hr1.U;
            if (objJ == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objJ);
        }
        d90 d90Var = (d90) objJ;
        return g5a.c(d90Var, (int) d90Var.W);
    }
}
