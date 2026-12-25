package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class me0 implements Runnable {
    public final /* synthetic */ int U;
    public final int V;
    public final Object W;

    public me0(List list, int i, Throwable th) {
        this.U = 1;
        bj9.e(list, "initCallbacks cannot be null");
        this.W = new ArrayList(list);
        this.V = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        int i2 = this.V;
        Object obj = this.W;
        switch (i) {
            case 0:
                vp vpVar = (vp) ((zm4) obj).U;
                if (vpVar != null) {
                    vpVar.l(i2);
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i3 = 0;
                if (i2 == 1) {
                    while (i3 < size) {
                        ((gq2) arrayList.get(i3)).b();
                        i3++;
                    }
                } else {
                    while (i3 < size) {
                        ((gq2) arrayList.get(i3)).a();
                        i3++;
                    }
                }
                break;
            case 2:
                ((w28) obj).i(i2);
                break;
            default:
                ((mk8) obj).h.b(i2);
                break;
        }
    }

    public /* synthetic */ me0(Object obj, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = i;
    }
}
