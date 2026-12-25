package defpackage;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v70 extends ContentObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v70(Object obj, Handler handler, int i) {
        super(handler);
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        boolean z2;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                w70 w70Var = (w70) obj;
                try {
                    z2 = Settings.System.getInt(w70Var.b, "screen_brightness_mode") == 1;
                } catch (Settings.SettingNotFoundException unused) {
                }
                w70Var.a.n(Boolean.valueOf(z2));
                break;
            case 1:
            default:
                super.onChange(z);
                break;
            case 2:
                super.onChange(z);
                k86 k86Var = (k86) obj;
                z2 = Settings.System.getInt(k86Var.a.getContentResolver(), "accelerometer_rotation", 0) == 1;
                if (k86Var.d && !z2) {
                    k86Var.b.c();
                }
                k86Var.d = z2;
                break;
            case 3:
                super.onChange(z);
                l86 l86Var = (l86) obj;
                z2 = Settings.System.getInt(l86Var.a.getContentResolver(), "accelerometer_rotation", 0) == 1;
                if (!l86Var.d && z2) {
                    l86Var.b.c();
                }
                l86Var.d = z2;
                break;
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 1:
                kt4 kt4Var = (kt4) obj;
                String lastPathSegment = uri != null ? uri.getLastPathSegment() : null;
                if (lastPathSegment != null && !lastPathSegment.equals("mobile_data")) {
                    if (y27.t(lastPathSegment, "mobile_data", false)) {
                        String strSubstring = lastPathSegment.substring(11);
                        for (int i2 = 0; i2 < strSubstring.length(); i2++) {
                            if (!Character.isDigit(strSubstring.charAt(i2))) {
                            }
                        }
                    }
                }
                Boolean boolE = po8.e(kt4Var.a);
                if (boolE != null) {
                    boolean zBooleanValue = boolE.booleanValue();
                    Boolean bool = kt4Var.d;
                    kt4Var.d = boolE;
                    if (bool != null && !bool.equals(boolE) && zBooleanValue == kt4Var.b) {
                        kt4Var.c.c();
                        break;
                    }
                }
                break;
            case 4:
                ((o90) obj).c(mm7.a);
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }
}
