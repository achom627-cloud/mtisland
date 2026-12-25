package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class na8 implements w85 {
    public static final /* synthetic */ na8 b = new na8(0);
    public static final /* synthetic */ na8 c = new na8(1);
    public static final na8 d = new na8(2);
    public static final na8 e = new na8(3);
    public static final /* synthetic */ na8 f = new na8(6);
    public static final /* synthetic */ na8 g = new na8(7);
    public final /* synthetic */ int a;

    public /* synthetic */ na8(int i) {
        this.a = i;
    }

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                x85 x85Var = (x85) obj2;
                x85Var.a(kb8.g, entry.getKey());
                x85Var.a(kb8.h, entry.getValue());
                return;
            case 1:
                throw new bs2("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                if (obj == null) {
                    return;
                } else {
                    e83.s();
                    return;
                }
            case 3:
                if (obj == null) {
                    return;
                } else {
                    e83.s();
                    return;
                }
            case 4:
                Map.Entry entry2 = (Map.Entry) obj;
                x85 x85Var2 = (x85) obj2;
                x85Var2.a(uy8.g, entry2.getKey());
                x85Var2.a(uy8.h, entry2.getValue());
                return;
            case 5:
                throw new bs2("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                x85 x85Var3 = (x85) obj2;
                Map.Entry entry3 = (Map.Entry) obj;
                x85Var3.a(a49.g, entry3.getKey());
                x85Var3.a(a49.h, entry3.getValue());
                return;
            default:
                throw new bs2("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
