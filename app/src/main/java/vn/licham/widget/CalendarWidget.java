package vn.licham.widget;
import android.app.*; import android.appwidget.*; import android.content.*; import android.widget.RemoteViews; import java.time.*; import java.util.Locale;
public class CalendarWidget extends AppWidgetProvider {
 static final String ACTION="vn.licham.widget.REFRESH";
 @Override public void onUpdate(Context c, AppWidgetManager m,int[] ids){ refresh(c,m,ids); }
 @Override public void onReceive(Context c,Intent i){ super.onReceive(c,i); if (!AppWidgetManager.ACTION_APPWIDGET_UPDATE.equals(i.getAction())) { AppWidgetManager m=AppWidgetManager.getInstance(c); refresh(c,m,m.getAppWidgetIds(new ComponentName(c,CalendarWidget.class))); } }
 @Override public void onDisabled(Context c){ alarm(c,false); }
 static void refresh(Context c,AppWidgetManager m,int[] ids){
  LocalDate d=LocalDate.now(ZoneId.of("Asia/Ho_Chi_Minh")); int[] l=Lunar.convert(d.getDayOfMonth(),d.getMonthValue(),d.getYear());
  String[] days={"Thứ Hai","Thứ Ba","Thứ Tư","Thứ Năm","Thứ Sáu","Thứ Bảy","Chủ nhật"};
  String[] stems={"Canh","Tân","Nhâm","Quý","Giáp","Ất","Bính","Đinh","Mậu","Kỷ"}; String[] branches={"Thân","Dậu","Tuất","Hợi","Tý","Sửu","Dần","Mão","Thìn","Tỵ","Ngọ","Mùi"};
  for(int id:ids){RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget); v.setInt(R.id.root,"setBackgroundResource",ThemeColor.BG[ThemeColor.selected(c)]); v.setTextViewText(R.id.weekday,days[d.getDayOfWeek().getValue()-1]); v.setTextViewText(R.id.solar,String.format(Locale.US,"%02d/%02d",d.getDayOfMonth(),d.getMonthValue())); v.setTextViewText(R.id.lunar,String.format(Locale.US,"Âm %02d/%02d%s",l[0],l[1],l[3]==1?"N":"")); v.setTextViewText(R.id.year,stems[Math.floorMod(l[2],10)]+" "+branches[Math.floorMod(l[2],12)]); if(ThemeColor.selected(c)>=5){v.setTextColor(R.id.weekday,0xFF292724);v.setTextColor(R.id.solar,0xFF292724);v.setTextColor(R.id.lunar,0xFF292724);v.setTextColor(R.id.year,0xFF292724);} v.setOnClickPendingIntent(R.id.root,PendingIntent.getActivity(c,0,new Intent(c,MainActivity.class),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE)); m.updateAppWidget(id,v); }
  if(ids.length>0) alarm(c,true);
 }
 static void alarm(Context c,boolean enable){AlarmManager a=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE); PendingIntent p=PendingIntent.getBroadcast(c,0,new Intent(c,CalendarWidget.class).setAction(ACTION),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE); if(!enable){a.cancel(p);return;} long next=LocalDate.now(ZoneId.of("Asia/Ho_Chi_Minh")).plusDays(1).atStartOfDay(ZoneId.of("Asia/Ho_Chi_Minh")).toInstant().toEpochMilli(); a.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,next,p); }
}
