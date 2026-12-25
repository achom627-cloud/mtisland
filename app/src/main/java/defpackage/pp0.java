package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pp0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;

    public /* synthetic */ pp0(int i, List list) {
        this.U = i;
        this.V = list;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        List list = this.V;
        switch (i) {
            case 0:
                return Integer.valueOf(list.size());
            case 1:
                Object obj = list.get(2);
                obj.getClass();
                return (Integer) obj;
            case 2:
                return list;
            case 3:
                return ((q34) list.get(0)).c();
            default:
                return ((q34) list.get(0)).c();
        }
    }
}
