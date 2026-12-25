package defpackage;

import java.util.ArrayList;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cn6 {
    public final JSONObject a;
    public final Set b;

    public cn6(JSONObject jSONObject) {
        this.a = jSONObject;
        ArrayList arrayList = new ArrayList();
        ft2 ft2Var = ez.c0;
        ft2Var.getClass();
        i0 i0Var = new i0(0, ft2Var);
        while (i0Var.hasNext()) {
            Object next = i0Var.next();
            ez ezVar = (ez) next;
            JSONObject jSONObjectOptJSONObject = this.a.optJSONObject("sections");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(ezVar.U)) {
                arrayList.add(next);
            }
        }
        this.b = df1.r0(arrayList);
    }
}
