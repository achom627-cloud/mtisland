package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ca4 implements y74 {
    public final va4 a;

    public ca4(va4 va4Var) {
        this.a = va4Var;
    }

    @Override // defpackage.y74
    public final int a() {
        return this.a.g().l;
    }

    @Override // defpackage.y74
    public final int b() {
        return ((qa4) df1.P(this.a.g().m)).a;
    }

    @Override // defpackage.y74
    public final boolean c() {
        return !this.a.g().m.isEmpty();
    }

    @Override // defpackage.y74
    public final int d() {
        int i;
        va4 va4Var = this.a;
        int size = 0;
        if (va4Var.g().m.isEmpty()) {
            return 0;
        }
        oa4 oa4VarG = va4Var.g();
        oa4 oa4Var = pa4.a;
        vd5 vd5Var = oa4VarG.v;
        long j = oa4VarG.n;
        vd5 vd5Var2 = vd5.U;
        int i2 = (int) (vd5Var == vd5Var2 ? j & 4294967295L : j >> 32);
        oa4 oa4VarG2 = va4Var.g();
        List list = oa4VarG2.m;
        if (!list.isEmpty()) {
            int size2 = list.size();
            int i3 = 0;
            while (size < size2) {
                qa4 qa4Var = (qa4) list.get(size);
                i3 += (int) (oa4VarG2.v == vd5Var2 ? qa4Var.v & 4294967295L : qa4Var.v >> 32);
                size++;
            }
            size = (i3 / list.size()) + oa4VarG2.s;
        }
        if (size != 0 && (i = i2 / size) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.y74
    public final int e() {
        return ((gi5) this.a.c.f).a();
    }
}
