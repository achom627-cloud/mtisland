package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qg implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ qg(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return oz3.e(((ou5) obj2).a, ((ou5) obj).a);
            case 1:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 2:
                return oz3.e(((c04) obj).b, ((c04) obj2).b);
            case 3:
                ox3 ox3Var = (ox3) obj;
                ox3 ox3Var2 = (ox3) obj2;
                return (ox3Var.V - ox3Var.U) - (ox3Var2.V - ox3Var2.U);
            case 4:
                u64 u64Var = (u64) obj;
                u64 u64Var2 = (u64) obj2;
                float f = u64Var.A0.p.z0;
                float f2 = u64Var2.A0.p.z0;
                return f == f2 ? oz3.e(u64Var.v(), u64Var2.v()) : Float.compare(f, f2);
            case 5:
                return oz3.e(((o84) obj).getIndex(), ((o84) obj2).getIndex());
            case 6:
                return ((fw) obj).a.compareTo(((fw) obj2).a);
            default:
                return ((Number) al6.b.k(obj, obj2)).intValue();
        }
    }
}
