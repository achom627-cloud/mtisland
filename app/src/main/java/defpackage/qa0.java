package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qa0 extends x92 {
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qa0(int i, int i2) {
        super(i);
        this.Z = i2;
    }

    @Override // defpackage.x92
    public Object g(Object obj) {
        int i = 0;
        switch (this.Z) {
            case 2:
                kj3 kj3Var = (kj3) obj;
                ArrayList arrayList = kj3Var.a;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    vn3.a.X((int[]) obj2);
                }
                arrayList.clear();
                return kj3Var;
            case 3:
                int[] iArr = (int[]) obj;
                bt.t(-1, 0, 6, iArr);
                return iArr;
            default:
                return obj;
        }
    }

    @Override // defpackage.x92
    public final Object h() {
        switch (this.Z) {
            case 0:
                return new byte[4096];
            case 1:
                return new char[2048];
            case 2:
                kj3 kj3Var = new kj3();
                kj3Var.a = new ArrayList();
                return kj3Var;
            default:
                int[] iArr = new int[768];
                for (int i = 0; i < 768; i++) {
                    iArr[i] = -1;
                }
                return iArr;
        }
    }
}
