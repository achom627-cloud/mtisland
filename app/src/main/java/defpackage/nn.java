package defpackage;

import com.pryshedko.mtisland.AppActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nn {
    public final /* synthetic */ AppActivity a;
    public final /* synthetic */ oy4 b;

    public /* synthetic */ nn(AppActivity appActivity, oy4 oy4Var) {
        this.a = appActivity;
        this.b = oy4Var;
    }

    public final void a(j05 j05Var) {
        int i = AppActivity.z0;
        xj4 xj4VarX = this.a.x();
        String str = (String) j05Var.V.e;
        if (str == null) {
            str = "";
        }
        xq7.I(xj4VarX, new hn3(xj4VarX, str, null, 4));
        String str2 = (String) j05Var.V.e;
        boolean zW = false;
        if (str2 != null) {
            List list = x50.a;
            zW = r27.w(str2, "add_application_intent/{shortcut_id_argument}/{card_id_argument}/{is_night_argument}", false);
        }
        this.b.setValue(Boolean.valueOf(!zW));
    }
}
