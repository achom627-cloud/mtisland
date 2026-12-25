package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hi {
    public final /* synthetic */ int a;

    public /* synthetic */ hi(int i) {
        this.a = i;
    }

    public final ko7 a(Object obj, sd5 sd5Var) {
        switch (this.a) {
            case 0:
                return w58.g(((Uri) obj).toString());
            case 1:
                return w58.a(((File) obj).getPath());
            case 2:
                return w58.a(((aj5) obj).U.s());
            case 3:
                int iIntValue = ((Number) obj).intValue();
                Context context = sd5Var.a;
                try {
                    if (context.getResources().getResourceEntryName(iIntValue) != null) {
                        return w58.g("android.resource://" + context.getPackageName() + "/" + iIntValue);
                    }
                } catch (Resources.NotFoundException unused) {
                }
                return null;
            default:
                return w58.g((String) obj);
        }
    }
}
