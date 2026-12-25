package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ g5(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, z34] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v3, types: [yx4] */
    /* JADX WARN: Type inference failed for: r9v2, types: [yx4] */
    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                xq7.U((q05) obj);
                return mm7.a;
            case 1:
                ArrayList arrayList = ((ua3) obj).a;
                hy4 hy4Var = new hy4(arrayList.size());
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ?? r4 = (z34) arrayList.get(i2);
                    Object obj2 = r4.b;
                    int i3 = r4.a;
                    Object g14Var = obj2 != null ? new g14(Integer.valueOf(i3), r4.b) : Integer.valueOf(i3);
                    int iF = hy4Var.f(g14Var);
                    boolean z = iF < 0;
                    Object obj3 = z ? null : hy4Var.c[iF];
                    if (obj3 != null) {
                        if (obj3 instanceof yx4) {
                            ?? r8 = (yx4) obj3;
                            r8.a(r4);
                            r4 = r8;
                        } else {
                            Object[] objArr = a95.a;
                            ?? yx4Var = new yx4(2);
                            yx4Var.a(obj3);
                            yx4Var.a(r4);
                            r4 = yx4Var;
                        }
                    }
                    if (z) {
                        int i4 = ~iF;
                        hy4Var.b[i4] = g14Var;
                        hy4Var.c[i4] = r4;
                    } else {
                        hy4Var.c[iF] = r4;
                    }
                }
                return new fw4(hy4Var);
            case 2:
                return Float.valueOf(((Number) ((qz6) obj).getValue()).floatValue());
            default:
                return new Boolean(((sa8) obj).f());
        }
    }
}
