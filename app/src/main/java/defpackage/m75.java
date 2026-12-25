package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m75 {
    public final Context a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public int h;
    public boolean j;
    public ds1 k;
    public String m;
    public Bundle n;
    public String o;
    public final boolean p;
    public final Notification q;
    public boolean r;
    public final ArrayList s;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final boolean i = true;
    public boolean l = false;

    public m75(Context context, String str) {
        Notification notification = new Notification();
        this.q = notification;
        this.a = context;
        this.o = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.h = 0;
        this.s = new ArrayList();
        this.p = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x016d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0176  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.app.Notification, java.lang.String] */
    public final Notification a() {
        Bundle bundle;
        int i;
        boolean z;
        Icon icon;
        String resPackage;
        Icon iconCreateWithBitmap;
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        Uri uri;
        int i2;
        Bundle bundle2 = new Bundle();
        Notification.Builder builder = new Notification.Builder(this.a, this.o);
        Notification notification = this.q;
        Notification notification2 = null;
        boolean z2 = false;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.e).setContentText(this.f).setContentInfo(null).setContentIntent(this.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        builder.setLargeIcon((Icon) null);
        builder.setSubText(null).setUsesChronometer(this.j).setPriority(this.h);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            l75 l75Var = (l75) obj;
            if (l75Var.b == null && (i2 = l75Var.e) != 0) {
                l75Var.b = IconCompat.a(i2);
            }
            IconCompat iconCompat = l75Var.b;
            boolean z3 = l75Var.c;
            Bundle bundle3 = l75Var.a;
            Notification notification3 = notification2;
            if (iconCompat != null) {
                int i4 = iconCompat.a;
                z = z2;
                switch (i4) {
                    case -1:
                        icon = (Icon) iconCompat.b;
                        break;
                    case 0:
                    default:
                        ev2.o("Unknown type");
                        return notification3;
                    case 1:
                        iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.b);
                        colorStateList = iconCompat.g;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.h;
                        icon = iconCreateWithBitmap;
                        if (mode != IconCompat.k) {
                            iconCreateWithBitmap.setTintMode(mode);
                            icon = iconCreateWithBitmap;
                        }
                        break;
                    case 2:
                        if (i4 == -1) {
                            resPackage = ((Icon) iconCompat.b).getResPackage();
                        } else {
                            if (i4 != 2) {
                                e83.z(iconCompat, "called getResPackage() on ");
                                return notification3;
                            }
                            String str = iconCompat.j;
                            resPackage = (str == null || TextUtils.isEmpty(str)) ? ((String) iconCompat.b).split(":", -1)[z ? 1 : 0] : iconCompat.j;
                        }
                        iconCreateWithBitmap = Icon.createWithResource(resPackage, iconCompat.e);
                        colorStateList = iconCompat.g;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.h;
                        icon = iconCreateWithBitmap;
                        if (mode != IconCompat.k) {
                            iconCreateWithBitmap.setTintMode(mode);
                            icon = iconCreateWithBitmap;
                        }
                        break;
                    case 3:
                        iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.b, iconCompat.e, iconCompat.f);
                        colorStateList = iconCompat.g;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.h;
                        icon = iconCreateWithBitmap;
                        if (mode != IconCompat.k) {
                            iconCreateWithBitmap.setTintMode(mode);
                            icon = iconCreateWithBitmap;
                        }
                        break;
                    case 4:
                        iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.b);
                        colorStateList = iconCompat.g;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.h;
                        icon = iconCreateWithBitmap;
                        if (mode != IconCompat.k) {
                            iconCreateWithBitmap.setTintMode(mode);
                            icon = iconCreateWithBitmap;
                        }
                        break;
                    case 5:
                        iconCreateWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) iconCompat.b);
                        colorStateList = iconCompat.g;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.h;
                        icon = iconCreateWithBitmap;
                        if (mode != IconCompat.k) {
                            iconCreateWithBitmap.setTintMode(mode);
                            icon = iconCreateWithBitmap;
                        }
                        break;
                    case 6:
                        if (i4 == -1) {
                            uri = ((Icon) iconCompat.b).getUri();
                        } else {
                            if (i4 != 4 && i4 != 6) {
                                e83.z(iconCompat, "called getUri() on ");
                                return notification3;
                            }
                            uri = Uri.parse((String) iconCompat.b);
                        }
                        iconCreateWithBitmap = Icon.createWithAdaptiveBitmapContentUri(uri);
                        colorStateList = iconCompat.g;
                        if (colorStateList != null) {
                            iconCreateWithBitmap.setTintList(colorStateList);
                        }
                        mode = iconCompat.h;
                        icon = iconCreateWithBitmap;
                        if (mode != IconCompat.k) {
                            iconCreateWithBitmap.setTintMode(mode);
                            icon = iconCreateWithBitmap;
                        }
                        break;
                }
            } else {
                z = z2;
                icon = notification2;
            }
            Notification.Action.Builder builder2 = new Notification.Action.Builder(icon, l75Var.f, l75Var.g);
            Bundle bundle4 = bundle3 != null ? new Bundle(bundle3) : new Bundle();
            bundle4.putBoolean("android.support.allowGeneratedReplies", z3);
            builder2.setAllowGeneratedReplies(z3);
            boolean z4 = z;
            bundle4.putInt("android.support.action.semanticAction", z4 ? 1 : 0);
            builder2.setSemanticAction(z4 ? 1 : 0);
            builder2.setContextual(z4);
            builder2.setAuthenticationRequired(z4);
            if (Build.VERSION.SDK_INT >= 37) {
                wc.a(builder2);
                wc.c(builder2);
            }
            bundle4.putBoolean("android.support.action.showsUserInterface", l75Var.d);
            builder2.addExtras(bundle4);
            builder.addAction(builder2.build());
            notification2 = notification3;
            z2 = false;
        }
        ?? r16 = notification2;
        Bundle bundle5 = this.n;
        if (bundle5 != null) {
            bundle2.putAll(bundle5);
        }
        builder.setShowWhen(this.i);
        builder.setLocalOnly(this.l);
        builder.setGroup(r16);
        builder.setSortKey(r16);
        builder.setGroupSummary(false);
        builder.setCategory(this.m);
        builder.setColor(0);
        builder.setVisibility(0);
        builder.setPublicVersion(r16);
        builder.setSound(notification.sound, notification.audioAttributes);
        ArrayList arrayList2 = this.s;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                builder.addPerson((String) obj2);
            }
        }
        ArrayList arrayList3 = this.d;
        if (arrayList3.size() > 0) {
            if (this.n == null) {
                this.n = new Bundle();
            }
            Bundle bundle6 = this.n.getBundle("android.car.EXTENSIONS");
            if (bundle6 == null) {
                bundle6 = new Bundle();
            }
            Bundle bundle7 = new Bundle(bundle6);
            Bundle bundle8 = new Bundle();
            int i6 = 0;
            while (i6 < arrayList3.size()) {
                String string = Integer.toString(i6);
                l75 l75Var2 = (l75) arrayList3.get(i6);
                Bundle bundle9 = new Bundle();
                if (l75Var2.b == null && (i = l75Var2.e) != 0) {
                    l75Var2.b = IconCompat.a(i);
                }
                IconCompat iconCompat2 = l75Var2.b;
                Bundle bundle10 = l75Var2.a;
                ArrayList arrayList4 = arrayList3;
                bundle9.putInt("icon", iconCompat2 != null ? iconCompat2.b() : 0);
                bundle9.putCharSequence("title", l75Var2.f);
                bundle9.putParcelable("actionIntent", l75Var2.g);
                Bundle bundle11 = bundle10 != null ? new Bundle(bundle10) : new Bundle();
                bundle11.putBoolean("android.support.allowGeneratedReplies", l75Var2.c);
                bundle9.putBundle("extras", bundle11);
                bundle9.putParcelableArray("remoteInputs", null);
                bundle9.putBoolean("showsUserInterface", l75Var2.d);
                bundle9.putInt("semanticAction", 0);
                bundle8.putBundle(string, bundle9);
                i6++;
                arrayList3 = arrayList4;
            }
            bundle6.putBundle("invisible_actions", bundle8);
            bundle7.putBundle("invisible_actions", bundle8);
            if (this.n == null) {
                this.n = new Bundle();
            }
            this.n.putBundle("android.car.EXTENSIONS", bundle6);
            bundle2.putBundle("android.car.EXTENSIONS", bundle7);
        }
        builder.setExtras(this.n);
        builder.setRemoteInputHistory(null);
        builder.setBadgeIconType(0);
        builder.setSettingsText(null);
        builder.setShortcutId(null);
        builder.setTimeoutAfter(0L);
        builder.setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(this.o)) {
            builder.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator it = this.c.iterator();
        if (it.hasNext()) {
            throw uq1.h(it);
        }
        builder.setAllowSystemGeneratedContextualActions(this.p);
        builder.setBubbleMetadata(null);
        if (Build.VERSION.SDK_INT >= 36) {
            g2.e(builder);
        }
        if (this.r) {
            builder.setVibrate(null);
            builder.setSound(null);
            int i7 = notification.defaults & (-4);
            notification.defaults = i7;
            builder.setDefaults(i7);
            if (TextUtils.isEmpty(null)) {
                builder.setGroup("silent");
            }
            builder.setGroupAlertBehavior(1);
        }
        ds1 ds1Var = this.k;
        if (ds1Var != null) {
            new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText((CharSequence) ds1Var.W);
        }
        Notification notificationBuild = builder.build();
        if (ds1Var != null) {
            this.k.getClass();
        }
        if (ds1Var != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
        }
        return notificationBuild;
    }

    public final void c(ds1 ds1Var) {
        if (this.k != ds1Var) {
            this.k = ds1Var;
            if (((m75) ds1Var.V) != this) {
                ds1Var.V = this;
                c(ds1Var);
            }
        }
    }
}
