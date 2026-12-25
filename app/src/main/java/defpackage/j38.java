package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j38 extends z38 {
    public final Context a;
    public final /* synthetic */ bf3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j38(bf3 bf3Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 0);
        this.b = bf3Var;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i);
            return;
        }
        int i2 = cf3.a;
        bf3 bf3Var = this.b;
        Context context = this.a;
        int iC = bf3Var.c(context, i2);
        int i3 = gf3.e;
        if (iC == 1 || iC == 2 || iC == 3 || iC == 9) {
            Intent intentB = bf3Var.b(iC, context, "n");
            bf3Var.g(context, iC, intentB == null ? null : PendingIntent.getActivity(context, 0, intentB, 201326592));
        }
    }
}
