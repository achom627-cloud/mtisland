package defpackage;

import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a75 {
    public final String a;
    public final PendingIntent b;
    public final RemoteInput c;

    public a75(String str, PendingIntent pendingIntent, RemoteInput remoteInput) {
        str.getClass();
        this.a = str;
        this.b = pendingIntent;
        this.c = remoteInput;
    }

    public final void a(Context context, String str) {
        context.getClass();
        str.getClass();
        RemoteInput remoteInput = this.c;
        if (remoteInput == null) {
            return;
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putCharSequence(remoteInput.getResultKey(), str);
        RemoteInput.addResultsToIntent(new RemoteInput[]{remoteInput}, intent, bundle);
        try {
            PendingIntent pendingIntent = this.b;
            if (pendingIntent != null) {
                pendingIntent.send(context, 0, intent);
            }
        } catch (PendingIntent.CanceledException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a75)) {
            return false;
        }
        a75 a75Var = (a75) obj;
        return oz3.d(this.a, a75Var.a) && oz3.d(this.b, a75Var.b) && oz3.d(this.c, a75Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        PendingIntent pendingIntent = this.b;
        int iHashCode2 = (iHashCode + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
        RemoteInput remoteInput = this.c;
        return iHashCode2 + (remoteInput != null ? remoteInput.hashCode() : 0);
    }

    public final String toString() {
        return "NotificationButton(title=" + this.a + ", intent=" + this.b + ", remoteInput=" + this.c + ")";
    }
}
