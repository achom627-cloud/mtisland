package defpackage;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@r15("activity")
public class w3 extends s15 {
    public final Activity c;

    public w3(Context context) {
        context.getClass();
        for (Object obj : nl6.d(context, new g1(5))) {
            if (((Context) obj) instanceof Activity) {
                this.c = (Activity) obj;
            }
        }
        obj = null;
        this.c = (Activity) obj;
    }

    @Override // defpackage.s15
    public final j05 a() {
        return new v3(this);
    }

    @Override // defpackage.s15
    public final j05 c(j05 j05Var) {
        throw new IllegalStateException(hi0.j(((v3) j05Var).V.a, " does not have an Intent set.", new StringBuilder("Destination ")).toString());
    }

    @Override // defpackage.s15
    public final boolean g() {
        Activity activity = this.c;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
