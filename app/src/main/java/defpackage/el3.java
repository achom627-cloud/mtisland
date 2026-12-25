package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class el3 {
    public int a;
    public float b;
    public final Object c;

    public el3(qc7 qc7Var) {
        this.c = qc7Var;
        this.a = -1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public float a(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        qc7 qc7Var = (qc7) this.c;
        int i2 = 1;
        if (z) {
            int iB = e8a.b(qc7Var.f, i, z);
            int lineStart = qc7Var.f.getLineStart(iB);
            int iF = qc7Var.f(iB);
            if (i == lineStart || i == iF) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i3 = i * 4;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.a == i4) {
            return this.b;
        }
        float fJ = z3 ? qc7Var.j(i, z) : qc7Var.k(i, z);
        if (z2) {
            this.a = i4;
            this.b = fJ;
        }
        return fJ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(float f, sp1 sp1Var) {
        b36 b36Var;
        if (sp1Var instanceof b36) {
            b36Var = (b36) sp1Var;
            int i = b36Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                b36Var.Z = i - Integer.MIN_VALUE;
            } else {
                b36Var = new b36(this, sp1Var);
            }
        } else {
            b36Var = new b36(this, sp1Var);
        }
        Object objK = b36Var.X;
        int i2 = b36Var.Z;
        if (i2 == 0) {
            fy9.e(objK);
            fa faVar = (fa) this.c;
            Float f2 = new Float(f);
            b36Var.Z = 1;
            objK = faVar.k(f2, b36Var);
            hr1 hr1Var = hr1.U;
            if (objK == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objK);
        }
        this.b += ((Number) objK).floatValue();
        return mm7.a;
    }

    public el3(int i, fa faVar) {
        this.a = i;
        this.c = faVar;
    }
}
