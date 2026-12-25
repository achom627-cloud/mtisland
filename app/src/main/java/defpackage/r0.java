package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r0 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Collection V;

    public /* synthetic */ r0(int i, Collection collection) {
        this.U = i;
        this.V = collection;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        boolean zContains;
        int i = this.U;
        Collection<?> collection = this.V;
        switch (i) {
            case 0:
                zContains = collection.contains(obj);
                break;
            case 1:
                zContains = collection.contains(obj);
                break;
            default:
                zContains = ((List) obj).retainAll(collection);
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
