package defpackage;

import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xm4 {
    public static final List a;
    public static final LinkedHashMap b;
    public static final List c;
    public static final Map d;

    static {
        List listL = qz8.l(new tm4("", 18), new tm4("Add", 1), new tm4("Remove", 1), new tm4("Close", 1), new tm4("Check", 1), new tm4("DoneAll", 1), new tm4("Clear", 1), new tm4("Edit", 1), new tm4("Delete", 1), new tm4("Save", 1), new tm4("Search", 1), new tm4("Settings", 15), new tm4("Info", 15), new tm4("Help", 15), new tm4("Warning", 15), new tm4("Error", 15), new tm4("Lock", 7), new tm4("LockOpen", 7), new tm4("Visibility", 7), new tm4("VisibilityOff", 7), new tm4("Security", 7), new tm4("Home", 2), new tm4("Dashboard", 2), new tm4("Menu", 2), new tm4("MoreVert", 2), new tm4("MoreHoriz", 2), new tm4("ArrowBack", 2), new tm4("ArrowForward", 2), new tm4("ArrowUpward", 2), new tm4("ArrowDownward", 2), new tm4("Refresh", 1), new tm4("PlayArrow", 3), new tm4("Pause", 3), new tm4("Stop", 3), new tm4("Replay", 3), new tm4("SkipNext", 3), new tm4("SkipPrevious", 3), new tm4("FastForward", 3), new tm4("FastRewind", 3), new tm4("VolumeUp", 4), new tm4("VolumeOff", 4), new tm4("VolumeDown", 4), new tm4("VolumeMute", 4), new tm4("Headphones", 4), new tm4("Mic", 4), new tm4("MicOff", 4), new tm4("MusicNote", 3), new tm4("Audiotrack", 3), new tm4("VideoLibrary", 3), new tm4("PhotoCamera", 3), new tm4("Image", 3), new tm4("Favorite", 12), new tm4("FavoriteBorder", 12), new tm4("Star", 12), new tm4("StarBorder", 12), new tm4("ThumbUp", 12), new tm4("ThumbDown", 12), new tm4("Share", 1), new tm4("Send", 8), new tm4("Link", 1), new tm4("AttachFile", 9), new tm4("Download", 9), new tm4("Upload", 9), new tm4("Cloud", 5), new tm4("CloudOff", 5), new tm4("Wifi", 5), new tm4("WifiOff", 5), new tm4("Bluetooth", 5), new tm4("AirplanemodeActive", 5), new tm4("SignalCellularAlt", 5), new tm4("NetworkCheck", 5), new tm4("BatteryFull", 6), new tm4("BatteryChargingFull", 6), new tm4("BatteryAlert", 6), new tm4("Power", 6), new tm4("PowerSettingsNew", 6), new tm4("FlashlightOn", 6), new tm4("FlashlightOff", 6), new tm4("BrightnessHigh", 6), new tm4("BrightnessMedium", 6), new tm4("DoNotDisturbOn", 15), new tm4("Notifications", 15), new tm4("NotificationsOff", 15), new tm4("Alarm", 10), new tm4("Timer", 10), new tm4("Schedule", 10), new tm4("Event", 10), new tm4("CalendarToday", 10), new tm4("LocationOn", 11), new tm4("Map", 11), new tm4("Navigation", 11), new tm4("Call", 8), new tm4("Phone", 8), new tm4("Email", 8), new tm4("Message", 8), new tm4("Chat", 8), new tm4("Person", 13), new tm4("Group", 13), new tm4("AccountCircle", 13), new tm4("Logout", 1), new tm4("Login", 1), new tm4("List", 12), new tm4("GridView", 12), new tm4("ViewModule", 12), new tm4("ViewList", 12), new tm4("TableRows", 12), new tm4("Folder", 9), new tm4("FolderOpen", 9), new tm4("InsertDriveFile", 9), new tm4("FileCopy", 9), new tm4("Archive", 9), new tm4("TextFields", 14), new tm4("FormatBold", 14), new tm4("FormatItalic", 14), new tm4("FormatUnderlined", 14), new tm4("Code", 14), new tm4("Sync", 15), new tm4("SyncDisabled", 15), new tm4("Update", 15), new tm4("Cached", 15), new tm4("Storage", 15), new tm4("PlayCircle", 3), new tm4("PauseCircle", 3), new tm4("StopCircle", 3), new tm4("Cancel", 1), new tm4("Swipe", 12), new tm4("TouchApp", 12), new tm4("DragIndicator", 12), new tm4("LightMode", 12), new tm4("DarkMode", 12), new tm4("QrCode", 12), new tm4("QrCodeScanner", 12), new tm4("Translate", 12), new tm4("ExpandMore", 2), new tm4("ExpandLess", 2), new tm4("Fullscreen", 12), new tm4("FullscreenExit", 12), new tm4("Movie", 3), new tm4("Slideshow", 3), new tm4("CameraAlt", 3), new tm4("Photo", 3), new tm4("Collections", 3), new tm4("Keyboard", 6), new tm4("KeyboardHide", 6), new tm4("Gesture", 12), new tm4("Cast", 5), new tm4("CastConnected", 5), new tm4("ShareLocation", 11), new tm4("DeveloperMode", 15), new tm4("Build", 15), new tm4("BugReport", 15), new tm4("Verified", 7), new tm4("Shield", 7), new tm4("AccessTime", 10), new tm4("UpdateDisabled", 15), new tm4("History", 10), new tm4("Language", 12), new tm4("Public", 12), new tm4("Palette", 12), new tm4("Brush", 12), new tm4("ColorLens", 12), new tm4("LastPage", 2), new tm4("Equalizer", 3), new tm4("GraphicEq", 3), new tm4("QueueMusic", 3), new tm4("LibraryMusic", 3), new tm4("Hearing", 4), new tm4("Mouse", 6), new tm4("Gamepad", 6), new tm4("Description", 9), new tm4("Notes", 9), new tm4("Article", 9), new tm4("SnippetFolder", 9), new tm4("SettingsBackupRestore", 15), new tm4("Tune", 15), new tm4("AutoFixHigh", 15), new tm4("Engineering", 15), new tm4("HourglassEmpty", 10), new tm4("HourglassFull", 10), new tm4("Timelapse", 10), new tm4("PersonOutline", 13), new tm4("PersonRemove", 13), new tm4("People", 13), new tm4("Widgets", 12), new tm4("Extension", 12), new tm4("ViewCarousel", 12), new tm4("Layers", 12), new tm4("SubdirectoryArrowLeft", 2), new tm4("SubdirectoryArrowRight", 2), new tm4("ContentCut", 14), new tm4("ContentPaste", 14), new tm4("ContentCopy", 14), new tm4("SystemUpdate", 15), new tm4("SystemUpdateAlt", 15), new tm4("Memory", 15), new tm4("Dns", 5), new tm4("DeveloperBoard", 15), new tm4("DeviceHub", 6), new tm4("Usb", 6), new tm4("Watch", 6), new tm4("MobileFriendly", 6), new tm4("MobileOff", 6), new tm4("PortableWifiOff", 5), new tm4("PersonAddAlt", 13), new tm4("PersonOff", 13), new tm4("HowToReg", 13), new tm4("HowToVote", 13), new tm4("Insights", 12), new tm4("TrendingUp", 12), new tm4("TrendingDown", 12), new tm4("Timeline", 12), new tm4("Apps", 12), new tm4("ViewAgenda", 12), new tm4("ViewComfy", 12), new tm4("ViewColumn", 12), new tm4("ViewSidebar", 12), new tm4("CheckCircle", 1), new tm4("HighlightOff", 1), new tm4("RemoveCircle", 1), new tm4("AddCircle", 1), new tm4("SurroundSound", 4), new tm4("QueuePlayNext", 3), new tm4("PlaylistAdd", 3), new tm4("DriveFileMove", 9), new tm4("DriveFileRenameOutline", 9), new tm4("FolderShared", 9), new tm4("RuleFolder", 9), new tm4("AutoDelete", 15), new tm4("SettingsSuggest", 15), new tm4("SettingsInputComponent", 15), new tm4("SettingsEthernet", 15), new tm4("BluetoothSearching", 5), new tm4("BluetoothConnected", 5), new tm4("WifiCalling", 5), new tm4("PersonSearch", 13), new tm4("PersonPin", 13), new tm4("PersonPinCircle", 13), new tm4("AvTimer", 10), new tm4("SlowMotionVideo", 3), new tm4("Replay10", 3), new tm4("Replay30", 3), new tm4("FactCheck", 9), new tm4("Preview", 12), new tm4("QrCode2", 12), new tm4("Look1", 16), new tm4("Look2", 16), new tm4("Look3", 16), new tm4("Look4", 16), new tm4("Look5", 16), new tm4("Look6", 16), new tm4("ICON_DEFAULT", 18), new tm4("Tasker", 18), new tm4("Macro", 18), new tm4("Dining", 17), new tm4("Fluorescent", 17), new tm4("Light", 17), new tm4("WbAuto", 17), new tm4("WbIncandescent", 17), new tm4("WbIridescent", 17), new tm4("Power", 17), new tm4("SettingsRemote", 17), new tm4("Tv", 17), new tm4("Devices", 17), new tm4("Thermostat", 17), new tm4("ModeFan", 17), new tm4("Air", 17), new tm4("Blender", 17), new tm4("CoffeeMaker", 17), new tm4("Microwave", 17), new tm4("Sensors", 17), new tm4("SensorDoor", 17), new tm4("Blinds", 17), new tm4("Garage", 17), new tm4("Kitchen", 17), new tm4("HomeCamera", 17), new tm4("HomeConsole", 17), new tm4("Dining2", 17), new tm4("FloorLamp", 17), new tm4("HomeCustom", 17), new tm4("HomeMini", 17), new tm4("LightOff", 17), new tm4("LightOn", 17), new tm4("Outlet", 17), new tm4("Remote", 17), new tm4("Remote2", 17), new tm4("RolledClosed", 17), new tm4("Roller", 17), new tm4("Router", 17), new tm4("TableLamp", 17), new tm4("WallLamp", 17));
        a = listL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listL) {
            Integer numValueOf = Integer.valueOf(((tm4) obj).b);
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        b = linkedHashMap;
        c = qz8.l(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18);
        d = xl4.e(new ch5(1, Integer.valueOf(R.string.icon_picker_cat_action)), new ch5(2, Integer.valueOf(R.string.icon_picker_cat_navigation)), new ch5(3, Integer.valueOf(R.string.icon_picker_cat_media)), new ch5(4, Integer.valueOf(R.string.icon_picker_cat_audio)), new ch5(5, Integer.valueOf(R.string.icon_picker_cat_connectivity)), new ch5(6, Integer.valueOf(R.string.icon_picker_cat_device)), new ch5(7, Integer.valueOf(R.string.icon_picker_cat_security)), new ch5(8, Integer.valueOf(R.string.icon_picker_cat_communication)), new ch5(9, Integer.valueOf(R.string.icon_picker_cat_files)), new ch5(10, Integer.valueOf(R.string.icon_picker_cat_time)), new ch5(11, Integer.valueOf(R.string.icon_picker_cat_location)), new ch5(12, Integer.valueOf(R.string.icon_picker_cat_ui)), new ch5(13, Integer.valueOf(R.string.icon_picker_cat_people)), new ch5(14, Integer.valueOf(R.string.icon_picker_cat_text)), new ch5(15, Integer.valueOf(R.string.icon_picker_cat_system)), new ch5(16, Integer.valueOf(R.string.icon_picker_cat_numbers)), new ch5(17, Integer.valueOf(R.string.icon_picker_cat_home)), new ch5(18, Integer.valueOf(R.string.icon_picker_cat_other)));
    }

    /* JADX WARN: Code duplicated, block: B:1447:0x1ae7  */
    /* JADX WARN: Code duplicated, block: B:1451:0x1af5  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static wm4 a(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 0) {
            switch (iHashCode) {
                case -2120249291:
                    if (str.equals("HourglassEmpty")) {
                        return new vm4(y3a.b(), x3a.i());
                    }
                    break;
                case -2110953034:
                    if (str.equals("SkipPrevious")) {
                        return new vm4(k4a.c(), i4a.b());
                    }
                    break;
                case -2099461442:
                    if (str.equals("DriveFileRenameOutline")) {
                        return new vm4(xf9.d(), uf9.b());
                    }
                    break;
                case -2092607964:
                    if (str.equals("QrCode2")) {
                        return new vm4(gt9.h(), et9.d());
                    }
                    break;
                case -2085064398:
                    if (str.equals("SkipNext")) {
                        return new vm4(g4a.b(), f4a.e());
                    }
                    break;
                case -2081085872:
                    if (str.equals("QrCodeScanner")) {
                        return new vm4(ot9.a(), mt9.i());
                    }
                    break;
                case -2062301352:
                    if (str.equals("HomeConsole")) {
                        return new um4(R.drawable.ic_home_console, R.drawable.ic_home_console_filled);
                    }
                    break;
                case -2036976855:
                    if (str.equals("ContentCut")) {
                        return new vm4(x49.a(), u49.b());
                    }
                    break;
                case -2031271216:
                    if (str.equals("PersonPinCircle")) {
                        return new vm4(za9.c(), xa9.a());
                    }
                    break;
                case -2025864862:
                    if (str.equals("Layers")) {
                        return new vm4(c8a.b(), a8a.b());
                    }
                    break;
                case -2013462102:
                    if (str.equals("Logout")) {
                        return new vm4(i70.a(), ft.b());
                    }
                    break;
                case -2012006303:
                    if (str.equals("Timeline")) {
                        return new vm4(ft.c(), hd.e());
                    }
                    break;
                case -2001426473:
                    if (str.equals("PhotoCamera")) {
                        return new vm4(sb9.c(), pb9.c());
                    }
                    break;
                case -1993889503:
                    if (str.equals("Memory")) {
                        return new vm4(x58.c(), w58.d());
                    }
                    break;
                case -1990524472:
                    if (str.equals("MicOff")) {
                        return new vm4(sj8.d(), aj8.c());
                    }
                    break;
                case -1978224836:
                    if (str.equals("FormatBold")) {
                        return new vm4(y0a.b(), x0a.b());
                    }
                    break;
                case -1929739544:
                    if (str.equals("Verified")) {
                        return new vm4(xo8.f(), uo8.c());
                    }
                    break;
                case -1921649619:
                    if (str.equals("Outlet")) {
                        return new um4(R.drawable.ic_home_outlet, R.drawable.ic_home_outlet_filled);
                    }
                    break;
                case -1914619736:
                    if (str.equals("BugReport")) {
                        return new vm4(q7a.a(), p7a.h());
                    }
                    break;
                case -1907941713:
                    if (str.equals("People")) {
                        return new vm4(x99.d(), u99.e());
                    }
                    break;
                case -1907849355:
                    if (str.equals("Person")) {
                        return new vm4(pa9.b(), na9.b());
                    }
                    break;
                case -1901029481:
                    if (str.equals("MusicNote")) {
                        return new vm4(g19.b(), d19.g());
                    }
                    break;
                case -1893556599:
                    if (str.equals("Public")) {
                        return new vm4(ct9.b(), at9.d());
                    }
                    break;
                case -1881654538:
                    if (str.equals("DoNotDisturbOn")) {
                        return new vm4(hd9.b(), ed9.b());
                    }
                    break;
                case -1880613628:
                    if (str.equals("HomeCamera")) {
                        return new um4(R.drawable.ic_home_camera_outline, R.drawable.ic_home_camera_filled);
                    }
                    break;
                case -1869473113:
                    if (str.equals("HourglassFull")) {
                        return new vm4(a4a.c(), z3a.b());
                    }
                    break;
                case -1868618802:
                    if (str.equals("QrCode")) {
                        return new vm4(kt9.b(), it9.b());
                    }
                    break;
                case -1861950128:
                    if (str.equals("HomeCustom")) {
                        return new um4(R.drawable.ic_home_home, R.drawable.ic_home_home_filled);
                    }
                    break;
                case -1850743706:
                    if (str.equals("Remote")) {
                        return new um4(R.drawable.ic_home_remote, R.drawable.ic_home_remore_filled);
                    }
                    break;
                case -1850743644:
                    if (str.equals("Remove")) {
                        return new vm4(sw9.a(), qw9.a());
                    }
                    break;
                case -1850657785:
                    if (str.equals("Replay")) {
                        return new vm4(zx9.b(), xx9.b());
                    }
                    break;
                case -1841541622:
                    if (str.equals("Roller")) {
                        return new um4(R.drawable.ic_home_roller, R.drawable.ic_home_rolled_filled);
                    }
                    break;
                case -1841265815:
                    if (str.equals("Router")) {
                        return new um4(R.drawable.ic_home_router, R.drawable.ic_home_router_filled);
                    }
                    break;
                case -1834585324:
                    if (str.equals("Hearing")) {
                        return new vm4(h3a.b(), f3a.c());
                    }
                    break;
                case -1822469688:
                    if (str.equals("Search")) {
                        return new vm4(v0a.a(), u0a.b());
                    }
                    break;
                case -1819473015:
                    if (str.equals("Shield")) {
                        return new vm4(o3a.b(), n3a.c());
                    }
                    break;
                case -1805125771:
                    if (str.equals("VolumeUp")) {
                        return new vm4(r29.e(), l29.d());
                    }
                    break;
                case -1797005038:
                    if (str.equals("Tasker")) {
                        return new um4(R.drawable.ic_tasker_outline, R.drawable.ic_tasker_round);
                    }
                    break;
                case -1779005760:
                    if (str.equals("TrendingUp")) {
                        return new vm4(s48.d(), r48.e());
                    }
                    break;
                case -1762004109:
                    if (str.equals("ExpandLess")) {
                        return new vm4(pv9.b(), nv9.d());
                    }
                    break;
                case -1761964753:
                    if (str.equals("ExpandMore")) {
                        return new vm4(tv9.a(), rv9.b());
                    }
                    break;
                case -1754979095:
                    if (str.equals("Update")) {
                        return new vm4(s58.c(), r58.h());
                    }
                    break;
                case -1754727903:
                    if (str.equals("Upload")) {
                        return new vm4(v58.c(), u58.f());
                    }
                    break;
                case -1718771324:
                    if (str.equals("SlowMotionVideo")) {
                        return new vm4(v4a.a(), u4a.b());
                    }
                    break;
                case -1711673542:
                    if (str.equals("WbAuto")) {
                        return new vm4(h39.b(), e39.d());
                    }
                    break;
                case -1703379852:
                    if (str.equals("History")) {
                        return new vm4(q3a.c(), p3a.c());
                    }
                    break;
                case -1688737907:
                    if (str.equals("MobileFriendly")) {
                        return new vm4(uo8.b(), ro8.c());
                    }
                    break;
                case -1675388953:
                    if (str.equals("Message")) {
                        return new vm4(bg8.b(), lf8.b());
                    }
                    break;
                case -1674824556:
                    if (str.equals("ShareLocation")) {
                        return new vm4(l3a.b(), k3a.l());
                    }
                    break;
                case -1666684595:
                    if (str.equals("MobileOff")) {
                        return new vm4(ap8.b(), xo8.e());
                    }
                    break;
                case -1605531719:
                    if (str.equals("LightMode")) {
                        return new vm4(faa.d(), eaa.c());
                    }
                    break;
                case -1561859510:
                    if (str.equals("LibraryMusic")) {
                        return new vm4(z9a.d(), y9a.c());
                    }
                    break;
                case -1554251921:
                    if (str.equals("BatteryAlert")) {
                        return new vm4(l5a.b(), k5a.a());
                    }
                    break;
                case -1548945544:
                    if (str.equals("Language")) {
                        return new vm4(x7a.e(), w7a.b());
                    }
                    break;
                case -1544869189:
                    if (str.equals("Refresh")) {
                        return new vm4(tv9.b(), rv9.c());
                    }
                    break;
                case -1543161213:
                    if (str.equals("CalendarToday")) {
                        return new vm4(u8a.c(), s8a.c());
                    }
                    break;
                case -1538479988:
                    if (str.equals("Remote2")) {
                        return new um4(R.drawable.ic_home_remote_2, R.drawable.ic_home_remote_2_filled);
                    }
                    break;
                case -1505867908:
                    if (str.equals("Warning")) {
                        return new vm4(u29.g(), t29.a());
                    }
                    break;
                case -1447469390:
                    if (str.equals("Equalizer")) {
                        return new vm4(et9.c(), ct9.a());
                    }
                    break;
                case -1437827654:
                    if (str.equals("PersonOff")) {
                        return new vm4(ta9.b(), ra9.b());
                    }
                    break;
                case -1437826592:
                    if (str.equals("PersonPin")) {
                        return new vm4(cb9.a(), ab9.b());
                    }
                    break;
                case -1433158899:
                    if (str.equals("PersonOutline")) {
                        return new vm4(wa9.d(), ua9.c());
                    }
                    break;
                case -1413448837:
                    if (str.equals("AirplanemodeActive")) {
                        return new vm4(p1a.c(), o1a.b());
                    }
                    break;
                case -1403393456:
                    if (str.equals("ModeFan")) {
                        return new vm4(ip8.b(), gp8.b());
                    }
                    break;
                case -1394896283:
                    if (str.equals("LastPage")) {
                        return new vm4(z7a.c(), y7a.b());
                    }
                    break;
                case -1365917577:
                    if (str.equals("Thermostat")) {
                        return new vm4(oaa.d(), naa.c());
                    }
                    break;
                case -1289976177:
                    if (str.equals("Widgets")) {
                        return new vm4(k49.c(), j49.c());
                    }
                    break;
                case -1288091142:
                    if (str.equals("WifiOff")) {
                        return new vm4(y49.c(), x49.c());
                    }
                    break;
                case -1238167250:
                    if (str.equals("Translate")) {
                        return new vm4(qj7.g(), d86.c());
                    }
                    break;
                case -1217994438:
                    if (str.equals("SettingsEthernet")) {
                        return new vm4(j2a.d(), i2a.c());
                    }
                    break;
                case -1186473660:
                    if (str.equals("PlayCircle")) {
                        return new vm4(bd9.b(), xc9.b());
                    }
                    break;
                case -1157332332:
                    if (str.equals("RemoveCircle")) {
                        return new vm4(ow9.a(), mw9.d());
                    }
                    break;
                case -1156767847:
                    if (str.equals("FullscreenExit")) {
                        return new vm4(f1a.c(), e1a.c());
                    }
                    break;
                case -1070879096:
                    if (str.equals("RolledClosed")) {
                        return new um4(R.drawable.ic_home_rolled_closed, R.drawable.ic_home_rolled_closed_filled);
                    }
                    break;
                case -1070512963:
                    if (str.equals("Devices")) {
                        return new vm4(fb9.b(), db9.f());
                    }
                    break;
                case -1051033965:
                    if (str.equals("FolderShared")) {
                        return new vm4(r0a.b(), q0a.b());
                    }
                    break;
                case -1017446115:
                    if (str.equals("PersonAddAlt")) {
                        return new vm4(la9.b(), ja9.b());
                    }
                    break;
                case -996426434:
                    if (str.equals("StarBorder")) {
                        return new vm4(o5a.b(), n5a.d());
                    }
                    break;
                case -986492707:
                    if (str.equals("VisibilityOff")) {
                        return new vm4(r19.d(), o19.b());
                    }
                    break;
                case -963373959:
                    if (str.equals("Dining2")) {
                        return new um4(R.drawable.ic_home_dine_lamp, R.drawable.ic_home_dine_lamp_filled);
                    }
                    break;
                case -961704072:
                    if (str.equals("ThumbDown")) {
                        return new vm4(zaa.b(), yaa.b());
                    }
                    break;
                case -920683749:
                    if (str.equals("DragIndicator")) {
                        return new vm4(we9.b(), te9.b());
                    }
                    break;
                case -920488205:
                    if (str.equals("Engineering")) {
                        return new vm4(ss9.b(), qs9.b());
                    }
                    break;
                case -896496905:
                    if (str.equals("DriveFileMove")) {
                        return new vm4(qf9.a(), mf9.c());
                    }
                    break;
                case -888034490:
                    if (str.equals("BrightnessMedium")) {
                        return new vm4(k7a.b(), g7a.a());
                    }
                    break;
                case -864701349:
                    if (str.equals("ICON_DEFAULT")) {
                        return new um4(R.drawable.ic_vibration, R.drawable.ic_vibration_lite);
                    }
                    break;
                case -832358810:
                    if (str.equals("TextFields")) {
                        return new vm4(x9a.c(), w9a.b());
                    }
                    break;
                case -791761249:
                    if (str.equals("DoneAll")) {
                        return new vm4(od9.d(), ld9.a());
                    }
                    break;
                case -773206667:
                    if (str.equals("Collections")) {
                        return new vm4(oz8.a(), nz8.b());
                    }
                    break;
                case -759665516:
                    if (str.equals("LocationOn")) {
                        return new vm4(xaa.f(), waa.d());
                    }
                    break;
                case -754922878:
                    if (str.equals("TouchApp")) {
                        return new vm4(pk4.d(), ok4.e());
                    }
                    break;
                case -753454756:
                    if (str.equals("DeveloperBoard")) {
                        return new vm4(ta9.a(), ra9.a());
                    }
                    break;
                case -732813483:
                    if (str.equals("Audiotrack")) {
                        return new vm4(o4a.e(), m4a.c());
                    }
                    break;
                case -724517816:
                    if (str.equals("Fluorescent")) {
                        return new vm4(h0a.c(), g0a.a());
                    }
                    break;
                case -716713875:
                    if (str.equals("DeveloperMode")) {
                        return new vm4(wa9.c(), ua9.b());
                    }
                    break;
                case -699074336:
                    if (str.equals("ArrowUpward")) {
                        return new vm4(y3a.a(), x3a.h());
                    }
                    break;
                case -671391951:
                    if (str.equals("FileCopy")) {
                        return new vm4(ly9.F(), jy9.c());
                    }
                    break;
                case -656728420:
                    if (str.equals("ArrowForward")) {
                        return new vm4(t3a.d(), s3a.b());
                    }
                    break;
                case -649937959:
                    if (str.equals("Sensors")) {
                        return new vm4(x1a.g(), w1a.b());
                    }
                    break;
                case -633276745:
                    if (str.equals("Schedule")) {
                        return new vm4(i0a.b(), h0a.d());
                    }
                    break;
                case -606034362:
                    if (str.equals("PauseCircle")) {
                        return new vm4(l99.a(), j99.b());
                    }
                    break;
                case -604168676:
                    if (str.equals("BatteryFull")) {
                        return new vm4(r5a.a(), q5a.b());
                    }
                    break;
                case -590456152:
                    if (str.equals("SensorDoor")) {
                        return new vm4(v1a.c(), u1a.c());
                    }
                    break;
                case -567985528:
                    if (str.equals("AutoFixHigh")) {
                        return new vm4(u4a.a(), t4a.b());
                    }
                    break;
                case -551437097:
                    if (str.equals("ViewSidebar")) {
                        return new vm4(hw4.g(), n09.e());
                    }
                    break;
                case -538096323:
                    if (str.equals("AccountCircle")) {
                        return new vm4(hz9.d(), fz9.a());
                    }
                    break;
                case -529514407:
                    if (str.equals("PersonRemove")) {
                        return new vm4(fb9.c(), db9.g());
                    }
                    break;
                case -515420129:
                    if (str.equals("PortableWifiOff")) {
                        return new vm4(vh9.c(), sh9.d());
                    }
                    break;
                case -501240451:
                    if (str.equals("PersonSearch")) {
                        return new vm4(ib9.d(), gb9.c());
                    }
                    break;
                case -498959289:
                    if (str.equals("MoreHoriz")) {
                        return new vm4(tp8.b(), sp8.b());
                    }
                    break;
                case -497630118:
                    if (str.equals("WbIncandescent")) {
                        return new vm4(n39.h(), k39.b());
                    }
                    break;
                case -470529032:
                    if (str.equals("SystemUpdate")) {
                        return new vm4(c8a.c(), a8a.d());
                    }
                    break;
                case -459595829:
                    if (str.equals("SnippetFolder")) {
                        return new vm4(c5a.c(), b5a.c());
                    }
                    break;
                case -438835660:
                    if (str.equals("Navigation")) {
                        return new vm4(h39.a(), e39.c());
                    }
                    break;
                case -421762570:
                    if (str.equals("HomeMini")) {
                        return new um4(R.drawable.ic_home_home_mini, R.drawable.ic_home_home_mini_filled);
                    }
                    break;
                case -396374223:
                    if (str.equals("ViewAgenda")) {
                        return new vm4(gp8.c(), ep8.c());
                    }
                    break;
                case -396311628:
                    if (str.equals("QueueMusic")) {
                        return new vm4(bu9.b(), ut9.e());
                    }
                    break;
                case -391643825:
                    if (str.equals("PlaylistAdd")) {
                        return new vm4(jf9.c(), gf9.b());
                    }
                    break;
                case -365669274:
                    if (str.equals("Replay10")) {
                        return new vm4(mx9.b(), kx9.b());
                    }
                    break;
                case -365669212:
                    if (str.equals("Replay30")) {
                        return new vm4(vx9.b(), ox9.b());
                    }
                    break;
                case -364343368:
                    if (str.equals("CoffeeMaker")) {
                        return new vm4(fz8.a(), ox8.b());
                    }
                    break;
                case -360496043:
                    if (str.equals("HowToVote")) {
                        return new vm4(f4a.d(), e4a.d());
                    }
                    break;
                case -360169678:
                    if (str.equals("Visibility")) {
                        return new vm4(n19.e(), k19.c());
                    }
                    break;
                case -331512197:
                    if (str.equals("ViewColumn")) {
                        return new vm4(sp8.c(), op8.c());
                    }
                    break;
                case -322116978:
                    if (str.equals("Bluetooth")) {
                        return new vm4(q6a.b(), p6a.a());
                    }
                    break;
                case -310314271:
                    if (str.equals("ColorLens")) {
                        return new vm4(s09.a(), p09.h());
                    }
                    break;
                case -256004532:
                    if (str.equals("BluetoothSearching")) {
                        return new vm4(u6a.d(), s6a.c());
                    }
                    break;
                case -228055161:
                    if (str.equals("TrendingDown")) {
                        return new vm4(q48.d(), t18.c());
                    }
                    break;
                case -219620773:
                    if (str.equals("Storage")) {
                        return new vm4(h6a.c(), g6a.g());
                    }
                    break;
                case -154235322:
                    if (str.equals("MoreVert")) {
                        return new vm4(xp8.b(), vp8.b());
                    }
                    break;
                case -150180407:
                    if (str.equals("HowToReg")) {
                        return new vm4(d4a.d(), c4a.b());
                    }
                    break;
                case -129310907:
                    if (str.equals("ViewCarousel")) {
                        return new vm4(lp8.d(), ip8.c());
                    }
                    break;
                case -124330027:
                    if (str.equals("VolumeOff")) {
                        return new vm4(i29.b(), h29.d());
                    }
                    break;
                case -63090629:
                    if (str.equals("HighlightOff")) {
                        return new vm4(n3a.b(), m3a.b());
                    }
                    break;
                case -56677412:
                    if (str.equals("Description")) {
                        return new vm4(pa9.a(), na9.a());
                    }
                    break;
                case -45459055:
                    if (str.equals("ViewModule")) {
                        return new vm4(oz8.c(), nz8.c());
                    }
                    break;
                case -27002929:
                    if (str.equals("WifiCalling")) {
                        return new vm4(p49.c(), m49.c());
                    }
                    break;
                case -17485115:
                    if (str.equals("Headphones")) {
                        return new vm4(e3a.c(), c3a.b());
                    }
                    break;
                case -2276531:
                    if (str.equals("InsertDriveFile")) {
                        return new vm4(b6a.b(), a6a.b());
                    }
                    break;
                case 0:
                    if (str.equals("")) {
                        return new um4(R.drawable.ic_send_rounded, R.drawable.ic_app_intent);
                    }
                    break;
                case 2722:
                    if (str.equals("Tv")) {
                        return new vm4(x48.b(), w48.k());
                    }
                    break;
                case 65665:
                    if (str.equals("Add")) {
                        return new vm4(q0a.a(), p0a.a());
                    }
                    break;
                case 65834:
                    if (str.equals("Air")) {
                        return new vm4(n1a.a(), m1a.a());
                    }
                    break;
                case 68873:
                    if (str.equals("Dns")) {
                        return new vm4(bd9.a(), xc9.a());
                    }
                    break;
                case 77116:
                    if (str.equals("Map")) {
                        return new vm4(d58.c(), b58.g());
                    }
                    break;
                case 77351:
                    if (str.equals("Mic")) {
                        return new vm4(kq7.c(), jq7.d());
                    }
                    break;
                case 85348:
                    if (str.equals("Usb")) {
                        return new vm4(f68.e(), y58.b());
                    }
                    break;
                case 2047634:
                    if (str.equals("Apps")) {
                        return new vm4(h3a.a(), f3a.b());
                    }
                    break;
                case 2092670:
                    if (str.equals("Call")) {
                        return new vm4(i9a.c(), h9a.c());
                    }
                    break;
                case 2092895:
                    if (str.equals("Cast")) {
                        return new vm4(do4.g(), ln4.f());
                    }
                    break;
                case 2099064:
                    if (str.equals("Chat")) {
                        return new vm4(r58.g(), q58.c());
                    }
                    break;
                case 2105869:
                    if (str.equals("Code")) {
                        return new vm4(xp8.a(), vp8.a());
                    }
                    break;
                case 2155050:
                    if (str.equals("Edit")) {
                        return new vm4(jm9.a(), ak9.a());
                    }
                    break;
                case 2245473:
                    if (str.equals("Help")) {
                        return new vm4(k3a.k(), j3a.b());
                    }
                    break;
                case 2255103:
                    if (str.equals("Home")) {
                        return new vm4(t3a.e(), s3a.c());
                    }
                    break;
                case 2283726:
                    if (str.equals("Info")) {
                        return new vm4(s5a.b(), r5a.b());
                    }
                    break;
                case 2368538:
                    if (str.equals("Link")) {
                        return new vm4(jaa.c(), haa.b());
                    }
                    break;
                case 2368702:
                    if (str.equals("List")) {
                        return new vm4(saa.b(), raa.b());
                    }
                    break;
                case 2373963:
                    if (str.equals("Lock")) {
                        return new vm4(zaa.a(), yaa.a());
                    }
                    break;
                case 2394495:
                    if (str.equals("Menu")) {
                        return new vm4(f68.d(), y58.a());
                    }
                    break;
                case 2569629:
                    if (str.equals("Save")) {
                        return new vm4(pz9.o(), nz9.c());
                    }
                    break;
                case 2573224:
                    if (str.equals("Send")) {
                        return new vm4(t1a.d(), s1a.c());
                    }
                    break;
                case 2587250:
                    if (str.equals("Star")) {
                        return new vm4(r5a.c(), q5a.c());
                    }
                    break;
                case 2587682:
                    if (str.equals("Stop")) {
                        return new vm4(e6a.b(), d6a.b());
                    }
                    break;
                case 2592443:
                    if (str.equals("Sync")) {
                        return new vm4(w7a.c(), v7a.c());
                    }
                    break;
                case 2618392:
                    if (str.equals("Tune")) {
                        return new vm4(v48.e(), u48.c());
                    }
                    break;
                case 2695989:
                    if (str.equals("Wifi")) {
                        return new vm4(u49.c(), s49.b());
                    }
                    break;
                case 15190694:
                    if (str.equals("TableLamp")) {
                        return new um4(R.drawable.ic_home_table_lamp, R.drawable.ic_home_table_lamp_filled);
                    }
                    break;
                case 15383207:
                    if (str.equals("TableRows")) {
                        return new vm4(k8a.a(), i8a.b());
                    }
                    break;
                case 28805505:
                    if (str.equals("AttachFile")) {
                        return new vm4(i4a.a(), g4a.a());
                    }
                    break;
                case 63343153:
                    if (str.equals("Alarm")) {
                        return new vm4(r1a.a(), q1a.a());
                    }
                    break;
                case 64464666:
                    if (str.equals("Brush")) {
                        return new vm4(o7a.a(), n7a.a());
                    }
                    break;
                case 64542286:
                    if (str.equals("Build")) {
                        return new vm4(s7a.b(), r7a.a());
                    }
                    break;
                case 65074408:
                    if (str.equals("Check")) {
                        return new vm4(u58.e(), v58.b());
                    }
                    break;
                case 65193517:
                    if (str.equals("Clear")) {
                        return new vm4(wm8.c(), um8.b());
                    }
                    break;
                case 65203672:
                    if (str.equals("Close")) {
                        return new vm4(bp8.b(), ep8.b());
                    }
                    break;
                case 65203733:
                    if (str.equals("Cloud")) {
                        return new vm4(op8.a(), lp8.c());
                    }
                    break;
                case 67066748:
                    if (str.equals("Email")) {
                        return new vm4(as9.b(), yr9.b());
                    }
                    break;
                case 67232232:
                    if (str.equals("Error")) {
                        return new vm4(kt9.a(), it9.a());
                    }
                    break;
                case 67338874:
                    if (str.equals("Event")) {
                        return new vm4(bu9.a(), ut9.d());
                    }
                    break;
                case 69076575:
                    if (str.equals("Group")) {
                        return new vm4(m2a.h(), l2a.e());
                    }
                    break;
                case 70760763:
                    if (str.equals("Image")) {
                        return new vm4(c5a.b(), d5a.b());
                    }
                    break;
                case 73417974:
                    if (str.equals("Light")) {
                        return new vm4(daa.b(), caa.a());
                    }
                    break;
                case 73596745:
                    if (str.equals("Login")) {
                        return new vm4(hd.d(), fba.b());
                    }
                    break;
                case 74099628:
                    if (str.equals("Macro")) {
                        return new um4(R.drawable.ic_macro_outline, R.drawable.ic_macro_round);
                    }
                    break;
                case 74534021:
                    if (str.equals("Mouse")) {
                        return new vm4(iz8.b(), fz8.b());
                    }
                    break;
                case 74534672:
                    if (str.equals("Movie")) {
                        return new vm4(qz8.j(), oz8.b());
                    }
                    break;
                case 75456161:
                    if (str.equals("Notes")) {
                        return new vm4(y49.b(), x49.b());
                    }
                    break;
                case 76887510:
                    if (str.equals("Pause")) {
                        return new vm4(r99.a(), p99.c());
                    }
                    break;
                case 77090126:
                    if (str.equals("Phone")) {
                        return new vm4(lb9.e(), jb9.b());
                    }
                    break;
                case 77090322:
                    if (str.equals("Photo")) {
                        return new vm4(zb9.a(), wb9.d());
                    }
                    break;
                case 77306085:
                    if (str.equals("Power")) {
                        return new vm4(di9.a(), zh9.d());
                    }
                    break;
                case 79847359:
                    if (str.equals("Share")) {
                        return new vm4(j3a.c(), i3a.c());
                    }
                    break;
                case 80301850:
                    if (str.equals("Swipe")) {
                        return new vm4(r7a.c(), q7a.c());
                    }
                    break;
                case 80811813:
                    if (str.equals("Timer")) {
                        return new vm4(ym1.m(), v90.b());
                    }
                    break;
                case 83350703:
                    if (str.equals("Watch")) {
                        return new vm4(d39.c(), x29.b());
                    }
                    break;
                case 98695445:
                    if (str.equals("PlayArrow")) {
                        return new vm4(uc9.e(), rc9.s());
                    }
                    break;
                case 118627226:
                    if (str.equals("NetworkCheck")) {
                        return new vm4(j49.b(), e49.c());
                    }
                    break;
                case 139119237:
                    if (str.equals("UpdateDisabled")) {
                        return new vm4(q58.d(), p58.h());
                    }
                    break;
                case 176161682:
                    if (str.equals("StopCircle")) {
                        return new vm4(b6a.c(), a6a.c());
                    }
                    break;
                case 183372768:
                    if (str.equals("VideoLibrary")) {
                        return new vm4(bp8.c(), ap8.c());
                    }
                    break;
                case 291333092:
                    if (str.equals("FloorLamp")) {
                        return new um4(R.drawable.ic_home_floor_lamp, R.drawable.ic_home_floor_lamp_filled);
                    }
                    break;
                case 329725681:
                    if (str.equals("ThumbUp")) {
                        return new vm4(bba.c(), aba.d());
                    }
                    break;
                case 358092873:
                    if (str.equals("FlashlightOff")) {
                        return new vm4(bz9.b(), zy9.b());
                    }
                    break;
                case 372887017:
                    if (str.equals("KeyboardHide")) {
                        return new vm4(n7a.b(), l7a.c());
                    }
                    break;
                case 382765867:
                    if (str.equals("GridView")) {
                        return new vm4(i2a.b(), h2a.a());
                    }
                    break;
                case 388237026:
                    if (str.equals("WallLamp")) {
                        return new um4(R.drawable.ic_home_wall_lamp, R.drawable.ic_home_wall_lamp_filled);
                    }
                    break;
                case 404948559:
                    if (str.equals("ViewComfy")) {
                        return new vm4(vp8.c(), tp8.c());
                    }
                    break;
                case 440418044:
                    if (str.equals("VolumeDown")) {
                        return new vm4(x19.d(), v19.c());
                    }
                    break;
                case 440691827:
                    if (str.equals("VolumeMute")) {
                        return new vm4(d29.c(), z19.c());
                    }
                    break;
                case 488979025:
                    if (str.equals("SurroundSound")) {
                        return new vm4(o7a.c(), n7a.c());
                    }
                    break;
                case 498443713:
                    if (str.equals("SettingsSuggest")) {
                        return new vm4(t2a.c(), s2a.b());
                    }
                    break;
                case 568383495:
                    if (str.equals("Keyboard")) {
                        return new vm4(p7a.j(), o7a.b());
                    }
                    break;
                case 584382455:
                    if (str.equals("SignalCellularAlt")) {
                        return new vm4(z3a.c(), y3a.c());
                    }
                    break;
                case 609786875:
                    if (str.equals("Insights")) {
                        return new vm4(e6a.a(), d6a.a());
                    }
                    break;
                case 635724252:
                    if (str.equals("FactCheck")) {
                        return new vm4(kx9.a(), ix9.b());
                    }
                    break;
                case 769645447:
                    if (str.equals("NotificationsOff")) {
                        return new vm4(l69.e(), j69.a());
                    }
                    break;
                case 771693225:
                    if (str.equals("FastForward")) {
                        return new vm4(ox9.a(), mx9.a());
                    }
                    break;
                case 774985815:
                    if (str.equals("FastRewind")) {
                        return new vm4(xx9.a(), vx9.a());
                    }
                    break;
                case 830914964:
                    if (str.equals("GraphicEq")) {
                        return new vm4(wm6.b(), f2a.c());
                    }
                    break;
                case 845369002:
                    if (str.equals("RuleFolder")) {
                        return new vm4(zy9.c(), xy9.b());
                    }
                    break;
                case 851445361:
                    if (str.equals("AccessTime")) {
                        return new vm4(xy9.a(), vy9.b());
                    }
                    break;
                case 865742427:
                    if (str.equals("Palette")) {
                        return new vm4(l81.d(), x89.c());
                    }
                    break;
                case 871777763:
                    if (str.equals("SubdirectoryArrowLeft")) {
                        return new vm4(z6a.e(), y6a.d());
                    }
                    break;
                case 902095503:
                    if (str.equals("FormatUnderlined")) {
                        return new vm4(c1a.a(), b1a.b());
                    }
                    break;
                case 916551842:
                    if (str.equals("Archive")) {
                        return new vm4(j3a.a(), i3a.b());
                    }
                    break;
                case 932275414:
                    if (str.equals("Article")) {
                        return new vm4(a4a.b(), z3a.a());
                    }
                    break;
                case 956107380:
                    if (str.equals("Dashboard")) {
                        return new vm4(m89.d(), l89.d());
                    }
                    break;
                case 959541124:
                    if (str.equals("Kitchen")) {
                        return new vm4(r7a.b(), q7a.b());
                    }
                    break;
                case 977461360:
                    if (str.equals("ArrowBack")) {
                        return new vm4(p3a.b(), o3a.a());
                    }
                    break;
                case 981742010:
                    if (str.equals("ContentPaste")) {
                        return new vm4(b59.b(), y49.a());
                    }
                    break;
                case 982170035:
                    if (str.equals("BrightnessHigh")) {
                        return new vm4(f7a.g(), e7a.b());
                    }
                    break;
                case 1013767008:
                    if (str.equals("Security")) {
                        return new vm4(x0a.c(), w0a.c());
                    }
                    break;
                case 1017248752:
                    if (str.equals("AvTimer")) {
                        return new vm4(x4a.c(), w4a.e());
                    }
                    break;
                case 1038831880:
                    if (str.equals("FavoriteBorder")) {
                        return new vm4(by9.b(), zx9.a());
                    }
                    break;
                case 1056588953:
                    if (str.equals("LightOff")) {
                        return new um4(R.drawable.ic_home_light_off, R.drawable.ic_home_light_off_filled);
                    }
                    break;
                case 1066008170:
                    if (str.equals("CastConnected")) {
                        return new vm4(pk4.b(), ok4.c());
                    }
                    break;
                case 1085751895:
                    if (str.equals("SyncDisabled")) {
                        return new vm4(u7a.c(), t7a.c());
                    }
                    break;
                case 1115434428:
                    if (str.equals("Favorite")) {
                        return new vm4(fy9.d(), dy9.c());
                    }
                    break;
                case 1149070757:
                    if (str.equals("WbIridescent")) {
                        return new vm4(x39.f(), q39.g());
                    }
                    break;
                case 1159271194:
                    if (str.equals("CloudOff")) {
                        return new vm4(tp8.a(), sp8.a());
                    }
                    break;
                case 1165274104:
                    if (str.equals("FolderOpen")) {
                        return new vm4(p0a.b(), o0a.b());
                    }
                    break;
                case 1167322202:
                    if (str.equals("AutoDelete")) {
                        return new vm4(s4a.f(), r4a.e());
                    }
                    break;
                case 1208416270:
                    if (str.equals("Slideshow")) {
                        return new vm4(s4a.g(), r4a.f());
                    }
                    break;
                case 1214497654:
                    if (str.equals("SettingsInputComponent")) {
                        return new vm4(l2a.f(), k2a.f());
                    }
                    break;
                case 1242927761:
                    if (str.equals("SystemUpdateAlt")) {
                        return new vm4(z7a.d(), y7a.c());
                    }
                    break;
                case 1260251395:
                    if (str.equals("ViewList")) {
                        return new vm4(ox8.c(), xp8.c());
                    }
                    break;
                case 1260967872:
                    if (str.equals("SubdirectoryArrowRight")) {
                        return new vm4(b7a.c(), a7a.d());
                    }
                    break;
                case 1278221166:
                    if (str.equals("ContentCopy")) {
                        return new vm4(s49.a(), p49.b());
                    }
                    break;
                case 1303063273:
                    if (str.equals("SettingsBackupRestore")) {
                        return new vm4(h2a.b(), g2a.c());
                    }
                    break;
                case 1346468776:
                    if (str.equals("Preview")) {
                        return new vm4(ak9.b(), xj9.b());
                    }
                    break;
                case 1358333545:
                    if (str.equals("SettingsRemote")) {
                        return new vm4(q2a.b(), p2a.a());
                    }
                    break;
                case 1380179032:
                    if (str.equals("QueuePlayNext")) {
                        return new vm4(ju9.c(), hu9.d());
                    }
                    break;
                case 1391410207:
                    if (str.equals("Extension")) {
                        return new vm4(mw9.c(), kw9.c());
                    }
                    break;
                case 1397024709:
                    if (str.equals("FlashlightOn")) {
                        return new vm4(fz9.b(), dz9.c());
                    }
                    break;
                case 1422711896:
                    if (str.equals("PowerSettingsNew")) {
                        return new vm4(ki9.h(), gi9.b());
                    }
                    break;
                case 1469062977:
                    if (str.equals("Gamepad")) {
                        return new vm4(j1a.e(), i1a.c());
                    }
                    break;
                case 1492462760:
                    if (str.equals("Download")) {
                        return new vm4(be9.e(), yd9.c());
                    }
                    break;
                case 1499275331:
                    if (str.equals("Settings")) {
                        return new vm4(o2a.a(), n2a.d());
                    }
                    break;
                case 1536591025:
                    if (str.equals("AddCircle")) {
                        return new vm4(o0a.a(), n0a.b());
                    }
                    break;
                case 1589572905:
                    if (str.equals("Gesture")) {
                        return new vm4(t1a.c(), s1a.b());
                    }
                    break;
                case 1589999405:
                    if (str.equals("BatteryChargingFull")) {
                        return new vm4(o5a.a(), n5a.c());
                    }
                    break;
                case 1634301086:
                    if (str.equals("Blender")) {
                        return new vm4(h6a.b(), g6a.d());
                    }
                    break;
                case 1661947940:
                    if (str.equals("CameraAlt")) {
                        return new vm4(q9a.c(), o9a.c());
                    }
                    break;
                case 1681535003:
                    if (str.equals("BluetoothConnected")) {
                        return new vm4(o6a.b(), n6a.b());
                    }
                    break;
                case 1801149735:
                    if (str.equals("FormatItalic")) {
                        return new vm4(a1a.b(), z0a.a());
                    }
                    break;
                case 1805473369:
                    if (str.equals("DarkMode")) {
                        return new vm4(i89.a(), g89.f());
                    }
                    break;
                case 1835198837:
                    if (str.equals("LightOn")) {
                        return new um4(R.drawable.ic_home_light_on, R.drawable.ic_home_light_on_filled);
                    }
                    break;
                case 1909845917:
                    if (str.equals("Microwave")) {
                        return new vm4(cl8.e(), kk8.b());
                    }
                    break;
                case 1968263128:
                    if (str.equals("CheckCircle")) {
                        return new vm4(t58.a(), s58.b());
                    }
                    break;
                case 1973827125:
                    if (str.equals("LockOpen")) {
                        return new vm4(bba.b(), aba.c());
                    }
                    break;
                case 1992501214:
                    if (str.equals("Blinds")) {
                        return new vm4(m6a.d(), j6a.c());
                    }
                    break;
                case 2010787138:
                    if (str.equals("Cached")) {
                        return new vm4(q8a.d(), o8a.a());
                    }
                    break;
                case 2011110042:
                    if (str.equals("Cancel")) {
                        return new vm4(haa.a(), gaa.b());
                    }
                    break;
                case 2029155999:
                    if (str.equals("DeviceHub")) {
                        return new vm4(ab9.a(), za9.b());
                    }
                    break;
                case 2043376075:
                    if (str.equals("Delete")) {
                        return new vm4(ja9.a(), ia9.c());
                    }
                    break;
                case 2047133401:
                    if (str.equals("Dining")) {
                        return new vm4(wb9.c(), sb9.b());
                    }
                    break;
                case 2052078176:
                    if (str.equals("Timelapse")) {
                        return new vm4(fba.c(), eba.e());
                    }
                    break;
                case 2061075751:
                    if (str.equals("ArrowDownward")) {
                        return new vm4(r3a.c(), q3a.b());
                    }
                    break;
                case 2071315656:
                    if (str.equals("Notifications")) {
                        return new vm4(i69.b(), g69.d());
                    }
                    break;
                case 2103531483:
                    if (str.equals("Fullscreen")) {
                        return new vm4(h1a.f(), g1a.e());
                    }
                    break;
                case 2109868174:
                    if (str.equals("Folder")) {
                        return new vm4(n0a.c(), m0a.b());
                    }
                    break;
                case 2125743943:
                    if (str.equals("Garage")) {
                        return new vm4(n1a.b(), m1a.b());
                    }
                    break;
                default:
                    switch (iHashCode) {
                        case 73604434:
                            if (str.equals("Look1")) {
                                return new vm4(rv4.d(), do4.h());
                            }
                            break;
                        case 73604435:
                            if (str.equals("Look2")) {
                                return new vm4(d86.b(), hz4.c());
                            }
                            break;
                        case 73604436:
                            if (str.equals("Look3")) {
                                return new vm4(o82.d(), cu1.k());
                            }
                            break;
                        case 73604437:
                            if (str.equals("Look4")) {
                                return new vm4(nz3.b(), zw3.b());
                            }
                            break;
                        case 73604438:
                            if (str.equals("Look5")) {
                                return new vm4(ok4.d(), oz3.g());
                            }
                            break;
                        case 73604439:
                            if (str.equals("Look6")) {
                                return new vm4(ln4.g(), pk4.c());
                            }
                            break;
                    }
                    break;
            }
        } else if (str.equals("")) {
            return new um4(R.drawable.ic_send_rounded, R.drawable.ic_app_intent);
        }
        return new um4(R.drawable.ic_vibration, R.drawable.ic_vibration_lite);
    }
}
