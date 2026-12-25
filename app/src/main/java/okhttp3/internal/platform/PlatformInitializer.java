package okhttp3.internal.platform;

import android.content.Context;
import defpackage.kb;
import defpackage.kr2;
import defpackage.pv3;
import defpackage.xl5;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class PlatformInitializer implements pv3 {
    @Override // defpackage.pv3
    public final List a() {
        return kr2.U;
    }

    @Override // defpackage.pv3
    public final Object b(Context context) {
        context.getClass();
        kb kbVar = xl5.a;
        kb kbVar2 = xl5.a;
        if (kbVar2 == null) {
            kbVar2 = null;
        }
        if (kbVar2 != null) {
            kbVar2.b = context;
        }
        return xl5.a;
    }
}
