package defpackage;

import android.R;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.textclassifier.TextClassification;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nh {
    public final oh a;
    public final lh b;
    public final lh c;
    public final View d;

    public nh(oh ohVar, lh lhVar, lh lhVar2, View view) {
        this.a = ohVar;
        this.b = lhVar;
        this.c = lhVar2;
        this.d = view;
    }

    public final boolean a(Menu menu) {
        int i;
        int i2;
        p97 p97Var = (p97) this.b.c();
        final int i3 = 0;
        if (oz3.d(p97Var, null)) {
            return false;
        }
        menu.clear();
        List list = p97Var.a;
        int size = list.size();
        final int i4 = 1;
        int i5 = 0;
        int i6 = 1;
        int i7 = 1;
        while (i5 < size) {
            o97 o97Var = (o97) list.get(i5);
            if (o97Var instanceof w97) {
                i = i6 + 1;
                Object obj = o97Var.a;
                if (oz3.d(obj, mt9.a)) {
                    i2 = R.id.cut;
                } else if (oz3.d(obj, mt9.b)) {
                    i2 = R.id.copy;
                } else if (oz3.d(obj, mt9.c)) {
                    i2 = R.id.paste;
                } else if (oz3.d(obj, mt9.d)) {
                    i2 = R.id.selectAll;
                } else {
                    i2 = oz3.d(obj, mt9.e) ? R.id.autofill : i6;
                }
                final w97 w97Var = (w97) o97Var;
                MenuItem menuItemAdd = menu.add(i7, i2, i6, w97Var.b);
                menuItemAdd.setShowAsAction(2);
                menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: mh
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        int i8 = i3;
                        Object obj2 = this;
                        Object obj3 = w97Var;
                        switch (i8) {
                            case 0:
                                ((w97) obj3).d.n(((nh) obj2).a);
                                break;
                            default:
                                Context context = (Context) obj3;
                                TextClassification textClassification = (TextClassification) obj2;
                                String text = textClassification.getText();
                                g9a.c(PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
                                break;
                        }
                        return true;
                    }
                });
            } else {
                if (o97Var instanceof da7) {
                    i = i6 + 1;
                    final Context context = this.d.getContext();
                    da7 da7Var = (da7) o97Var;
                    final TextClassification textClassification = da7Var.b;
                    int i8 = da7Var.c;
                    Drawable drawable = da7Var.d;
                    if (i8 < 0) {
                        MenuItem menuItemAdd2 = menu.add(R.id.textAssist, R.id.textAssist, i6, textClassification.getLabel());
                        menuItemAdd2.setShowAsAction(2);
                        menuItemAdd2.setIcon(drawable);
                        menuItemAdd2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: mh
                            @Override // android.view.MenuItem.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                int i9 = i4;
                                Object obj2 = textClassification;
                                Object obj3 = context;
                                switch (i9) {
                                    case 0:
                                        ((w97) obj3).d.n(((nh) obj2).a);
                                        break;
                                    default:
                                        Context context2 = (Context) obj3;
                                        TextClassification textClassification2 = (TextClassification) obj2;
                                        String text = textClassification2.getText();
                                        g9a.c(PendingIntent.getActivity(context2, text != null ? text.hashCode() : 0, textClassification2.getIntent(), 201326592));
                                        break;
                                }
                                return true;
                            }
                        });
                    } else {
                        int i9 = i8 == 0 ? 1 : i3;
                        final RemoteAction remoteAction = textClassification.getActions().get(i8);
                        MenuItem menuItemAdd3 = menu.add(R.id.textAssist, i9 != 0 ? 16908353 : i3, i6, remoteAction.getTitle());
                        menuItemAdd3.setShowAsAction(i9 == 0 ? 0 : 2);
                        if (drawable != null) {
                            menuItemAdd3.setIcon(drawable);
                        }
                        menuItemAdd3.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: jd7
                            @Override // android.view.MenuItem.OnMenuItemClickListener
                            public final boolean onMenuItemClick(MenuItem menuItem) {
                                g9a.c(remoteAction.getActionIntent());
                                return true;
                            }
                        });
                    }
                } else if (o97Var instanceof ba7) {
                    i7++;
                }
                i5++;
                i3 = 0;
            }
            i6 = i;
            i5++;
            i3 = 0;
        }
        return true;
    }
}
