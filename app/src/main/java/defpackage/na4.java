package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class na4 implements m84 {
    public final /* synthetic */ va4 a;
    public final /* synthetic */ ta4 b;
    public final /* synthetic */ x83 c;
    public final /* synthetic */ wf5 d;
    public final /* synthetic */ gr1 e;
    public final /* synthetic */ rg3 f;

    public na4(va4 va4Var, ta4 ta4Var, r84 r84Var, wf5 wf5Var, gr1 gr1Var, rg3 rg3Var) {
        this.a = va4Var;
        this.b = ta4Var;
        this.c = r84Var;
        this.d = wf5Var;
        this.e = gr1Var;
        this.f = rg3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v21, types: [int[]] */
    /* JADX WARN: Type inference failed for: r3v22, types: [cf] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [int[]] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [int[]] */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [int] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.m84
    public final un4 a(n84 n84Var, long j) {
        ds1 ds1Var;
        boolean z;
        Integer numValueOf;
        ?? r8;
        ?? E;
        n37 n37Var = n84Var.V;
        wf5 wf5Var = this.d;
        float f = wf5Var.d;
        float f2 = wf5Var.b;
        va4 va4Var = this.a;
        va4Var.v.getValue();
        boolean z2 = va4Var.a || n37Var.v();
        x58.a(j, vd5.U);
        ta4 ta4Var = this.b;
        if (ta4Var.d != null && in1.b(ta4Var.b, j) && ta4Var.c == n37Var.b()) {
            ds1 ds1Var2 = ta4Var.d;
            ds1Var2.getClass();
            ds1Var = ds1Var2;
        } else {
            ta4Var.b = j;
            ta4Var.c = n37Var.b();
            ds1 ds1Var3 = (ds1) ta4Var.a.k(n84Var, new in1(j));
            ta4Var.d = ds1Var3;
            ds1Var = ds1Var3;
        }
        fa4 fa4Var = (fa4) this.c.c();
        n37Var.getLayoutDirection();
        int iW = n37Var.W(f2);
        n37Var.getLayoutDirection();
        ds1 ds1Var4 = ds1Var;
        int iW2 = n37Var.W(f);
        int iW3 = n37Var.W(ze9.g(wf5Var, n37Var.getLayoutDirection()));
        int iG = (in1.g(j) - iW) - iW2;
        long j2 = (((long) iW3) << 32) | (((long) iW) & 4294967295L);
        int iW4 = n37Var.W(ze9.f(wf5Var, n37Var.getLayoutDirection()) + ze9.g(wf5Var, n37Var.getLayoutDirection()));
        int iW5 = n37Var.W(f + f2);
        kx4 kx4VarF = w8a.f(fa4Var, va4Var.s, va4Var.k);
        long jA = in1.a(j, jn1.g(iW4, j), 0, jn1.f(iW5, j), 0, 10);
        int iW6 = n37Var.W(0.0f);
        boolean zV = n37Var.v();
        oa4 oa4Var = va4Var.b;
        ka4 ka4Var = new ka4(va4Var, kx4VarF, fa4Var, ds1Var4, jA, true, n84Var, iG, j2, iW, iW2, iW6, this.e, z2, oa4Var != null ? oa4Var.m : null, this.f);
        ra4 ra4Var = va4Var.c;
        int[] iArr = (int[]) ra4Var.d;
        Object obj = ra4Var.h;
        iArr.getClass();
        if (iArr.length > 0) {
            z = false;
            numValueOf = Integer.valueOf(iArr[0]);
        } else {
            z = false;
            numValueOf = null;
        }
        int iA = g9a.a(numValueOf != null ? numValueOf.intValue() : z, fa4Var, obj);
        boolean zE = bt.e(iArr, iA);
        ?? r4 = iArr;
        if (!zE) {
            ((p84) ra4Var.i).b(iA);
            dw6 dw6VarD = x4a.d();
            z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
            dw6 dw6VarE = x4a.e(dw6VarD);
            try {
                int[] iArr2 = (int[]) ((mn) ra4Var.c).k(Integer.valueOf(iA), Integer.valueOf(iArr.length));
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                ra4Var.d = iArr2;
                ((gi5) ra4Var.f).i(ra4.a(iArr2));
                r4 = iArr2;
            } catch (Throwable th) {
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                throw th;
            }
        }
        ?? r2 = (int[]) ra4Var.e;
        int length = r4.length;
        int i = ka4Var.s;
        ?? r5 = r4;
        if (length != i) {
            ?? r3 = ka4Var.r;
            r3.s();
            ?? r9 = new int[i];
            ?? r11 = z;
            while (r11 < i) {
                if (r11 >= r4.length || (E = r4[r11]) == -1) {
                    E = r11 == 0 ? z : s9a.e(r9, ((long) r11) & 4294967295L) + 1;
                }
                r9[r11] = E;
                r3.v(E, r11);
                r11++;
            }
            r5 = r9;
        }
        int length2 = r2.length;
        ?? r6 = r2;
        if (length2 != i) {
            ?? r7 = new int[i];
            ?? r12 = z;
            while (r12 < i) {
                if (r12 < r2.length) {
                    r8 = r2[r12];
                } else {
                    r8 = r12 == 0 ? z : r7[r12 - 1];
                }
                r7[r12] = r8;
                r12++;
            }
            r6 = r7;
        }
        oa4 oa4VarF = s9a.f(ka4Var, Math.round((zV || !va4Var.a) ? va4Var.o : ((Number) ((bm) va4Var.w.W).V.getValue()).floatValue()), r5, r6, true);
        va4Var.f(oa4VarF, n37Var.v(), z);
        return oa4VarF;
    }
}
