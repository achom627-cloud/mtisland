package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s14 implements w85 {
    public final /* synthetic */ int a;

    @Override // defpackage.vr2
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new bs2("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                x85 x85Var = (x85) obj2;
                x85Var.a(ax5.g, entry.getKey());
                x85Var.a(ax5.h, entry.getValue());
                return;
            default:
                throw new bs2("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
