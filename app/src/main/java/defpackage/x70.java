package defpackage;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x70 extends ContentObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x70(ContentResolver contentResolver, oy4 oy4Var) {
        super(null);
        this.a = 2;
        this.b = contentResolver;
        this.c = oy4Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        int i = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                ((cv5) obj).c(Boolean.valueOf(((z70) obj2).c()));
                break;
            case 1:
                ((cv5) obj).c(Float.valueOf(z70.a((z70) obj2)));
                break;
            default:
                ((oy4) obj2).setValue(Boolean.valueOf(Settings.System.getInt((ContentResolver) obj, "screen_brightness_mode", 0) == 1));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x70(Handler handler, cv5 cv5Var, z70 z70Var, int i) {
        super(handler);
        this.a = i;
        this.b = cv5Var;
        this.c = z70Var;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        switch (this.a) {
            case 1:
                ((cv5) this.b).c(Float.valueOf(z70.a((z70) this.c)));
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }
}
