package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ic5 extends ld5 {
    public static final ic5 c = new ic5(0, 2, 1);

    @Override // defpackage.ld5
    public final void a(vz vzVar, yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var) {
        int i = ((qx3) vzVar.f(0)).a;
        List list = (List) vzVar.f(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            int i3 = i + i2;
            yrVar.c(i3, obj);
            yrVar.f(i3, obj);
        }
    }
}
