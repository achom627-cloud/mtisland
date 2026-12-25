package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h86 extends r64 {
    public static final h86 c = new h86("Undefined intrinsics block and it is required", 0);
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h86(String str, int i) {
        super(str);
        this.b = i;
    }

    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j) {
        switch (this.b) {
            case 0:
                int size = list.size();
                lr2 lr2Var = lr2.U;
                if (size == 0) {
                    return vn4Var.p0(in1.j(j), in1.i(j), lr2Var, new an3(14));
                }
                if (size == 1) {
                    tl5 tl5VarE = ((nn4) list.get(0)).e(j);
                    return vn4Var.p0(jn1.g(tl5VarE.U, j), jn1.f(tl5VarE.V, j), lr2Var, new d0(tl5VarE, 16));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i = 0; i < size2; i++) {
                    tl5 tl5VarE2 = ((nn4) list.get(i)).e(j);
                    iMax = Math.max(tl5VarE2.U, iMax);
                    iMax2 = Math.max(tl5VarE2.V, iMax2);
                    arrayList.add(tl5VarE2);
                }
                return vn4Var.p0(jn1.g(iMax, j), jn1.f(iMax2, j), lr2Var, new ae(2, arrayList));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
