package defpackage;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yz implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;

    public /* synthetic */ yz(zf zfVar, int i, int i2) {
        this.U = 1;
        this.X = zfVar;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        int i2 = this.W;
        int i3 = this.V;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.X;
        switch (i) {
            case 0:
                tx3 tx3Var = (tx3) obj;
                da2 da2Var = af2.a;
                t7a.e(l69.a(o92.W), null, null, new a00(tx3Var, this.V, this.W, (oy4) obj2, (rp1) null), 3);
                break;
            case 1:
                zf zfVar = (zf) obj2;
                uh5 uh5Var = (uh5) obj;
                uf ufVar = uh5Var.a;
                int iD = uh5Var.d(i3);
                int iD2 = uh5Var.d(i2);
                CharSequence charSequence = ufVar.e;
                if (iD < 0 || iD > iD2 || iD2 > charSequence.length()) {
                    int length = charSequence.length();
                    StringBuilder sbN = hi0.n(iD, iD2, "start(", ") or end(", ") is out of range [0..");
                    sbN.append(length);
                    sbN.append("], or start > end!");
                    wv3.a(sbN.toString());
                }
                Path path = new Path();
                qc7 qc7Var = ufVar.d;
                qc7Var.f.getSelectionPath(iD, iD2, path);
                int i4 = qc7Var.h;
                if (i4 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i4);
                }
                zf zfVar2 = new zf(path);
                zfVar2.n((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(uh5Var.f)) & 4294967295L));
                zf.a(zfVar, zfVar2);
                break;
            default:
                z83 z83Var = (z83) obj2;
                zk6 zk6Var = (zk6) obj;
                zk6Var.getClass();
                xk6.k(zk6Var, 4);
                boolean z = i3 == i2;
                yk6 yk6Var = wk6.K;
                o34 o34Var = xk6.a[23];
                Boolean boolValueOf = Boolean.valueOf(z);
                yk6Var.getClass();
                zk6Var.b(yk6Var, boolValueOf);
                xk6.b(zk6Var, new qw4(i3, 1, z83Var));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ yz(Object obj, int i, int i2, int i3) {
        this.U = i3;
        this.V = i;
        this.W = i2;
        this.X = obj;
    }
}
