package defpackage;

import android.os.Parcelable;
import java.io.IOException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kd8 extends jd8 {
    public final ig8 e;

    public /* synthetic */ kd8(String str, ig8 ig8Var) {
        super(ig8Var, str, false);
        c89.i(str.endsWith("-bin"), "Binary header is named %s. It must end with %s", str, "-bin");
        c89.e("empty key name", str.length() > 4);
        this.e = ig8Var;
    }

    @Override // defpackage.jd8
    public final byte[] a(Object obj) {
        ig8 ig8Var = this.e;
        ig8Var.getClass();
        qg8 qg8Var = new qg8(ig8Var.a, (Parcelable) obj);
        Logger logger = od8.c;
        try {
            return ez8.a(qg8Var);
        } catch (IOException e) {
            e83.p("failure reading serialized stream", e);
            return null;
        }
    }
}
