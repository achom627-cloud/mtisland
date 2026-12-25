package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import defpackage.pv3;
import defpackage.sl;
import defpackage.sv4;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements pv3 {
    @Override // defpackage.pv3
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // defpackage.pv3
    public final Object b(Context context) {
        Choreographer.getInstance().postFrameCallback(new sl(this, context.getApplicationContext()));
        return new sv4(21);
    }
}
